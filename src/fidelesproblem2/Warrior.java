/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidelesproblem2;

/**
 *
 * @author User
 */
public class Warrior extends Character {
  private int armor_strength;

    public Warrior(int armor_strength,String name,int health) {
       this.armor_strength = armor_strength;
    }

    public int getArmor_strength() {
        return armor_strength;
    }

    public void setArmor_strength(int armor_strength) {
        this.armor_strength = armor_strength;
    }

   
    @Override
    public void attack() {
        if (getWeapon() == null){
            System.out.println("Has no weapon! Cannot attack");
      }else{
            System.out.println(getName() + "attack using" + getWeapon().getType() + "dealing" + getWeapon().getDamage() + "damage");
        }
    }

    @Override
    public void defend() {
        System.out.println("Blocks with armor strength of" + armor_strength + "!");
    }

    @Override
    public String toString() {
        return "Warrior{" + "armor_strength=" + armor_strength + '}';
    }

   
    }
