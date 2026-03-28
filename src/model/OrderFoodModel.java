/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import classes.OrderFood;
import classes.OrderFoodList;
import java.io.IOException;
/**
 *
 * @author Core2Duo
 */
public class OrderFoodModel implements Storable<OrderFoodList, OrderFood>{
    
    private OrderFoodList orderFoodList;
    private FileOrderFood fileOrderFood;
    
    public OrderFoodModel(){
       fileOrderFood = new FileOrderFood();
       orderFoodList = fileOrderFood.load();
    }

    @Override
    public void delete(OrderFood element) throws IOException {
        
    }

    @Override
    public OrderFoodList getAll() throws IOException{
        return orderFoodList;
    }

    @Override
    public void register(OrderFood element) throws IOException {
        orderFoodList.addOrderFoodList(element);
    }

    public void saveAll() {
        fileOrderFood.save(orderFoodList);
    }
    
    @Override
    public void update(OrderFood element) throws IOException {
        orderFoodList.modifyOrderFoodList(element);
    }
    
}
