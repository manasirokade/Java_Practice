package practice;

public class Palindrom_ign_Special_Char {
	public static void main(String []args) {
		
		String s ="madam";				
		s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
				
		 String reverse  = "";
				
		 for (int i = s.length() - 1; i >= 0; i--) {
	   reverse = reverse  + s.charAt(i);
	 }
				
	 if (s.equals(reverse )) {
	   System.out.println("Palindrome");
	   }
		 else {
			   System.out.println("Not Palindrome");
	         }
				
	}		
		
	}
	


