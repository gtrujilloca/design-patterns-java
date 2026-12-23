package command.solution;


public class AttackCommand implements Command {
  private final Player player;

  public AttackCommand(Player player) {
    this.player = player;
  }

  @Override
  public void execute() {
    player.attack();
  }

  @Override
  public void undo() {
    System.out.println("Stop attacking");
  }
}
