package practice;

public class String_Rotation {
	
	    public static void main(String[] args) {
	        String s1 = "listen";
	        String s2 = "silent";

	        if (areRotations(s1, s2)) {
	            System.out.println("Strings are rotations");
	        } else {
	            System.out.println("Strings are NOT rotations");
	        }
	    }

	    static boolean areRotations(String s1, String s2) {
	        if (s1.length() != s2.length()) {
	            return false;
	        }
	        String temp = s1 + s1;
	        return temp.contains(s2);
	    }
	}


