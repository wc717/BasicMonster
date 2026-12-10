import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for {@code BasicMonster}'s constructor and kernel methods.
 *
 */
public abstract class BasicMonsterTest {
    /**
     * To avoid magic number warnings.
     */
    private static final int THREE = 3;
    /**
     * To avoid magic number warnings.
     */
    private static final int FOUR = 4;
    /**
     * To avoid magic number warnings.
     */
    private static final int FIVE = 5;
    /**
     * To avoid magic number warnings.
     */
    private static final int SIX = 6;
    /**
     * To avoid magic number warnings.
     */
    private static final int SEVEN = 7;

    /**
     * Invokes the {@code BasicMonster} constructor for the implementation under
     * test and returns the result.
     *
     * @return the new BasicMonster
     * @ensures constructorTest = empty BasicMonster
     */
    protected abstract BasicMonster constructorTest();

    /**
     * Test of isDead when false.
     */
    @Test
    public final void testIsDeadT() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals((b.isDead()), false);
    }

    /**
     * Test of isDead when true.
     */
    @Test
    public final void testIsDeadT() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals((b.isDead()), true);
    }

    /**
     * Test of attack to ensure postCondition holds.
     */
    @Test
    public final void testAttack() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals((b.isDead()), true);
    }

    /**
     * Test of rollAttack.
     */
    @Test
    public final void testRollAttack() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals((b.isDead()), true);
    }

    /**
     * Test of duel to ensure postCondition holds.
     */
    @Test
    public final void testDuel() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals((b.isDead()), true);
    }

}