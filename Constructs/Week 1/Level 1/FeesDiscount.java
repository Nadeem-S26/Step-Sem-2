import java.util.Scanner;
public class FeesDiscount{
public static void main(String[] args){
Scanner input = new Scanner (System.in);
double fee,discount_percent;
System.out.print("Enter the University fee : ");
fee = input.nextDouble();
System.out.print("Enter the discount percent : ");
discount_percent= input.nextDouble();
double discounted_amount = fee * (discount_percent/100.0);
double discounted_fee = fee - discounted_amount;
System.out.println("The discount amount is INR " + discounted_amount + " and the final discounted fee is INR is " + discounted_fee );
}
}