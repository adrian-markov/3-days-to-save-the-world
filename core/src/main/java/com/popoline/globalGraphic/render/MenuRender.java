package com.popoline.globalGraphic.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.DayManager;

public abstract class MenuRender {
    public void create(){}
    public void afficherMenu(){}
    public void dispose(){}
    public void gestionMenu(){}
    public void menuOuvert() {}
    public void menuFermer(){}
    public void barreAlienRender(){}
    public void barreHumainRender(){}
    public void barreFlemmardRender(){}

    public abstract void setOpen(boolean isOpen);
}


