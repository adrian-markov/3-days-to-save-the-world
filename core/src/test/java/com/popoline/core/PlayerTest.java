package com.popoline.core.personnage;

import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.Office;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private static class FakeInteractiveObject extends InteractiveObject {

        private final boolean close;

        public FakeInteractiveObject(boolean close) {
            super(0f, 0f); // le constructeur obligatoire (x, y)
            this.close = close;
        }

        @Override
        public boolean isPlayerClose(float px, float py) {
            return close;
        }

        @Override
        public String getMessage() {
            return null;
        }

        @Override
        public void interaction(Office world) {
            // inutile pour ce test
        }
    }

    @Test
    void constructor_initializesPositionCorrectly() {
        Player p = new Player(10f, 20f);

        assertEquals(10f, p.getX());
        assertEquals(20f, p.getY());
        assertTrue(p.isFacingRight());
        assertFalse(p.isMoving());
    }

    @Test
    void move_left_updatesPositionAndFacing() {
        Player p = new Player(0f, 0f);

        p.move(true, false, false, false, 1f);

        assertEquals(-100f, p.getX(), 0.001f);
        assertFalse(p.isFacingRight());
        assertTrue(p.isMoving());
    }

    @Test
    void move_right_updatesPositionAndFacing() {
        Player p = new Player(0f, 0f);

        p.move(false, true, false, false, 1f);

        assertEquals(100f, p.getX(), 0.001f);
        assertTrue(p.isFacingRight());
        assertTrue(p.isMoving());
    }

    @Test
    void move_up_updatesY() {
        Player p = new Player(0f, 0f);

        p.move(false, false, true, false, 1f);

        assertEquals(100f, p.getY(), 0.001f);
        assertTrue(p.isMoving());
    }

    @Test
    void move_down_updatesY() {
        Player p = new Player(0f, 100f);

        p.move(false, false, false, true, 1f);

        assertEquals(0f, p.getY(), 0.001f);
        assertTrue(p.isMoving());
    }

    @Test
    void move_noDirection_setsMovingFalse() {
        Player p = new Player(50f, 50f);

        p.move(false, false, false, false, 1f);

        assertFalse(p.isMoving());
        assertEquals(50f, p.getX());
        assertEquals(50f, p.getY());
    }

    @Test
    void interact_onlyReturnsTrueWhenCloseAndEPressed() {
        Player p = new Player(0f, 0f);

        FakeInteractiveObject closeObj = new FakeInteractiveObject(true);
        FakeInteractiveObject farObj   = new FakeInteractiveObject(false);

        assertTrue(p.interact(closeObj, true, null));
        assertFalse(p.interact(closeObj, false, null));
        assertFalse(p.interact(farObj, true, null));
    }

    @Test
    void setPosition_changesCoordinates() {
        Player p = new Player(0f, 0f);

        p.setPosition(12f, 34f);

        assertEquals(12f, p.getX());
        assertEquals(34f, p.getY());
    }
}
