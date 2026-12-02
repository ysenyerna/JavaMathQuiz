import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	static ResultHandler resultHandler;
	static Scanner scanner;
	public static void main(String[] args) {
		System.out.println("Java Math Quiz");
		System.out.println("--------------\n");

		System.out.println("This is a simple math quiz application that will ask you math questions until you answer incorrectly.\n");

		int highScore = 0;
		int score = 0;
		scanner = new Scanner(System.in);

		// Start main game loop
		while (true) {
			// Ask the user to press start or exit
			System.out.println("High score: " + highScore);
			while (true) {
				int input = getIntInput("Press 1 to start or 0 to exit. ");
				if (input == 1) break;
				if (input == 0) {
					System.out.println("Exiting...");
					scanner.close();
					return;
				}
			}

			// Start the game
			score = 0;
			resultHandler = new ResultHandler();
			while (true) {
				// Ask the user a question
				System.out.println("-----------");
				System.out.println("Question " + (score + 1) + ".\n");
				
				Boolean answerIsCorrect = askQuestion();

				if (!answerIsCorrect)
					break;

				// Increment score
				score += 1;
				System.out.println("\nCorrect!");
			}
		// End the game
		System.out.println("\nIncorrect!");
		System.out.println("\n----------\nGame Over!");
		System.out.println("\nYou answered " + score + " question(s) correctly.");
		String msg = score > highScore ? "New high score!" 
		: score == highScore ? "You tied your high score." 
		: "High score: " + highScore;
		System.out.println(msg);
		resultHandler.writeResults();
		if (score > highScore)
			highScore = score;
		System.out.println("----------");
		}
	}

	// Asks the user a math question. Returns true if they answered correctly
	private static Boolean askQuestion() {
		Question question = new Question();
		int input = getIntInput(question.questionString);
		Boolean correct = input == question.answer;

		// Log the question in the result handler
		resultHandler.logQuestion(question);
		if (!correct)
			resultHandler.incorrectAnswer = input;

		return correct;
	}

	// Prompts the user to enter an integer
	private static int getIntInput(String msg) {
		while (true) {
			System.out.print(msg);
			try {
				int input = scanner.nextInt();
				scanner.nextLine();
				return input;
			}
			catch (InputMismatchException e) {
				System.out.println("Invalid input, please enter an integer.\n");
				scanner.nextLine();
			}
		}
	}
}
