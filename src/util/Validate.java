/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.text.Normalizer;
import java.time.LocalDate;


/**
 *
 * @author Lenovo
 */
public class Validate {
        
    public static boolean validateNumberRange(String text, long low, long high) {
        long number;
        boolean ban;        
        
        ban = text.matches("[0-9]+");  //Expresiones regulares
            
        if (ban == true) {
                
            number = Long.parseLong(text);
            
            ban = (number >= low && number <= high);                
        }
        
        return ban;
    }
    
    public static boolean validateTextLetterEmpty(String text, int min, int max) {
        boolean ban;       
        
        //dat = Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
        
        
        ban = !(text.trim().isEmpty());
        
        if (ban == true) {
            ban = text.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{" + min + "," + max + "}");  //Expresiones regulares
        }
        
        return ban;
    }
    
    public static boolean validateLetterRange(String letter, String range) {
        boolean ban;        
        
        ban = letter.matches("[" + range + "]{1}");  //Expresiones regulares
        
        return ban;
    }
    
    public static boolean validateDate(LocalDate dateOne, LocalDate dateTwo) {
        boolean ban;
        
        ban = dateTwo.isBefore(dateOne);
        
        return ban;
        
    }
    
    public static boolean valiDateEmptyDate(LocalDate date) {
        boolean ban;
        
        ban = date.isEqual(null);
        
        return ban;
    }
}
