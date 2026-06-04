import java.util.Scanner;
class CalcTemp
{
   public static void main(String[] args){
      Scanner input = new Scanner(System.in);
      double[] temp = new double[7];
      
      System.out.println("Daily temperature for a week: ");  
      for (int i = 0; i<temp.length; i++){
         System.out.print("Temperature for day "+(i+1)+": ");
         temp[i] = input.nextDouble();}
      
      double highTemp = temp[0];
      double lowTemp = temp[0];
      int highDay = 1;
      int lowDay = 1;
      
      for (int i = 1; i<temp.length; i++){
         if(temp[i]>highTemp){
            highTemp = temp[i];
            highDay = i+1;}
            
         if(temp[i]<lowTemp){
            lowTemp = temp[i];
            lowDay = i+1;}
      }
      
       System.out.println("Highest Temperature (degree Celcius) : " +highTemp+ " (Day " +highDay+ ")");
       System.out.print("Lowest Temperature (degree Celcius) : " +lowTemp+ " (Day " +lowDay+ ")");
       }}


      
      
         
      
