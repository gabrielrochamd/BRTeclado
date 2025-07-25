package br.dev.gabrielrocha.brteclado;

import android.content.Context;
import android.content.res.Resources;
import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.InputType;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.View;
import android.text.TextUtils;
import android.widget.FrameLayout;

import java.util.Arrays;

public class MyInputMethodService extends InputMethodService implements KeyboardView.OnKeyboardActionListener {
    private boolean caps = true;
    private boolean multiline = false;
    private Keyboard keyboard;
    private Keyboard keyboardLetter;
    private Keyboard keyboardSymbol;
    private KeyboardView keyboardView;
    private int keyboardMode = R.integer.keyboard_mode_sym;

    @Override
    public View onCreateInputView() {
        // get the KeyboardView and add our Keyboard layout to it
        FrameLayout frameLayoutRoot = (FrameLayout) getLayoutInflater().inflate(R.layout.keyboard_view, null);
        keyboardView = frameLayoutRoot.findViewById(R.id.keyboardView);
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        int width = displayMetrics.widthPixels;
        int horizontalPadding = (int) (width * 0.04);
        int verticalPadding = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 16, displayMetrics);
        keyboardView.setPadding(horizontalPadding, verticalPadding, horizontalPadding, verticalPadding);
        keyboardLetter = new Keyboard(this, R.xml.qwerty, R.integer.keyboard_mode_abc);
        keyboardSymbol = new Keyboard(this, R.xml.qwerty, R.integer.keyboard_mode_sym);
        keyboard = keyboardLetter;
        keyboardView.setKeyboard(keyboard);
        keyboardView.setOnKeyboardActionListener(this);
        keyboard.setShifted(caps);
        keyboardView.setActivated(true);
        for (Keyboard.Key key : keyboard.getKeys()) {
            if (Arrays.stream(key.codes).anyMatch(value -> value == -4)) {
                key.iconPreview = null;
                key.pressed = true;
            }
        }
        keyboardView.invalidateAllKeys();
        return keyboardView;
    }

    @Override
    public void onKey(int primaryCode, int[] keyCodes) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        switch (primaryCode) {
            case Keyboard.KEYCODE_DELETE:
                CharSequence selectedText = ic.getSelectedText(0);
                if (TextUtils.isEmpty(selectedText)) {
                    // no selection, so delete previous character
                    ic.deleteSurroundingText(1, 0);
                } else {
                    // delete the selection
                    ic.commitText("", 1);
                }
                break;
            case Keyboard.KEYCODE_DONE:
                if (multiline) {
                    ic.commitText("\n", 1);
                } else {
                    ic.performEditorAction(EditorInfo.IME_ACTION_GO);
                }
                break;
            case Keyboard.KEYCODE_SHIFT:
                caps = !caps;
                keyboard.setShifted(caps);
                keyboardView.invalidateAllKeys();
                break;
            case Keyboard.KEYCODE_MODE_CHANGE:
                keyboardMode = (keyboardMode + 1) % 2;
                if (keyboardMode == 1) {
                    keyboard = keyboardSymbol;
                } else {
                    keyboard = keyboardLetter;
                }
                keyboardView.setKeyboard(keyboard);
                for (Keyboard.Key key : keyboard.getKeys()) {
                    if (Arrays.stream(key.codes).anyMatch(value -> value == -4)) {
                        key.iconPreview = null;
                        key.pressed = true;
                    }
                }
                break;
            default:
                char code = (char) primaryCode;
                if (Character.isLetter(code) && caps) code = Character.toUpperCase(code);
                ic.commitText(String.valueOf(code), 1);
                if (caps) {
                    caps = false;
                    keyboard.setShifted(false);
                    keyboardView.invalidateAllKeys();
                }
        }
    }

    @Override
    public void onPress(int primaryCode) {
        Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(5, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(5);
        }
    }

    @Override
    public void onRelease(int primaryCode) { }

    @Override
    public void onText(CharSequence text) { }

    @Override
    public void swipeLeft() { }

    @Override
    public void swipeRight() { }

    @Override
    public void swipeDown() { }

    @Override
    public void swipeUp() { }

    @Override
    public void onStartInputView(EditorInfo editorInfo, boolean restarting) {
        super.onStartInputView(editorInfo, restarting);
        multiline = Arrays.stream(new int[]{InputType.TYPE_CLASS_TEXT + InputType.TYPE_TEXT_FLAG_IME_MULTI_LINE, InputType.TYPE_CLASS_TEXT + InputType.TYPE_TEXT_FLAG_MULTI_LINE}).anyMatch(value -> value == editorInfo.inputType);
    }
}
