package practice;


	import java.util.Arrays;
	public class Anagram_Check {
	
	    public static void main(String[] args) {
	        String s1 = "listen";
	        String s2 = "silent";

	        System.out.println(isAnagram(s1, s2));
	    }

	    static boolean isAnagram(String s1, String s2) {
	        // Step 1: convert to lowercase
	        s1 = s1.toLowerCase();
	        s2 = s2.toLowerCase();

	        // Step 2: length check
	        if (s1.length() != s2.length())
	            return false;

	        // Step 3: sort characters
	        char[] a1 = s1.toCharArray();
	        char[] a2 = s2.toCharArray();

	        Arrays.sort(a1);
	        Arrays.sort(a2);

	        // Step 4: compare
	        return Arrays.equals(a1, a2);
	    }
	}


