package decorator.problem;

public class PoisonSword extends  Sword {
  @Override
  public void Attack() {
    super.Attack();
    System.out.println("Additional poison damage!");
  }
}
