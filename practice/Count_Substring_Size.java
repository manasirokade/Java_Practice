package practice;

public class Count_Substring_Size {
	
	    public static void main(String[] args) {
	        String s = "abcabcbb";
	        int k = 3;

	        int count = 0;

	        for (int i = 0; i <= s.length() - k; i++) {
	            String sub = s.substring(i, i + k);
	            System.out.println(sub); // optional: to see substrings
	            count++;
	        }

	        System.out.println("Count = " + count);
	    }
	}


