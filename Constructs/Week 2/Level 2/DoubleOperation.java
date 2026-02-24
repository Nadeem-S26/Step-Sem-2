import java.util.Scanner;
public class DoubleOperation {
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter value a : ");
double a = input.nextDouble();
System.out.print("Enter value b : ");
double b = input.nextDouble();
System.out.print("Enter value c : ");
double c = input.nextDouble();
input.close();
double Operation_1 = a + b * c ;
double Operation_2 = a * b + c ;
double Operation_3 = c + a / b ;
double Operation_4 = a % b + c ;
System.out.println( "The result of Double Operations are " + Operation_1 + "," + Operation_2 + "," + Operation_3 + " and " + Operation_4 ); 
}
}