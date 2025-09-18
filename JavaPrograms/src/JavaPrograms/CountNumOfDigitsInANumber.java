package JavaPrograms;

public class CountNumOfDigitsInANumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 123491823;
		int count = 0;
		
		while(num>0) {
			
			num=num/10;
			count++;
			
		}
		System.out.println(count);

	}

}
