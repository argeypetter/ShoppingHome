/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import classes.OrderFood;
import classes.OrderFoodList;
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
public class FileOrderFood {

    public OrderFoodList load() {
        OrderFoodList orderFoodList;
        
        FileInputStream fis;
        ObjectInputStream ois;
        
        OrderFood orderFood;
        
        orderFoodList = new OrderFoodList();
        
        try {
            fis = new FileInputStream("OrderAlimento.txt");
            ois = new ObjectInputStream(fis);
            while (fis.available() > 0) {
                
                orderFood = (OrderFood) ois.readObject();
                orderFoodList.addOrderFoodList(orderFood);
            }
            
            ois.close();
            fis.close();
            
        }catch (FileNotFoundException ex) {
            
        } 
        catch (IOException ex) {
            
        } 
        catch (ClassNotFoundException ex) {
            
        }
        
        
        return orderFoodList;
    }
    
    public void save(OrderFoodList orderFoodList){
        FileOutputStream fos;
        ObjectOutputStream oos;
        
        try {
            fos = new FileOutputStream("OrderAlimento.txt");
            oos = new ObjectOutputStream(fos);
            
            for (int i = 0; i < orderFoodList.size(); i++) {
                OrderFood element = orderFoodList.getOrderFood(i);
                oos.writeObject(element);
            }
            oos.close();
            fos.close();
            
            
        } catch (FileNotFoundException ex) {
            
        } 
        catch (IOException ex) {
            
        }
    }
    
}
