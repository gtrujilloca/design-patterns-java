package command.problem;

import java.util.Scanner;

public class Main {
  static void main() {
    Player player = new Player("Hero");
    Scanner scanner = new Scanner(System.in);

    System.out.println("Demo problem direct coupling");
    System.out.println("Enter command: A: Attack, D: Defend, U: Use Item, R: Run");

    while (true) {
      String command = scanner.nextLine().toUpperCase();
      switch (command) {
        case "E":
          System.out.println("Exiting game.");
          return;
        case "A":
          player.attack();
          break;
        case "D":
          player.defend();
          break;
        case "U":
          player.useItem();
          break;
        case "R":
          player.run();
          break;
        default:
          System.out.println("Invalid command. Please try again.");
      }

      System.out.println("-----------------------------------------");
    }
  }
}
