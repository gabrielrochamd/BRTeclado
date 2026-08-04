package br.dev.gabrielrocha.brteclado.model;

import java.util.HashMap;
import java.util.Map;

public final class PopupCharacters {

    private static final Map<Integer, String> MAP = new HashMap<>();

    static {

        MAP.put((int)'a', "áàâãäåæ");
        MAP.put((int)'c', "ç");
        MAP.put((int)'e', "éèêë");
        MAP.put((int)'i', "íìîï");
        MAP.put((int)'o', "óòôõöø");
        MAP.put((int)'u', "úùûü");
        MAP.put((int)'n', "ñ");

        MAP.put((int)'A', "ÁÀÂÃÄÅÆ");
        MAP.put((int)'C', "Ç");
        MAP.put((int)'E', "ÉÈÊË");
        MAP.put((int)'I', "ÍÌÎÏ");
        MAP.put((int)'O', "ÓÒÔÕÖØ");
        MAP.put((int)'U', "ÚÙÛÜ");
        MAP.put((int)'N', "Ñ");
    }

    private PopupCharacters() {
    }

    public static String get(int code) {
        return MAP.get(code);
    }

}
