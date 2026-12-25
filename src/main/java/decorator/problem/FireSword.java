package decorator.problem;

public class FireSword extends Sword {
  @Override
  public void Attack() {
    super.Attack();
    System.out.println("Additional fire damage!");
  }
}
