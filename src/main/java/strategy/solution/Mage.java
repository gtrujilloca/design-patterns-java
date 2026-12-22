package strategy.solution;

public class Mage extends GameCharacter {
  public Mage(String name) {
    super(name);
    this.attackStrategy = new MagicAttack();
  }
}
