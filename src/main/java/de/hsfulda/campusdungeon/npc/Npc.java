package de.hsfulda.campusdungeon.npc;

/**
 * Eine Figur, mit der der Spieler interagieren kann.
 */
public class Npc {

    public static final int MIN_MOOD = 0;
    public static final int MAX_MOOD = 100;
    private static final int CALM_MOOD_THRESHOLD = 50;

    private final String name;
    private int mood;

    /**
     * Erzeugt einen NPC. Stimmungswerte außerhalb von 0 bis 100 werden
     * automatisch auf die nächste Grenze gesetzt.
     *
     * @param name vollständiger Anzeigename
     * @param mood anfänglicher Stimmungswert
     */
    public Npc(String name, int mood) {
        this.name = NpcValidation.requireText(name, "Name must not be empty.");
        setMood(mood);
    }

    public String getName() {
        return name;
    }

    /**
     * Vergleicht einen vollständigen oder kurzen Namen ohne Beachtung der
     * Groß-/Kleinschreibung. Als Kurzname gilt der letzte Namensbestandteil.
     */
    public boolean isNamed(String candidate) {
        if (candidate == null) {
            return false;
        }
        String[] nameParts = name.split("[\\s-]+");
        String shortName = nameParts[nameParts.length - 1];
        return name.equalsIgnoreCase(candidate) || shortName.equalsIgnoreCase(candidate);
    }

    public int getMood() {
        return mood;
    }

    public void setMood(int mood) {
        this.mood = Math.max(MIN_MOOD, Math.min(MAX_MOOD, mood));
    }

    /** Ändert die Stimmung relativ zum aktuellen Wert und beachtet die Grenzen. */
    public void changeMood(int amount) {
        setMood(mood + amount);
    }

    public boolean isCalmed() {
        return getMoodState() == MoodState.CALMED;
    }

    public boolean isAngry() {
        return getMoodState() == MoodState.ANGRY;
    }

    /** Liefert den aus dem numerischen Wert abgeleiteten Reaktionszustand. */
    public MoodState getMoodState() {
        return MoodState.fromMood(mood, CALM_MOOD_THRESHOLD);
    }
}
