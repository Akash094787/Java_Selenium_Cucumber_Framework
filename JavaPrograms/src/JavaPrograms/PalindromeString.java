package JavaPrograms;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.next();
		String org_Str=str;
		String rev="";
		
		for(int i=str.length()-1;i>=0;i--) {			
			rev=rev+str.charAt(i);		
		}
		
		if(org_Str.equals(rev)) {
			
			System.out.println("Entered String is Palindrome");
			
		}else {
			System.out.println("Entered String is not a palindrome");
		}
	}
}
