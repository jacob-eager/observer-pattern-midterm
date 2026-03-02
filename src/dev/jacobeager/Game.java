package dev.jacobeager;

public class Game {
	int q1AScore, q1APred, q1BScore, q1BPred, 
		q2AScore, q2APred, q2BScore, q2BPred, 
		q3AScore, q3APred, q3BScore, q3BPred, 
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
