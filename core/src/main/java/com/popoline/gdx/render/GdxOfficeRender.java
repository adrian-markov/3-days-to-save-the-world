package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.MathUtils;

import com.popoline.core.Office;
import com.popoline.core.objetsBureau.CoffeeMachine;
import com.popoline.core.objetsBureau.Fontaine;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.objetsBureau.MonBureau;
import com.popoline.core.personnage.Player;
import com.popoline.gdx.input.GdxInputController;
import com.popoline.globalGraphic.render.OfficeRender;
import com.popoline.globalGraphic.render.PlayerRender;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GdxOfficeRender extends OfficeRender {
    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    private OrthographicCamera camera;

    private HashMap<String, Texture> texturesObjects = new HashMap<>();
    private Player player;
    private PlayerRender playerRenderer;
    private SpriteBatch batch;
    private Office world;


    private int mapWidthInTiles;
    private int mapHeightInTiles;
    private int tileWidth;
    private int tileHeight;
    private float mapPixelWidth;
    private float mapPixelHeight;

    public GdxOfficeRender() {
        createOffice();
    }
    @Override
    public void createOffice(){
        // Chargement de la map
        try {
            map = new TmxMapLoader().load("maps/mapGameJava.tmx");
        } catch (Exception e) {
            System.err.println("Error loading TmxMapLoader.");
            e.printStackTrace();
        }
        renderer = new OrthogonalTiledMapRenderer(map, 1f);
        mapWidthInTiles = map.getProperties().get("width", Integer.class);
        mapHeightInTiles = map.getProperties().get("height", Integer.class);
        tileWidth = map.getProperties().get("tilewidth", Integer.class);
        tileHeight = map.getProperties().get("tileheight", Integer.class);

        mapPixelWidth = mapWidthInTiles * tileWidth;
        mapPixelHeight = mapHeightInTiles * tileHeight;

        // Configuration des objets
        texturesObjects = new HashMap<>();
        texturesObjects.put("CoffeeMachine", new Texture(Gdx.files.internal("maps/objets/cafe.png")));
        texturesObjects.put("Desk", new Texture(Gdx.files.internal("maps/objets/desk.png")));
        texturesObjects.put("MyDesk", new Texture(Gdx.files.internal("maps/objets/deskReturn.png")));
        texturesObjects.put("Desk1cup", new Texture(Gdx.files.internal("maps/objets/desk1cup.png")));
        texturesObjects.put("Desk2cup", new Texture(Gdx.files.internal("maps/objets/desk2cup.png")));
        texturesObjects.put("DeskReturn", new Texture(Gdx.files.internal("maps/objets/deskReturn.png")));
        texturesObjects.put("Eau", new Texture(Gdx.files.internal("maps/objets/fontaine.png")));
        texturesObjects.put("Rick", new Texture(Gdx.files.internal("maps/objets/rick.png")));
        texturesObjects.put("Me", new Texture(Gdx.files.internal("maps/objets/player.png")));


        // Configuration de la camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth() / 64f, Gdx.graphics.getHeight() / 64f);
        camera.update();

        // Chargement du player
        batch = new SpriteBatch();


        //Ajouter dans une liste d'objets interactive nos objets du jeu
        List<InteractiveObject> objetsInteractifs = new ArrayList<>();
        MapLayer objectLayer = map.getLayers().get("objets");
        if (objectLayer != null) {
            for (MapObject obj : objectLayer.getObjects()) {
                String type = obj.getProperties().get("type", String.class);
                Float x = obj.getProperties().get("x", Float.class);
                Float y = obj.getProperties().get("y", Float.class);
                if (type == null) continue;
                switch (type) {
                    case "CoffeeMachine":
                        objetsInteractifs.add(new CoffeeMachine(x, y));
                        break;
                    case "MyDesk":
                        objetsInteractifs.add(new MonBureau(x, y));
                        break;
                    case "Eau":
                        objetsInteractifs.add(new Fontaine(x, y));
                }
            }
        }
        // Monde du jeu
        world = new Office(new GdxInputController(), objetsInteractifs);
        player = world.getPlayer();
        playerRenderer = new GdxPlayerRender(player);

    };


    @Override
    public void resize(int width, int height) {
        camera.viewportWidth = Gdx.graphics.getWidth() / 5f;
        camera.viewportHeight = Gdx.graphics.getHeight() / 5f;
        camera.update();
    }
    @Override
    public void render(float delta) {
        world.update(delta);
        // Deplacement de la camera pour suivre le joueur
        camera.position.x = MathUtils.clamp(player.getX() + playerRenderer.getWidth() / 2f, camera.viewportWidth / 2, mapPixelWidth - camera.viewportWidth / 2);
        camera.position.y = MathUtils.clamp(player.getY() + playerRenderer.getHeight() / 2f, camera.viewportHeight / 2, mapPixelHeight - camera.viewportHeight / 2);
        camera.update();


        // Dessiner la map
        renderer.setView(camera);
        renderer.render();

        // Dessiner les objets dans la map
        drawObjects();
        // Dessiner le joueur

        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        // dessiner le joueur
        playerRenderer.render(batch, delta);

        batch.end();
    }


    public void drawObjects() {
        // Récupérer le calque "objets"
        MapLayer objectLayer = map.getLayers().get("objets");
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        for (MapObject obj : objectLayer.getObjects()) {
            String classe = obj.getProperties().get("type", String.class);
            Texture tex = texturesObjects.get(classe);
            if (tex != null) {
                Float xProp = obj.getProperties().get("x", Float.class);
                float x = (xProp != null) ? xProp : 0f;
                Float yProp = obj.getProperties().get("y", Float.class);
                float y = (yProp != null) ? yProp : 0f;
                float width = tex.getWidth();
                float height = tex.getHeight();
                if (obj instanceof RectangleMapObject) {
                    RectangleMapObject rectObj = (RectangleMapObject) obj;
                    width = rectObj.getRectangle().width;
                    height = rectObj.getRectangle().height;
                }
                batch.draw(tex, x, y, width, height);
            } else {
                System.out.println("⚠️ Pas de texture pour la Class : " + classe);
            }
        }
        batch.end();
    }
    @Override
    public void dispose() {
        map.dispose();
        renderer.dispose();
        batch.dispose();
        playerRenderer.dispose();
        for (Texture tex : texturesObjects.values()) tex.dispose();
    }

    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
}
