package components.BasicMonster;

/**
 * {@code BasicMonsterKernel} enhanced with secondary methods.
 */
public interface BasicMonster extends BasicMonsterKernel {
   /**
    * Calculates if {@code this} is dead based on current hit points.
    *
    * @return true iff {@code this}.hitPoints <= 0
    * @updates this
    * @ensures isDead = (this.hitPoints <= 0)
    */
   boolean isDead();

   /**
    * Calculates one attack by {@code this} against {@code enemy}.
    *
    * @param enemy
    *           monster to be attacked
    * @return true iff the attack hits {@code enemy}
    * @updates enemy
    * @requires enemy != null and this /= enemy and this.hitPoints > 0 and
    *           enemy.hitPoints > 0
    * @ensures attack = ([random number between 1 and 20] + this.modifier >=
    *          enemy.armorClass)
    */
   boolean attack(BasicMonster enemy);

   /**
    * Exchanges attacks between {@code this} and {@code enemy} until at least 1
    * of {@code this}, {@code enemy} is dead.
    *
    * @param enemy
    *           enemy to be dueled
    * @return the surviving monster, {@code this} or {@code enemy}
    * @updates this, enemy
    * @requires enemy != null and this /= enemy and this.hitPoints > 0 and
    *           enemy.hitPoints > 0
    * @ensures (one of this, enemy is not alive) and (this.alive xor
    *          enemy.alive) and duel = the monster with hit points > 0 after the
    *          duel
    */
   BasicMonster duel(BasicMonster enemy);

}
