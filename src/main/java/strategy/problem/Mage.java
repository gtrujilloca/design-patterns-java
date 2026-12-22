package strategy.problem;

public class Mage {
  private String name;

  public Mage(String name) {
    this.name = name;
  }

  public void attack() {
    System.out.println(name + " attacks with magic!");
  }
}
