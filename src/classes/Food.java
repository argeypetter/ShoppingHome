/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;
import java.io.Serializable;
/**
 *
 * @author Core2Duo
 */
public class Food implements Serializable{
    private Integer codeFood;
    private String nameFood, Description, unitaryValue;

    public Food(Integer codeFood, String nameFood, String Description, String unitaryValue) {
        this.codeFood = codeFood;
        this.nameFood = nameFood;
        this.Description = Description;
        this.unitaryValue = unitaryValue;
    }

    public Integer getCodeFood() {
        return codeFood;
    }

    public void setCodeFood(Integer codeFood) {
        this.codeFood = codeFood;
    }

    public String getNameFood() {
        return nameFood;
    }

    public void setNameFood(String nameFood) {
        this.nameFood = nameFood;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public String getUnitaryValue() {
        return unitaryValue;
    }

    public void setUnitaryValue(String unitaryValue) {
        this.unitaryValue = unitaryValue;
    }

    @Override
    public String toString() {
        return "codigo: " + codeFood + "\nnombre: " + nameFood + "\nDescripcion: " + Description + "\nValor Unitario: " + unitaryValue;
    }

}
