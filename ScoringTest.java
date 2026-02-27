import java.awt.*;
import javax.swing.*;

public class ScoringTest extends JFrame {

    private final PegPanel codePanel = new PegPanel(4);
    private final PegPanel guessPanel = new PegPanel(4);
    private final PegPanel resultPanel = new PegPanel(4, 14);

    public ScoringTest() {
        super("Scoring Test");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        buildUI();
        onNewTest();
        pack();
        setLocationRelativeTo(null);
    }

    private void buildUI() {
        JPanel main = new JPanel(new GridBagLayout());
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        main.add(new JLabel("Code:"), gbc);
        gbc.gridx = 1;
        main.add(codePanel, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        main.add(new JLabel("Guess:"), gbc);
        gbc.gridx = 1;
        main.add(guessPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        main.add(new JLabel("Result:"), gbc);
        gbc.gridx = 1;
        main.add(resultPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton testButton = new JButton("Test Score");
        testButton.addActionListener(e -> onNewTest());
        main.add(testButton, gbc);

        add(main);
    }

    private void onNewTest() {
        Sequence code = new Sequence();
        Sequence guess = new Sequence();
        codePanel.setFromSequence(code);
        guessPanel.setFromSequence(guess);

        int b = code.compareBlack(guess);
        int w = code.compareWhite(guess) - b;

        resultPanel.clearColors();
        // Black pegs first, then white pegs, rest stay gray
        int pos = 0;
        for (int i = 0; i < b; i++) resultPanel.setColor(pos++, Color.BLACK);
        for (int i = 0; i < w; i++) resultPanel.setColor(pos++, Color.WHITE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScoringTest().setVisible(true));
    }
}
