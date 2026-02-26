import java.util.Scanner;
public class NaturalNumberSumFor {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a natural number : ");
		int naturalNumber = input.nextInt();
		input.close();
		int sumFormula;
		int sumFor = 0;
		if (naturalNumber >= 1) {
			sumFormula = naturalNumber * (naturalNumber + 1) / 2 ;  
			for (int i = 1 ; i <= naturalNumber ; i++){
				sumFor += i;
			}
		boolean compare = sumFormula == sumFor;
		System.out.println("Sum of natural number using formula : " + sumFormula);
			System.out.println("Sum of natural number using while loop : " + sumFor);
			System.out.println("Are both answers equal? " + compare );
		} else {
			System.out.print("The number " + naturalNumber + " is not a natural number");
		}
	}
}	