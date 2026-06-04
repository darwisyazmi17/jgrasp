/*Nornashran bin Norhellme,F5P1,MS2512106716,070226050259
Muhammad Darwisy bin Noorazmi,F6P1,MS2512106152,070217050185*/

import java.util.Scanner;
class F5P1_Nashran_F6P1_Darwisy{
   public static void main(String[] args){
      Scanner compete = new Scanner(System.in);
      //declare variable
      char Customer_code;
      int units,Total_charge;
      int numCustomerR,numCustomerC,numCustomerI;
      //initialise variables
      numCustomerR=0;
      numCustomerC=0;
      numCustomerI=0;
      int TotalchargeR,TotalchargeC,TotalchargeI;
      TotalchargeR=0;
      TotalchargeC=0;
      TotalchargeI=0;
      int TotalCollection;
      System.out.print("Enter customer that is either R,C,I,X: ");//promptuser
      Customer_code=compete.next().charAt(0);//inputstatement
      //loop
      while((Customer_code != 'X') && (Customer_code != 'x')){
            if((Customer_code == 'R')||(Customer_code == 'r')){
            System.out.println("Enter number of units: ");
            units=compete.nextInt();
            if(units <= 100 ){
               Total_charge= units * 10;
               TotalchargeR = TotalchargeR + Total_charge;
               numCustomerR = numCustomerR + 1;
            }if(units > 100){
               Total_charge= 1000 + (units-100)*15;
               TotalchargeR = TotalchargeR + Total_charge;
               numCustomerR = numCustomerR + 1;
               }
          }else if((Customer_code == 'C')||(Customer_code == 'c')){
            System.out.println("Enter number of units: ");
            units=compete.nextInt();
            if(units <= 200 ){
               Total_charge= units * 20;
               TotalchargeC = TotalchargeC + Total_charge;
               numCustomerC = numCustomerC + 1;
            }if(units > 200){
               Total_charge= 4000 + (units-200)*25;
               TotalchargeC = TotalchargeC + Total_charge;
               numCustomerC = numCustomerC + 1;
               }
           }else if((Customer_code == 'I')||(Customer_code == 'i')){
               System.out.println("Enter number of units: ");
               units=compete.nextInt();
              if(units <= 300 ){
               Total_charge= units * 30;
               TotalchargeI = TotalchargeI + Total_charge;
               numCustomerI = numCustomerI + 1;
            }if(units>300){
               Total_charge= 9000 + (units-300)*35;
               TotalchargeI = TotalchargeI + Total_charge;
            }
            }
            else{
               System.out.println("WRONG CODE ENTERED!!");
               
         }
         System.out.print("Enter customer code: ");//promptuser
         Customer_code=compete.next().charAt(0);//inputstatement

        }//endif
            TotalCollection = TotalchargeI + TotalchargeC + TotalchargeR;
            System.out.println("Number of Residential Customers is: " + numCustomerR);
            System.out.println("Number of Commercial Customers is: " + numCustomerC);
            System.out.println("Number of Industrial Customers is: " + numCustomerI);  
            System.out.println("Total charge for code R/r is: " + TotalchargeR + " cents" );
            System.out.println("Total charge for code C/c is: " + TotalchargeC + " cents" );
            System.out.println("Total charge for code I/i is: " + TotalchargeI + " cents" );
            System.out.println("The Total Collection for all category is: " + TotalCollection + " cents" );
            
          }
      }

           
            
 