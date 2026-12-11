package de.hsfulda.campusdungeon.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Zentrale Spielvariablen, die über alle Module hinweg geteilt werden.
 */
public class GameState {

    // ===== constants =====
    public static final int MIN_STRESS = 0;
    public static final int MAX_STRESS = 100;
    public static final int START_WEEK = 1;
    public static final String START_LOCATION = "Start";
    public static final int MAX_INVENTORY_SIZE = 10;
    
    // ===== player state =====
    private int stressLevel = MIN_STRESS;
    private int week = START_WEEK;
    private String currentLocation = START_LOCATION;
    
    // ===== collections =====
    private final List<String> inventory = new ArrayList<>();

    // ===== flags =====
    private boolean gameOver = false;

    

    // ===== stress methods =====
    public int getStressLevel() { return stressLevel; }

    public void setStressLevel(int stressLevel) {
        if (stressLevel > MAX_STRESS) {
            this.stressLevel = MAX_STRESS;
        } else if (stressLevel < MIN_STRESS) {
            this.stressLevel = MIN_STRESS;
        } else {this.stressLevel = stressLevel;}
    }

    private void changeStressBy(int amount) {
        setStressLevel(stressLevel + amount);
    }

    public void increaseStress(int amount) {
        changeStressBy(amount);
    }

    public void decreaseStress(int amount) {
        changeStressBy(-amount);
    }

    // TODO: semantische Verwaltung mit increaseStress.HIGH etc.

    public void resetStress() { stressLevel = MIN_STRESS; }


    // ===== week methods =====
    public int getWeek() { return week; }

    public void setWeek(int week) { this.week = week; }

    public void advanceWeek() { week++; }

    public void resetWeek() { week = START_WEEK; }


    // ===== location methods =====
    public String getCurrentLocation() { return currentLocation; }

    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }

    public void resetCurrentLocation() { currentLocation = START_LOCATION; }


    // ===== inventory methods =====
    public List<String> getInventory() {
        return List.copyOf(inventory);
    }

    public boolean hasItem(String item) {
        return inventory.contains(item);
    }

    public boolean hasAllItems(List<String> items) {
        return inventory.containsAll(items);
    }

    public int getInventorySize() {
        return inventory.size();
    }

    public boolean inventoryContainsAll(List<String> items) {
        return inventory.containsAll(items);
    }

    public boolean inventoryContainsAny(List<String> items) {
        return items.stream().anyMatch(inventory::contains);
    }

    public boolean inventoryContainsNone(List<String> items) {
        return !inventoryContainsAny(items);
    }

    public boolean inventoryContainsExactly(int amount) {
        return inventory.size() == amount;
    }

    public boolean inventoryContainsMoreThan(int amount) {
        return inventory.size() > amount;
    }

    public boolean inventoryIsEmpty() {
        return inventory.isEmpty();
    }

    public boolean inventoryIsFull() {
        return inventory.size() >= MAX_INVENTORY_SIZE;
    }

    public int getRemainingInventoryCapacity() {
        return Math.max(0, MAX_INVENTORY_SIZE - inventory.size());
    }

    public void addItem(String item) {
        inventory.add(item);
    }

    public void addItems(List<String> items) {
        inventory.addAll(items);
    }

    public void removeItem(String item) {
        inventory.remove(item);
    }

    public void removeItems(List<String> items) {
        inventory.removeAll(items);
    }

    public void resetInventory() {
        inventory.clear();
    }

    // ===== game over methods =====
    public boolean isGameOver() { return gameOver; }

    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }


}