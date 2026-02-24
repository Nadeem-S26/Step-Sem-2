import java.util.Scanner;
public class DivideChocolate{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the number of Chocolates : ");
int numberOfchocolates = input.nextInt();
System.out.print("Enter the number of Children : "); 
int numberOfchildren = input.nextInt();
input.close();
int chocolate_per_children = numberOfchocolates / numberOfchildren;
int remaining_chocolate = numberOfchocolates % numberOfchildren;
System.out.println("The number of chocolates each child gets is " + chocolate_per_children + " and the number of remaining chocolates are " + remaining_chocolate);
}
}