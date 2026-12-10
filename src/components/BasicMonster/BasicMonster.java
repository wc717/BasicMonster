package components.BasicMonster;

/**
 * {@code BasicMonsterKernel} enhanced with secondary methods.
 */
public interface BasicMonster extends BasicMonsterKernel {
   /**
    * Calculates if {@code this} is dead based on current hit points.
    *
    * @return true iff {@code this}.hitPoints > 0
    * @ensures isDead = (this.hitPoints <= 0)
    */
   boolean isDead();

   boolean attack(BasicMonster enemy);

   /**
    * Calculates one attack by {@code this} against {@code enemy}.
    *
    * @return hit points of {@code this}
    * @ensures getHP = this.hitPoints
    */
   @Override
   int getHP();

   /**
    * Generate a random number between 1 and 20, then add {@code modifier} to it
    * for initiative reported.
    *
    * @param modifier
    *           initiative bonus
    * @return sum of a random number and this.initiativeBonus
    * @ensures rollInitiative = random number + this.initiativeBonus
    */
   @Override
   int rollInitiative(int modifier);

   /**
    * Generate a random number between 1 and 20, then calculates if the random
    * number + {@code modifier} would hit {@code armorClass}.
    *
    * @param modifier
    *           bonus for the attack
    * @param armorClass
    *           armor class to be targeted by the attack
    * @return true iff (random number + modifier >= armorClass)
    * @ensures rollAttack = (random number + modifier >= armorClass)
    */
   @Override
   boolean rollAttack(int modifier, int armorClass);

   /**
    * Reduces hit points of {@code this} by {@code damage}.
    *
    * @param damage
    *           damage to reduce hit points by
    * @ensures this.hitPoints = #this.hitPoints - damage
    */
   @Override
   void takeDamage(int damage);

   -`boolean attack(BasicMonster enemy)`: attempts an attack against `enemy`
   - `boolean duel(BasicMonster enemy)`: exchange attacks between `this` and `enemy` until at least one of `this`, `enemy` is dead.
}
