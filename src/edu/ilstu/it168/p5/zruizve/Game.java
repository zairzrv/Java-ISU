/*
 * Created on: Nov 5, 2025
 *
 * ULID: zruizve
 * Class: IT 168 
 */
package edu.ilstu.it168.p5.zruizve;

import java.util.Random;
import java.util.Scanner;

/**
 * <Controls the main game logic>
 *
 * @author Zair Ruiz Velazquez;
 *
 */
public class Game
{
	private Player[] playerArray;
	private Card[] cardArray;
	private int playerTurn;
	private int playerAttempts;
	private int foundPairs;

	/**
	 * fills Game PlayerArray object with user input PlayerArray. Initializes
	 * instance variables and accepts numberOfCards from user to call setUpCards
	 * method
	 * 
	 * @param playerArray   the playerArray
	 * @param numberOfCards the numberOfCards
	 */
	public Game(Player[] playerArray, int numberOfCards)
	{
		this.playerArray = new Player[playerArray.length];
		for (int i = 0; i < playerArray.length; i++)
		{
			this.playerArray[i] = playerArray[i];
		}
		setupCards(numberOfCards);
		this.playerAttempts = 0;
		this.playerTurn = 0;
		this.foundPairs = 0;
	}

	/**
	 * method which fills instance Card cardArray with specified number of cards,
	 * labeled pairs of two letter A-K (excluding I), randomly shuffled
	 * 
	 * @param numberOfCards takes numberOfCards for array creation use
	 */
	private void setupCards(int numberOfCards)
	{

		int numberOfCardPairs = numberOfCards / 2;
		// cardSymbols array use to fill and create shuffled array with pairs of letters
		String[] cardSymbols = { "A", "B", "C", "D", "E", "F", "G", "H", "J", "K" };
		Random random = new Random(cardSymbols.length);
		// String array with pairs of symbols
		String[] cardPairs = new String[numberOfCards];
		for (int i = 0; i < numberOfCardPairs; i++)
		{
			cardPairs[i * 2] = cardSymbols[i];
			cardPairs[i * 2 + 1] = cardSymbols[i];
		}
		// for loop which shuffles letters around in the array
		for (int i = 0; i < numberOfCards; i++)
		{
			int randomNumber = random.nextInt(numberOfCards);
			String temp = cardPairs[i];
			cardPairs[i] = cardPairs[randomNumber];
			cardPairs[randomNumber] = temp;
		}

		// deep copies shuffled cardPairs array into Game classes Card cardArray array
		cardArray = new Card[numberOfCards];
		for (int i = 0; i < numberOfCards; i++)
		{
			cardArray[i] = new Card(cardPairs[i]);
		}
	}

	/**
	 * method which manages the game play of the Memory Matching game
	 * 
	 * @param ky keyboard Scanner object for user input
	 */
	public void play(Scanner ky)
	{
		// Welcomes player, shows up once at the beginning of every game
		System.out.println("\nWelcome players!\n" + "There are " + playerArray.length + " players in this game.\n"
				+ "Try to find all " + (cardArray.length / 2) + " matching pairs.\n");

		// loops the game format while there are still card pairs to find,
		// then displays the final results using finalResults method
		while (foundPairs < cardArray.length)
		{
			displayBoard();

			System.out.println("\n");
			System.out.println(playerArray[playerTurn].getPlayerName() + "'s turn!");

			askForPositions(ky, "Pick the first card Number: ", "Pick the second card Number: ");
		}

		System.out.println();
		System.out.println("All pairs found!");
		System.out.println("Total attempts: " + playerAttempts);

		showResults();
	}

	/**
	 * increments playerTurn instance variable by 1 each time the method is called
	 * when the instance variable playerTurn exceeds the number of playerArray
	 * objects playerTurn is set to 0 once again
	 */
	private void nextPlayer()
	{
		playerTurn++;
		if (playerTurn >= playerArray.length)
		{
			playerTurn = 0;
		}
	}

	/**
	 * adds the scores of the playerArray objects to get the total score between all
	 * playerArray objects
	 * 
	 * @return totalScore
	 */
	private int getTotalScore()
	{
		int totalScore = 0;
		for (int i = 0; i < playerArray.length; i++)
		{
			totalScore += playerArray[i].getScore();
		}

		return totalScore;
	}

	/*
	 * method which shows the final results of the Game
	 * 
	 */
	private void showResults()
	{
		// array to store winner or winners of the Game
		String[] winners = new String[playerArray.length];
		int highestScorer = 0;
		int numberOfWinners = 0;
		System.out.println();
		System.out.println("===Final Results===");
		// first the highest score is found
		for (int i = 0; i < playerArray.length; i++)
		{
			System.out.println(playerArray[i].getPlayerName() + ": " + playerArray[i].getScore() + " points");
			if (playerArray[i].getScore() > highestScorer)
			{
				highestScorer = playerArray[i].getScore();
			}
		}
		// here the final score is once again compared to every playerArray objects
		// score
		// whichever Players score match this high score has their name stored in the
		// winners String array
		// in the appropriate index (using numberOfWinners as a valid counter)
		for (int i = 0; i < playerArray.length; i++)
		{
			if (playerArray[i].getScore() == highestScorer)
			{
				winners[numberOfWinners] = playerArray[i].getPlayerName();
				numberOfWinners++;
			}
		}

		// depending on if there is one or two winners the method will format the
		// results
		// appropriately
		if (numberOfWinners > 1)
		{
			System.out.println("Winners: ");
			for (int i = 0; i < numberOfWinners - 1; i++)
			{
				System.out.print(winners[i] + ", ");
			}
			System.out.print(winners[numberOfWinners - 1] + "!");
		} else
		{
			System.out.println("Winner: " + winners[0] + "!");
		}

		// displays the number of playerArray objects that were created
		System.out.println("Total players created: " + playerArray.length);
	}

	/**
	 * method which prompts user to pick two numbers between 1 and the number of
	 * specified cards
	 * 
	 * 
	 * @param ky      accepts Scanner object for user input
	 * @param prompt  String which displays first prompt for user input
	 * @param prompt2 String which displays second prompt for user input
	 */
	private void askForPositions(Scanner ky, String prompt, String prompt2)
	{
		System.out.print(prompt);
		int playerAnswer = ky.nextInt();

		// prompts user for first number until a number within the valid range is input
		while (playerAnswer > cardArray.length || playerAnswer < 1)
		{
			System.out.println("Please enter a number between 1 and " + cardArray.length + ".");
			System.out.print(prompt);
			playerAnswer = ky.nextInt();
		}

		// prompt number 2 for user input
		System.out.print(prompt2);
		int playerAnswer2 = ky.nextInt();
		// prompts user for second number until a number within the valid range is input
		while (playerAnswer2 > cardArray.length || playerAnswer2 < 1)
		{
			System.out.println("Please enter a number between 1 and " + cardArray.length + ".");
			System.out.print(prompt2);
			playerAnswer2 = ky.nextInt();
		}

		// lets player know they should not input the same two numbers as a choice
		if (playerAnswer == playerAnswer2)
		{
			System.out.println("Please enter two different numbers between 1 and " + cardArray.length + ".");
		} else
		{
			// lets player know they cannot pick a card that has already been matched
			if (cardArray[playerAnswer2 - 1].getMatched() == true || cardArray[playerAnswer - 1].getMatched() == true)
			{
				System.out.println("One or both of those cards have already been matched!");
			} else
			{
				// shows player what letters are at the two card numbers they chose
				String letter1 = cardArray[playerAnswer - 1].getLetter();
				String letter2 = cardArray[playerAnswer2 - 1].getLetter();
				System.out.println("You revealed: " + letter1 + " and " + letter2);

				// checks to see if cards match and tells the player whether it is a match or
				// not
				boolean matched = false;
				if (letter1.equals(letter2))
				{
					matched = true;
					cardArray[playerAnswer - 1].setMatched(matched);
					cardArray[playerAnswer2 - 1].setMatched(matched);
					System.out.println("It's a match! You earn a point and go again!");
					// if it is a match a point is added to the players score and it is their turn
					// again
					playerArray[playerTurn].addPoint();
					foundPairs += 2;
				} else
				{
					// if it is not a match the nextPlayer method is called which makes it the next
					// players turn
					System.out.println("Not a match! Turn passes to the next Player.");
					nextPlayer();
				}
			}
		}
		// each time a player input two numbers playerAttempts is incremented by 1
		playerAttempts++;
	}

	/**
	 * method which displays the current amount of cards the user can select from if
	 * the cards have been matched, their letters will be displayed rather than a
	 * number
	 */
	private void displayBoard()
	{
		// initially the board will be displayed as numbers 1 through the specified
		// number of cards
		System.out.println();
		System.out.print("Board: ");
		for (int i = 1; i <= cardArray.length; i++)
		{
			if (cardArray[i - 1].getMatched() == true)
			{
				// as pairs of matching cards are found the numbers will be switched to the
				// card's assigned letters
				System.out.print(cardArray[i - 1].getLetter() + " | ");

			} else
			{
				System.out.print(i + " | ");
			}
		}
	}
}
