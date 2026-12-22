package observer.problem;

public class Player {
  private int health;

  public Player() {
    this.health = 100;
  }

  public void takeDamage(int damage) {
    this.health -= damage;

    updateHealthBar();
    logDamage();
    checkAchievements();

  }

  private void updateHealthBar() {
    System.out.println("Updating health bar to " + this.health);
  }

  private void logDamage() {
    System.out.println("Logging damage: " + this.health);
  }

  private void checkAchievements() {
    if (health < 50) {
      System.out.println("Achievement unlocked: Low Health!" + this.health);
    }
  }
}
