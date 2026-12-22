package factoryMethod.solution;

public class Goblin extends  Enemy {

  public Goblin() {
    this.name = "Goblin";
  }

  @Override
  public void attack() {
    System.out.println(this.name + " attacks with a club!");
  }
}
