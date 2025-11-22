package com.popoline.core;

import com.popoline.globalGraphic.input.InputController;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OfficeTest {


    private static class FakeInputController extends InputController {

        @Override public boolean isLeftPressed()  { return false; }
        @Override public boolean isRightPressed() { return false; }
        @Override public boolean isUpPressed()    { return false; }
        @Override public boolean isDownPressed()  { return false; }
        @Override public boolean isEPressed()     { return false; }
    }


    private Office createEmptyOffice() {
        InputController input = new FakeInputController();
        List<com.popoline.core.objetsBureau.InteractiveObject> objects = new ArrayList<>();
        return new Office(input, objects);
    }

    @Test
    void startInteraction_defaultDuration() {
        Office office = createEmptyOffice();

        office.startInteraction("Hello");

        assertEquals("Hello", office.getInteractionMessage());
        assertEquals(4f, office.getInteractionTimer(), 0.0001f);
    }

    @Test
    void startInteraction_customDuration() {
        Office office = createEmptyOffice();

        office.startInteraction("Test", 3f);

        assertEquals("Test", office.getInteractionMessage());
        assertEquals(3f, office.getInteractionTimer(), 0.0001f);
    }

    @Test
    void startInteraction_nullMessageBecomesEmpty() {
        Office office = createEmptyOffice();

        office.startInteraction(null, 2f);

        assertEquals("", office.getInteractionMessage());
        assertEquals(2f, office.getInteractionTimer(), 0.0001f);
    }

    @Test
    void interactionTimer_decreasesAndClampsToZero() {
        Office office = createEmptyOffice();

        office.startInteraction("Test", 2f);
        office.update(0.5f);

        assertEquals(1.5f, office.getInteractionTimer(), 0.0001f);

        office.update(10f);
        assertEquals(0f, office.getInteractionTimer(), 0.0001f);
    }

    @Test
    void deskCustomization_flags() {
        Office office = createEmptyOffice();

        assertFalse(office.isDeskCustomizationActive());

        office.startDeskCustomization();
        assertTrue(office.isDeskCustomizationActive());

        office.stopDeskCustomization();
        assertFalse(office.isDeskCustomizationActive());
    }

    @Test
    void filtrageGame_flag() {
        Office office = createEmptyOffice();

        assertFalse(office.isStartFiltrageGame());

        office.startFiltrageGame();
        assertTrue(office.isStartFiltrageGame());
    }

    @Test
    void lastInteracted_setAndClear() {
        Office office = createEmptyOffice();

        office.setLastInteracted(null);
        assertNull(office.getLastInteracted());

        office.clearLastInteracted();
        assertNull(office.getLastInteracted());
    }
}
