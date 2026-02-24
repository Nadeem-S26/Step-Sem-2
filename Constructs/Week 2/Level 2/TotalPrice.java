import java.util.Scanner;   
class TotalPrice{
public static void main (String[]args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the Price per unit of the product : " );
double unitPrice = input.nextDouble() ;
System.out.print("Enter the Quantity : ");
double Quantity = input.nextDouble();
input.close();
double Totalprice = unitPrice * Quantity;
System.out.println("The Total Purchase price is INR : "+ Totalprice +" if the quantity " + Quantity + " and unit price is INR : " + unitPrice );
}
}