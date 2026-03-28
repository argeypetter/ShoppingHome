/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import classes.Food;
import classes.FoodList;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
/**
 *
 * @author Usuario1
 */
public class FileFood {
    
    public FoodList load(){
        FoodList foodList;
        
        FileInputStream fis;
        ObjectInputStream ois;
        
        Food food;
        
        foodList = new FoodList();
        
        try {
            fis = new FileInputStream("Alimento.txt");
            ois = new ObjectInputStream(fis);
            
            while (fis.available() > 0){
                food = (Food) ois.readObject();
                foodList.addFood(food);
            }
            
            ois.close();
            fis.close();
            
        }catch (FileNotFoundException ex) {
            
        }catch (IOException e) {
            
        }catch (ClassNotFoundException ex) {
            
        }
        
        return foodList;
    }
    
    public void save(FoodList foodList){
        FileOutputStream fos;
        ObjectOutputStream oos;
        
        try {
            fos = new FileOutputStream("Alimento.txt");
            oos = new ObjectOutputStream(fos);
            
            for (int i = 0; i < foodList.size(); i++) {
                Food element = foodList.getFood(i);
                oos.writeObject(element);
            }
            
            oos.close();
            fos.close();
            
        }catch (FileNotFoundException ex) {
            
        } 
        catch (IOException e) {
            
        }
    }
    
}
