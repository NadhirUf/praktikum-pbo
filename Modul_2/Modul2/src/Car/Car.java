/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Car;

/**
 *
 * @author Nadhir
 */
public class Car {
  int cadence;
  int speed;
  int gear;
  
  void changeCadence(int newValue) {
      cadence = newValue;
  }
  
  void changeGear(int newValue) {
      gear = newValue;
  }
  
  void speedUp(int increment) {
      speed = speed + increment;
  }
  
  void printInfo() {
      System.out.println(
      "cadence:" + cadence +
      " speed:" + speed + 
      " gear:" + gear);
  }
}
