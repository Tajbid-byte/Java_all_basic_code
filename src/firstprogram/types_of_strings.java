package firstprogram;

import java.util.Locale;

public class types_of_strings {
    public static void main(String[]args){

        String name="Harry";
        System.out.println(name);
        int length=name.length();
        System.out.println(length);
        String lowercase=name.toLowerCase();
        System.out.println(lowercase);
        String uppercase=name.toUpperCase();
        System.out.println(uppercase);
        String nonTrimmedString = "     Harry     ";
        System.out.println(nonTrimmedString);

        String trimmedString = nonTrimmedString.trim();
        System.out.println(trimmedString);

        System.out.println(name.substring(1));
        System.out.println(name.substring(1,5));

        System.out.println(name.replace('r', 'p'));
        System.out.println(name.replace("r", "ier"));

        System.out.println(name.startsWith("Har"));
        System.out.println(name.endsWith("dd"));

        System.out.println(name.charAt(4));

        System.out.println(name.equals("Harry"));
        System.out.println(name.equalsIgnoreCase("HarRY"));

        System.out.println("I am escape sequence\tdouble quote");


    }
}
