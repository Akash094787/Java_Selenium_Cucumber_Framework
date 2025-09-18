package JavaPrograms;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		
		int a=10, b=20;
		
		/*
		int temp=a; // temp =20
		a=b;	//a=20
		b=temp;
		
		System.out.println(a+" "+b);
		*/
		
		/*
		//2nd way without using third variable
		
		a=a+b;	//a=30
		b=a-b;	//b=30-20=10
		a=a-b;	//a=30-10=20
		
		System.out.println(a+" "+b);
		*/
		
		b=a+b-(a=b);	//10+20-(a=20)
						//b=30-20=10
		
		System.out.println(a+" "+b);



	}

}
