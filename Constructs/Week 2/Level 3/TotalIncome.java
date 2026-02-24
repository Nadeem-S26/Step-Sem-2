import java.util.Scanner;
public class TotalIncome{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the Salary : ");
double salary = input.nextDouble();
System.out.print("Enter the bouns  : ");
double bouns = input.nextDouble();
double totalIncome = salary + bouns ;
System.out.println("The Salary is INR " + salary + " and Bouns is INR " + bouns +".Hence Total income is INR " + totalIncome );
}
}