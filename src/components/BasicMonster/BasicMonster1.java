package components.BasicMonster;

/**
 * {@code BasicMonster1}
 */
public class BasicMonster1 extends BasicMonsterSecondary {
    /**
     * Determines if {this} is considered alive.
     */
    private boolean alive;
    private int armorClass;
    private int hitPoints;
    private int initiativeBonus;

    /**
     * Creates new representation.
     */
    private void createNewRep() {
        this.alive = true;
    }
}
