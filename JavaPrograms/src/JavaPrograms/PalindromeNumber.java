package JavaPrograms;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int org_Num=num;
		int rev=0;
		
		while(num!=0) {
			
			rev=rev*10+num%10;
			num=num/10;
		}
		
		if(org_Num==rev) {
			System.out.println("Entered number is pallindrome");
			
		}else {
			System.out.println("Entered number is not pallindrome");
		}



	}

}
