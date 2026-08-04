package br.dev.gabrielrocha.brteclado.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;

import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

import br.dev.gabrielrocha.brteclado.R;
import br.dev.gabrielrocha.brteclado.model.Key;
import br.dev.gabrielrocha.brteclado.model.Keyboard;
import br.dev.gabrielrocha.brteclado.model.ShiftState;

public class KeyView extends AppCompatButton {

    private Keyboard keyboard;
    private Key key;

    private OnKeyboardActionListener listener;

    public KeyView(Context context) {
        super(context);
        setAllCaps(false);
        setMinHeight(0);
        setMinimumHeight(0);
        setPadding(0, 0, 0, 0);
        setBackgroundResource(R.drawable.key_background);setTextSize(20);
        setTypeface(Typeface.DEFAULT);
        setTextColor(Color.BLACK);
        setAllCaps(false);
        setBackgroundResource(R.drawable.key_background);
        setGravity(Gravity.CENTER);
        ViewCompat.setElevation(this, dp(1));
    }

    public void setKeyboard(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public void setListener(OnKeyboardActionListener listener) {
        this.listener = listener;
    }

    public void setKey(Key key) {
        this.key = key;
        refresh();
        setOnClickListener(v -> handleClick());
        setOnLongClickListener(v -> {
            if (!key.hasPopup())
                return false;
            new PopupCharactersWindow(getContext()).show(this, key, c -> listener.onKey(key));
            return true;
        });
    }

    public void refresh() {
        setText(key.getDisplayLabel(keyboard));
        setActivated(keyboard.getShiftState() == ShiftState.CAPS_LOCK && key.getCode() == Key.CODE_SHIFT);
    }

    private void handleClick() {
        listener.onKey(key);
    }

    private int dp(float dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
