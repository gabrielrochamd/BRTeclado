package br.dev.gabrielrocha.brteclado.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Row {

    private final List<Key> keys;

    public Row(List<Key> keys) {
        this.keys = Collections.unmodifiableList(new ArrayList<>(keys));
    }

    public List<Key> getKeys() {
        return keys;
    }
}
