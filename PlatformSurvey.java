import java.util.Scanner;
class PlatformSurvey{
public static void main(String[] args){
   Scanner input = new Scanner(System.in);
   int[] subs = new int[5];
   String[] platform = new String[5];
   
   
   for(int i=0; i<5; i++){
      platform[i] = input.next();
      subs[i] = input.nextInt();}
      
   int highSubs = subs[0];
   int lowSubs = subs[0];
   String highPlatform = platform[0];
   String lowPlatform = platform[0];
   
   for(int i=1; i<5; i++){
      if(subs[i]> highSubs){
         highSubs = subs[i];
         highPlatform = platform[i];}
         
      if(subs[i]<lowSubs){
         lowSubs = subs[i];
         lowPlatform = platform[i];}
   }
   System.out.println("The most favourite channel is " +highPlatform+ " with " +highSubs+ " subscribers.");
   System.out.println("The most favourite channel is " +lowPlatform+ " with " +lowSubs+ " subscribers.");
   }}

   

   




      
      
      