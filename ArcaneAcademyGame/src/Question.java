import java.util.*;

public class Question {
    private int id;
    private String text;
    private ArrayList<Choice> choices = new ArrayList<>();

    public Question(int id, String text) {
        this.id = id;
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public void addChoice(Choice c) {
        choices.add(c);
    }

    public void display() {
        System.out.println("\n" + text);

        char letter = 'A';

        for (int i = 0; i < choices.size(); i++) {
            System.out.println(letter + ". " + choices.get(i).getText());
            letter++;
        }
    }

    public boolean checkAnswer(String answer) {
        int index;

        if (answer.equalsIgnoreCase("A")) {
            index = 0;
        } else if (answer.equalsIgnoreCase("B")) {
            index = 1;
        } else if (answer.equalsIgnoreCase("C")) {
            index = 2;
        } else {
            return false;
        }

        if (index < 0 || index >= choices.size()) {
            return false;
        }

        return choices.get(index).isCorrect();
    }
}