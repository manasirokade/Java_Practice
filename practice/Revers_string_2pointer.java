package practice;

public class Revers_string_2pointer {
	public static void main(String []args) {
		
		System.out.println(reverseStringTwoPointer("madam"));
		
	}
public static  String reverseStringTwoPointer(String str) {
	int left=0;
	int right=str.length ()-1;
	
	char strs[]=str.toCharArray();
	
	while(left < right) {
		char temp=strs[left];
		strs[left]=strs[right];
		strs[right]=temp;
		
		left++;
		right--;
	   }
	return new String(strs);

   }

}


