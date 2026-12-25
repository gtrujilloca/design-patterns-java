package decorator.solution;

public class Sword implements Weapon {
  @Override
  public void Attack() {
    System.out.println("Sword attack!");
  }
}
