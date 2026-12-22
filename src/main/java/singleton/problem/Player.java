package singleton.problem;

public class Player {
  private int id;

  public Player (IdGenerator generator) {
    this.id = generator.generateId();
  }

  public void showId() {
    System.out.println("Player ID: " + id);
  }
}
