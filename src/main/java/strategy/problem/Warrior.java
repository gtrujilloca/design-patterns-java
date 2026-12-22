package strategy.problem;

import strategy.solution.GameCharacter;
import strategy.solution.MeleeAttack;

public class Warrior extends GameCharacter {
  public Warrior(String name) {
    super(name);
    this.attackStrategy = new MeleeAttack();
  }
}
