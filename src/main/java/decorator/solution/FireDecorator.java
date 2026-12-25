package decorator.solution;

public class FireDecorator extends WeaponDecorator {
  public FireDecorator(Weapon decoratedWeapon) {
    super(decoratedWeapon);
  }

  @Override
  public void Attack() {
    super.Attack();
    System.out.println("Additional fire damage!");
  }
}
