package practicejava;

public class StringContainsVowels {

	public static void main(String[] args) {
		
		System.out.println(stringContainsVowels("Hello")); // true
		System.out.println(stringContainsVowels("Sky"));   // false
		System.out.println(stringContainsVowels("AEIOU")); // true
				
	}
	
	public static boolean stringContainsVowels(String input) {
		
		return input.toLowerCase().matches(".*[aeiou].*");
	}
	
}
