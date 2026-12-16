package Exercise2;

public class DeclareVariables {
  public static void main(String[] args) {

	        byte byteVar = 100;
	        short shortVar = 1000;
	        int intVar = 100000;
	        long longVar = 1000000L;
	        float floatVar = 10.5f;
	        double doubleVar = 20.99;
	        char charVar = 'A';
	        boolean booleanVar = true;

	        System.out.println("BYTE: " + byteVar);
	        System.out.println("Range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);

	        System.out.println("SHORT: " + shortVar);
	        System.out.println("Range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);

	        System.out.println("INT: " + intVar);
	        System.out.println("Range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);

	        System.out.println("LONG: " + longVar);
	        System.out.println("Range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);

	        System.out.println("FLOAT: " + floatVar);
	        System.out.println("Range: " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);

	        System.out.println("DOUBLE: " + doubleVar);
	        System.out.println("Range: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);

	        System.out.println("CHAR: " + charVar);
	        System.out.println("Range: " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);

	        System.out.println("BOOLEAN: " + booleanVar);
	        System.out.println("Range: true or false");
	    }

}
