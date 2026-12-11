package components.BasicMonster;

/**
 * BasicMonster kernel component with primary methods.
 */
public abstract class BasicMonsterSecondary implements BasicMonster {

    /**
     * To avoid magic number warning.
     */
    private static final int SEVEN = 7;

    /**
     * Calculates if {@code this} is dead based on current hit points.
     *
     * @return true iff {@code this}.hitPoints <= 0
     * @updates this
     * @ensures isDead = (this.hitPoints <= 0)
     */
    @Override
    public boolean isDead() {
        boolean dead = !this.isAlive();
        //Calculates deadness based on current hp.
        if (this.getHP() <= 0) {
            dead = true;
        }
        return dead;
    }

    /**
     * Calculates one attack by {@code this} against {@code enemy}.
     *
     * @param enemy
     *            monster to be attacked
     * @return true iff the attack hits {@code enemy}
     * @updates enemy
     * @requires enemy != null and this /= enemy and this.hitPoints > 0 and
     *           enemy.hitPoints > 0
     * @ensures attack = ([random number between 1 and 20] + this.modifier >=
     *          enemy.armorClass)
     */
    @Override
    public boolean attack(BasicMonster enemy) {
        assert enemy != null : "Violation of: enemy is not null";
        assert this.getHP() > 0 && enemy
                .getHP() > 0 : "Violation of: hit points of this and enemy > 0";
        //Calculates hit.
        boolean hit = this.rollAttack(this.getModifier(), enemy.getAC());
        if (hit) {
            //Adjusts hit points based on damage.
            enemy.takeDamage(this.getDamage());
        }
        return hit;
    }

    /**
     * Exchanges attacks between {@code this} and {@code enemy} until at least 1
     * of {@code this}, {@code enemy} is dead.
     *
     * @param enemy
     *            enemy to be dueled
     * @return the surviving monster, {@code this} or {@code enemy}
     * @updates this, enemy
     * @requires enemy != null and this /= enemy and this.hitPoints > 0 and
     *           enemy.hitPoints > 0
     * @ensures (one of this, enemy is not alive) and (this.alive xor
     *          enemy.alive) and duel = the monster with hit points > 0 after
     *          the duel
     */
    @Override
    public BasicMonster duel(BasicMonster enemy) {
        assert enemy != null : "Violation of: enemy is not null";
        assert this != enemy : "Violation of: this /= enemy";
        assert this.getHP() > 0 && enemy
                .getHP() > 0 : "Violation of: hit points of this and enemy > 0";
        int i1 = this.rollInitiative();
        int i2 = enemy.rollInitiative();
        BasicMonster first = this;
        BasicMonster second = enemy;
        //Set initiative.
        if (i2 > i1) {
            first = enemy;
            second = this;
        }
        BasicMonster winner = first;
        int rounds = 0;
        //Continues until one of this, enemy is dead.
        while (!this.isDead() && !enemy.isDead()) {
            if (rounds % 2 == 0) {
                //Precondition of attack same as duel, so already checked.
                first.attack(second);
            } else {
                second.attack(first);
            }
            rounds++;
        }
        //Sets winner as second if first is dead.
        if (first.isDead()) {
            winner = second;
        }
        return winner;
    }

    //Java Object methods.

    /**
     * (non-Javadoc) Converts this to a String containing name and data members.
     *
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {

        String output = this.getClass() + ": " + this.getName() + "@"
                + Integer.toHexString(this.hashCode()) + "\n Alive: "
                + this.isAlive() + " AC: " + this.getAC() + " HP: "
                + this.getHP() + "\nAttack Modifier: " + this.getModifier()
                + " Attack Damage: " + this.getDamage();
        if (this.getName().length() == 0) {
            output = "";
        }
        return output;
    }

    /**
     * (non-Javadoc) Compares toString representations of this and o to
     * determine equality.
     *
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object o) {
        boolean areEqual = false;
        if (o.toString().equals(this.toString())) {
            areEqual = true;
        }
        return areEqual;
    }

    /**
     * (non-Javadoc) Creates hash code based on name, which doesn't change.
     *
     * @see java.lang.Object#equals(java.lang.Object)
     */

    @Override
    public int hashCode() {
        return (this.getName().length() % SEVEN);
    }

}
