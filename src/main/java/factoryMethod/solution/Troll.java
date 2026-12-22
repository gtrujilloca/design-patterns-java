package factoryMethod.solution;

public class Troll extends Enemy {

  public Troll() {
    this.name = "Troll";
  }

  @Override
  public void attack() {
    System.out.println(this.name + " attacks with a club!");
  }
}
