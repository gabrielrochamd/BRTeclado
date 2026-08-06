package br.dev.gabrielrocha.brteclado.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

import br.dev.gabrielrocha.brteclado.model.Key;
import br.dev.gabrielrocha.brteclado.model.Keyboard;
import br.dev.gabrielrocha.brteclado.model.Row;

public class KeyboardView extends View {
    private final Paint keyPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Keyboard keyboard;
    private OnKeyboardActionListener listener;
    private Key pressedKey;

    public KeyboardView(Context context) {
        super(context);
        init();
    }

    public KeyboardView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setClickable(true);
        keyPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(sp(20));
    }

    public void setKeyboard(Keyboard keyboard) {
        this.keyboard = keyboard;
        calculateKeyBounds();
        invalidate();
    }

    public void setOnKeyboardActionListener(OnKeyboardActionListener listener) {
        this.listener = listener;
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        for (List<KeyHitbox> row : rows) {
            for (KeyHitbox hitbox : row) {
                drawKey(canvas, hitbox.key, hitbox.bounds);
            }
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        // Altura de cada linha (56dp é um bom ponto de partida)
        int keyHeight = dp(56);
        int rows = keyboard != null ? keyboard.getRows().size() : 4;
        int height = keyHeight * rows + dp(8);
        setMeasuredDimension(resolveSize(width, widthMeasureSpec), resolveSize(height, heightMeasureSpec));
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        calculateKeyBounds();
    }

    private void drawKey(Canvas canvas, Key key, RectF rect) {
        if (key == pressedKey) keyPaint.setColor(0xffd7d7d7);
        else keyPaint.setColor(0xffffffff);
        canvas.drawRoundRect(rect, dp(10), dp(10), keyPaint);
        String label = key.getDisplayLabel(keyboard);
        Paint.FontMetrics fm = textPaint.getFontMetrics();
        float x = rect.centerX();
        float y = rect.centerY() - (fm.ascent + fm.descent) / 2f;
        canvas.drawText(label, x, y, textPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                RectF oldBounds = getBounds(pressedKey);
                pressedKey = findKey(event.getX(), event.getY());
                ;
                RectF newBounds = getBounds(pressedKey);
                invalidate(oldBounds);
                invalidate(newBounds);
                return true;
            case MotionEvent.ACTION_MOVE:
                Key newKey = findKey(event.getX(), event.getY());
                if (newKey != pressedKey) {
                    RectF oldBounds2 = getBounds(pressedKey);
                    pressedKey = newKey;
                    RectF newBounds2 = getBounds(pressedKey);
                    invalidate(oldBounds2);
                    invalidate(newBounds2);
                }
                return true;
            case MotionEvent.ACTION_UP:
                if (pressedKey != null && listener != null) {
                    listener.onKey(pressedKey);
                }
                pressedKey = null;
                invalidate();
                return true;
            case MotionEvent.ACTION_CANCEL:
                pressedKey = null;
                invalidate();
                return true;
        }
        return super.onTouchEvent(event);
    }

    private Key findKey(float x, float y) {
        int row = (int) (y / rowHeight);
        if (row < 0 || row >= rows.size()) return null;
        List<KeyHitbox> hitboxes = rows.get(row);
        int low = 0;
        int high = hitboxes.size() - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            KeyHitbox hitbox = hitboxes.get(mid);
            if (x < hitbox.left) {
                high = mid - 1;
            } else if (x > hitbox.right) {
                low = mid + 1;
            } else {
                return hitbox.key;
            }
        }
        return null;
    }

    private int dp(int value) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value, getResources().getDisplayMetrics()));
    }

    private float sp(int value) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, value, getResources().getDisplayMetrics());
    }

    private static class KeyHitbox {
        Key key;
        RectF bounds;
        float left;
        float right;
    }

    private final List<List<KeyHitbox>> rows = new ArrayList<>();

    private float rowHeight;

    private void calculateKeyBounds() {
        rows.clear();
        if (keyboard == null || getWidth() == 0 || getHeight() == 0) return;
        rowHeight = getHeight() / (float) keyboard.getRows().size();
        float y = 0;
        for (Row row : keyboard.getRows()) {
            List<KeyHitbox> hitboxes = new ArrayList<>();
            float totalWeight = 0;
            for (Key key : row.getKeys())
                totalWeight += key.getWeight();
            float x = 0;
            for (Key key : row.getKeys()) {
                float width = getWidth() * key.getWeight() / totalWeight;
                KeyHitbox hitbox = new KeyHitbox();
                hitbox.key = key;
                hitbox.bounds = new RectF(x + dp(2), y + dp(2), x + width - dp(2), y + rowHeight - dp(2));
                hitbox.left = hitbox.bounds.left;
                hitbox.right = hitbox.bounds.right;
                hitboxes.add(hitbox);
                x += width;
            }
            rows.add(hitboxes);
            y += rowHeight;
        }
    }

    private RectF getBounds(Key key) {
        if (key == null) return null;
        for (List<KeyHitbox> row : rows) {
            for (KeyHitbox hitbox : row) {
                if (hitbox.key == key) return hitbox.bounds;
            }
        }
        return null;
    }

    private void invalidate(RectF rect) {
        if (rect == null) return;
        invalidate((int) rect.left, (int) rect.top, (int) Math.ceil(rect.right), (int) Math.ceil(rect.bottom));
    }
}
