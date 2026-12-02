import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

// Class that tracks results and writes them to a file
public class ResultHandler {

	public int incorrectAnswer;

	private String filePath = "results.txt";
	private ArrayList<Question> questions = new ArrayList<>();
	private DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("hh:mm a MM/dd/yy", Locale.US);

	// Adds a new question to the result set
	public void logQuestion(Question question) {
		questions.add(question);
	} 

	// Writes the results to a file
	public void writeResults() {
		System.out.println("Writing results to " + filePath + "...");

		// Build result text
		StringBuilder text = new StringBuilder();

		// Heading with current date
		text.append("-----------------------\n");
		text.append("-- " + LocalDateTime.now().format(dateFormat) + " --\n");
		text.append("-----------------------\n");

		// Display score and correctly answered questions
		text.append("Score: " + (questions.size() - 1) + "\n");
		text.append("Correct Answers: \n");
		for (int i = 0; i < questions.size() - 1; i++) {
			Question q = questions.get(i);
			text.append((i + 1) + ". " + q.questionString + q.answer + "\n");
		}
		// Display incorrectly answered question
		text.append("------------------\n");
		text.append("Incorrect answer: \n");
		text.append(questions.getLast().questionString + incorrectAnswer + " (correct: " + questions.getLast().answer + ")\n\n");
		
		// Write to file
		try {
			Files.writeString(
				Path.of(filePath),
				text.toString(),
				StandardOpenOption.CREATE,
				StandardOpenOption.APPEND
			);
		} catch (IOException e) {
			System.out.println("Failed to write results to file: " + e.getMessage());
		}

	}
}
