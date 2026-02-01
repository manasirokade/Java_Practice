package practice;

public class Count_Digit {
	
	    public static void main(String[] args) {
	        String str = "education"; 
	        int count = 0;


	        for (int i = 0; i < str.length(); i++) {
	            if (Character.isDigit(str.charAt(i))) {
	                count++;
	            }
	        }

	        System.out.println("Number of digits in the string: " + count);
	    }
	}


