package br.dev.gabrielrocha.brteclado.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Keyboard {

    private final List<Row> rows;
    private ShiftState shiftState = ShiftState.OFF;

    public Keyboard(List<Row> rows) {
        this.rows = Collections.unmodifiableList(new ArrayList<>(rows));
    }

    public List<Row> getRows() {
        return rows;
    }

    public List<Key> getKeys() {
        List<Key> result = new ArrayList<>();

        for (Row row : rows) {
            result.addAll(row.getKeys());
        }

        return result;
    }

    public ShiftState getShiftState() {
        return shiftState;
    }

    public void setShiftState(ShiftState state) {
        shiftState = state;
    }

    public boolean isShifted() {
        return shiftState != ShiftState.OFF;
    }

    public boolean isCapsLock() {
        return shiftState == ShiftState.CAPS_LOCK;
    }

    public void toggleShift() {
        switch (shiftState) {
            case CAPS_LOCK:
            case ON:
                shiftState = ShiftState.OFF;
                break;

            case OFF:
                shiftState = ShiftState.ON;
                break;
        }
    }

    public void enableCapsLock() {
        shiftState = ShiftState.CAPS_LOCK;
    }

    public void disableCapsLock() {
        shiftState = ShiftState.OFF;
    }
}
