package decorator.problem;

public class FirePoisonSword extends Sword {
  @Override
  public void Attack() {
    super.Attack();
    System.out.println("Additional fire damage!");
    System.out.println("Additional poison damage!");
  }
}
