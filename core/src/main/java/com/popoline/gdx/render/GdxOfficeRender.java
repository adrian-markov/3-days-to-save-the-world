package com.popoline.gdx.render;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.BitmapFontCache;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Align;

import com.popoline.core.Office;
import com.popoline.core.Tuto;
import com.popoline.core.objetsBureau.*;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.objetsBureau.CoffeeMachine;
import com.popoline.core.objetsBureau.Fontaine;
import com.popoline.core.objetsBureau.Fridge;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.objetsBureau.MonBureau;
import com.popoline.core.personageInteractif.*;
import com.popoline.core.personnage.Player;
import com.popoline.gdx.input.GdxInputController;
import com.popoline.gdx.render.miniJeux.filtrageGame.GdxFiltrageGameRender;
import com.popoline.globalGraphic.render.MenuRender;
import com.popoline.globalGraphic.render.OfficeRender;
import com.popoline.globalGraphic.render.PlayerRender;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GdxOfficeRender extends OfficeRender {

    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    private OrthographicCamera camera;

    BitmapFontCache cache;

    private HashMap<String, Texture> texturesObjects = new HashMap<>();
    private Player player;
    private PlayerRender playerRenderer;
    private SpriteBatch batch;
    private Office world;
    private BitmapFont font;
    private GlyphLayout layout;
    private Texture dialogBg;
    private MenuRender menuRender;
    private DayManager dayManager;

    private int mapWidthInTiles;
    private int mapHeightInTiles;
    private int tileWidth;
    private int tileHeight;
    private float mapPixelWidth;
    private float mapPixelHeight;
    private Game game;
    private Tuto tuto;
    private GdxAcceuilRender gdxAcceuilRender;
    private GdxFinJeuRender gdxFinJeuRender;
    private boolean showMiniGameMenu = false;

    public GdxOfficeRender(Game game) {
        this.game = game;
        createOffice();
    }

    @Override
    public void createOffice() {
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

        // Configuration des objets (textures)
        texturesObjects = new HashMap<>();
        texturesObjects.put("CoffeeMachine", new Texture(Gdx.files.internal("maps/objets/coffee machine.png")));
        texturesObjects.put("Desk", new Texture(Gdx.files.internal("maps/objets/desk.png")));
        texturesObjects.put("MyDesk", new Texture(Gdx.files.internal("maps/objets/mydesk.png")));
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
        texturesObjects.put("TableRonde", new Texture(Gdx.files.internal("maps/objets/tableRonde.png")));
        texturesObjects.put("Perso1", new Texture(Gdx.files.internal("maps/objets/perso1.png")));
        texturesObjects.put("Perso2", new Texture(Gdx.files.internal("maps/objets/perso2.png")));
        texturesObjects.put("Perso3", new Texture(Gdx.files.internal("maps/objets/perso3.png")));
        texturesObjects.put("Perso4", new Texture(Gdx.files.internal("maps/objets/perso4.png")));
        texturesObjects.put("Perso5", new Texture(Gdx.files.internal("maps/objets/perso5.png")));
        texturesObjects.put("Perso6", new Texture(Gdx.files.internal("maps/objets/perso6.png")));

        texturesObjects.put("MyDesk_BLUE_false",
            new Texture(Gdx.files.internal("maps/objets/desk_blue.png")));
        texturesObjects.put("MyDesk_BLUE_true",
            new Texture(Gdx.files.internal("maps/objets/desk_blue_plant.png")));

        texturesObjects.put("MyDesk_GREEN_false",
            new Texture(Gdx.files.internal("maps/objets/desk_green.png")));
        texturesObjects.put("MyDesk_GREEN_true",
            new Texture(Gdx.files.internal("maps/objets/desk_green_plant.png")));

        texturesObjects.put("MyDesk_YELLOW_false",
            new Texture(Gdx.files.internal("maps/objets/desk_yellow.png")));
        texturesObjects.put("MyDesk_YELLOW_true",
            new Texture(Gdx.files.internal("maps/objets/desk_yellow_plant.png")));

        // Configuration de la caméra
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.update();

        // Chargement du player & rendu
        batch = new SpriteBatch();
        font = new BitmapFont();
        layout = new GlyphLayout();


        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(0f, 0f, 0f, 0.7f);
        pm.fill();
        dialogBg = new Texture(pm);
        pm.dispose();

        List<InteractiveObject> objetsInteractifs = new ArrayList<>();
        MapLayer objectLayer = map.getLayers().get("objets");

        if (objectLayer != null) {
            for (MapObject obj : objectLayer.getObjects()) {

                if (!(obj instanceof TiledMapTileMapObject)) continue;

                TiledMapTileMapObject tileObj = (TiledMapTileMapObject) obj;

                String type = obj.getProperties().get("type", String.class);
                if (type == null) {
                    type = tileObj.getTile().getProperties().get("type", String.class);
                }

                float x = tileObj.getX();
                float y = tileObj.getY();

                if (type == null) {
                    continue;
                }

                switch (type) {
                    case "CoffeeMachine":
                        objetsInteractifs.add(new CoffeeMachine(x, y));
                        break;
                    case "MyDesk":
                        objetsInteractifs.add(new MonBureau(x, y));
                        break;
                    case "Eau":
                        objetsInteractifs.add(new Fontaine(x, y));
                        break;
                    case "Fridge":
                        objetsInteractifs.add(new Fridge(x, y));
                        break;
                    case "Rick":
                        objetsInteractifs.add(new Rick(x, y));
                        break;
                    case "TableRonde":
                        objetsInteractifs.add(new TableRonde(x, y));
                        break;
                    case "Perso1" :
                        objetsInteractifs.add(new Perso1(x, y));
                        break;
                    case "Perso2" :
                        objetsInteractifs.add(new Perso2(x, y));
                        break;
                    case "Perso3" :
                        objetsInteractifs.add(new Perso3(x, y));
                        break;
                    case "Perso4" :
                        objetsInteractifs.add(new Perso4(x, y));
                        break;
                    case "Perso5" :
                        objetsInteractifs.add(new Perso5(x, y));
                        break;
                    case "Perso6" :
                        objetsInteractifs.add(new Perso6(x, y));
                        break;

                    default:
                        break;
                }
            }
        }


        // Monde du jeu
        world = new Office(new GdxInputController(), objetsInteractifs);
        player = world.getPlayer();
        playerRenderer = new GdxPlayerRender(player);
        dayManager = new DayManager(world.getScoreSystem());

        menuRender = new GdxMenuRender(batch, dayManager, camera);
        tuto = world.getTuto();

        gdxAcceuilRender = new GdxAcceuilRender();
        gdxAcceuilRender.createAcceuilAnimation();
        gdxFinJeuRender = new GdxFinJeuRender(batch, world.getScoreSystem());
    }

    @Override
    public void resize(int width, int height) {
        float tilesOnScreenHeight = 15f;
        camera.viewportHeight = tilesOnScreenHeight * tileHeight;
        camera.viewportWidth = camera.viewportHeight * ((float) width / height);
        camera.update();
    }

    public void onCloseDesk() {
        world.clearLastInteracted();
    }

    public void openDeskCustomization() {
        Tuto tuto = world.getTuto();
        world.startDeskCustomization();
        world.startInteraction(
            "Choisis ton bureau : 1=Bleu, 2=Vert, 3=Jaune, P=Plante ON/OFF, Entrée pour valider."
        );
    }

    @Override
    public void render(float delta) {

        world.update(delta);
        if(world.getCommencerJeu()) {
            if(world.isFinJeu()){
                gdxFinJeuRender.afficherFin();
                return;
            }
            float clampedX = MathUtils.clamp(player.getX(), 0, mapPixelWidth - playerRenderer.getWidth());
            float clampedY = MathUtils.clamp(player.getY(), 0, mapPixelHeight - playerRenderer.getHeight());
            player.setPosition(clampedX, clampedY);

            camera.position.x = MathUtils.clamp(
                player.getX() + playerRenderer.getWidth() / 2f,
                camera.viewportWidth / 2,
                mapPixelWidth - camera.viewportWidth / 2
            );
            camera.position.y = MathUtils.clamp(
                player.getY() + playerRenderer.getHeight() / 2f,
                camera.viewportHeight / 2,
                mapPixelHeight - camera.viewportHeight / 2
            );
            camera.update();

            // Dessiner la map
            renderer.setView(camera);
            renderer.render();
            // Dessiner les objets dans la map
            drawObjects();
            // Dessiner les colisions des murs
            createCollisionWall();

            // Dessiner le joueur + la boîte de dialogue
            batch.setProjectionMatrix(camera.combined);
            batch.begin();

            playerRenderer.render(batch, delta);

            if (world.getInteractionTimer() > 0f) {
                String msg = world.getInteractionMessage();
                if (msg != null && !msg.isEmpty()) {

                    float margin = 20f;
                    float padding = 10f;
                    float maxTextWidth = camera.viewportWidth - margin * 2f;

                    layout.setText(font, msg, Color.WHITE, maxTextWidth, Align.left, true);
                    float boxWidth = layout.width + padding * 2f;
                    float boxHeight = layout.height + padding * 2f;

                    float boxX = camera.position.x - camera.viewportWidth / 2f + (camera.viewportWidth - boxWidth) / 2f;
                    float boxY = camera.position.y - camera.viewportHeight / 2f + margin;

                    batch.setColor(1f, 1f, 1f, 1f);
                    batch.draw(dialogBg, boxX, boxY, boxWidth, boxHeight);

                    font.setColor(Color.WHITE);
                    font.draw(batch, layout,
                        boxX + padding,
                        boxY + boxHeight - padding
                    );
                }
            }


            if (world.isDeskCustomizationActive()) {
                float boxWidth = 300f;
                float boxHeight = 140f;
                float boxX = camera.position.x - boxWidth / 2f;
                float boxY = camera.position.y - boxHeight / 2f + 40f;

                batch.setColor(1f, 1f, 1f, 1f);
                batch.draw(dialogBg, boxX, boxY, boxWidth, boxHeight);

                float baseX = boxX + 15f;
                float baseY = boxY + boxHeight - 20f;

                font.setColor(Color.WHITE);
                font.draw(batch, "PERSONNALISE TON BUREAU", baseX, baseY);
                font.draw(batch, "1 - Bleu", baseX, baseY - 20);
                font.draw(batch, "2 - Vert", baseX, baseY - 35);
                font.draw(batch, "3 - Jaune", baseX, baseY - 50);
                font.draw(batch, "P - Plante : " + (tuto.isDeskHasPlant() ? "OUI" : "NON"),
                    baseX, baseY - 65);
                font.draw(batch, "ENTRER - Valider   /   ESC - Annuler",
                    baseX, baseY - 85
                );

                if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.NUM_1)) {
                    tuto.setDeskColor(Tuto.DeskColor.BLUE);
                }
                if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.NUM_2)) {
                    tuto.setDeskColor(Tuto.DeskColor.GREEN);
                }
                if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.NUM_3)) {
                    tuto.setDeskColor(Tuto.DeskColor.YELLOW);
                }

                if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.P)) {
                    tuto.setDeskHasPlant(!tuto.isDeskHasPlant());
                }

                if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ENTER)) {
                    if (tuto.isMissionBureauActive()) {
                        tuto.setMissionBureauTerminee(true);
                        world.startInteraction("Ton nouveau bureau est installé.");
                    }
                    world.stopDeskCustomization();
                }

                if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ESCAPE)) {
                    world.stopDeskCustomization();
                    world.startInteraction("Tu changes d'avis pour l'instant.");
                }
            }


            if (!world.isDeskCustomizationActive()
                && world.getLastInteracted() instanceof MonBureau) {
                if (tuto.isMissionBureauTerminee()) {
                    showMiniGameMenu = true;
                    batch.end();
                    game.setScreen(new GdxDeskRender(game, this, dayManager));
                    return;
                }
            }

            batch.end();
            if (world.getLastInteracted() instanceof TableRonde && dayManager.getDay() == 3) {
                game.setScreen(new GdxFiltrageGameRender(game, this));
                world.setLastInteracted(null);
            }
            menuRender.afficherMenu();
        }else{
            gdxAcceuilRender.lancerAnimation(batch,delta);
            if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE)){
                world.setCommencerJeu(true);
            }
        }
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

            if (obj instanceof TiledMapTileMapObject) {
                TiledMapTileMapObject tileObj = (TiledMapTileMapObject) obj;

                String type = obj.getProperties().get("type", String.class);
                if (type == null) {
                    type = tileObj.getTile().getProperties().get("type", String.class);
                }

                Texture texture;

                if ("MyDesk".equals(type)) {
                    Tuto tuto = world.getTuto();
                    Tuto.DeskColor color = tuto.getDeskColor();
                    boolean hasPlant = tuto.isDeskHasPlant();

                    String key = "MyDesk_" + color.name() + "_" + hasPlant;
                    texture = texturesObjects.get(key);
                    if (texture == null) {
                        texture = texturesObjects.get("MyDesk_BLUE_false");
                    }
                } else {
                    texture = texturesObjects.get(type);
                }

                float x = tileObj.getX();
                float y = tileObj.getY();
                float width = tileObj.getProperties().containsKey("width")
                    ? tileObj.getProperties().get("width", Float.class)
                    : tileWidth;
                float height = tileObj.getProperties().containsKey("height")
                    ? tileObj.getProperties().get("height", Float.class)
                    : tileHeight;

                if (texture != null) {

                    if ("MyDesk".equals(type)) {
                        float scale = 1.2f;
                        float texW = texture.getWidth() * scale;
                        float texH = texture.getHeight() * scale;

                        float drawX = x + (width - texW) / 1.8f;
                        float drawY = y - (texH - height) * 0.5f;

                        batch.draw(texture, drawX, drawY, texW, texH);
                    } else {
                        batch.draw(texture, x, y, width, height);
                    }
                } else {
                    System.out.println("⚠️ Pas de texture pour le type : " + type);
                }

                // collisions
                MapObjects collisions = tileObj.getTile().getObjects();
                for (MapObject subObj : collisions) {
                    if (subObj instanceof RectangleMapObject) {
                        Rectangle rect = ((RectangleMapObject) subObj).getRectangle();
                        rect = new Rectangle(rect.x + x, rect.y + y, rect.width, rect.height);
                        world.addCollision(rect.x, rect.y, rect.width, rect.height);
                    }
                }
            }
        }

        batch.end();
    }

    public void createCollisionWall() {
        TiledMapTileLayer wallLayer = (TiledMapTileLayer) map.getLayers().get("ground");

        int width = wallLayer.getWidth();
        int height = wallLayer.getHeight();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                TiledMapTileLayer.Cell cell = wallLayer.getCell(x, y);
                if (cell == null) continue;
                TiledMapTile tile = cell.getTile();
                if (tile == null) continue;
                MapObjects collisions = tile.getObjects();
                for (MapObject subWall : collisions) {
                    if (subWall instanceof RectangleMapObject) {
                        Rectangle rect = ((RectangleMapObject) subWall).getRectangle();
                        float tileX = x * wallLayer.getTileWidth();
                        float tileY = y * wallLayer.getTileHeight();
                        Rectangle worldRect = new Rectangle(
                            rect.x + tileX,
                            rect.y + tileY,
                            rect.width,
                            rect.height
                        );
                        world.addCollision(worldRect.x, worldRect.y, worldRect.width, worldRect.height);
                    }
                }
            }
        }
    }

    @Override
    public void dispose() {
        map.dispose();
        renderer.dispose();
        batch.dispose();
        playerRenderer.dispose();
        menuRender.dispose();
        font.dispose();
        if (dialogBg != null) dialogBg.dispose();
        for (Texture texture : texturesObjects.values()) texture.dispose();
    }
    public Office getWorld() {
        return world;
    }

    public void setOpenMenu(){
        menuRender.setOpen(true);
    }

    @Override
    public void show() {
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.update();
        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

}
