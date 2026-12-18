package Exercise3;

public class MileKmConverter {
  public static void main(String[] args) {

        double mileToKm = 1.609344;

        double miles = 10;
        double kilometers = miles * mileToKm;

        System.out.println(miles + " miles is " + kilometers + " kilometers");

        double km = 10;
        double convertedMiles = km / mileToKm;

        System.out.println(km + " kilometers is " + convertedMiles + " miles");
    }

}
