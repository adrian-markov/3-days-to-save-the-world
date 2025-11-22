package com.popoline.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TutoTest {

    @Test
    public void testInitialState() {
        Tuto t = new Tuto();

        assertFalse(t.isMissionCafeActive(), "La mission café ne devrait pas être active au début");
        assertFalse(t.isMissionCafeTerminee(), "La mission café ne devrait pas être terminée au début");
        assertFalse(t.isMissionBureauActive(), "La mission bureau ne devrait pas être active au début");
        assertFalse(t.isMissionBureauTerminee(), "La mission bureau ne devrait pas être terminée au début");
    }

    @Test
    public void testActivateCafeMission() {
        Tuto t = new Tuto();
        t.setMissionCafeActive(true);

        assertTrue(t.isMissionCafeActive(), "La mission café devrait être active après activation");
        assertFalse(t.isMissionCafeTerminee(), "La mission café ne doit pas être marquée comme terminée immédiatement");
    }

    @Test
    public void testCompleteCafeMission() {
        Tuto t = new Tuto();
        t.setMissionCafeTerminee(true);

        assertTrue(t.isMissionCafeTerminee(), "La mission café devrait être marquée comme terminée");
        assertFalse(t.isMissionBureauActive(), "La mission bureau ne doit pas être impactée");
        assertFalse(t.isMissionBureauTerminee(), "La mission bureau ne doit pas être terminée");
    }
}
