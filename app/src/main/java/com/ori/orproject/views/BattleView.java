package com.ori.orproject.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;

import com.ori.orproject.Model.Unit;

import java.util.ArrayList;
import java.util.List;

public class BattleView extends View {

    private Paint paint;
    private PorterDuffColorFilter redFlashFilter;
    private Bitmap backgroundBitmap;
    private List<Unit> units = new ArrayList<>();
    private Bitmap[] unitSprites;

    public BattleView(Context context) {
        super(context);
        init();
    }

    public BattleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        redFlashFilter = new PorterDuffColorFilter(Color.RED, PorterDuff.Mode.SRC_ATOP);
        unitSprites = new Bitmap[8]; // בהתאם למספר הדמויות שלך
    }

    public void setUnits(List<Unit> units) {
        this.units = units;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // 1. ציור הרקע (אם הוגדר)
        if (backgroundBitmap != null) {
            canvas.drawBitmap(backgroundBitmap, 0, 0, null);
        }

        // 2. מעבר על כל היחידות וציור שלהן
        if (units == null) return;

        for (Unit unit : units) {
            if (!unit.isAlive()) continue;

            int index = unit.getUnitIndex();
            Bitmap sprite = null;
            if (unitSprites != null && index >= 0 && index < unitSprites.length) {
                sprite = unitSprites[index];
            }

            if (sprite != null) {
                if (unit.isFlashing()) {
                    paint.setColorFilter(redFlashFilter);
                } else {
                    paint.setColorFilter(null);
                }

                float drawX = unit.getX() - (sprite.getWidth() / 2f);
                float drawY = unit.getY() - (sprite.getHeight() / 2f);

                canvas.drawBitmap(sprite, drawX, drawY, paint);
                paint.setColorFilter(null);
            }
        }
    }
}
