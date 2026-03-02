package dev.jacobeager;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ScoringPublisher implements Subject {

	int quarter = 0, pointsTeamA = 0, pointsTeamB = 0;
	String teamA, teamB;
	Random rand = new Random();
	ArrayList<Observer> observerList;

	public ScoringPublisher() {
		observerList = new ArrayList<Observer>();
		genTeams();
	}

	@Override
	public void registerObserver(Observer o) {
		observerList.add(o);
	}
	
	public void registerObservers(List<Observer> observers) {
		for (Observer o : observers) {
			observerList.add(o);
		}
	}

	@Override
	public void unregisterObserver(Observer o) {
		observerList.remove(observerList.indexOf(o));
	}

	@Override
	public void notifyObservers() {
		for (Observer o : observerList) {
			o.update(quarter, pointsTeamA, pointsTeamB, teamA, teamB);
		}
	}
	
	// Generates a score for one quarter 
	private int genRandomScore() {
		return rand.nextInt(19,35);
	}

	// This method is used update displays when data changes
	public void updateQuarter() {
		// get latest data
		pointsTeamA += genRandomScore();
		pointsTeamB += genRandomScore();
		quarter++;
		
		display();
		notifyObservers();
	}
	
	public void display() {
		if (quarter < 4) {
			System.out.print("Q" + quarter + " Score: ");
			System.out.println(teamA + " " + pointsTeamA + " - " + teamB + " " + pointsTeamB);
		} else {
			System.out.print("Final Score: ");
			System.out.println(teamA + " " + pointsTeamA + " - " + teamB + " " + pointsTeamB);
		}
	}
	
	
	public void genTeams() {
		
		String[] nbaTeams = {"Atlanta Hawks", "Boston Celtics", "Brooklyn Nets", "Charlotte Hornets", "Chicago Bulls",
				"Cleveland Cavaliers", "Dallas Mavericks", "Denver Nuggets", "Detroit Pistons", "Golden State Warriors",
				"Houston Rockets", "Indiana Pacers", "Los Angeles Clippers", "Los Angeles Lakers", "Memphis Grizzlies",
				"Miami Heat", "Milwaukee Bucks", "Minnesota Timberwolves", "New Orleans Pelicans", "New York Knicks",
				"Oklahoma City Thunder", "Orlando Magic", "Philadelphia 76ers", "Phoenix Suns", "Portland Trail Blazers",
				"Sacramento Kings", "San Antonio Spurs", "Toronto Raptors", "Utah Jazz", "Washington Wizards"};
		
		teamA = nbaTeams[rand.nextInt(nbaTeams.length)];
		teamB = nbaTeams[rand.nextInt(nbaTeams.length)];
		
		if (teamA == teamB) genTeams();
	}

	public void reset() {
		quarter = 0;
		pointsTeamA = 0;
		pointsTeamB = 0;
		genTeams();
		observerList = new ArrayList<Observer>();
		
	}

}
