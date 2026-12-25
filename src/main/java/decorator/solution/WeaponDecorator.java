package decorator.solution;

public abstract class WeaponDecorator implements Weapon {
  protected Weapon decoratedWeapon;

  public WeaponDecorator(Weapon decoratedWeapon) {
    this.decoratedWeapon = decoratedWeapon;
  }

  @Override
  public void Attack() {
    decoratedWeapon.Attack();
  }
}
