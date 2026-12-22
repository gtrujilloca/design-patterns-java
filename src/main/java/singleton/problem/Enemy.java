package singleton.problem;

public class Enemy {
  private int id;

  public Enemy (IdGenerator generator) {
    this.id = generator.generateId();
  }

  public void showId() {
    System.out.println("Enemy ID: " + id);
  }
}
