public class QuizService {
    public boolean checkAnswer(String userAnswer, String correctAnswer) {
        if (userAnswer == null || correctAnswer == null) {
            return false;
        }
        return userAnswer.equals(correctAnswer);
    }

    public double calculateScore(int correctCount, int totalQuestions) {
        if (totalQuestions <= 0) {
            return 0.0;
        }
        return ((double) correctCount / totalQuestions) * 100.0;
    }

    public boolean evaluateAnswer(String userAnswer, String expectedAnswer) {
        if (userAnswer == null || expectedAnswer == null) {
            return false;
        }
        String normalizedUser = userAnswer.trim().replaceAll("\\s+", " ");
        String normalizedExpected = expectedAnswer.trim().replaceAll("\\s+", " ");
        return normalizedUser.equalsIgnoreCase(normalizedExpected);
    }
}
