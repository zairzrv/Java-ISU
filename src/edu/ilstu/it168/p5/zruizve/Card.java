/*
 * Created on: Nov 4, 2025
 *
 * ULID: zruizve
 * Class: IT 168 
 */
package edu.ilstu.it168.p5.zruizve;

/**
 * <Represents a card on the board>
 *
 * @author Zair Ruiz Velazquez;
 *
 */
public class Card
{
	private String letter;
	private boolean matched;

	/**
	 * initializes instance variables and sets matched to false
	 * 
	 * @param initLetter sets initial letter for Card
	 */
	public Card(String initLetter)
	{
		letter = initLetter;
		matched = false;
	}

	/**
	 * @return the matched boolean value
	 */
	public boolean getMatched()
	{
		return matched;
	}

	/**
	 * setter for Car matched variable
	 * 
	 * @param match the match to set
	 */
	public void setMatched(boolean matched)
	{
		this.matched = matched;
	}

	/**
	 * getter for the Card letter
	 * 
	 * @return the letter
	 */
	public String getLetter()
	{
		return letter;
	}

}
