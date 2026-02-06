/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oblik;

import java.awt.Color;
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
        color=new Color((int)(Math.random() * 255),(int)(Math.random() * 255),(int)(Math.random() * 255));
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
        move(0,0);
        g.setColor(Color.GREEN);
        g.setColor(color);
        g.fillOval(xPos-radie/2,yPos-radie/2,radie,radie);
        
    }
    
}
