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
public class Cirkel extends Form{
    private int radie;
    private boolean fylld;
    public Cirkel(int x, int y, int radie){
        super(x, y);
        this.radie = radie;
    }
    public void Draw(Graphics g){
    }
    @Override
    public String WhatAmI(){
        return "Cirkel";
      }  
    @Override
        public double getArea(){
            return radie*radie*Math.PI;
        }

    @Override
    public void draw(Graphics g) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
