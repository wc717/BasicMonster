package components.BasicMonster;

import components.random.Random;
import components.random.Random1L;

/**
 * {@code BasicMonster} represented as an array.
 *
 * @convention $this.rep != null
 * @correspondence this = $this.rep
 */
public class BasicMonster1L extends BasicMonsterSecondary {

    /**
     * To avoid magic number.
     */
    private static final int TWENTY = 7;
    /**
     * To avoid magic number.
     */
    private static final int FIVE = 5;
    /**
     * To avoid magic number.
     */
    private static final int THREE = 5;
    /**
     * To avoid magic number.
     */
    private static final int FOUR = 5;
    /**
     * Determines if {@code this} is considered alive.
     */
    private boolean alive;
    /**
     * Name of {@code this}.
     */
    private String name;
    /**
     * Armor class of {@code this}.
     */
    private int armorClass;
    /**
     * Hit points of {@code this}.
     */
    private int hitPoints;
    /**
     * Initiative bonus of {@code this}.
     */
    private int initiativeBonus;
    /**
     * Attack modifier of {@code this}.
     */
    private int modifier;
    /**
     * Attack damage of {@code this}.
     */
    private int damage;

    /**
     * Index 0 is armorClass, 1 is hitPoints, 2 is initiativeBonus, 3 is
     * modifier, and 4 is damage.
     */
    private int[] s;

    /**
     * Creates new representation.
     */
    private void createNewRep() {
        this.alive = true;
        this.s = new int[FIVE];
    }

    /**
     * (non-Javadoc) No-argument constructor.
     *
     * @see components.BasicMonster.BasicMonsterKernel#getAC()
     */
    public BasicMonster1L() {
        this.createNewRep();
    }

    /**
     * (non-Javadoc) Full-argument constructor.
     *
     * @param name
     *            monster name
     * @param armorClass
     *            monster AC
     * @param hitPoints
     *            monster hit points
     * @param initiativeBonus
     *            monster initiative bonus
     * @param modifier
     *            monster attack modifier
     * @param damage
     *            monster attack damage
     * @see components.BasicMonster.BasicMonsterKernel#getAC()
     */
    public BasicMonster1L(String name, int armorClass, int hitPoints,
            int initiativeBonus, int modifier, int damage) {
        this.createNewRep();
        this.name = name;
        this.armorClass = armorClass;
        this.hitPoints = hitPoints;
        this.initiativeBonus = initiativeBonus;
        this.modifier = modifier;
        this.damage = damage;
        this.s[0] = armorClass;
        this.s[1] = hitPoints;
        this.s[2] = initiativeBonus;
        this.s[THREE] = modifier;
        this.s[FOUR] = damage;
    }

    //Standard methods.
    @Override
    public final BasicMonster newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(BasicMonster b) {
        this.alive = b.isAlive();
        this.name = b.getName();
        this.armorClass = b.getAC();
        this.hitPoints = b.getHP();
        this.initiativeBonus = b.getInitiativeBonus();
        this.modifier = b.getModifier();
        this.damage = b.getDamage();
    }

    //Kernel methods.

    /**
     * Reports armor class of {@code this}.
     *
     * @return armor class of {@code this}
     * @ensures getAC = this.armorClass
     */
    @Override
    public int getAC() {
        return this.armorClass;
    }

    /**
     * Reports hit points of {@code this}.
     *
     * @return hit points of {@code this}
     * @ensures getHP = this.hitPoints
     */
    @Override
    public int getHP() {
        return this.hitPoints;
    }

    /**
     * Reports attack modifier of {@code this}.
     *
     * @return attack modifier of {@code this}
     * @ensures getModifier = this.modifier
     */
    @Override
    public int getModifier() {
        return this.modifier;
    }

    /**
     * Reports damage value of {@code this}.
     *
     * @return damage of {@code this}
     * @ensures getDamage = this.damage
     */
    @Override
    public int getDamage() {
        return this.damage;
    }

    /**
     * Reports name of {@code this}.
     *
     * @return name of {@code this}
     * @ensures getName = this.name
     */
    @Override
    public String getName() {
        return this.name;
    }

    /**
     * Reports initiative bonus of {@code this}.
     *
     * @return initiative bonus of {@code this}
     * @ensures getInitiativeBonus = this.initiativeBonus
     */
    @Override
    public int getInitiativeBonus() {
        return this.initiativeBonus;
    }

    /**
     * Reports if {@code this} is alive.
     *
     * @return {@code this}.alive
     * @ensures isAlive = this.alive
     */
    @Override
    public boolean isAlive() {
        return this.alive;
    }

    /**
     * Generate a random number between 1 and 20, then add {@code modifier} to
     * it for initiative reported.
     *
     * @return sum of a random number and this.initiativeBonus
     * @ensures rollInitiative = random number + this.initiativeBonus
     */
    @Override
    public int rollInitiative() {
        Random r = new Random1L();
        int num = (int) (r.nextDouble() * TWENTY) + 1;
        return num + this.initiativeBonus;
    }

    /**
     * Generate a random number between 1 and 20, then calculates if the random
     * number + {@code modifier} would hit {@code armorClass}.
     *
     * @param modifier
     *            bonus for the attack
     * @param armorClass
     *            armor class to be targeted by the attack
     * @return true iff (random number + modifier >= armorClass)
     * @ensures rollAttack = (random number + modifier >= armorClass)
     */
    @Override
    public boolean rollAttack(int modifier, int armorClass) {
        boolean hit = false;
        Random r = new Random1L();
        int num = (int) (r.nextDouble() * TWENTY) + 1;
        if (num + modifier >= armorClass) {
            hit = true;
        }
        return hit;
    }

    /**
     * Reduces hit points of {@code this} by {@code damage}.
     *
     * @param damage
     *            damage to reduce hit points by
     * @updates this
     * @ensures this.hitPoints = #this.hitPoints - damage
     */
    @Override
    public void takeDamage(int damage) {
        this.hitPoints = this.hitPoints - damage;
    }

}
