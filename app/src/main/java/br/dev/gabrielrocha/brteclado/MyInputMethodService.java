package br.dev.gabrielrocha.brteclado;

import android.graphics.Color;
import android.inputmethodservice.InputMethodService;
import android.text.InputType;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

import br.dev.gabrielrocha.brteclado.model.Key;
import br.dev.gabrielrocha.brteclado.model.Keyboard;
import br.dev.gabrielrocha.brteclado.model.ShiftState;
import br.dev.gabrielrocha.brteclado.view.KeyboardView;
import br.dev.gabrielrocha.brteclado.view.OnKeyboardActionListener;

public class MyInputMethodService extends InputMethodService implements OnKeyboardActionListener {
    private KeyboardView keyboardView;
    private Keyboard alphabetKeyboard;
    private Keyboard symbolsKeyboard;
    private Keyboard numericKeyboard;
    private Keyboard currentKeyboard;

    @Override
    public View onCreateInputView() {
        keyboardView = new KeyboardView(this);
        keyboardView.setBackgroundColor(Color.parseColor("#DADCE0"));
        keyboardView.setOnKeyboardActionListener(this);
        alphabetKeyboard = KeyboardFactory.createAlphabet();
        symbolsKeyboard = KeyboardFactory.createSymbols();
        numericKeyboard = KeyboardFactory.createNumeric();
        currentKeyboard = alphabetKeyboard;
        keyboardView.setKeyboard(currentKeyboard);
        return keyboardView;
    }

    @Override
    public void onStartInput(EditorInfo attribute, boolean restarting) {
        super.onStartInput(attribute, restarting);
        if ((attribute.inputType & InputType.TYPE_MASK_CLASS) == InputType.TYPE_CLASS_NUMBER) {
            currentKeyboard = numericKeyboard;
        } else {
            currentKeyboard = alphabetKeyboard;
        }
    }

    @Override
    public void onStartInputView(EditorInfo attribute, boolean restarting) {
        super.onStartInputView(attribute, restarting);
        keyboardView.setKeyboard(currentKeyboard);
    }

    @Override
    public void onKey(Key key) {
        InputConnection ic = getCurrentInputConnection();
        switch (key.getCode()) {
            case Key.CODE_DELETE:
                ic.deleteSurroundingText(1, 0);
                break;
            case Key.CODE_SHIFT:
                currentKeyboard.toggleShift();
                keyboardView.requestLayout();
                break;
            case Key.CODE_SYMBOLS:
                currentKeyboard = symbolsKeyboard;
                keyboardView.setKeyboard(currentKeyboard);
                break;
            case Key.CODE_ALPHA:
                currentKeyboard = alphabetKeyboard;
                keyboardView.setKeyboard(currentKeyboard);
                break;
            case Key.CODE_NUMERIC:
                currentKeyboard = numericKeyboard;
                keyboardView.setKeyboard(currentKeyboard);
                break;
            case Key.CODE_ENTER:
                // TODO: implementar comportamento da tecla Enter
                break;
            default:
                ic.commitText(String.valueOf((char) key.getOutputCode(currentKeyboard)), 1);
                if (currentKeyboard.getShiftState() == ShiftState.ON) {
                    currentKeyboard.setShiftState(ShiftState.OFF);
                    keyboardView.requestLayout();
                }
        }
    }
}
