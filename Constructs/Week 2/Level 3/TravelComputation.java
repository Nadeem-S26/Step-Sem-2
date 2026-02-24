import java.util.Scanner;
public class TravelComputation {
public static void main(String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter Name : ");
String name = input.nextLine();
System.out.print("Enter from City : ");
String fromCity = input.nextLine();
System.out.print("Enter via City : ");
String viaCity = input.nextLine();
System.out.print("Enter to City : ");
String toCity = input.nextLine();
System.out.print("Enter the Distance from City to via City in miles : ");
double distance_fromTovia = input.nextDouble();
System.out.print("Enter the Distance fom via city to Final city : ");
double distance_viaToFinalCity = input.nextDouble();
System.out.print("Enter the Time taken in minutes : ");
double timeTaken = input.nextDouble();
input.close();
double totalDistance = ( distance_fromTovia + distance_viaToFinalCity ) * 1.6 ;
System.out.println("The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity + " via " + viaCity + " is " + totalDistance + " km and the Total Time taken is " +  timeTaken + " minutes ");
}
}