package practice;

import java.util.Arrays;

	public class Check_Permutation {
	
	    public static void main(String[] args) {
	        String s1 = "listen";
	        String s2 = "silent";

	        if (isPermutation(s1, s2)) {
	            System.out.println("Strings are permutations of each other");
	        } else {
	            System.out.println("Strings are NOT permutations of each other");
	        }
	    }

	    static boolean isPermutation(String s1, String s2) {
	        if (s1.length() != s2.length())
	            return false;

	        char[] a1 = s1.toCharArray();
	        char[] a2 = s2.toCharArray();

	        Arrays.sort(a1);
	        Arrays.sort(a2);

	        return Arrays.equals(a1, a2);
	    }
	}


