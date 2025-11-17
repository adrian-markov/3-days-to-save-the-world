package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.MathUtils;

import com.badlogic.gdx.math.Rectangle;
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
            map = new TmxMapLoader().load("maps/mapsbureau.tmx");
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
        texturesObjects.put("CoffeeMachine", new Texture(Gdx.files.internal("maps/objets/coffee machine.png")));
        texturesObjects.put("Desk", new Texture(Gdx.files.internal("maps/objets/desk.png")));
        texturesObjects.put("MyDesk", new Texture(Gdx.files.internal("maps/objets/deskface.png")));
        texturesObjects.put("Deskj", new Texture(Gdx.files.internal("maps/objets/deskj.png")));
        texturesObjects.put("Deskjr", new Texture(Gdx.files.internal("maps/objets/deskjr.png")));
        texturesObjects.put("Deskface", new Texture(Gdx.files.internal("maps/objets/deskface.png")));
        texturesObjects.put("Eau", new Texture(Gdx.files.internal("maps/objets/fontaine.png")));
        texturesObjects.put("Rick", new Texture(Gdx.files.internal("maps/objets/rick.png")));
        texturesObjects.put("Me", new Texture(Gdx.files.internal("maps/objets/player.png")));
        texturesObjects.put("Fridge", new Texture(Gdx.files.internal("maps/objets/Fridge.png")));
        texturesObjects.put("Table", new Texture(Gdx.files.internal("maps/objets/table.png")));
        texturesObjects.put("Meublemoitier", new Texture(Gdx.files.internal("maps/objets/meublemoitier.png")));
        texturesObjects.put("Flower1", new Texture(Gdx.files.internal("maps/objets/flower.png")));
        texturesObjects.put("Meublecomplet", new Texture(Gdx.files.internal("maps/objets/meublecomplet.png")));
        texturesObjects.put("Fenetrelong", new Texture(Gdx.files.internal("maps/objets/fenetrelong.png")));
        texturesObjects.put("Sink", new Texture(Gdx.files.internal("maps/objets/sink.png")));
        texturesObjects.put("Deskbroke", new Texture(Gdx.files.internal("maps/objets/deskbroke.png")));
        texturesObjects.put("Oven", new Texture(Gdx.files.internal("maps/objets/oven.png")));
        texturesObjects.put("Hotte", new Texture(Gdx.files.internal("maps/objets/hotte.png")));
        texturesObjects.put("Etagere", new Texture(Gdx.files.internal("maps/objets/etagere.png")));
        texturesObjects.put("Flower2", new Texture(Gdx.files.internal("maps/objets/flower2.png")));
        texturesObjects.put("Bureauboss", new Texture(Gdx.files.internal("maps/objets/bureauboss.png")));
        texturesObjects.put("Sexycanap", new Texture(Gdx.files.internal("maps/objets/sexy canap.png")));


        // Configuration de la camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight() );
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
        float tilesOnScreenHeight = 15f;
        camera.viewportHeight = tilesOnScreenHeight * tileHeight; // 15*16 = 240 pixels
        camera.viewportWidth = camera.viewportHeight * ((float) width / height); // respecter ratio écran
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
        playerRenderer.render(batch, delta);
        batch.end();
    }

    @Override
    public void drawObjects() {
        MapLayer objectLayer = map.getLayers().get("objets");
        if (objectLayer == null) {
            System.out.println("⚠️ Calque 'objets' introuvable !");
            return;
        }
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        for (MapObject obj : objectLayer.getObjects()) {
            // Si c’est un TiledMapTileMapObject, on dessine sa texture
            if (obj instanceof TiledMapTileMapObject) {
                TiledMapTileMapObject tileObj = (TiledMapTileMapObject) obj;
                String type = tileObj.getTile().getProperties().get("type", String.class);
                Texture texture = texturesObjects.get(type);
                float x = tileObj.getX();
                float y = tileObj.getY();
                float width = tileObj.getProperties().containsKey("width") ?
                    tileObj.getProperties().get("width", Float.class) :
                    tileWidth; // fallback si non défini
                float height = tileObj.getProperties().containsKey("height") ?
                    tileObj.getProperties().get("height", Float.class) :
                    tileHeight;

                if (texture != null) {
                    batch.draw(texture, x, y, width, height);
                } else {
                    System.out.println("⚠️ Pas de texture pour le type : " + type);
                }
                // Et on récupère les rectangles de collision du tile (dans le tileset)
                MapObjects collisions = tileObj.getTile().getObjects();
                for (MapObject subObj : collisions) {
                    if (subObj instanceof RectangleMapObject) {
                        Rectangle rect = ((RectangleMapObject) subObj).getRectangle();
                        // On ajuste la position du rectangle au placement du tile
                        rect = new Rectangle(rect.x + x,rect.y + y,rect.width,rect.height);
                        world.addCollision(rect.x, rect.y, rect.width, rect.height);
                    }
                }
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
        for (Texture texture : texturesObjects.values()) texture.dispose();
    }

    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
}
