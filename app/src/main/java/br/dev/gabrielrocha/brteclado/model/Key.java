package br.dev.gabrielrocha.brteclado.model;

public class Key {

    public static final int CODE_SHIFT = -1;
    public static final int CODE_DELETE = -5;
    public static final int CODE_ENTER = 10;
    public static final int CODE_MODE_CHANGE = -2;
    public static final int CODE_SYMBOLS = -101;
    public static final int CODE_NUMERIC = -102;
    public static final int CODE_ALPHA = -103;
    public static final int CODE_SPACE = 32;

    private final int code;
    private final String label;
    private final float weight;

    public Key(int code, String label) {
        this(code, label, 1f);
    }

    public Key(int code, String label, float weight) {
        this.code = code;
        this.label = label;
        this.weight = weight;
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public float getWeight() {
        return weight;
    }

    public String getDisplayLabel(Keyboard keyboard) {

        if (label == null)
            return "";

        if (code >= 'a' && code <= 'z') {
            return keyboard.isShifted()
                    ? label.toUpperCase()
                    : label.toLowerCase();
        }

        if (code >= 'A' && code <= 'Z') {
            return keyboard.isShifted()
                    ? label.toUpperCase()
                    : label.toLowerCase();
        }

        return label;
    }

    public int getOutputCode(Keyboard keyboard) {

        if (code >= 'a' && code <= 'z') {

            if (keyboard.isShifted())
                return Character.toUpperCase(code);

            return Character.toLowerCase(code);
        }

        if (code >= 'A' && code <= 'Z') {

            if (keyboard.isShifted())
                return code;

            return Character.toLowerCase(code);
        }

        return code;
    }

    public boolean hasPopup() {
        return PopupCharacters.get(code) != null;
    }

    public String getPopupCharacters() {
        return PopupCharacters.get(code);
    }
}
