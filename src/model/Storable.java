/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;
import java.io.IOException;
import java.util.List;
/**
 *
 * @author Core2Duo
 */
public interface Storable<S,T> {
    public void delete(T value) throws IOException;

    public S getAll() throws IOException, ClassNotFoundException;

    public void register(T value) throws IOException;

    public void update(T value) throws IOException;
}
