package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.popoline.core.miniJeux.virusGame.Bug;
import com.popoline.core.miniJeux.virusGame.VirusGame;
import com.popoline.globalGraphic.render.miniJeux.virusGame.VirusGameRender;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class GdxVirusGameRender extends VirusGameRender {
    private VirusGame virusGame;
    private Game game;
    private List<GdxVirusRender> virusList;
    private List<GdxVirusRender> currentVirusList;
    private OrthographicCamera camera;
    private Viewport viewport;
    private float timer = 0f;
    private int currentVirusIndex = 0;
    private static final float VIRTUAL_WIDTH = Gdx.graphics.getWidth();
    private static final float VIRTUAL_HEIGHT = Gdx.graphics.getHeight();


    public GdxVirusGameRender(Game game) {
        this.game = game;
        create();
    }


    @Override
    public void create() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        viewport.apply();

        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();
        this.virusGame = new VirusGame();

        this.virusGame.createBug(viewport.getWorldWidth(),viewport.getWorldHeight());
        virusList = new ArrayList<>();
        currentVirusList = new ArrayList<>();
        for(Bug bug : virusGame.getBugs()){
            virusList.add(new GdxVirusRender(bug));
        }
    }

    @Override
    public void show(){}

    @Override
    public void render(float delta) {

        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        virusGame.startGame();

        timer += delta;
        if (currentVirusIndex > virusList.size()) {
            currentVirusIndex = virusList.size();
        }
        if (timer >= 1f && currentVirusIndex < virusList.size()) {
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

    public void dispose(){
        for(GdxVirusRender virusRender : virusList){
            virusRender.dispose();
        }
        for (GdxVirusRender virusRender : virusList){
            virusRender.dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(camera.viewportWidth / 2, camera.viewportHeight / 2, 0);
        camera.update();
    }
    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void hide() {}
}
