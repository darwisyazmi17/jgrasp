import java.util.Scanner;
class Even_or_Odd2
{
   public static void main(String[] args)
   {
      int num, count = 1;
      Scanner sc = new Scanner(System.in);
      
            
      while(count<=10)
      {
         System.out.print("Enter number "+count+" : ");
         num = sc.nextInt();
         
         if(num%2 == 0)
            System.out.println("Even");
         else
            System.out.println("Odd");
         count = count+1;
         }}}   

      