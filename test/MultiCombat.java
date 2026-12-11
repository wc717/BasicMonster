import components.BasicMonster.BasicMonster;
import components.BasicMonster.BasicMonster1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Combat between multiple monsters use case.
 */
public final class MultiCombat {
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
    private MultiCombat() {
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
        BasicMonster winner = b1.duel(b2);
        //Winner fights next monster.
        BasicMonster goblin = new BasicMonster1L("goblin", TEN, 2, 2, 0, 2);
        winner.attack(goblin);
        BasicMonster champ = winner.duel(goblin);
        //Prints champion.
        SimpleWriter out = new SimpleWriter1L();
        out.println("Champion: " + champ.getName());
        out.close();
    }
}
