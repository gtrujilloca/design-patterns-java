package observer.solution;

public class Main {
  static void main() {
    Player player = new Player(); // Create subject (Player) instance

    player.addObserver(new HealthBar());
    player.addObserver(new GameLogger());
    player.addObserver(new AchievementTracker());

    player.takeDamage(10);
    player.takeDamage(20);
  }
}
