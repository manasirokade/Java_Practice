package practice;

import java.util.Arrays;
public class Comp_Str_After_Sorting {
	
	    public static void main(String[] args) {
	        String s1 = "education";
	        String s2 = "eduction";

	        char[] a1 = s1.toCharArray();
	        char[] a2 = s2.toCharArray();

	        Arrays.sort(a1);
	        Arrays.sort(a2);

	        if (Arrays.equals(a1, a2)) {
	            System.out.println("Strings have same characters");
	        } else {
	            System.out.println("Strings do NOT have same characters");
	        }
	    }
	}


