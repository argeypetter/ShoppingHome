/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Core2Duo
 */
public class OrderFoodList {
    private List<OrderFood>orderFoods;
    
    public OrderFoodList(){
        orderFoods = new ArrayList<>();
    }
    
    public void addOrderFoodList(OrderFood orderFood){
        orderFoods.add(orderFood);
    }
    
    public Boolean IsEmpty(){
        return orderFoods.isEmpty();
    }
    
    public OrderFood seachByCode(Integer code){
        OrderFood aux;
        aux = null;
        
        for (OrderFood orderFood : orderFoods) {
            if(orderFood.getOrderCode().equals(code)){
                aux = orderFood;
            }
        }
        return aux;
    }
    
    public OrderFood getOrderFood(Integer index){
        return orderFoods.get(index);
    }
    
    public OrderFood getOrderFood(OrderFood orderFood){
        return orderFood;
    }
    
    public OrderFood getLatest(){
        if(orderFoods.size() > 0)
            return orderFoods.get((orderFoods.size()-1));
        else
            return null;
    }
    
    public Integer size(){
        return orderFoods.size();
    }
    
    public void setOrderFoodList(List orderFoodList){
        this.orderFoods = orderFoodList;
    }
    
    public List<OrderFood> getOrderFoodsList(){
        return orderFoods;
    }
    
    public boolean modifyOrderFoodList(OrderFood orderFood){
        boolean ban = false;
        for (int i = 0; i < orderFoods.size(); i++) {
            if(orderFoods.get(i).getOrderCode().equals(orderFood.getOrderCode())){
                ban = true;
                orderFoods.get(i).setConfirmationDateAndTime(orderFood.getConfirmationDateAndTime());
                orderFoods.get(i).setStatus(orderFood.getStatus());
                orderFoods.get(i).setDeliveryDateAndTime(orderFood.getDeliveryDateAndTime());
            }
        }
        return ban;
    }
    
}
