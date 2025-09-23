/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hellogit;

/**
 *
 * @author sergio
 */
abstract class Character {
    protected int damage;
    abstract void attack(); 
    public int makeDamage(){
        System.out.println("hizo daño");
        return damage;
    }
}
