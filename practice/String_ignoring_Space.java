package practice;

public class String_ignoring_Space {
	
	    public static void main(String[] args) {
	        String s1 = "education";
	        String s2 = "eduction";

	        // remove spaces
	        s1 = s1.replace(" ", "");
	        s2 = s2.replace(" ", "");

	        // compare strings
	        if (s1.equals(s2)) {
	            System.out.println("Strings are equal");
	        } else {
	            System.out.println("Strings are not equal");
	        }
	    }
	}


