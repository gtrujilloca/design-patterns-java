package observer.solution;

public class HealthBar implements Observer {
  @Override
  public void update(int health) {
    System.out.println("HealthBar: Player's health is now " + health);
  }
}
