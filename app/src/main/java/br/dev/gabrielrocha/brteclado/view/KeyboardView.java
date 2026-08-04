package br.dev.gabrielrocha.brteclado.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import br.dev.gabrielrocha.brteclado.model.Keyboard;
import br.dev.gabrielrocha.brteclado.model.Row;

public class KeyboardView extends LinearLayout {
    private OnKeyboardActionListener listener;

    public KeyboardView(Context context) {
        super(context);
        init();
    }

    public KeyboardView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setOrientation(VERTICAL);
        setPadding(dp(3), dp(4), dp(3), dp(4));
    }

    public void setOnKeyboardActionListener(OnKeyboardActionListener listener) {
        this.listener = listener;
    }

    public void setKeyboard(Keyboard keyboard) {
        removeAllViews();
        for (Row row : keyboard.getRows()) {
            addView(new KeyboardRowView(getContext(), keyboard, row, listener));
        }
    }

    public void refresh() {
        for (int i = 0; i < getChildCount(); i++) {
            ((KeyboardRowView) getChildAt(i)).refresh();
        }
    }

    private int dp(float dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
