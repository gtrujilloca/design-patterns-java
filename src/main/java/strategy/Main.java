package strategy;

import strategy.solution.Archer;
import strategy.solution.Mage;
import strategy.solution.MagicAttack;
import strategy.solution.Warrior;

public class Main {
  static void main(String[] args) {
    Archer archer = new Archer("Robin");
    Warrior warrior = new Warrior("Conan");
    Mage mage = new Mage("Gandalf");


    archer.attack();
    warrior.attack();
    mage.attack();


    archer.setAttackStrategy(new MagicAttack());
    archer.attack();
  }
}
