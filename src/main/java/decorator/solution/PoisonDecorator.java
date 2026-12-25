package decorator.solution;

public class PoisonDecorator extends WeaponDecorator{
  public PoisonDecorator(Weapon decoratedWeapon) {
    super(decoratedWeapon);
  }

  @Override
  public void Attack() {
    super.Attack();
    System.out.println("Additional poison damage!");
  }
}
