/*
 * Created on: Nov 4, 2025
 *
 * ULID: zruizve
 * Class: IT 168 
 */
package edu.ilstu.it168.p5.zruizve;

/**
 * <Represents a player in the game>
 *
 * @author Zair Ruiz Velazquez;
 *
 */
public class Player
{
	private String playerName;
	private int score;
	private static int numberOfPlayers;

	/**
	 * initializes instance variables and increments instance variable
	 * numberOfPlayers
	 * 
	 * @param initPlayerName sets initial playerName for Player
	 */
	public Player(String initPlayerName)
	{
		playerName = initPlayerName;
		score = 0;
		numberOfPlayers++;
	}

	/**
	 * getter for playerName
	 * 
	 * @return the playerName
	 */
	public String getPlayerName()
	{
		return playerName;
	}

	/**
	 * getter for Player score
	 * 
	 * @return the score
	 */
	public int getScore()
	{
		return score;
	}

	/**
	 * method that increments Player score by 1
	 */
	public void addPoint()
	{
		score++;
	}

	/**
	 * method that returns the number of total Player objects created
	 * 
	 * @return numberOfPlayers
	 */
	public static int returnPlayerCount()
	{
		return numberOfPlayers;
	}

}
