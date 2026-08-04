package br.dev.gabrielrocha.brteclado.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import br.dev.gabrielrocha.brteclado.model.Key;

public class PopupCharactersWindow {

    public interface OnCharacterSelectedListener {
        void onCharacterSelected(char c);
    }

    private final Context context;

    public PopupCharactersWindow(Context context) {
        this.context = context;
    }

    public void show(
            View anchor,
            Key key,
            OnCharacterSelectedListener listener) {

        String chars = key.getPopupCharacters();

        if (chars == null || chars.isEmpty())
            return;

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.HORIZONTAL);

        PopupWindow popup = new PopupWindow(
                layout,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true);

        for (char c : chars.toCharArray()) {

            Button button = new Button(context);
            button.setText(String.valueOf(c));

            button.setOnClickListener(v -> {
                listener.onCharacterSelected(c);
                popup.dismiss();
            });

            layout.addView(button);
        }

        popup.showAsDropDown(anchor);
    }
}
