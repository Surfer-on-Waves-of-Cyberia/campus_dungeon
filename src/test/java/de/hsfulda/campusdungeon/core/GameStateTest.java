package de.hsfulda.campusdungeon.core;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class GameStateTest {

    @Test
    void initialValuesAreCorrect() {
        GameState state = new GameState();

        assertEquals(GameState.MIN_STRESS, state.getStressLevel());
        assertEquals(GameState.START_WEEK, state.getWeek());
        assertEquals(GameState.START_LOCATION, state.getCurrentLocation());
        assertTrue(state.getInventory().isEmpty());
        assertFalse(state.isGameOver());
    }

    @Test
    void stateUpdatesViaSetters() {
        GameState state = new GameState();

        state.setStressLevel(10);
        state.setWeek(3);
        state.setCurrentLocation("Mensa");

        assertEquals(10, state.getStressLevel());
        assertEquals(3, state.getWeek());
        assertEquals("Mensa", state.getCurrentLocation());
    }

    @Test
    void stateUpdatesViaMethods() {
        GameState state = new GameState();

        state.setStressLevel(10);
        state.setWeek(3);

        state.increaseStress(2);
        state.advanceWeek();

        assertEquals(12, state.getStressLevel());
        assertEquals(4, state.getWeek());

        state.decreaseStress(5);
        state.advanceWeek();

        assertEquals(7, state.getStressLevel());
        assertEquals(5, state.getWeek());
    }

    @Test
    void stressLevelCanNotBeSmallerThanMinValue() {
        GameState state = new GameState();

        state.setStressLevel(-10);

        assertEquals(GameState.MIN_STRESS, state.getStressLevel());
    }

    @Test
    void stressLevelCanNotBeBiggerThanMaxValue() {
        GameState state = new GameState();

        state.setStressLevel(1100);

        assertEquals(GameState.MAX_STRESS, state.getStressLevel());
    }

    @Test
    void gameOverSetterSetsGameOverToTrue() {
        GameState state = new GameState();

        state.setGameOver(true);

        assertTrue(state.isGameOver());
    }

    @Test
    void resetStressSetsStressLevelToMinValue() {
        GameState state = new GameState();

        state.setStressLevel(80);
        state.resetStress();

        assertEquals(GameState.MIN_STRESS, state.getStressLevel());
    }

    @Test
    void resetWeekSetsWeekToStartValue() {
        GameState state = new GameState();

        state.setWeek(10);
        state.resetWeek();

        assertEquals(GameState.START_WEEK, state.getWeek());
    }

    @Test
    void resetCurrentLocationSetsCurrentLocationToStartValue() {
        GameState state = new GameState();

        state.setCurrentLocation("SLZ");
        state.resetCurrentLocation();

        assertEquals(GameState.START_LOCATION, state.getCurrentLocation());
    }

    @Test
    void AddingAndRemovingItemsInInvertoryWorks() {
        GameState state = new GameState();

        state.addItem("Item");
        assertTrue(state.getInventory().contains("Item"));

        state.removeItem("Item");
        assertFalse(state.getInventory().contains("Item"));
    }

    @Test
    void resetInventoryClearsTheInventory() {
        GameState state = new GameState();

        state.addItem("Item 1");
        state.addItem("Item 2");
        state.addItem("Item 3");

        state.resetInventory();

        assertTrue(state.getInventory().isEmpty());
    }

    @Test
    void hasItemReturnsTrueOnlyIfItemExistsInInventory() {
        GameState state = new GameState();

        state.addItem("Studentenausweis");

        assertTrue(state.hasItem("Studentenausweis"));
        assertFalse(state.hasItem("Kaffee"));
    }

    @Test
    void inventorySizeReturnsCorrectNumberOfItems() {
        GameState state = new GameState();

        assertEquals(0, state.getInventorySize());

        state.addItem("Studentenausweis");
        state.addItem("Kaffee");

        assertEquals(2, state.getInventorySize());
    }

    @Test
    void inventoryContainsExactlyReturnsTrueForMatchingSize() {
        GameState state = new GameState();

        state.addItem("Kaffee");
        state.addItem("Laptop");

        assertTrue(state.inventoryContainsExactly(2));
        assertFalse(state.inventoryContainsExactly(1));
        assertFalse(state.inventoryContainsExactly(3));
    }

    @Test
    void inventoryContainsMoreThanReturnsTrueOnlyIfInventoryIsLarger() {
        GameState state = new GameState();

        state.addItem("Kaffee");
        state.addItem("Laptop");

        assertTrue(state.inventoryContainsMoreThan(1));
        assertFalse(state.inventoryContainsMoreThan(2));
        assertFalse(state.inventoryContainsMoreThan(3));
    }

    @Test
    void inventoryIsEmptyReturnsCorrectState() {
        GameState state = new GameState();

        assertTrue(state.inventoryIsEmpty());

        state.addItem("Studentenausweis");

        assertFalse(state.inventoryIsEmpty());
    }

    @Test
    void inventoryIsFullReturnsTrueAtMaximumCapacity() {
        GameState state = new GameState();

        assertFalse(state.inventoryIsFull());

        for (int index = 0; index < GameState.MAX_INVENTORY_SIZE; index++) {
            state.addItem("Item " + index);
        }

        assertTrue(state.inventoryIsFull());
    }

    @Test
    void addItemsAddsAllItemsToInventory() {
        GameState state = new GameState();

        state.addItems(List.of(
                "Studentenausweis",
                "Kaffee",
                "Laptop"));

        assertTrue(state.hasItem("Studentenausweis"));
        assertTrue(state.hasItem("Kaffee"));
        assertTrue(state.hasItem("Laptop"));
        assertEquals(3, state.getInventorySize());
    }

    @Test
    void inventoryContainsAllReturnsTrueOnlyIfAllItemsExist() {
        GameState state = new GameState();

        state.addItem("Kaffee");
        state.addItem("Studentenausweis");
        state.addItem("Laptop");

        assertTrue(
                state.inventoryContainsAll(
                        List.of("Kaffee", "Laptop")));

        assertFalse(
                state.inventoryContainsAll(
                        List.of("Kaffee", "Buch")));
    }

    @Test
    void inventoryContainsAnyReturnsTrueIfAtLeastOneItemExists() {
        GameState state = new GameState();

        state.addItem("Kaffee");
        state.addItem("Studentenausweis");
        state.addItem("Laptop");

        assertTrue(
                state.inventoryContainsAny(
                        List.of("Buch", "Laptop")));

        assertFalse(
                state.inventoryContainsAny(
                        List.of("Buch", "Tasche")));
    }

    @Test
    void inventoryContainsNoneReturnsTrueIfNoItemExists() {
        GameState state = new GameState();

        state.addItem("Kaffee");
        state.addItem("Laptop");

        assertTrue(
                state.inventoryContainsNone(
                        List.of("Buch", "Studentenausweis")));

        assertFalse(
                state.inventoryContainsNone(
                        List.of("Buch", "Laptop")));
    }

    @Test
    void removeItemsRemovesAllGivenInventoryItems() {
        GameState state = new GameState();

        state.addItem("Kaffee");
        state.addItem("Laptop");
        state.addItem("Studentenausweis");

        state.removeItems(List.of("Kaffee", "Laptop"));

        assertFalse(state.hasItem("Kaffee"));
        assertFalse(state.hasItem("Laptop"));
        assertTrue(state.hasItem("Studentenausweis"));
    }

    @Test
    void remainingInventoryCapacityIsCalculatedCorrectly() {
        GameState state = new GameState();

        assertEquals(
                GameState.MAX_INVENTORY_SIZE,
                state.getRemainingInventoryCapacity());

        state.addItem("Kaffee");
        state.addItem("Laptop");

        assertEquals(
                GameState.MAX_INVENTORY_SIZE - 2,
                state.getRemainingInventoryCapacity());
    }

    @Test
    void hasAllItemsReturnsTrueOnlyIfAllItemsExist() {
        GameState state = new GameState();

        state.addItem("Studentenausweis");
        state.addItem("Laptop");
        state.addItem("Kaffee");

        assertTrue(
                state.hasAllItems(
                        List.of("Studentenausweis", "Laptop")));

        assertFalse(
                state.hasAllItems(
                        List.of("Studentenausweis", "Mitschriften")));
    }
}