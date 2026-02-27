/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.procedeureprogramming;

import javax.swing.JOptionPane;
/**
 *
 * @author lab_services_student
 */
public class ProcedeureProgramming {

    public static void main(String[] args) {
        
        /* procedures are also know as functions/methods
         sequence of excuetions in a program. Order in
         important, the way in which every programmers structures
        their programs determined the result */
      int iOne = Integer.parseInt(JOptionPane.showInputDialog(null,"please enter Value one", "Value One Entry", JOptionPane.QUESTION_MESSAGE ));
      int iTwo= Integer.parseInt(JOptionPane.showInputDialog(null,"please enter Value two", "Value Two Entry", JOptionPane.QUESTION_MESSAGE ));
      addition( iOne,iTwo);
    }
    
    // end of main metthod
    
    
    /* to create a method it must be created outside the main method and
    thereafter called into the main to excute
    */
    
    // create  addition method
    public static void addition(int valOne, int valTwo) {
    int result = valOne + valTwo;
    // Display
        System.out.println("Addition: " + result);
}
    
    
}
