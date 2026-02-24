import java.util.Scanner;
public class lengthofsides {
public static void main (String[] args ){
Scanner input = new Scanner (System.in);
System.out.print("Enter the Perimeter of the square : " );
double Perimeter = input.nextDouble();
double sides = Perimeter/4.0;
System.out.println("The length of the side is " + sides + " whose perimeter is " + Perimeter);
}
}