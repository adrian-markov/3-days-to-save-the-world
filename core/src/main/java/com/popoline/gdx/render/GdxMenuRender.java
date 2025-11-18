package com.popoline.gdx.render;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.BitmapFontCache;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.globalGraphic.render.MenuRender;

public class GdxMenuRender extends MenuRender {
    private final BitmapFont font;
    private final BitmapFontCache cache;
    private final DayManager dayManager;
    private final Batch batch;
    private int lastDay = Integer.MIN_VALUE;

    public GdxMenuRender(BitmapFont font, Batch batch, DayManager dayManager) {
        this.font = font;
        this.batch = batch;
        this.dayManager = dayManager ;
        this.cache = font.newFontCache();
        font.setColor(Color.BLACK);
        updateCacheIfNeeded();
    }

    @Override
    public void afficherMenu() {
        updateCacheIfNeeded();
        cache.draw(batch);
    }

    private void updateCacheIfNeeded() {
        int day = dayManager.getDay();
        if (day != lastDay) {
            lastDay = day;
            cache.clear();
            cache.setText("Jour: " + day, 100, 230);
        }
    }

    @Override
    public void dispose() {
    }
}
