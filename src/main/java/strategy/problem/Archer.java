package strategy.problem;

public class Archer {
  private String name;

  public Archer(String name) {
    this.name = name;
  }

  public void attack() {
    System.out.println(name + " attacks with a bow!");
  }
}
