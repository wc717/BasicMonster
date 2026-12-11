import components.BasicMonster.BasicMonster;
import components.BasicMonster.BasicMonster1L;

/**
 * Single Combat use case.
 */
public final class SingleCombat {
    /**
     * To avoid magic number warnings.
     */
    private static final int FIVE = 5;
    /**
     * To avoid magic number warnings.
     */
    private static final int TEN = 10;

    /**
     * Private constructor.
     */
    private SingleCombat() {
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments, unused here.
     */
    public static void main(String[] args) {
        BasicMonster b1 = new BasicMonster1L("Bob", TEN, 2, 2, 2, 2);
        BasicMonster b2 = new BasicMonster1L("Joe", TEN, FIVE, 0, 2, FIVE);
        //Two free attacks for Bob.
        b1.attack(b2);
        b1.attack(b2);
        //Duel.
        b1.duel(b2);
    }
}
