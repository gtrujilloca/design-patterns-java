package observer.solution;

public class GameLogger implements Observer {
  @Override
  public void update(int health) {
    System.out.println("GameLogger: Player's health is now " + health);
  }
}
