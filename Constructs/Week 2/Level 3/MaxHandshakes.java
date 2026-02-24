import java.util.Scanner;
public class MaxHandshakes{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the Maximum No of Students : ");
double numberOfstudents = input.nextDouble();
double max_handshakes = ( numberOfstudents * ( numberOfstudents - 1.0 )) / 2.0;
System.out.println("The number of possible handshakes is " + max_handshakes + " for the number of students " + numberOfstudents );
}
}

