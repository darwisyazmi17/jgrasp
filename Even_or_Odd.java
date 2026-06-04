import java.util.Scanner;
class Even_or_Odd
{
   public static void main(String[] args)
   {
      int num;
      Scanner sc = new Scanner(System.in);
      
      System.out.print("Enter number: ");
      num = sc.nextInt();
      
      if(num%2 == 0)
         System.out.print("Even number");
      else
         System.out.print("Odd number");
         }}
