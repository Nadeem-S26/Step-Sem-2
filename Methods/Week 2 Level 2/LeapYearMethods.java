import java.util.Scanner;
class LeapYearMethods{
	// creating methods to check leapyear
	public static boolean LeapYearChecker(int year){
		return year>=1582 &&(year%400==0 || (year%4==0 && year%100!=0));//using bitwise operator 
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the year");
		int year=sc.nextInt();
		//calling leapyearchecker
		if(LeapYearChecker(year)){
			System.out.println(year+" is a leap year");
		}
		else{
			System.out.println(year+" is not a leap year");
		}
		sc.close();
	}
}		