class palindromeString
{
	public static void main(String[] args)
	{

		String word = "Radar", reverseWord = "";
    
		// Find the length of the given string
		int strLength = word.length();

		// Store the word reversely
		for (int i = (strLength - 1); i >=0; i--)
		{
			reverseWord = reverseWord + word.charAt(i);
		}

		// Convert the word in to lower case and compare the word and reverse of the word
		if (word.toLowerCase().equals(reverseWord.toLowerCase()))
		{
			System.out.println(word + " is a Palindrome String.");
		}
		else
		{
			System.out.println(word + " is not a Palindrome String.");
		}
	}
}