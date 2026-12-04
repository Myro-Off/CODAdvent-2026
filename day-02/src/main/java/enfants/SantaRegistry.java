package enfants;

public final class SantaRegistry {

    private SantaRegistry() {
    }

    public static boolean isChildNice(String behaviors) {
        if (behaviors == null || behaviors.isEmpty())
            return false;

        int goodActions = 0;
        int badActions = 0;

        for (int i = 0; i < behaviors.length(); i++) {
            char action = behaviors.charAt(i);
            switch (action) {
                case '+' -> goodActions++;
                case '-' -> badActions++;
                default -> {
                    return false;
                }
            }
        }

        return goodActions > badActions;
    }
}
