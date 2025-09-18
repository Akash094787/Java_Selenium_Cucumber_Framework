package JavaPrograms;

public class PrimeNumber {

	public static void main(String[] args) {
		// When num>1
		// Devide by 1 and itself
		// 19 --> 1 and 19
		int num=31;
		int count=0;
		if(num>1)
		{
			for(int i=1;i<=num;i++) {
				if(num%i==0)
					count++;	
			}
			if(count==2)
			{
				System.out.println("Its prime number");
			}
			else 
			{
				System.out.println("Its not a prime number");
			}
		}
		else {
			System.out.println("Number is not a prime number");
		}
	}
}
