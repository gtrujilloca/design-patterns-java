package observer.solution;

public class AchievementTracker implements Observer {
  @Override
  public void update(int health) {
    System.out.println("AchievementTracker: Player's health is now " + health);
  }
}
