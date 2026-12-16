package Exercise2;

public class VariableValues {
	 public static void main(String[] args) {

	        byte byteVar = 10;
	        short shortVar = 100;
	        int intVar = 1000;
	        long longVar = 10000L;
	        float floatVar = 10.5f;
	        double doubleVar = 20.5;
	        char charVar = 'A';
	        boolean booleanVar = true;

	        System.out.println("Original Values:");

	        System.out.println(byteVar);
	        System.out.println(shortVar);
	        System.out.println(intVar);
	        System.out.println(longVar);
	        System.out.println(floatVar);
	        System.out.println(doubleVar);
	        System.out.println(charVar);
	        System.out.println(booleanVar);

	        byteVar = 20;
	        shortVar = 200;
	        intVar = 2000;
	        longVar = 20000L;
	        floatVar = 15.5f;
	        doubleVar = 30.5;
	        charVar = 'B';
	        booleanVar = false;

	        System.out.println("\nUpdated Values:");

	        System.out.println(byteVar);
	        System.out.println(shortVar);
	        System.out.println(intVar);
	        System.out.println(longVar);
	        System.out.println(floatVar);
	        System.out.println(doubleVar);
	        System.out.println(charVar);
	        System.out.println(booleanVar);
	    }
}
