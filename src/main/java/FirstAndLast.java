//(c) A+ Computer Science
//www.apluscompsci.com

//Name - Ashton Jays
//Date - 2/23/26
//Class - CSI
//Lab  -

import static java.lang.System.*;

public class FirstAndLast
{
	private String word;

	public FirstAndLast(String s)
	{
		word = s;
	}

	public void setString()
	{
		word = test;
	}

	public String getFirst()
	{
		System.out.print("word :: " + word +"\n");
		String first = word.substring(0, 1);
		return first;
	}
	
	public char getLast()
	{
		char last = word.charAt(word.length() - 1);
		return last;
	}

 	public String toString()
 	{
 		String output= word;
 		return output;
	}
}