package portal;

public enum ZoneState {
    DANGER("DANGER"),
    DORMANT("DORMANT"),
    OUVERTURE("OUVERTURE"),
    REVEIL("RÉVEIL"),
    STABLE("STABLE");

    private final String label;

    ZoneState(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
