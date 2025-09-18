package JavaPrograms;

import java.util.Scanner;

public class NumOfEvenOddDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enterr the number");
		int num = sc.nextInt();
		int evenCount=0, oddCount=0;
		
		while(num>0) {
			
			int rem = num%10;
			
			if(rem%2==0) {
				
				evenCount++;
				
			}else
				oddCount++;
			num=num/10;
		}
		
		System.out.println("Total even number count is "+evenCount);
		System.out.println("Total odd number count is "+oddCount);
		

	}

}
