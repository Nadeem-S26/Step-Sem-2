import java.util.Scanner;
public class IntOperation {
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter value a : ");
int a = input.nextInt();
System.out.print("Enter value b : ");
int b = input.nextInt();
System.out.print("Enter value c : ");
int c = input.nextInt();
input.close();
int Operation_1 = a + b * c ;
int Operation_2 = a * b + c ;
int Operation_3 = c + a / b ;
int Operation_4 = a % b + c ;
System.out.println( "The result of Int Operations are " + Operation_1 + "," + Operation_2 + "," + Operation_3 + " and " + Operation_4 ); 
}
}