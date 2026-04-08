/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculatordemo;

/**
 *
 * @author Student
 */
import javax.swing.JOptionPane;
public class CalculatorDemo 
{
     public static void main(String[] args) 
    {
      String Firststring, Secondstring;
      double sum,first,second;
      
      Firststring = JOptionPane.showInputDialog(null, "Enter first number");
      Secondstring = JOptionPane.showInputDialog(null, "Enter second number");
      
      first = Double.parseDouble(Firststring);
      second = Double.parseDouble(Secondstring);
      sum = first + second;
      
      JOptionPane.showMessageDialog(null, "The sum of two number is: "+ sum);
    }
}
 