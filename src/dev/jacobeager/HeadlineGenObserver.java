package dev.jacobeager;

public class HeadlineGenObserver implements Observer {

	String headline;
	
	@Override
	public void update(int quarter, int pointsTeamA, int pointsTeamB, String teamA, String teamB) {
		
		int pointDiff = Math.abs(pointsTeamA - pointsTeamB);
		
		String winner = (pointsTeamA > pointsTeamB ? teamA : teamB);
		winner = winner.split(" ")[winner.split(" ").length - 1];
		String loser = (pointsTeamA < pointsTeamB ? teamA : teamB);
		loser = loser.split(" ")[loser.split(" ").length - 1];
		
		if (pointDiff <= 5) {
			headline = winner + " beat " + loser + " by " + pointDiff + " in close game!";
		} else if (pointDiff < 20) {
			headline = winner + " beat " + loser + " by " + pointDiff + "!";
		} else {
			headline = winner + " blow out " + loser + " by " + pointDiff + "!";
		}
	}
	
	public void displayHeadline() {
		System.out.println("BREAKING NEWS: " + headline);
	}

}
