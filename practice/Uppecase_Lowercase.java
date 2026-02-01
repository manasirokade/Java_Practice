package practice;

public class Uppecase_Lowercase {
	
	    public static void main(String[] args) {

	        String input = "education";
	        int upper = 0, lower = 0;

	        for (int i = 0; i < input.length(); i++) {
	            char ch = input.charAt(i);

	            if (ch >= 'A' && ch <= 'Z') {
	                upper++;
	            } else if (ch >= 'a' && ch <= 'z') {
	                lower++;
	            }
	        }

	        System.out.println("Uppercase letters: " + upper);
	        System.out.println("Lowercase letters: " + lower);
	    }
	}


