/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package greatestnumber;

/**
 *
 * @author admin
 */
public class GreatestNumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int first = 30;
    int second =78;
    int third = 90;
    
    int greatest = Math.max(first, Math.max(second, third));
    
    System.out.println("The greatest number is:" + greatest);
    }
    
}
