package dev.jacobeager;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String args[]) {

		PredictionObserver scorePredictor = new PredictionObserver();
		ScoreTrackingObserver scoreTracker = new ScoreTrackingObserver();
		HeadlineGenObserver headlineGen = new HeadlineGenObserver();
		ScoringPublisher scoring = new ScoringPublisher();
		Scanner scnr = new Scanner(System.in);

		boolean play = true;

		while (play) {
			scoring.registerObservers(List.of(scoreTracker, scorePredictor, headlineGen));
			playGame(scoring, scnr);
			play = promptReplay(scnr);
		}

		int postgameChoice;
		do {
			postgameChoice = promptPostgame(scnr);
			switch (postgameChoice) {
				case 1 -> scoreTracker.display();
				case 2 -> headlineGen.displayHeadline();
				case 3 -> scorePredictor.displayAccuracy();
			}
		} while (postgameChoice >= 1 && postgameChoice <= 3);

		scnr.close();
	}

	private static boolean promptReplay(Scanner scnr) {
		char playAgain;
		try {
			System.out.println("Play another game? (Y/N)");
			playAgain = scnr.nextLine().toUpperCase().charAt(0);
		} catch (InputMismatchException e) {
			playAgain = 'N';
		}
		return (playAgain == 'Y');

	}

	private static int promptPostgame(Scanner scnr) {
		try {
			System.out.println("\nPOSTGAME OPTIONS:");
			System.out.println("Press 1 to display all game results");
			System.out.println("Press 2 to display headline");
			System.out.println("Press 3 to display prediction accuracy");
			System.out.println("Press Q to exit game");

			return scnr.nextInt();
		} catch (InputMismatchException e) {
			return -1;
		}
	}

	private static void playGame(ScoringPublisher scoring, Scanner scnr) {
		System.out.println("--- " + scoring.teamA.toUpperCase() + " vs. " + scoring.teamB.toUpperCase() + " ---\n");
		for (int i = 0; i < 4; ++i) {
			scoring.updateQuarter();
			if (i != 3) {
				System.out.println("Press ENTER to advance to next quarter");
				scnr.nextLine();
			}
		}
		scoring.reset(); // Resets scores and unsubscribes observers at end of game
	}

}
