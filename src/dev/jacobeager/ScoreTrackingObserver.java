package dev.jacobeager;

import java.util.ArrayList;

public class ScoreTrackingObserver implements Observer {

	ArrayList<Game> finishedGames = new ArrayList<Game>();

	public void display() {
		System.out.println("\nALL GAME RESULTS:");
		for (Game result : finishedGames) {
			System.out.println(result.teamA + " " + result.finalScoreA + 
					" - " + result.teamB + " " + result.finalScoreB);
		}
	}

	@Override
	public void update(int quarter, int pointsTeamA, int pointsTeamB, String teamA, String teamB) {
		if (quarter == 4) {
			finishedGames.add(new Game(pointsTeamA, pointsTeamB, teamA, teamB));
		}
	}

}
