package command.solution;

public class DefendCommand implements Command{
  private final Player player;

  public DefendCommand(Player player) {
    this.player = player;
  }

  @Override
  public void execute() {
    player.defend();
  }

  @Override
  public void undo() {
    System.out.println("Stop defending");
  }
}
