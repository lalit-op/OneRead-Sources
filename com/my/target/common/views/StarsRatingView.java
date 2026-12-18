package com.my.target.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import com.my.target.c9;
import defpackage.a;

/* JADX INFO: loaded from: classes2.dex */
public class StarsRatingView extends View {
    private static final float ACCURACY = 0.2f;
    private static final int GRAY = -3355444;
    private static final int ORANGE = -552162;
    private static final float RAY_LENGTH = 0.45f;
    private static final Paint STAR_PAINT;
    private boolean bitmapCreating;
    private float rating;
    private float starPadding;
    private int starSize;
    private Bitmap starsBitmap;

    static {
        Paint paint = new Paint();
        STAR_PAINT = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public StarsRatingView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createBitmap() {
        if (this.starSize <= 0) {
            return;
        }
        int iFloor = (int) Math.floor(this.rating);
        int iCeil = (int) Math.ceil(5.0f - this.rating);
        float f10 = iFloor;
        boolean z10 = this.rating - f10 >= ACCURACY;
        try {
            int i10 = this.starSize;
            this.starsBitmap = Bitmap.createBitmap((int) ((i10 + this.starPadding) * 5.0f), i10, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.starsBitmap);
            drawStars(0, this.starSize, ORANGE, canvas, iFloor);
            int i11 = this.starSize;
            int i12 = (int) (((i11 + this.starPadding) * f10) + 0);
            drawStars(i12, i11, GRAY, canvas, iCeil);
            if (z10) {
                int i13 = this.starSize;
                double d = this.rating;
                drawOrangePartStar(i12, i13, (float) (d - Math.floor(d)), canvas);
            }
            invalidate();
            this.bitmapCreating = false;
        } catch (OutOfMemoryError unused) {
            c9.a("StarsRatingView: Unable to create rating bitmap because of OOME");
        }
    }

    private void drawOrangePartStar(int i10, int i11, float f10, Canvas canvas) {
        Paint paint = STAR_PAINT;
        paint.setColor(ORANGE);
        Path pathDrawStarPath = drawStarPath(0, i11 / 2, 1);
        float f11 = i11 * f10;
        Rect rect = new Rect(i10, 0, (int) (i10 + f11), i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f11, i11, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawPath(pathDrawStarPath, paint);
        canvas.drawBitmap(bitmapCreateBitmap, (Rect) null, rect, paint);
    }

    private Path drawStarPath(int i10, float f10, int i11) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        int i12 = 0;
        while (i12 < i11) {
            float f11 = i12;
            float f12 = (f11 * this.starPadding) + (f11 * f10 * 2.0f) + i10 + f10;
            float f13 = RAY_LENGTH * f10;
            double d = f12;
            double d10 = f10;
            float f14 = 2.0f * f10;
            path.moveTo((float) ((Math.sin(0.0d) * d10) + d), f14 - ((float) ((Math.cos(0.0d) * d10) + d10)));
            double d11 = f13;
            path.lineTo((float) ((Math.sin(0.6283185307179586d) * d11) + d), f14 - ((float) ((Math.cos(0.6283185307179586d) * d11) + d10)));
            int i13 = 1;
            while (i13 < 5) {
                double d12 = ((double) i13) * 1.2566370614359172d;
                path.lineTo((float) ((Math.sin(d12) * d10) + d), f14 - ((float) ((Math.cos(d12) * d10) + d10)));
                double d13 = d12 + 0.6283185307179586d;
                path.lineTo((float) ((Math.sin(d13) * d11) + d), f14 - ((float) ((Math.cos(d13) * d11) + d10)));
                i13++;
                i12 = i12;
            }
            i12++;
        }
        path.close();
        return path;
    }

    private void drawStars(int i10, int i11, int i12, Canvas canvas, int i13) {
        Paint paint = STAR_PAINT;
        paint.setColor(i12);
        canvas.drawPath(drawStarPath(i10, i11 / 2, i13), paint);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.rating > 0.0f) {
            Bitmap bitmap = this.starsBitmap;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            } else {
                if (this.starSize <= 0 || this.bitmapCreating) {
                    return;
                }
                this.bitmapCreating = true;
                post(new a(this, 16));
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int size = this.starSize;
        if (size <= 0) {
            size = View.MeasureSpec.getSize(i11);
            this.starSize = size;
        }
        setMeasuredDimension((int) ((this.starPadding * 4.0f) + (size * 5)), size);
    }

    public void setRating(float f10) {
        setContentDescription(Float.toString(f10));
        if (f10 > 5.0f || f10 < 0.0f) {
            c9.a("StarsRatingView: Rating is out of bounds - " + f10);
            this.rating = 0.0f;
        } else {
            this.rating = f10;
        }
        invalidate();
    }

    public void setStarSize(int i10) {
        this.starSize = i10;
    }

    public void setStarsPadding(float f10) {
        this.starPadding = f10;
    }
}
