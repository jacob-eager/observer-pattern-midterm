package dev.jacobeager;

public class Game {
	int q1APred, q1BPred, 
		q2APred, q2BPred, 
		q3APred, q3BPred, 
		finalScoreA, finalScoreB;
	String teamA, teamB;

	public Game() {}

	public Game(int finalScoreA, int finalScoreB, String teamA, String teamB) {
		this.finalScoreA = finalScoreA;
		this.finalScoreB = finalScoreB;
		this.teamA = teamA;
		this.teamB = teamB;
	}

}
