package JavaPrograms;

public class LargestOfThreeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		int a=10, b=20, c=30;

		if(a>b && a>c) {	
			System.out.println("a is largest");	
		}else if(b>a && b>c) {
			System.out.println("b is largest");
		}
		else {
			System.out.println("c is largest");
		}
		*/
		int a=10, b=20, c=30;
		int largest = a>b?a:b;
		largest=c>largest?c:largest;
		
		System.out.println(largest);
		
		

	}

}
