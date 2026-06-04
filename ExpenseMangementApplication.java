import java.util.Scanner;
class ExpenseMangementApplication
{
   public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      double[] expenses = new double[7];
      
      for(int i=0; i<7; i++){
         System.out.print("Enter Day "+(i+1)+": RM");
         expenses[i]= sc.nextDouble();}
         
      double highExpense = expenses[0];
      double lowExpense = expenses[0];
      int highDay = 1;
      int lowDay = 1;
      
      for(int i=1; i<7; i++){
         if(expenses[i]>highExpense){
            highExpense=expenses[i];
            highDay = i+1;}
         if(expenses[i]<lowExpense){
            lowExpense=expenses[i];
            lowDay = i+1;}
      }
      System.out.println("Day with highest expenditure: "+highDay);
      System.out.println("Highest expenditure: RM"+highExpense);
      System.out.println("Day with lowest expenditure: "+lowDay);
      System.out.println("Lowest expenditure: RM"+lowExpense);
      }}

      
      

      