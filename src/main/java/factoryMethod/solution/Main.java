package factoryMethod.solution;

public class Main {
  static void main() {
    EnemyFactory goblinFactory = new GoblinFactory();
    EnemyFactory trollFactory = new TrollFactory();

    Enemy goblin = goblinFactory.createEnemy();
    Enemy troll = trollFactory.createEnemy();

    goblin.attack();
    troll.attack();
  }
}
