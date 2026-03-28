/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import classes.Food;
import classes.FoodList;
import java.io.IOException;
/**
 *
 * @author Core2Duo
 */
public class FoodModel implements Storable<FoodList, Food>{
    private FoodList foodList;
    private FileFood fileFood;
    
    public FoodModel(){
        fileFood = new FileFood();
        foodList = fileFood.load();
    }

    @Override
    public void delete(Food element) throws IOException {
        foodList.DeleteFood(element);
    }

    @Override
    public FoodList getAll() throws IOException, ClassNotFoundException{
        return foodList;
    }

    @Override
    public void register(Food element) throws IOException {
        foodList.addFood(element);
    }
    
    public void saveAll(){
        fileFood.save(foodList);
    }

    @Override
    public void update(Food element) throws IOException {
        foodList.modifyFoodList(element);
    }
    
}
