package navigation;

public final class Building {

    private static final String ELF_MARKER = "🧝";
    private static final int NORMAL_UP = 1;
    private static final int NORMAL_DOWN = -1;
    private static final int ELF_UP = -2;
    private static final int ELF_DOWN = 3;

    private Building() {
    }

    public static int whichFloor(String signalStream) {
        if (signalStream == null) {
            return 0;
        }

        boolean elfMode = signalStream.contains(ELF_MARKER);
        return signalStream.chars()
                .map(signal -> floorDelta((char) signal, elfMode))
                .sum();
    }

    private static int floorDelta(char signal, boolean elfMode) {
        return switch (signal) {
            case '(' -> elfMode ? ELF_UP : NORMAL_UP;
            case ')' -> elfMode ? ELF_DOWN : NORMAL_DOWN;
            default -> 0;
        };
    }
}
