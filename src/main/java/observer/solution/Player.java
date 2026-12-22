package observer.solution;

import java.util.ArrayList;
import java.util.List;

public class Player implements Subject {
  private int health;
  private final List<Observer> observers = new ArrayList<>();

  public Player() {
    this.health = 100; // Initial health

  }

  public void takeDamage(int damage) {
    this.health -= damage;
    System.out.println("Player takes " + damage + " damage, health is now: " + this.health);
    notifyObservers();
  }

  @Override
  public void addObserver(Observer observer) {
    observers.add(observer);
  }

  @Override
  public void removeObserver(Observer observer) {
    observers.remove(observer);
  }

  @Override
  public void notifyObservers() {
    for (Observer observer : observers) {
      observer.update(this.health);
    }
  }
}
