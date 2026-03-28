/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import classes.Food;
import classes.FoodList;
import java.io.IOException;
import model.FoodModel;
import view.ShoppingHomeView;
/**
 *
 * @author Core2Duo
 */
public class FoodController {
    private FoodModel foodModel;
    
    public FoodController(){
        foodModel = ShoppingHomeView.foodModel;
    }
    
    public void addFood(Food food){
        try {
            foodModel.register(food);
        } catch (IOException e) {
        }
    }
    
    public Food searchByCode(Integer code){
        Food food;
        FoodList foodList;
        
        food = null;
        try {
            foodList = foodModel.getAll();
            food = foodList.seachByCode(code);
        } catch (IOException e) {
            
        } catch (ClassNotFoundException ex) {
            
        }
        return food;
    }
    
    public FoodList getFoodList(){
        FoodList foodList;
        
        foodList = null;
        try {
            foodList = foodModel.getAll();
        } catch (IOException e) {
            
        } catch (ClassNotFoundException ex) {
            
        }
        return foodList;
    }
    
    public Integer getAutoIncrement(){
        FoodList foodList;
        Food food;
        Integer code;
        
        code = 0001;
        
        try {
            foodList = foodModel.getAll();
            food = foodList.getLatest();
            if (food != null){
                code = food.getCodeFood() + 1;
            }
        } catch (IOException e) {
        
        } catch (ClassNotFoundException ex) {
            
        }
        
        return code;
    }
    
    public void modifyFood(Food food){
        try {
            foodModel.update(food);
        } catch (IOException e) {
        }
    }
    
    public void deleteFood(Food food){
        try {
            foodModel.delete(food);
        } catch (IOException e) {
        }
    }
    
}
