import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Табло матча AC Milan - Real Madrid. */
public class FootballScore extends JFrame {
    private int milanScore;
    private int madridScore;
    private final JLabel scoreLabel = new JLabel("Result: 0 X 0", SwingConstants.CENTER);
    private final JLabel scorerLabel = new JLabel("Last Scorer: N/A", SwingConstants.CENTER);
    private final JLabel winnerLabel = new JLabel("Winner: DRAW", SwingConstants.CENTER);

    public FootballScore() {
        super("Football Score");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 210);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 8));
        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");
        milanButton.addActionListener(e -> addGoal(true));
        madridButton.addActionListener(e -> addGoal(false));
        buttons.add(milanButton);
        buttons.add(madridButton);

        JPanel results = new JPanel(new GridLayout(3, 1, 4, 4));
        results.add(scoreLabel);
        results.add(scorerLabel);
        results.add(winnerLabel);

        add(buttons, BorderLayout.NORTH);
        add(results, BorderLayout.CENTER);
        setVisible(true);
    }

    private void addGoal(boolean milan) {
        if (milan) {
            milanScore++;
            scorerLabel.setText("Last Scorer: AC Milan");
        } else {
            madridScore++;
            scorerLabel.setText("Last Scorer: Real Madrid");
        }
        scoreLabel.setText("Result: " + milanScore + " X " + madridScore);
        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        } else {
            winnerLabel.setText("Winner: DRAW");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FootballScore::new);
    }
}
