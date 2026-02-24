import java.util.Scanner;
public class AreaofTriangle {
public static void main (String[] args){
Scanner input = new Scanner(System.in);
System.out.print("Enter the base of the triangle : ");
double base = input.nextDouble();
System.out.print(" Enter the height : ");
double height = input.nextDouble();
double Area = (1.0/2.0)*(base * height);
System.out.println("Area of the triangle is " + Area + " for base "+ base + " and height " + height ); 
}
}