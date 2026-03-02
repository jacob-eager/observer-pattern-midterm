package dev.jacobeager;

import java.util.ArrayList;

public class PredictionObserver implements Observer {

	ArrayList<Game> pred = new ArrayList<Game>();
	
	Game currPred = new Game();

	@Override
	public void update(int quarter, int pointsTeamA, int pointsTeamB, String teamA, String teamB) {

		// Won't predict score at final quarter
		if (quarter < 4) {
			// Current prediction method: Assumes scoring continues at the same rate
			int predA = 0, predB = 0;
			switch (quarter) {
				case 1:
					predA = pointsTeamA * 4;
					predB = pointsTeamB * 4;
					currPred.q1APred = predA;
					currPred.q1BPred = predB;
					currPred.q1AScore = pointsTeamA;
					currPred.q1BScore = pointsTeamB;
					break;
				case 2:
					predA = pointsTeamA * 2;
					predB = pointsTeamB * 2;
					currPred.q2APred = predA;
					currPred.q2BPred = predB;
					currPred.q2AScore = pointsTeamA;
					currPred.q2BScore = pointsTeamB;
					break;
				case 3:
					predA = (int) Math.round(pointsTeamA * (4.0 / 3.0));
					predB = (int) Math.round(pointsTeamB * (4.0 / 3.0));
					currPred.q3APred = predA;
					currPred.q3BPred = predB;
					currPred.q3AScore = pointsTeamA;
					currPred.q3BScore = pointsTeamB;
					break;
			}
			System.out.print("Predicted Score: ");
			System.out.println(teamA + " " + predA + " - " + teamB + " " + predB);
			
		} 
		else {
			// At the end of the game, saves actual final score and adds this game's scores to list
			currPred.finalScoreA = pointsTeamA;
			currPred.finalScoreB = pointsTeamB;
			pred.add(currPred);
			currPred = new Game();
		}

	}

	
	public void displayAccuracy() {

		int correctPreds = 0;
		double q1Accuracy = 0, q2Accuracy = 0, q3Accuracy = 0;
		for (Game g : pred) {
			
			// Check Q1:
			if (g.q1APred == g.finalScoreA) correctPreds++;
			if (g.q1BPred == g.finalScoreB) correctPreds++;
			q1Accuracy += (Math.abs(g.q1APred - g.finalScoreA) / (double) g.finalScoreA) + (Math.abs(g.q1BPred - g.finalScoreB) / (double) g.finalScoreB);
			
			// Check Q2:
			if (g.q2APred == g.finalScoreA) correctPreds++;
			if (g.q2BPred == g.finalScoreB) correctPreds++;
			
			q2Accuracy += (Math.abs(g.q2APred - g.finalScoreA) / (double) g.finalScoreA) + (Math.abs(g.q2BPred - g.finalScoreB) / (double) g.finalScoreB);
			
			// Check Q3:
			if (g.q3APred == g.finalScoreA) correctPreds++;
			if (g.q3BPred == g.finalScoreB) correctPreds++;
			
			q3Accuracy += (Math.abs(g.q3APred - g.finalScoreA) / (double) g.finalScoreA) + (Math.abs(g.q3BPred - g.finalScoreB) / (double) g.finalScoreB);
			
		}
		
		q1Accuracy *= 100.0 / (pred.size() * 2);
		q2Accuracy *= 100.0 / (pred.size() * 2);
		q3Accuracy *= 100.0 / (pred.size() * 2);
		
		System.out.println("\nPREDICTION ACCURACY:");
		System.out.printf("Q1 Error Percentage: %.2f\n", q1Accuracy);
		System.out.printf("Q2 Error Percentage: %.2f\n", q2Accuracy);
		System.out.printf("Q3 Error Percentage: %.2f\n", q3Accuracy);
		System.out.printf("Total Correct Predictions: %d\n", correctPreds);
		
	}

	
}


