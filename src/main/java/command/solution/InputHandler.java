package command.solution;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class InputHandler {
  private final Map<String, Command> commands = new HashMap<>();
  private final Stack<Command> history = new Stack<>();

  public void bind(String input, Command command) {
    commands.put(input, command);
  }

  public void handleInput(String input) {
    Command command = commands.get(input);
    if (command != null) {
      command.execute();
      history.push(command);
    } else {
      System.out.println("Invalid input: " + input);
    }
  }

  public void undoLastCommand() {

    if (history.isEmpty()) {
      System.out.println("No commands to undo.");
      return;
    }

    Command lastCommand = history.pop();
    lastCommand.undo();
    System.out.println("Undoing last command: " + lastCommand.getClass().getSimpleName());

  }
}
