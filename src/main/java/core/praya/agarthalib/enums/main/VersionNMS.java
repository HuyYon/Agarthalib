package core.praya.agarthalib.enums.main;

public enum VersionNMS
{
    V1_21_R3("V1_21_R3", 21, "V1_21_R3");

    private final String text;

    private VersionNMS(final String name, final int ordinal, final String text) {
        this.text = text;
    }

    public final String getText() {
        return this.text;
    }

    public static final VersionNMS getVersionNMS(final String version) {
        if (version != null) {
            for (final VersionNMS key : values()) {
                if (key.getText().equalsIgnoreCase(version)) {
                    return key;
                }
            }
        }
        return null;
    }

    public static final boolean isVersionNMSExists(final String version) {
        return getVersionNMS(version) != null;
    }
}