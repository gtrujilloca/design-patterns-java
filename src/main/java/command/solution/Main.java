package command.solution;

import java.util.Locale;
import java.util.Scanner;

public class Main {
  static void main() {
    Player player = new Player("Hero");

    Command attack = new AttackCommand(player);
    Command defend = new DefendCommand(player);

    InputHandler inputHandler = new InputHandler();

    inputHandler.bind("A", attack);
    inputHandler.bind("D", defend);

    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter command: A: Attack, D: Defend, I: Use Item, R: Run");
    System.out.println("Enter U to undo the last action.");
    System.out.println("Enter 'E' to exit the game.");

    while (true) {
      System.out.println("-----------------------------------------");
      System.out.println("Enter action: ");
      String command = scanner.nextLine().toUpperCase();

      if (command.equals("E")) {
        System.out.println("Exiting game.");
        return;
      } else if (command.equals("U")) {
        inputHandler.undoLastCommand();
      } else {
        inputHandler.handleInput(command);
      }
    }
//      scanner.close();
  }
}
