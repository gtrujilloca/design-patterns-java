package singleton.solution;

public class Player {
  private final int id;

  public Player () {
    this.id = IdGenerator.getInstance().generateId();
  }

  public void showId() {
    System.out.println("Player ID: " + id);
  }
}
