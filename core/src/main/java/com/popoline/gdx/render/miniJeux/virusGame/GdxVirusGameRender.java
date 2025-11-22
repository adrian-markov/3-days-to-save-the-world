package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.core.miniJeux.virusGame.Amelioration;
import com.popoline.core.miniJeux.virusGame.Bug;
import com.popoline.core.miniJeux.virusGame.PLayerVirusGame;
import com.popoline.core.miniJeux.virusGame.VirusGame;
import com.popoline.gdx.render.GdxOfficeRender;
import com.popoline.gdx.render.paramGame.GdxFinJeuRender;
import com.popoline.gdx.render.paramGame.GdxIntroductionRender;
import com.popoline.globalGraphic.render.miniJeux.virusGame.VirusGameRender;
import com.popoline.globalGraphic.render.paramGame.FinJeuRender;
import com.popoline.globalGraphic.render.paramGame.IntroductionRender;

import java.util.ArrayList;
import java.util.List;

public class GdxVirusGameRender extends VirusGameRender {
    private VirusGame virusGame;
    private Game game;
    private List<GdxVirusRender> virusList;
    private List<GdxVirusRender> currentVirusList;
    private List<GdxAmeliorationRender>  ameliorationList;
    private OrthographicCamera camera;
    private Viewport viewport;
    private ShapeRenderer shapeRenderer;
    private float timer = 0f;
    private int currentVirusIndex = 0;
    private static final float VIRTUAL_WIDTH = 512f;
    private static final float VIRTUAL_HEIGHT = 288f;
    private BitmapFont fontLarge;
    private  BitmapFont fontSmall;
    private  BitmapFont fontSmallSmall;
    private SpriteBatch batch;
    private float boostVitesse;
    private IntroductionRender introductionRender;
    private GdxOfficeRender office;
    private FinJeuRender  finJeuRender;
    private ScoreSystem scoreSystem;
    public GdxVirusGameRender(Game game, GdxOfficeRender office) {
        this.scoreSystem = office.getWorld().getScoreSystem();
        this.game = game;
        this.office = office;
        create();
    }

    @Override
    public void create() {
        this.boostVitesse = 1f;
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        viewport.apply();

        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();
        virusGame = new VirusGame(scoreSystem);
        virusGame.createBug(viewport.getWorldWidth()-215, viewport.getWorldHeight()-50);
        shapeRenderer = new ShapeRenderer();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/Minecraft.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter paramSmall = new FreeTypeFontGenerator.FreeTypeFontParameter();

        paramSmall.size = 16;
        paramSmall.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontSmall = generator.generateFont(paramSmall);

        FreeTypeFontGenerator.FreeTypeFontParameter paramTiny = new FreeTypeFontGenerator.FreeTypeFontParameter();

        paramTiny.size = 16;
        paramTiny.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        paramTiny.size *= 0.5;
        fontSmallSmall = generator.generateFont(paramTiny);

        FreeTypeFontGenerator.FreeTypeFontParameter paramLarge = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramLarge.size = 32;
        paramLarge.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontLarge = generator.generateFont(paramLarge);

        fontLarge.setColor(Color.BLACK);
        fontSmall.setColor(Color.BLACK);
        fontSmallSmall.setColor(Color.BLACK);

        virusList = new ArrayList<>();
        currentVirusList = new ArrayList<>();
        for (Bug bug : virusGame.getBugs()) {
            virusList.add(new GdxVirusRender(bug));
        }
        ameliorationList = new ArrayList<>();
        for (Amelioration amelioration : virusGame.getAmeliorations()) {
            ameliorationList.add(new GdxAmeliorationRender(amelioration, fontSmall, fontLarge));
        }
        this.introductionRender = new GdxIntroductionRender(virusGame.getIntroduction(),batch);
        this.finJeuRender = new GdxFinJeuRender(virusGame.getFinJeu(),batch);
    }

    @Override
    public void render(float delta) {
        if(virusGame.getIntroduction().isStartGame()) {
            float worldWidth = viewport.getWorldWidth();
            float worldHeight = viewport.getWorldHeight();
            virusGame.startGame();


            if (!virusGame.isRunning()) {
                finJeuRender.afficherFin();
                if(virusGame.getFinJeu().isQuitter()) {
                    game.setScreen(office);
                    office.onCloseDesk();
                    return;
                }
                return;
            }
            camera.update();
            afficherFond(worldWidth, worldHeight);
            afficherMenu(worldWidth, worldHeight);
            afficherVirus(delta);
        } else if (virusGame.getIntroduction().isQuitter()) {
            game.setScreen(office);
            office.onCloseDesk();
            return;
        }else {
            introductionRender.afficherIntro();
        }
    }

    public void afficherMenu(float worldWidth, float worldHeight) {
        ShapeRenderer fondNoir= new ShapeRenderer();
        int equartCube = 0;
        int equartTexte = 0;
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        fontSmall.draw(batch,"Nb bugs : "+virusGame.getNbBug(),worldWidth-195,worldHeight-11);
        fontSmall.draw(batch,"Score bug : "+virusGame.getPlayer().getScoreBug(),worldWidth-195,worldHeight-42);
        batch.end();
        for (GdxAmeliorationRender amelioration : ameliorationList) {
            fondNoir.setProjectionMatrix(camera.combined);
            fondNoir.begin(ShapeRenderer.ShapeType.Line);
            fondNoir.setColor(Color.BLACK);
            fondNoir.rect(worldWidth-199,worldHeight-90-equartCube,198,40);
            fondNoir.end();


            cliquerAmelioration(amelioration.getAmelioration(), virusGame.getPlayer(),worldWidth-199, worldHeight-90-equartCube, 198, 40);
            batch.setProjectionMatrix(camera.combined);
            batch.begin();
            fontSmallSmall.draw(batch,amelioration.getAmelioration().getTitre(),worldWidth-195,worldHeight-60-equartTexte);
            fontSmallSmall.draw(batch,amelioration.getAmelioration().getDescription(),worldWidth-195,worldHeight-80-equartTexte);
            fontSmallSmall.draw(batch,"cout : "+amelioration.getAmelioration().getCout(),worldWidth-55,worldHeight-70-equartTexte);
            if(amelioration.getAmelioration().isBought()){
                fontLarge.draw(batch,"Sold Out", worldWidth-190,worldHeight-73-equartTexte);
            }
            equartCube+=45;
            equartTexte+=45;

            batch.end();

        }
    }

    public void cliquerAmelioration(Amelioration amelioration, PLayerVirusGame pLayerVirusGame, float posX, float posY, int width, int height) {
        if (Gdx.input.justTouched()) {
            Vector3 souris = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            viewport.unproject(souris);
            if (!amelioration.isBought() && (souris.x >= posX && souris.x <= (posX+ width)) && (souris.y >= posY && souris.y <= (posY+ height))) {
                if(pLayerVirusGame.getScoreBug()>=amelioration.getCout()) {
                    List<Bug> newBugs = pLayerVirusGame.acheterAmelioration(amelioration, virusGame, viewport.getWorldWidth() - 215, viewport.getWorldHeight()-50);
                    if(amelioration.getajoutBug()>0) {
                        for (Bug bug : newBugs) {
                            virusList.add(new GdxVirusRender(bug));
                        }
                    }
                    if(amelioration.getBonusVitesse()>0){
                        boostVitesse /= amelioration.getBonusVitesse();
                    }
                    System.out.println("Acheter");
                }else{
                    System.out.println("trop cher");
                }
            }

        }

    }

    public void afficherFond(float worldWidth, float worldHeight){
        Gdx.gl.glClearColor(1,91,192,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        shapeRenderer.setProjectionMatrix(camera.combined);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.OLIVE);
        shapeRenderer.rect(0, 0, worldWidth - 200, worldHeight);
        shapeRenderer.end();
    }

    public void afficherVirus(float delta){
        timer += delta;
        if (timer >= boostVitesse && currentVirusIndex < virusList.size()) {
            currentVirusList.add(virusList.get(currentVirusIndex));
            currentVirusIndex++;
            timer = 0f;
        }

        if (Gdx.input.justTouched()) {
            Vector3 souris = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            viewport.unproject(souris);
            for (GdxVirusRender virusRender : currentVirusList) {
                virusRender.cliquer(souris.x, souris.y, virusGame.getPlayer(), virusGame);
            }
        }
        for (GdxVirusRender virusRender : currentVirusList) {
            virusRender.afficherVirus(camera);
        }
    }

    @Override
    public VirusGame getVirusGame() {
        return virusGame;
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }

    @Override
    public void dispose() {
        for (GdxVirusRender virusRender : virusList) {
            virusRender.dispose();
        }
        for (GdxVirusRender virusRender : currentVirusList) {
            virusRender.dispose();
        }
        shapeRenderer.dispose();
        for (GdxAmeliorationRender ameliorationRender : ameliorationList) {
            ameliorationRender.dispose();
        }
        batch.dispose();
        introductionRender.dispose();
        finJeuRender.dispose();

    }

    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
}
