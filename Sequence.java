import java.awt.Color;
import java.util.Random;

public class Sequence {

    public enum PegColor {
        RED(Color.RED),
        WHITE(Color.WHITE),
        BLUE(Color.BLUE),
        YELLOW(Color.YELLOW),
        GREEN(Color.GREEN),
        ORANGE(Color.ORANGE);

        private final Color awtColor;

        PegColor(Color awtColor) {
            this.awtColor = awtColor;
        }

        public Color toAwtColor() {
            return awtColor;
        }
    }

    private static final PegColor[] ALL_COLORS = PegColor.values();
    private static final int NUM_PEGS = 4;
    private static final Random RNG = new Random();

    private final PegColor[] pegs;

    public Sequence(int a, int b, int c, int d) {
        pegs = new PegColor[] {
            ALL_COLORS[a], ALL_COLORS[b], ALL_COLORS[c], ALL_COLORS[d]
        };
    }

    public Sequence(PegColor a, PegColor b, PegColor c, PegColor d) {
        pegs = new PegColor[] { a, b, c, d };
    }

    public Sequence() {
        pegs = new PegColor[NUM_PEGS];
        for (int i = 0; i < NUM_PEGS; i++) {
            pegs[i] = ALL_COLORS[RNG.nextInt(ALL_COLORS.length)];
        }
    }

    public PegColor getPeg(int index) {
        return pegs[index];
    }

    public Color showColor(int pos) {
        return pegs[pos - 1].toAwtColor();
    }

    public int compareBlack(Sequence other) {
        int count = 0;
        for (int i = 0; i < NUM_PEGS; i++) {
            if (this.pegs[i] == other.pegs[i]) count++;
        }
        return count;
    }

    public int compareWhite(Sequence other) {
        // Count total color matches (includes exact position matches)
        // Caller subtracts blacks to get pure white count
        int total = 0;
        for (PegColor color : ALL_COLORS) {
            int thisCount = 0;
            int otherCount = 0;
            for (int i = 0; i < NUM_PEGS; i++) {
                if (this.pegs[i] == color) thisCount++;
                if (other.pegs[i] == color) otherCount++;
            }
            total += Math.min(thisCount, otherCount);
        }
        return total;
    }

    @Override
    public String toString() {
        return pegs[0] + " " + pegs[1] + " " + pegs[2] + " " + pegs[3];
    }
}
