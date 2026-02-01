package practice;


	import java.util.HashMap;
	public class Smallest_Vowel_window {
	
	    public static void main(String[] args) {
	        String s = "abcabcbb";
	        int result = smallestVowelWindow(s);

	        if (result == Integer.MAX_VALUE) {
	            System.out.println("No window contains all vowels");
	        } else {
	            System.out.println("Smallest window length: " + result);
	        }
	    }

	    static int smallestVowelWindow(String s) {
	        HashMap<Character, Integer> map = new HashMap<>();
	        int left = 0, minLen = Integer.MAX_VALUE;

	        for (int right = 0; right < s.length(); right++) {
	            char ch = s.charAt(right);

	            if (isVowel(ch)) {
	                map.put(ch, map.getOrDefault(ch, 0) + 1);
	            }

	            while (map.size() == 5) { // all vowels found
	                minLen = Math.min(minLen, right - left + 1);

	                char leftChar = s.charAt(left);
	                if (isVowel(leftChar)) {
	                    map.put(leftChar, map.get(leftChar) - 1);
	                    if (map.get(leftChar) == 0) {
	                        map.remove(leftChar);
	                    }
	                }
	                left++;
	            }
	        }
	        return minLen;
	    }

	    static boolean isVowel(char c) {
	        return "aeiou".indexOf(c) != -1;
	    }
	}


