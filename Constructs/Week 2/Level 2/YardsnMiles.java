import java.util.Scanner;
public class YardsnMiles {
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the Distance in feets : ");
double feet = input.nextDouble();
input.close();
double Yards = feet / 3.0 ;
double miles = Yards / 1760.0 ;
System.out.println("The Distance in Feet " + feet + " while in Yards is " + Yards + " and miles is " + miles );
}
}