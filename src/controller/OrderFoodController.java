/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import classes.OrderFood;
import classes.OrderFoodList;
import java.io.IOException;
import model.OrderFoodModel;
import view.ShoppingHomeView;
/**
 *
 * @author Core2Duo
 */
public class OrderFoodController {
    private OrderFoodModel orderFoodModel;
    
    public OrderFoodController(){
        orderFoodModel = ShoppingHomeView.orderFoodModel;
    }
    
    public void addOrderFood(OrderFood orderFood){
        try {
            orderFoodModel.register(orderFood);
        } catch (IOException e) {
        }
    }
    
    public OrderFood searchByCode(Integer code){
        OrderFood orderFood;
        OrderFoodList orderFoodList;
        
        orderFood = null;
        try {
            orderFoodList = orderFoodModel.getAll();
            orderFood = orderFoodList.seachByCode(code);
        } catch (IOException e) {
        }
        return orderFood;
    }
    
    public OrderFoodList getOrderFoodList(){
        OrderFoodList orderFoodList;
        
        orderFoodList = null;
        try {
            orderFoodList = orderFoodModel.getAll();
        } catch (IOException e) {
        }
        return orderFoodList;
    }
    
    public Integer getAutoIncrement(){
        OrderFoodList orderFoodList;
        OrderFood orderFood;
        Integer code;
        
        code = 001;
        
        try {
            orderFoodList = orderFoodModel.getAll();
            orderFood = orderFoodList.getLatest();
            if(orderFood != null){
                code = orderFood.getOrderCode()+1;
            }
        } catch (IOException e) {
        }
        return code;
    }
    
    public void modifyOrder(OrderFood orderFood){
        try {
            orderFoodModel.update(orderFood);
        } catch (IOException e) {
        }
    }
    
}
