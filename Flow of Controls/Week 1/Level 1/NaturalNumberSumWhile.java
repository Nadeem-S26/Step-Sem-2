import java.util.Scanner;
public class NaturalNumberSumWhile{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a natural number : ");
		int number = input.nextInt();
		input.close();
		int sumFormula;
		int sumWhile = 0;
		if (number >= 1){
			sumFormula = number * (number + 1) / 2 ;  
			while (number > 0) {
				sumWhile += number ; 
				number--;
			}
			boolean compare = sumFormula == sumWhile ;
			System.out.println("Sum of natural number using formula : " + sumFormula);
			System.out.println("Sum of natural number using while loop : " + sumWhile);
			System.out.println("Are both answers equal? " + compare );
		} else {
			System.out.print("The number " + number + " is not a natural number");
		}	
	}
}