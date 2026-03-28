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
public class FoodList {
    private List<Food> foods;
    
    public FoodList(){
        foods = new ArrayList<>();
    }
    
    public void addFood(Food food){
        foods.add(food);
    }
    
    public Boolean isEmpty(){
        return foods.isEmpty();
    }
    
    public Food seachByCode(Integer code){
        Food aux;
        aux = null;
        for (Food food : foods) {
            if (food.getCodeFood().equals(code)){
                aux = food;
                break;
            }
        }
        return aux;
    }
    
    public Food getFood(Integer index){
        return foods.get(index);
    }
    
    public Food getLatest(){
        if(foods.size() > 0)
            return foods.get((foods.size()-1));
        else
            return null;
    }
    
    public Integer size(){
        return foods.size();
    }
    
    public void setFoodList(List fooList){
        this.foods = fooList;
    }
    
    public List<Food> getFoodsList(){
        return foods;
    }
    
    public Boolean modifyFoodList(Food food){
        boolean ban = false;
        for (int i = 0; i < foods.size(); i++) {
            if(foods.get(i).getCodeFood().equals(food.getCodeFood())){
                ban = true;
                foods.get(i).setNameFood(food.getNameFood());
                foods.get(i).setDescription(food.getDescription());
                foods.get(i).setUnitaryValue(food.getUnitaryValue());
            }
        }
        return ban;
    }
    
    public Boolean DeleteFood(Food food){
        boolean ban = false;
        for (int i = 0; i < foods.size(); i++) {
            if(foods.get(i).getCodeFood().equals(food.getCodeFood())){
                ban = true;
                foods.remove(i);
            }
        }
        return ban;
    }
    
}
