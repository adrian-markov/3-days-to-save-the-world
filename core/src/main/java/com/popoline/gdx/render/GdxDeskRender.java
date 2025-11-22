package com.popoline.gdx.render;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.personnage.Player;
import com.popoline.gdx.render.miniJeux.memoryGame.GdxMemoryGameRender;
import com.popoline.gdx.render.miniJeux.snakeGame.GdxSnakeGameRender;
import com.popoline.core.personnage.Player;
import com.popoline.gdx.render.miniJeux.virusGame.GdxVirusGameRender;


public class GdxDeskRender extends ScreenAdapter {

    private final Game game;
    private final GdxOfficeRender officeScreen; // on garde l'instance du bureau

    private OrthographicCamera camera;
    private SpriteBatch batch;
    private Texture desktopTexture;
    private Texture menuBg;       // fond du menu
    private BitmapFont font;
    private DayManager dayManager;
    private GdxOfficeRender officeRender;
    private boolean startSnake = false;

    public GdxDeskRender(Game game, GdxOfficeRender officeScreen, DayManager dayManager) {
        this.game = game;
        this.officeScreen = officeScreen;
        this.dayManager = dayManager;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        batch = new SpriteBatch();
        font = new BitmapFont();


        desktopTexture = new Texture(Gdx.files.internal("ordinateur/screen.png"));


        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(0f, 0f, 0f, 0.7f);
        pm.fill();
        menuBg = new Texture(pm);
        pm.dispose();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();


        if (desktopTexture != null) {
            batch.draw(desktopTexture, 0, 0, camera.viewportWidth, camera.viewportHeight);
        }


        float margin = 20f;
        float boxWidth = 260f;
        float boxHeight = 130f;

        float boxX = camera.position.x + camera.viewportWidth / 2f - boxWidth - margin;
        float boxY = camera.position.y + camera.viewportHeight / 2f - boxHeight - margin;


        batch.draw(menuBg, boxX, boxY, boxWidth, boxHeight);

        float baseX = boxX + 15f;
        float baseY = boxY + boxHeight - 15f;

        font.draw(batch, "MENU BUREAU", baseX, baseY);
        font.draw(batch, "3 - Personnaliser le bureau", baseX, baseY - 20);
        font.draw(batch, "2 - Aller à la maison", baseX, baseY -35);
        if(dayManager.getDay()==1) {
            font.draw(batch, "1 - Lancer Snake - Bloqué ", baseX, baseY - 50);
        }else{
            font.draw(batch, "1 - Lancer Snake ", baseX, baseY - 50);
        }
        if(dayManager.getDay() != 2){
            font.draw(batch, "4 - Lancer mission J2 - Bloqué", baseX, baseY -65);
        }else {
            font.draw(batch, "4 - Lancer mission J2 ", baseX, baseY - 65);
        }

        if(dayManager.getDay() != 3){
            font.draw(batch, "5 - Lancer Mission J3 - Bloqué", baseX, baseY -80);
        }else {
            font.draw(batch, "5 - Lancer Mission J3", baseX, baseY -80);
        }

        font.draw(batch, "ESC - Retour au bureau", baseX, baseY - 95);

        batch.end();


        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)
            || Gdx.input.isKeyJustPressed(Input.Keys.NUMPAD_1)) {
            if (dayManager.getDay() != 1) {
                game.setScreen(new GdxSnakeGameRender(game, officeScreen));
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_4)) {
            if (officeScreen.getWorld().getDayManager().getDay() == 2) {
                game.setScreen(new GdxMemoryGameRender(game, false, null, officeScreen));
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_5)) {
            if (officeScreen.getWorld().getDayManager().getDay() == 3) {
                game.setScreen(new GdxVirusGameRender(game, officeScreen));
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) {
            officeScreen.openDeskCustomization();
            game.setScreen(officeScreen);
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
            officeScreen.getWorld().getPlayer().setPosition(10, 80);
            dayManager.passDay();
            officeScreen.onCloseDesk();
            officeScreen.setOpenMenu();
            game.setScreen(officeScreen);

        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            officeScreen.onCloseDesk();
            game.setScreen(officeScreen);
        }
    }

    @Override
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        if (desktopTexture != null) desktopTexture.dispose();
        if (menuBg != null) menuBg.dispose();

    }
}
