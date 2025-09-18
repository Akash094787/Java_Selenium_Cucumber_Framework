package JavaPrograms;

import java.util.Random;

public class GenerateRandomNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Random rand = new Random();
		int random_Num = rand.nextInt(1000);
		System.out.println(random_Num);

	}

}
