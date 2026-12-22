package strategy.solution;

public class MagicAttack implements AttackStrategy {
  @Override
  public void attack(String characterName) {
    System.out.println(characterName + " attacks with magic!");
  }
}
