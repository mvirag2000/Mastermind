import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Solver extends JFrame {

    private final ArrayList<Sequence> candidates = new ArrayList<>();
    private Sequence guess;
    private int tries = 0;

    private final PegPanel guessPanel = new PegPanel(4);
    private final JLabel lblCount = new JLabel("1296");
    private final JLabel lblTries = new JLabel("0");
    private final ButtonGroup blackGroup = new ButtonGroup();
    private final ButtonGroup whiteGroup = new ButtonGroup();
    private final JRadioButton[] blackButtons = new JRadioButton[5];
    private final JRadioButton[] whiteButtons = new JRadioButton[5];
    private final JPanel candidateListPanel = new JPanel();

    public Solver() {
        super("Mastermind Solver");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        buildUI();
        initGame();
        pack();
        setLocationRelativeTo(null);
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top: guess display and stats
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        JPanel guessRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        guessRow.add(new JLabel("Guess:"));
        guessRow.add(guessPanel);
        topPanel.add(guessRow, BorderLayout.CENTER);

        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 4, 4));
        statsPanel.add(new JLabel("Set size:"));
        statsPanel.add(lblCount);
        statsPanel.add(new JLabel("Guesses:"));
        statsPanel.add(lblTries);
        topPanel.add(statsPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Center: radio buttons for black and white feedback
        JPanel feedbackPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel blackPanel = new JPanel(new GridLayout(0, 1));
        blackPanel.setBorder(BorderFactory.createTitledBorder("Black (exact)"));
        for (int i = 0; i <= 4; i++) {
            blackButtons[i] = new JRadioButton(Integer.toString(i), i == 0);
            blackGroup.add(blackButtons[i]);
            blackPanel.add(blackButtons[i]);
        }
        feedbackPanel.add(blackPanel);

        JPanel whitePanel = new JPanel(new GridLayout(0, 1));
        whitePanel.setBorder(BorderFactory.createTitledBorder("White (misplaced)"));
        for (int i = 0; i <= 4; i++) {
            whiteButtons[i] = new JRadioButton(Integer.toString(i), i == 0);
            whiteGroup.add(whiteButtons[i]);
            whitePanel.add(whiteButtons[i]);
        }
        feedbackPanel.add(whitePanel);
        add(feedbackPanel, BorderLayout.CENTER);

        // Bottom: button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton guessButton = new JButton("Guess Again");
        guessButton.addActionListener(e -> onGuessAgain());
        buttonPanel.add(guessButton);
        add(guessButton, BorderLayout.SOUTH);

        // Right: scrollable candidate list
        candidateListPanel.setLayout(new BoxLayout(candidateListPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(candidateListPanel);
        scrollPane.setPreferredSize(new Dimension(160, 250));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.EAST);

        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Mastermind Solver\nOriginally written 2001\nModernized 2026",
                "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private void initGame() {
        candidates.clear();
        Sequence.PegColor[] colors = Sequence.PegColor.values();
        for (int i = 0; i < 6; i++)
            for (int j = 0; j < 6; j++)
                for (int k = 0; k < 6; k++)
                    for (int l = 0; l < 6; l++)
                        candidates.add(new Sequence(i, j, k, l));

        tries = 0;
        guess = new Sequence();
        guessPanel.setFromSequence(guess);
        lblCount.setText(Integer.toString(candidates.size()));
        lblTries.setText("0");
        updateCandidateDisplay();
    }

    private void onGuessAgain() {
        int black = getSelectedValue(blackButtons);
        int white = getSelectedValue(whiteButtons);

        if (black == 4) {
            JOptionPane.showMessageDialog(this,
                "Solved in " + (tries + 1) + " guesses!", "Solved!",
                JOptionPane.INFORMATION_MESSAGE);
            initGame();
            return;
        }

        if (black + white > 4) {
            JOptionPane.showMessageDialog(this,
                "Black + White pegs cannot exceed 4.", "Invalid feedback",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        tries++;
        final Sequence currentGuess = guess;
        candidates.removeIf(seq -> {
            int b = seq.compareBlack(currentGuess);
            int w = seq.compareWhite(currentGuess) - b;
            return b != black || w != white;
        });

        lblCount.setText(Integer.toString(candidates.size()));
        lblTries.setText(Integer.toString(tries));

        if (candidates.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No candidates remaining! The feedback was inconsistent.",
                "Error", JOptionPane.ERROR_MESSAGE);
            initGame();
            return;
        }

        // Reset radio buttons to zero
        blackButtons[0].setSelected(true);
        whiteButtons[0].setSelected(true);

        // Next guess is the first remaining candidate
        guess = candidates.get(0);
        guessPanel.setFromSequence(guess);
        updateCandidateDisplay();
    }

    private void updateCandidateDisplay() {
        candidateListPanel.removeAll();
        int limit = Math.min(candidates.size(), 100);
        for (int i = 0; i < limit; i++) {
            PegPanel row = new PegPanel(4, 10);
            row.setFromSequence(candidates.get(i));
            candidateListPanel.add(row);
        }
        if (candidates.size() > 100) {
            candidateListPanel.add(new JLabel("... +" + (candidates.size() - 100) + " more"));
        }
        candidateListPanel.revalidate();
        candidateListPanel.repaint();
    }

    private int getSelectedValue(JRadioButton[] buttons) {
        for (int i = 0; i < buttons.length; i++) {
            if (buttons[i].isSelected()) return i;
        }
        return 0;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Solver().setVisible(true));
    }
}
