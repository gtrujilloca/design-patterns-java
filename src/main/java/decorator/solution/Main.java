package decorator.solution;

public class Main {
  static void main() {
    Sword sword = new Sword();
    sword.Attack();

    System.out.println("-------------------");

    FireDecorator fireSword = new FireDecorator(sword);
    fireSword.Attack();

    System.out.println("-------------------");
    PoisonDecorator poisonSword = new PoisonDecorator(sword);
    poisonSword.Attack();

    System.out.println("-------------------");
    FireDecorator firePoisonSword = new FireDecorator(poisonSword);
    firePoisonSword.Attack();
  }
}


