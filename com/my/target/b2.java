package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class b2 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f8791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f8792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorFilter f8793c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f8795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8797h;

    public b2(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f8792b = paint;
        paint.setFilterBitmap(true);
        this.d = d9.a();
        this.f8794e = d9.a(10, context);
        this.f8791a = new Rect();
        this.f8793c = new LightingColorFilter(-3355444, 1);
    }

    public void a(Bitmap bitmap, boolean z10) {
        int width;
        this.f8795f = bitmap;
        if (bitmap != null) {
            if (z10) {
                float f10 = this.d > 1.0f ? 2.0f : 1.0f;
                this.f8797h = (int) ((bitmap.getHeight() / f10) * this.d);
                width = (int) ((this.f8795f.getWidth() / f10) * this.d);
            } else {
                this.f8796g = bitmap.getWidth();
                this.f8797h = this.f8795f.getHeight();
            }
            requestLayout();
        }
        width = 0;
        this.f8797h = 0;
        this.f8796g = width;
        requestLayout();
    }

    public int getPadding() {
        return this.f8794e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f8795f != null) {
            Rect rect = this.f8791a;
            int i10 = this.f8794e;
            rect.left = i10;
            rect.top = i10;
            rect.right = getMeasuredWidth() - this.f8794e;
            this.f8791a.bottom = getMeasuredHeight() - this.f8794e;
            canvas.drawBitmap(this.f8795f, (Rect) null, this.f8791a, this.f8792b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i14 = this.f8794e * 2;
        int i15 = size - i14;
        int i16 = size2 - i14;
        if (this.f8795f == null || (i12 = this.f8796g) <= 0 || (i13 = this.f8797h) <= 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        float f10 = i12;
        float f11 = i13;
        float f12 = f10 / f11;
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (mode == 0 && mode2 == 0) {
            i15 = i12;
            i16 = i13;
        } else if (mode == 0) {
            i15 = (int) (i16 * f12);
        } else {
            float f13 = i15;
            if (mode2 == 0) {
                i16 = (int) (f13 / f12);
            } else {
                float f14 = f13 / f10;
                float f15 = i16;
                if (Math.min(f14, f15 / f11) != f14 || f12 <= 0.0f) {
                    i15 = (int) (f15 * f12);
                } else {
                    i16 = (int) (f13 / f12);
                }
            }
        }
        int i17 = this.f8794e * 2;
        setMeasuredDimension(i15 + i17, i16 + i17);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Paint paint;
        ColorFilter colorFilter;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            } else if (motionEvent.getX() >= 0.0f && motionEvent.getX() <= getMeasuredWidth() && motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                performClick();
            }
            paint = this.f8792b;
            colorFilter = null;
        } else {
            paint = this.f8792b;
            colorFilter = this.f8793c;
        }
        paint.setColorFilter(colorFilter);
        invalidate();
        return true;
    }

    public void setPadding(int i10) {
        this.f8794e = i10;
    }
}
