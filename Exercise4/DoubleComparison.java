package Exercise4;

public class DoubleComparison {
public static void main(String[] args) {

        double first = 25.5;
        double second = 18.5;

        if (first > second) {
            System.out.println("Double value " + first + " is larger than " + second + ".");
        } else if (second > first) {
            System.out.println("Double value " + second + " is larger than " + first + ".");
        } else {
            System.out.println("Both double values are equal.");
        }
    }
}
