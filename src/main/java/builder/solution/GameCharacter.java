package builder.solution;

public class GameCharacter {
  private final String name;
  private final String type;
  private final int level;
  private final int strength;
  private final int defense;
  private final int magic;
  private final int speed;
  private final int agility;
  private final int experience;


  private GameCharacter(Builder builder) {
    name = builder.name;
    type = builder.type;
    level = builder.level;
    strength = builder.strength;
    defense = builder.defense;
    magic = builder.magic;
    speed = builder.speed;
    agility = builder.agility;
    experience = builder.experience;
  }

  public static Builder builder() {
    return new Builder();
  }

  public String showStats() {
    return "Name: " + name + "\n" +
        "Type: " + type + "\n" +
        "Level: " + level + "\n" +
        "Strength: " + strength + "\n" +
        "Defense: " + defense + "\n" +
        "Magic: " + magic + "\n" +
        "Speed: " + speed + "\n" +
        "Agility: " + agility + "\n" +
        "Experience: " + experience;
  }

  public static class Builder {
    private String name;
    private String type;
    private int level;
    private int strength;
    private int defense;
    private int magic;
    private int speed;
    private int agility;
    private int experience;

    public Builder withName(String name) {
      this.name = name;
      return this;
    }

    public Builder withType(String type) {
      this.type = type;
      return this;
    }

    public Builder withLevel(int level) {
      this.level = level;
      return this;
    }

    public Builder withStrength(int strength) {
      this.strength = strength;
      return this;
    }

    public Builder withDefense(int defense) {
      this.defense = defense;
      return this;
    }

    public Builder withMagic(int magic) {
      this.magic = magic;
      return this;
    }

    public Builder withSpeed(int speed) {
      this.speed = speed;
      return this;
    }

    public Builder withAgility(int agility) {
      this.agility = agility;
      return this;
    }

    public Builder withExperience(int experience) {
      this.experience = experience;
      return this;
    }

    public GameCharacter build() {
      return new GameCharacter(this);
    }


  }


}
