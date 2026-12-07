package navigation;

public final class Building {

    private Building() {
    }

    public static int whichFloor(String signalStream) {
        if (signalStream == null) {
            return 0;
        }

        boolean elfMode = signalStream.contains("🧝");
        int upValue = elfMode ? -2 : 1;
        int downValue = elfMode ? 3 : -1;

        int floor = 0;
        for (int i = 0; i < signalStream.length(); i++) {
            char signal = signalStream.charAt(i);
            if (signal == '(') {
                floor += upValue;
            } else if (signal == ')') {
                floor += downValue;
            }
        }
        return floor;
    }
}
