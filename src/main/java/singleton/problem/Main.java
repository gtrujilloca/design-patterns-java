package singleton.problem;

public class Main {
  static void main(String[] args) {
    IdGenerator gen1 = new IdGenerator();
    IdGenerator gen2 = new IdGenerator();

    Player player1 = new Player(gen1); // ID 1
    Enemy enemy1 = new Enemy(gen2); // ID 1 <- This is the problem, we want ID 2 here

    player1.showId();
    enemy1.showId();
  }
}
