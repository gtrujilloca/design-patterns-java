package factoryMethod.problem;

public class Game {
  static void main(String[] args) {
    Enemy goblin = new Enemy("Goblin");
    Enemy orc = new Enemy("Orc");

    goblin.attack();
    orc.attack();
  }
}
