public class EarthVolume {
public static void main (String[] args){
double radius_kms = 6378 ;
double volume_kms = (4.0/3.0)* Math.PI * Math.pow(radius_kms,3);
double radius_miles = radius_kms /1.6;
double volume_miles = (4.0/3.0)* Math.PI * Math.pow(radius_miles,3);
System.out.println("The volume of earth in cubic kilometers is " + volume_kms + " and cubic miles is " + volume_miles );
}
}