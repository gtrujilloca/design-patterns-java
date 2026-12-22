package strategy.solution;

public class MeleeAttack implements AttackStrategy {
  @Override
  public void attack(String characterName) {
    System.out.println(characterName + " attacks with a melee weapon!");
  }
}
