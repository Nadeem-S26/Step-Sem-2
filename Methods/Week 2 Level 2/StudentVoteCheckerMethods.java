import java.util.Scanner;
public class StudentVoteCheckerMethods{
	public boolean canStudentVote(int age){
		if(age<0){
			return false;
		}
		else if (age>=18){
			return true;
		}
		else
		{
			return false;
		}
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int[] age=new int[10];
		StudentVoteCheckerMethods checker=new StudentVoteCheckerMethods();
		for(int i=0;i<10;i++)
		{
			System.out.println("Enter the age ");
			age[i]=sc.nextInt();
			boolean canVote=checker.canStudentVote(age[i]);
				if(canVote){
				System.out.println("The Student "+(i+1)+" can vote");}
				else
				{
					System.out.println("The Student "+(i+1)+" cannot vote");
				}
		}
		sc.close();
	}
}