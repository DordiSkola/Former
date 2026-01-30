/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oblik;

import java.awt.Graphics;

/**
 *
 * @author dorla01
 */
public class Rektangel extends Form {
    private int bas;
    private int höjd;
    private boolean fylld;
    public Rektangel(int x, int y, int bas, int höjd){
        super(x, y);
        this.bas = bas;
        this.höjd = höjd;
    }
    public void Draw(Graphics g){
    }
    
    @Override
    public String WhatAmI(){
        return "Rektangel";
    }
    @Override
    public double getArea(){
        return bas*höjd;
    }

    @Override
    public void draw(Graphics g) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
