package br.dev.gabrielrocha.brteclado;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicReference;

public class MyInputMethodService extends InputMethodService implements View.OnClickListener {
    private Accent pendingAccent;

    @Override
    @SuppressLint("ClickableViewAccessibility")
    public View onCreateInputView() {
        Context themedContext = new ContextThemeWrapper(getApplicationContext(), R.style.Theme_BRTeclado);
        LayoutInflater layoutInflater = LayoutInflater.from(themedContext);
        LinearLayout linearLayoutRoot = (LinearLayout) layoutInflater.inflate(R.layout.keyboard_view_2, null);
        ImageButton imageButtonBackspace = linearLayoutRoot.findViewById(R.id.imageButtonBackspace);
        setListenersForAllButtons(linearLayoutRoot);

        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = themedContext.getTheme();
        if (theme.resolveAttribute(R.attr.keyboardBackgroundTint, typedValue, true)) {
            int color = typedValue.data;
            Window window = getWindow().getWindow();
            if (window != null) window.setNavigationBarColor(color);
        }

        Timer timer = new Timer();
        AtomicReference<TimerTask> timerTask = new AtomicReference<>(new TimerTask() {
            @Override
            public void run() {
                InputConnection inputConnection = getCurrentInputConnection();
                CharSequence selectedText = inputConnection.getSelectedText(0);
                if (TextUtils.isEmpty(selectedText)) {
                    inputConnection.deleteSurroundingText(1, 0);
                } else {
                    inputConnection.commitText("", 1);
                }
            }
        });

        imageButtonBackspace.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    timer.schedule(timerTask.get(), 0, 200);
                    break;
                case MotionEvent.ACTION_UP:
                    timerTask.get().cancel();
                    timerTask.set(new TimerTask() {
                        @Override
                        public void run() {
                            InputConnection inputConnection = getCurrentInputConnection();
                            CharSequence selectedText = inputConnection.getSelectedText(0);
                            if (TextUtils.isEmpty(selectedText)) {
                                inputConnection.deleteSurroundingText(1, 0);
                            } else {
                                inputConnection.commitText("", 1);
                            }
                        }
                    });
                    break;
            }
            return false;
        });

        return linearLayoutRoot;
    }

    @Override
    public void onClick(View v) {
        Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(10, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(10);
        }

        InputConnection inputConnection = getCurrentInputConnection();

        if (v.getId() == R.id.imageButtonBackspace) {} else if (v.getId() == R.id.buttonNumbers) {
            // TODO: 27/07/2025 Implementar funcionalidade
        } else if (v.getId() == R.id.imageButtonSpace) {
            inputConnection.commitText(" ", 1);
        } else {
            if (v instanceof Button) {
                if (pendingAccent != null) {
                    switch (pendingAccent) {
                        case ACUTE:
                            switch (((Button) v).getText().toString()) {
                                case "A":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Á", 1);
                                    break;
                                case "E":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("É", 1);
                                    break;
                                case "I":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Í", 1);
                                    break;
                                case "O":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Ó", 1);
                                    break;
                                case "U":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Ú", 1);
                                    break;
                                default:
                                    inputConnection.commitText(((Button) v).getText(), 1);
                            }
                            break;
                        case CIRCUMFLEX:
                            switch (((Button) v).getText().toString()) {
                                case "A":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Â", 1);
                                    break;
                                case "E":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Ê", 1);
                                    break;
                                case "O":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Ô", 1);
                                    break;
                                default:
                                    inputConnection.commitText(((Button) v).getText(), 1);
                            }
                            break;
                        case GRAVE:
                            if (((Button) v).getText().toString().equals("A")) {
                                inputConnection.deleteSurroundingText(1, 0);
                                inputConnection.commitText("À", 1);
                            } else {
                                inputConnection.commitText(((Button) v).getText(), 1);
                            }
                            break;
                        case TILDE:
                            switch (((Button) v).getText().toString()) {
                                case "A":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Ã", 1);
                                    break;
                                case "O":
                                    inputConnection.deleteSurroundingText(1, 0);
                                    inputConnection.commitText("Õ", 1);
                                    break;
                                default:
                                    inputConnection.commitText(((Button) v).getText(), 1);
                            }
                            break;
                    }
                    pendingAccent = null;
                } else if (v.getId() == R.id.buttonAcute) {
                    pendingAccent = Accent.ACUTE;
                    inputConnection.commitText(((Button) v).getText(), 1);
                } else if (v.getId() == R.id.buttonCircumFlex) {
                    pendingAccent = Accent.CIRCUMFLEX;
                    inputConnection.commitText(((Button) v).getText(), 1);
                } else if (v.getId() == R.id.buttonGrave) {
                    pendingAccent = Accent.GRAVE;
                    inputConnection.commitText(((Button) v).getText(), 1);
                } else if (v.getId() == R.id.buttonTilde) {
                    pendingAccent = Accent.TILDE;
                    inputConnection.commitText(((Button) v).getText(), 1);
                } else {
                    inputConnection.commitText(((Button) v).getText(), 1);
                    pendingAccent = null;
                }
            }
        }
    }

    private void setListenersForAllButtons(View root) {
        if (root instanceof Button || root instanceof ImageButton) {
            root.setOnClickListener(this);
        } else if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                setListenersForAllButtons(group.getChildAt(i));
            }
        }
    }

    enum Accent {
        ACUTE, CIRCUMFLEX, GRAVE, TILDE
    }
}
