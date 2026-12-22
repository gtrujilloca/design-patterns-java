package strategy.solution;

public class BowAttack implements  AttackStrategy{
  @Override
  public void attack(String characterName) {
    System.out.println(characterName + " attacks with a bow!");
  }
}
