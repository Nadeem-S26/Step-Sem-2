public class CalculateDiscount {
public static void main (String[] args ){
double fee = 125000;
double discount_percent = 10;
double discount_amount = fee * (discount_percent/100);
double discount_fee = fee - discount_amount;
System.out.println("The discount amount is INR " + discount_amount + " and the final discounted fee is INR is " + discount_fee );
}
}
