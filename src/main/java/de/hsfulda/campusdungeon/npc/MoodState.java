package de.hsfulda.campusdungeon.npc;

/** Beschreibt die aus dem numerischen Stimmungswert abgeleitete NPC-Reaktion. */
public enum MoodState {
    /** Der Stimmungswert liegt unter der Besänftigungsgrenze. */
    ANGRY,
    /** Der Stimmungswert hat die Besänftigungsgrenze erreicht. */
    CALMED;

    static MoodState fromMood(int mood, int calmThreshold) {
        return mood >= calmThreshold ? CALMED : ANGRY;
    }
}
