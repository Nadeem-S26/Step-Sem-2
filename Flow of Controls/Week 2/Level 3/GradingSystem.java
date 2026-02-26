import java.util.Scanner;
public class GradingSystem {
	public static void main(String[] args){
		Scanner input = new Scanner (System.in);
		// Get 3 subject's marks from the user
		System.out.print("Enter physics marks : ");
		double physics = input.nextDouble();
		System.out.print("Enter chemistry marks : ");
		double chemistry = input.nextDouble();
		System.out.print("Enter maths marks : ");
		double maths = input.nextDouble();
		input.close(); 
		double totalMarks = physics + chemistry + maths;
		// Calculate average marks
		double averageMarks = (totalMarks / 300.0) * 100;
		System.out.println("Average Marks : " + averageMarks);
		// Check the marks range and print the appropriate grade & remarks
		if (averageMarks >= 80) {
			System.out.println("Grade : A ,Level 4, above agency-normalized standards");
		} else if (averageMarks >= 70 && averageMarks < 80) {
			System.out.println("Grade : B ,Level 3, at agency-normalized standards");
		} else if (averageMarks >= 60 && averageMarks < 70) {
			System.out.println("Grade : C ,Level 2, below, but approachingagency-normalized standards");
		} else if (averageMarks >= 50 && averageMarks < 60) {
			System.out.println("Grade : D ,Level 1, well below agency-normalized standards");
		} else if (averageMarks >= 40 && averageMarks < 50) {
			System.out.println("Grade : E ,Level 1-, too below agency-normalized standards");
		} else {
			System.out.println("Grade : R ,Remedial standards");
		}
	}
}
		