/* The Volcanological Survey of Indonesia is tasked with investigating, documenting, and issuing warnings 
regarding volcanic activity across the Indonesian region. Develop a complete Java program to assist researchers
 in analyzing the volcanic eruption magnitude data (ranging from 1 to 12 on the Richter scale) for Mount Ruang,
  Sulawesi, over a span of 14 days. The program should:

(a) Prompt the user to enter the volcanic eruption magnitude for 14 days into an array.

(b) Determine and display all volcanic eruption magnitudes from 8.5 and above on the Richter scale and their indexes.

The Java program should declare necessary meaningful variables. */

import java.util.Scanner;
class F6P1_MuhammadDarwisybinNoorazmi
{
   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);
      
      //Declare and create array
      double[] magnitude = new double[14];
      
      //Read the magnitude for 14 days
      for(int i = 0; i < magnitude.length; i++)
      {
         System.out.print("Enter the volcanic eruption magnitude for day " + (i+1) +": ");
         magnitude[i] = sc.nextDouble();
      }
         
      /*Print all volcanic eruption magnitudes from 8.5
       Ritcher scale and above*/
        System.out.println("Volcanic eruption magnitudes from 8.5 Ricther scale and above: ");
        for(int i = 0; i < magnitude.length; i++)
      {
          
         if(magnitude[i] >= 8.5)
         
            //Print indexes
            System.out.println("Index " + i + ": " + magnitude[i]);
      }
   }
}