package tycoon;

import java.util.Scanner;

public class Pedometer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		
		printHeader("Pedometer - One Day");
		int goal = readInt(in, "Goal for today (steps): ");
		
		int intervals = 4;
		int sum = sumIntervals(in, intervals);
		double average = avg(sum, intervals);
		
		printReport(sum, average, goal); // [A]
		
		in.close();
	}
	static void printHeader(String title) {
		System.out.println("=============");
		System.out.println(title);
		System.out.println("=============");
	}
	
	static int readInt(Scanner in, String prompt) {
		System.out.print(prompt);
		return in.nextInt();
	}
	
	static int sumIntervals(Scanner in, int intervals) {
		int total = 0;
		for (int i = 1; i <= intervals; i = i + 1) {
			int steps = readInt(in, "Steps for the interval " + i + ": ");
			total = total + steps;
		}
		return total;
	}

	static double avg(int sum, int count) {
		return sum * 1.0 / count;
	}
	
	static void printReport(int sum, double average, int goal) { // [B]
		System.out.println("\n--- Day`s total ---");
		System.out.println("Total steps: " + sum);
		System.out.println("Average per interval: " + average);
		if (sum >= goal) {
			System.out.println("Goal reached! Great job!");
		} else {
			System.out.println("Left to reach goal: " + (goal - sum) + " steps.");
		}
	}
}