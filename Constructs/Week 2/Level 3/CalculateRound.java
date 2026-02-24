import java.util.Scanner;
public class CalculateRound{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter side 1 of the Triangle : ");
double side_1 = input.nextDouble();
System.out.print("Enter side 2 of the Triangle : ");
double side_2 = input.nextDouble();
System.out.print("Enter side 3 of the Triangle : ");
double side_3 = input.nextDouble();
input.close();
double distance = 5000.0 ;
double perimeter = side_1 + side_2 + side_3;
double rounds = distance / perimeter ;
System.out.println("The total number of rounds the athlete will run is " + rounds + " to complete 5km");
}
}