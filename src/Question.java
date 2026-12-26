public class Question {
    private static final int MAX_TEXT_LENGTH = 500;
    private String text;
    private String difficulty;

    public Question(String text, String difficulty) {
        setText(text);
        this.difficulty = difficulty;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        if (text == null || text.isBlank() || text.length() > MAX_TEXT_LENGTH) {
            throw new IllegalArgumentException("Сұрақ мәтіні бос болмауы және 500 таңбадан аспауы тиіс.");
        }
        this.text = text;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
