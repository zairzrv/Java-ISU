/*
 * Created on: Nov 4, 2025
 *
 * ULID: zruizve
 * Class: IT 168 
 */
package edu.ilstu.it168.p5.zruizve;

import java.util.Scanner;

/**
 * <Contains main method and static helper methods>
 *
 * @author Zair Ruiz Velazquez;
 *
 */
public class MemoryMatch
{
	public static void main(String[] args)
	{
		/*
		 * 
		 * 
		 * TOTAL SCORE USE???
		 * 
		 * 
		 * 
		 */
		Scanner ky = new Scanner(System.in);
		System.out.println("===MEMORY MATCH===");

		// prompts user for number of players which sets the playerArray size
		int numberOfPlayers = 0;
		System.out.print("Enter number of players (2-6): ");
		numberOfPlayers = ky.nextInt();
		getValidPlayerCount(ky, numberOfPlayers);

		// playerArray initialized
		Player[] playerArray = new Player[numberOfPlayers];

		// prompts user for each players names respectively storing them in the
		// appropriate playerArray index
		String player = "";
		for (int i = 1; i <= numberOfPlayers; i++)
		{
			System.out.print("Enter name for player " + i + ": ");
			player = ky.next();

			playerArray[i - 1] = new Player(player);
		}

		// prompts user for number of cards which is taken by the Game class
		int numberOfCards = 0;
		System.out.print("Enter number of cards (even number, 4-20): ");
		numberOfCards = ky.nextInt();
		getValidCardCount(ky, numberOfCards);

		// the game is setup and ready to play
		Game game = new Game(playerArray, numberOfCards);

		// allows user to play the game
		game.play(ky);

		ky.close();
	}

	/**
	 * checks to see that user input for number of players is within the valid range
	 * of 2-6
	 * 
	 * @param ky              takes Scanner object for reprompting purposes
	 * @param numberOfPlayers takes numberOfPlayers for input validation
	 */
	public static void getValidPlayerCount(Scanner ky, int numberOfPlayers)
	{
		while (numberOfPlayers < 2 || numberOfPlayers > 6)
		{
			System.out.print("Number must be between 2 and 6.");
			System.out.print("Enter number of players (2-6): ");
			numberOfPlayers = ky.nextInt();
		}
	}

	/**
	 * checks to see that user input for number of cards is within the valid range
	 * of 4-20 as well as an even number
	 * 
	 * @param ky            takes Scanner object for reprompting purposes
	 * @param numberOfCards takes numberOfCards for input validation
	 */
	public static void getValidCardCount(Scanner ky, int numberOfCards)
	{
		while (numberOfCards < 4 || numberOfCards > 20)
		{
			System.out.println("Invalid range. Please enter a number between 4 and 20.");
			System.out.print("Enter number of cards (even number, 4-20): ");
			numberOfCards = ky.nextInt();
		}
		while (!(numberOfCards % 2 == 0))
		{
			System.out.println("Invalid range. The number of cards must be EVEN.");
			System.out.print("Enter number of cardplayerArrays (even number, 4-20): ");
			numberOfCards = ky.nextInt();
		}
	}

}
