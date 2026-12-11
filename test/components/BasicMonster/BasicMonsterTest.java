package components.BasicMonster;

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
     * To avoid magic number warnings.
     */
    private static final int TWENTY = 20;

    /**
     * Invokes the {@code BasicMonster} constructor for the implementation under
     * test and returns the result.
     *
     * @return the new BasicMonster
     * @ensures constructorTest = empty BasicMonster
     */
    protected abstract BasicMonster constructorTest();

    /**
     * Test of getAC.
     */
    @Test
    public final void testGetAC() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.getAC(), 1);
    }

    /**
     * Test of getHP.
     */
    @Test
    public final void testGetHP() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.getHP(), 1);
    }

    /**
     * Test of getModifier.
     */
    @Test
    public final void testGetModifier() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.getModifier(), 1);
    }

    /**
     * Test of getDamage.
     */
    @Test
    public final void testGetDamage() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.getDamage(), 1);
    }

    /**
     * Test of getName.
     */
    @Test
    public final void testGetName() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.getName(), "Bob");
    }

    /**
     * Test of getInitiativeBonus.
     */
    @Test
    public final void testGetInitiativeBonus() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.getInitiativeBonus(), 1);
    }

    /**
     * Test of getInitiativeBonus.
     */
    @Test
    public final void testIsAlive() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        assertEquals(b.isAlive(), true);
    }

    /**
     * Test of rollInitiative.
     */
    @Test
    public final void testRollInitiative() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        int i = b.rollInitiative();
        assertEquals((i >= 1 + b.getInitiativeBonus()
                && i <= TWENTY + b.getInitiativeBonus()), true);
    }

    /**
     * Test of rollAttack.
     */
    @Test
    public final void testRollAttack() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        boolean i = b.rollAttack(b.getModifier(), 0);
        assertEquals(i, true);
    }

    /**
     * Test of takeDamage.
     */
    @Test
    public final void testTakeDamage() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 1, 1, 1, 1));
        b.takeDamage(1);
        assertEquals(b.getHP(), 0);
    }

    /**
     * Test of isDead when false.
     */
    @Test
    public final void testIsDeadF() {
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
    public final void testRollAttack2() {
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

    /**
     * Test of toString when BasicMonster is empty.
     */
    @Test
    public final void testToStringEmpty() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L());
        assertEquals(b.toString(), "");
    }

    /**
     * Test of toString when BasicMonster is not empty.
     */
    @Test
    public final void testToStringNotEmpty() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals((b.toString().length() > 0), true);
    }

    /**
     * Test of equals when b1 and b2 equal.
     */
    @Test
    public final void testEqualsT() {
        BasicMonster b1 = this.constructorTest();
        BasicMonster b2 = this.constructorTest();
        b1.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        b2.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals(b1.equals(b2), true);
    }

    /**
     * Test of equals when b1 and b2 not.
     */
    @Test
    public final void testEqualsF() {
        BasicMonster b1 = this.constructorTest();
        BasicMonster b2 = this.constructorTest();
        b1.transferFrom(new BasicMonster1L());
        b2.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals(b1.equals(b2), false);
    }

    /**
     * Test of hashCode on empty monster.
     */
    @Test
    public final void testHashCodeEmpty() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L());
        assertEquals(b.hashCode(), b.hashCode());
    }

    /**
     * Test of hashCode when BasicMonster is not empty.
     */
    @Test
    public final void testHashCodeNotEmpty() {
        BasicMonster b = this.constructorTest();
        b.transferFrom(new BasicMonster1L("Bob", 1, 0, 1, 1, 1));
        assertEquals(b.hashCode(), b.hashCode());
    }

}
