/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oblik;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FileManager {
    public void saveToFile(ArrayList<Form> list) {
        ObjectOutputStream out = null;
        try {
                FileOutputStream fileOut;
                fileOut = new FileOutputStream("savedForm.ser");
                
                out = new ObjectOutputStream(fileOut);
                out.writeObject(list);
                out.flush();
                out.close();
                fileOut.close();
            
        }catch(IOException ie){
            System.out.println("FEEEEEEEL");
            
            ie.printStackTrace();
        }
    }
    public ArrayList<Form> readFromFile(){ //Kod från press, glöm inte try catch blocket
        ArrayList<Form> list=null;  
        FileInputStream fileIn;
        try{
            fileIn = new FileInputStream("savedForm.ser");
            
            ObjectInputStream oin;
            
            oin = new ObjectInputStream(fileIn);
            
            list = (ArrayList) oin.readObject();
            oin.close();
            fileIn.close();
        }
        catch (IOException | ClassNotFoundException ex) {
            System.out.println("fel");
        }
        return list;
    }
}
