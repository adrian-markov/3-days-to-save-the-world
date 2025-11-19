package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.popoline.core.miniJeux.virusGame.Bug;
import com.popoline.core.miniJeux.virusGame.VirusGame;
import com.popoline.globalGraphic.render.miniJeux.virusGame.VirusGameRender;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class GdxVirusGameRender extends VirusGameRender {
    private VirusGame virusGame;
    private Game game;
    private List<GdxVirusRender> virusList;
    private OrthographicCamera camera;
    private Viewport viewport;
    private float timer = 0f;
    private int currentVirusIndex = 0;

    public GdxVirusGameRender(Game game) {
        this.game = game;
        create();
    }


    @Override
    public void create() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(800, 600, camera);
        viewport.apply();
        this.virusGame = new VirusGame();

        this.virusGame.createBug(Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
        virusList = new ArrayList<>();
        for(Bug bug : virusGame.getBugs()){
            virusList.add(new GdxVirusRender(bug));
        }
    }

    @Override
    public void show(){

    }

    @Override
    public void render(float delta) {
        virusGame.startGame();
        timer += delta;
        if (timer >= 1f && currentVirusIndex < virusList.size()) {
            GdxVirusRender virusRender = virusList.get(currentVirusIndex);
            virusRender.afficherVirus(camera);
            currentVirusIndex++;
            timer = 0f;
        }
    }

    public void dispose(){
        for(GdxVirusRender virusRender : virusList){
            virusRender.dispose();
        }

    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }
    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void hide() {}
}
