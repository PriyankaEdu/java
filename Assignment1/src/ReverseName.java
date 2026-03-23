/*
 * Write a program that takes a full name string (hardcoded): String fullName = "  alice marie johnson  ";
Trim whitespace, then capitalize the first letter of each word (use a combination of substring, toUpperCase, and concatenation).
Extract and print: first name, middle name, last name separately using indexOf and substring.
Count how many vowels (a,e,i,o,u — both upper and lower case) are in the cleaned name.
Reverse the string character by character using a loop and string concatenation.

Hint: Use toLowerCase() first before vowel counting so you only need to check lowercase vowels.
Expected Output (sample):
Cleaned: Alice Marie Johnson
First: Alice  Middle: Marie  Last: Johnson
Vowel count: 8
Reversed: nosnhoJ eiraM ecilA

 */

public class ReverseName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fullName = "  alice marie johnson  ";
		String name = fullName.trim();
		String nameWithCapitals = name.substring(0, 1).toUpperCase().concat(name.substring(1, 6))
				.concat(name.substring(6, 7).toUpperCase().concat(name.substring(7, 12))
						.concat(name.substring(12, 13).toUpperCase()).concat(name.substring(13)));
		System.out.println(fullName);
		System.out.println(name);
		System.out.println(nameWithCapitals);
		String firstName = nameWithCapitals.substring(0, nameWithCapitals.indexOf(" "));

		String middleName = nameWithCapitals.substring(nameWithCapitals.indexOf("M"), 12);
		String lastName = nameWithCapitals.substring(nameWithCapitals.indexOf("J"));

		System.out.println("First: " + firstName + " Middle: " + middleName + " Last: " + lastName);
		
		int vowelCount = 0;
		for(int i = 0; i<nameWithCapitals.length();i++) {
			if(nameWithCapitals.charAt(i)=='a'||nameWithCapitals.charAt(i)=='A') {
				vowelCount++;
			}else if(nameWithCapitals.charAt(i)=='e'||nameWithCapitals.charAt(i)=='E') {
				vowelCount++;
			}else if(nameWithCapitals.charAt(i)=='i'||nameWithCapitals.charAt(i)=='I') {
				vowelCount++;
			}else if(nameWithCapitals.charAt(i)=='o'||nameWithCapitals.charAt(i)=='O') {
				vowelCount++;
			}else if(nameWithCapitals.charAt(i)=='u'||nameWithCapitals.charAt(i)=='U') {
				vowelCount++;
			}
			
		}
		
		System.out.println(vowelCount);
		
		String reverseName = "";
		
		for(int i=nameWithCapitals.length()-1; i>=0; i--) {
			char letter = nameWithCapitals.charAt(i);
			//System.out.print(letter);
			reverseName = reverseName + letter;
			
		}
		
		System.out.println(reverseName);
		
	}

}
