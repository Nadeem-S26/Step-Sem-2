import java.util.Scanner;
public class HeightConvert {
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter Height : ");
double height = input.nextDouble();
double totalinches = height / 2.54;
double foot = totalinches / 12;
double inches = totalinches % 12;
System.out.println("Your Height in cm is " + height + " while in feet is " + foot + " and inches is " + inches );
}
}