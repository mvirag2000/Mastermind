import java.awt.*;
import javax.swing.*;

public class PegPanel extends JPanel {

    private static final int PEG_SIZE = 28;
    private static final int PEG_GAP = 6;
    private static final int PADDING = 4;

    private final Color[] colors;
    private final int pegSize;

    public PegPanel(int numPegs, int pegSize) {
        this.colors = new Color[numPegs];
        this.pegSize = pegSize;
        for (int i = 0; i < numPegs; i++) {
            colors[i] = Color.LIGHT_GRAY;
        }
        int width = numPegs * (pegSize + PEG_GAP) - PEG_GAP + PADDING * 2;
        int height = pegSize + PADDING * 2;
        Dimension size = new Dimension(width, height);
        setPreferredSize(size);
        setOpaque(false);
    }

    public PegPanel(int numPegs) {
        this(numPegs, PEG_SIZE);
    }

    public void setColor(int index, Color color) {
        colors[index] = color;
        repaint();
    }

    public void setFromSequence(Sequence seq) {
        for (int i = 0; i < colors.length; i++) {
            colors[i] = seq.showColor(i + 1);
        }
        repaint();
    }

    public void clearColors() {
        for (int i = 0; i < colors.length; i++) {
            colors[i] = Color.LIGHT_GRAY;
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (int i = 0; i < colors.length; i++) {
            int x = PADDING + i * (pegSize + PEG_GAP);
            int y = PADDING;

            // Fill
            g2.setColor(colors[i]);
            g2.fillOval(x, y, pegSize, pegSize);

            // Border
            g2.setColor(Color.DARK_GRAY);
            g2.drawOval(x, y, pegSize, pegSize);
        }
    }
}
