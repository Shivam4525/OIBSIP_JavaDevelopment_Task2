package game;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GuessingGame extends JFrame {
	
	private static final long serialVersionUID = 1L;

    Random random = new Random();
    int number;
    int attempts;
    final int MAX_ATTEMPTS = 10;
    int score = 0;

    JTextField inputField;
    JLabel messageLabel, attemptLabel, scoreLabel;
    JButton guessButton, newRoundButton;

    public GuessingGame() {

        setTitle("Number Guessing Game");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 5, 5));

        messageLabel = new JLabel("Guess a number between 1 and 100", JLabel.CENTER);
        add(messageLabel);

        inputField = new JTextField();
        add(inputField);

        guessButton = new JButton("Guess");
        add(guessButton);

        attemptLabel = new JLabel("Attempts left: " + MAX_ATTEMPTS, JLabel.CENTER);
        add(attemptLabel);

        scoreLabel = new JLabel("Score: 0", JLabel.CENTER);
        add(scoreLabel);

        newRoundButton = new JButton("New Round");
        newRoundButton.setEnabled(false);
        add(newRoundButton);

        startNewRound();

        guessButton.addActionListener(e -> checkGuess());
        newRoundButton.addActionListener(e -> startNewRound());

        setVisible(true);
    }

    void checkGuess() {
        try {
            int guess = Integer.parseInt(inputField.getText());
            attempts++;

            if (guess == number) {

                int points = (MAX_ATTEMPTS - attempts + 1) * 10;
                score += points;

                JOptionPane.showMessageDialog(this,
                        "🎉 Correct Guess!\nPoints Earned: " + points);

                scoreLabel.setText("Score: " + score);

                guessButton.setEnabled(false);
                newRoundButton.setEnabled(true);

            } else if (guess < number) {
                messageLabel.setText("Too Low! Try Higher ⬆");
            } else {
                messageLabel.setText("Too High! Try Lower ⬇");
            }

            attemptLabel.setText("Attempts left: " + (MAX_ATTEMPTS - attempts));
            inputField.setText("");

            if (attempts == MAX_ATTEMPTS && guess != number) {
                JOptionPane.showMessageDialog(this,
                        "❌ Attempts Over!\nCorrect Number was: " + number);
                guessButton.setEnabled(false);
                newRoundButton.setEnabled(true);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!");
        }
    }

    void startNewRound() {
        number = random.nextInt(100) + 1;
        attempts = 0;

        messageLabel.setText("Guess a number between 1 and 100");
        attemptLabel.setText("Attempts left: " + MAX_ATTEMPTS);
        inputField.setText("");

        guessButton.setEnabled(true);
        newRoundButton.setEnabled(false);
    }

    public static void main(String[] args) {
        new GuessingGame();
    }
}
