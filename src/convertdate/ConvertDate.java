/*Contributor 07/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package convertdate;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ConvertDate {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String date = JOptionPane.showInputDialog ("Input a date in the format DDMMYY");
			int day = Integer.parseInt(date.substring(0,2));
			int month = Integer.parseInt(date.substring(2,4));
			int year = Integer.parseInt(date.substring(4));
         String newDate = year + "/" + month + "/" + day;
      
         System.out.println ("The new date format is " + newDate);
    }
    
}
