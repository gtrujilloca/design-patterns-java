package builder.solution;

public class Main {
  static void main() {
    GameCharacter character = GameCharacter.builder()
      .withName("Archer")
      .withType("Ranger")
      .withLevel(5)
      .withStrength(10)
      .withDefense(8)
      .withMagic(5)
      .withSpeed(12)
      .withAgility(15)
      .withExperience(1000)
      .build();

    System.out.println(character.showStats());
  }
}
