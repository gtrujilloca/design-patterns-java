package strategy.solution;

public class Archer extends GameCharacter {
  public Archer(String name) {
    super(name);
    this.attackStrategy = new BowAttack();
  }
}
