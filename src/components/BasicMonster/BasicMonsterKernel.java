package components.BasicMonster;

import components.standard.Standard;

/**
 * BasicMonster kernel component with primary methods.
 */
public interface BasicMonsterKernel extends Standard<BasicMonster> {

    /**
     * Reports armor class of {@code this}.
     *
     * @return armor class of {@code this}
     * @ensures getAC = this.armorClass
     */
    int getAC();

    /**
     * Reports hit points of {@code this}.
     *
     * @return hit points of {@code this}
     * @ensures getHP = this.hitPoints
     */
    int getHP();

    /**
     * Reports attack modifier of {@code this}.
     *
     * @return attack modifier of {@code this}
     * @ensures getModifier = this.modifier
     */
    int getModifier();

    /**
     * Reports damage value of {@code this}.
     *
     * @return damage of {@code this}
     * @ensures getDamage = this.damage
     */
    int getDamage();

    /**
     * Reports name of {@code this}.
     *
     * @return name of {@code this}
     * @ensures getName = this.name
     */
    String getName();

    /**
     * Reports initiative bonus of {@code this}.
     *
     * @return initiative bonus of {@code this}
     * @ensures getInitiativeBonus = this.initiativeBonus
     */
    int getInitiativeBonus();

    /**
     * Reports if {@code this} is alive.
     *
     * @return {@code this}.alive
     * @ensures isAlive = this.alive
     */
    boolean isAlive();

    /**
     * Generate a random number between 1 and 20, then add {@code modifier} to
     * it for initiative reported.
     *
     * @return sum of a random number and this.initiativeBonus
     * @ensures rollInitiative = random number + this.initiativeBonus
     */
    int rollInitiative();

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
    boolean rollAttack(int modifier, int armorClass);

    /**
     * Reduces hit points of {@code this} by {@code damage}.
     *
     * @param damage
     *            damage to reduce hit points by
     * @updates this
     * @ensures this.hitPoints = #this.hitPoints - damage
     */
    void takeDamage(int damage);
}
