package practice;

public class Compare_String {

	    public static void main(String[] args) {
	        String s1 = "education";
	        String s2 = "eduction";

	        // Remove special characters (keep only letters)
	        s1 = s1.replaceAll("[^a-zA-Z]", "");
	        s2 = s2.replaceAll("[^a-zA-Z]", "");

	        // Compare strings
	        if (s1.equals(s2)) {
	            System.out.println("Strings are equal");
	        } else {
	            System.out.println("Strings are NOT equal");
	        }
	    }
	}


