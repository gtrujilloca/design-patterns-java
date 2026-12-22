package factoryMethod.problem;

public class Enemy {
  private final String name;

  public Enemy(String name) {
    this.name = name;
  }

  public void attack() {
    System.out.println(name + " attacks!");
  }
}
