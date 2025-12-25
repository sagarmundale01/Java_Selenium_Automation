package practicejava;

public class StringsHandling {

	
	
	public static void main(String[] args) {
		
		String str = "Payment $100 paid";
		
		
		// Character at index 8
		char strCharAt= str.charAt(8);
		System.out.println("Character at index 8: " + strCharAt);
		
		// Index of substring "$"
		int indexOfDollar = str.indexOf("$");
		System.out.println("Index of '$': " + indexOfDollar);
		
		// Trim whitespace
		String trimmedStr = str.trim();
		System.out.println("Trimmed String: '" + trimmedStr + "'");
		
		// Convert to uppercase
		String upperStr = trimmedStr.toUpperCase();
		System.out.println("Uppercase String: '" + upperStr + "'");
		
		// Replace substring
		String replacedStr = upperStr.replace("WORLD", "JAVA");
		System.out.println("Replaced String: '" + replacedStr + "'");
		
		// Substring
		String subStr = replacedStr.substring(6, 10);
		System.out.println("Substring: '" + subStr + "'");
		
		// Length of string
		int length = replacedStr.length();
		System.out.println("Length of String: " + length);
	}
}
