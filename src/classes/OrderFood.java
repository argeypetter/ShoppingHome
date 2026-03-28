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
public class OrderFood implements Serializable{
    private Integer orderCode;
    private String name, address, phone, status,amount,fullValue;
    private Food food;
    private String confirmationDateAndTime, deliveryDateAndTime;

    public OrderFood(Integer orderCode, String name, String address, String phone, String status, String amount, String fullValue, Food food, String confirmationDateAndTime, String deliveryDateAndTime) {
        this.orderCode = orderCode;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.status = status;
        this.amount = amount;
        this.fullValue = fullValue;
        this.food = food;
        this.confirmationDateAndTime = confirmationDateAndTime;
        this.deliveryDateAndTime = deliveryDateAndTime;
    }

    public Integer getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(Integer orderCode) {
        this.orderCode = orderCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getFullValue() {
        return fullValue;
    }

    public void setFullValue(String fullValue) {
        this.fullValue = fullValue;
    }

    public Food getFood() {
        return food;
    }

    public void setFood(Food food) {
        this.food = food;
    }

    public String getConfirmationDateAndTime() {
        return confirmationDateAndTime;
    }

    public void setConfirmationDateAndTime(String confirmationDateAndTime) {
        this.confirmationDateAndTime = confirmationDateAndTime;
    }

    public String getDeliveryDateAndTime() {
        return deliveryDateAndTime;
    }

    public void setDeliveryDateAndTime(String deliveryDateAndTime) {
        this.deliveryDateAndTime = deliveryDateAndTime;
    }


    @Override
    public String toString() {
        return "Codigo del pedido: " + orderCode + "\nNombre del clente: " + name + "\nDireccion: " + address + "\nCelular: " + phone + "\nEstado: " + status + "\nCantidad: " + amount + "\nValor Total: " + fullValue + "\nCodigo de Alimento: " + food.getCodeFood() +"\nNombre del Alimento: " +food.getNameFood() + "\nFecha y hora de Confirmacion: " + confirmationDateAndTime + "\nFecha y hora de la entrega: " + deliveryDateAndTime;
    }
    
    
    
}
