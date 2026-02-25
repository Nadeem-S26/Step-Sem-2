import java.util.Scanner;
class SumOfNaturalNumbersMethods{
	//methods to calculate using recursion function
	public static int recursion(int number){
		if(number==1)
		{
			return 1;
		}
		return number+recursion(number-1);
	}
	//method to claculate using formula
	public static int FormulaSum(int number){
		return number*(number+1)/2;
	}
	//main method 
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number ");
		int number=sc.nextInt();
		int recursiveReult=recursion(number);
		int formulaResult=FormulaSum(number);
		System.out.println("Sum of Natural Number using formula is "+formulaResult+"\nThe sum of natural numbers using recursion is "+recursiveReult);
		if(recursiveReult==formulaResult)
		{
			System.out.println("Both Of the results are same");
		}
		else
		{
			System.out.println("The results are not same");
		}
		sc.close();
	}
}