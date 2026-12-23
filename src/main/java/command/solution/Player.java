package command.solution;

public class Player {
  private final String name;

  public Player(String name) {
    this.name = name;
    System.out.println("Player " + this.name + " has entered the game.");
  }

  public void attack() {
    System.out.println("Player " + this.name + " attacks with sword!");
  }

  public void defend() {
    System.out.println("Player " + this.name + " defends with shield!");
  }

  public void useItem() {
    System.out.println("Player " + this.name + " uses a health potion!");
  }

  public void run() {
    System.out.println("Player " + this.name + " runs away!");
  }

}
