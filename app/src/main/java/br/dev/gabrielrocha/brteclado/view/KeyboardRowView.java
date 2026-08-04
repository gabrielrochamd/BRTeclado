package br.dev.gabrielrocha.brteclado.view;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;

import android.content.Context;
import android.widget.LinearLayout;

import br.dev.gabrielrocha.brteclado.model.Key;
import br.dev.gabrielrocha.brteclado.model.Keyboard;
import br.dev.gabrielrocha.brteclado.model.Row;

public class KeyboardRowView extends LinearLayout {
    private final Keyboard keyboard;
    private final Row row;
    private final OnKeyboardActionListener listener;

    public KeyboardRowView(Context context, Keyboard keyboard, Row row, OnKeyboardActionListener listener) {
        super(context);
        this.keyboard = keyboard;
        this.row = row;
        this.listener = listener;
        setOrientation(HORIZONTAL);
        LayoutParams params = new LayoutParams(MATCH_PARENT, 0, 1f);
        params.topMargin = dp(2);
        params.bottomMargin = dp(2);
        setLayoutParams(params);
        buildViews();
    }

    private void buildViews() {
        removeAllViews();
        for (Key key : row.getKeys()) {
            KeyView keyView = new KeyView(getContext());
            keyView.setKeyboard(keyboard);
            keyView.setKey(key);
            keyView.setListener(listener);
            LayoutParams params = new LayoutParams( 0, MATCH_PARENT, key.getWeight());
            params.setMargins(dp(2), dp(2), dp(2), dp(2));
            addView(keyView, params);
        }
    }

    public void refresh() {
        for (int i = 0; i < getChildCount(); i++) {
            ((KeyView) getChildAt(i)).refresh();
        }
    }

    private int dp(float dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
