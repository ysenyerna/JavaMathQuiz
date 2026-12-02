import java.util.Random;

// Class that represents a math question
public class Question {

	public String questionString;
	public int answer;

	Random random = new Random();


	// Constructor that randomly generates a question
	public Question() {
		// Choose question type
		switch (random.nextInt(0, 4)) {
			case 0:
				generateAddQuestion();
				break;
			case 1:
				generateSubQuestion();
				break;
			case 2:
				generateMulQuestion();
				break;
			case 3:
				generateDivQuestion();
				break;
		}
	}

	// Generates an addition question
	private void generateAddQuestion() {
		int val1 = random.nextInt(1, 50);
		int val2 = random.nextInt(1, 50);
		answer = val1 + val2;
		questionString = val1 + " + " + val2 + " = ";
	}

	// Generates a substraction question
	private void generateSubQuestion() {
		int val1 = random.nextInt(1, 100);
		int val2 = random.nextInt(1, val1 + 1);
		answer = val1 - val2;
		questionString = val1 + " - " + val2 + " = ";
	}

	// Generations a multiplication question
	private void generateMulQuestion() {
		int val1 = random.nextInt(1, 10);
		int val2 = random.nextInt(1, 10);
		answer = val1 * val2;
		questionString = val1 + " * " + val2 + " = ";
	}

	// Generations a division question
	private void generateDivQuestion() {
		int val2 = random.nextInt(2, 10);
		answer = random.nextInt(2, 50 / val2 + 1);
		int val1 = val2 * answer;
		questionString = val1 + " / " + val2 + " = ";
	}
}
