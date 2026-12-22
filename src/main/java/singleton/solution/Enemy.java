package singleton.solution;

public class Enemy {
  private final int id;

  public Enemy () {
    this.id = IdGenerator.getInstance().generateId();
  }

  public void showId() {
    System.out.println("Enemy ID: " + id);
  }
}
