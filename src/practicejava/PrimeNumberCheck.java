package practicejava;

public class PrimeNumberCheck {

	public static void main(String[] args) {

//		System.out.println(isPrime(11)); // true
//		System.out.println(isPrime(15)); // false
//		System.out.println(isPrime(229)); // true
//		System.out.println(isPrime(111)); // false

	}
	
	public static boolean isPrime(int number) {

		if (number == 0 || number == 1) 
		{
			return false;
		}

		for (int i = 2; i <= number / 2; i++) 
		{
			if (number % i == 0)
			{
				return false;
			}
		}
		return true;
	}

}
