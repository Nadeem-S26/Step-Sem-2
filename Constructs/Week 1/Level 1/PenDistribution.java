public class PenDistribution {
public static void main (String[] args){
int TotalPens = 14 ;
int Students = 3;
int Pens_per_student = TotalPens / Students;
int remaining_pen = TotalPens % Students;
System.out.println("The Pen Per Student is " + Pens_per_student + " and the remaining pen not distributed is " + remaining_pen);
}
}