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
public class c2 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f8854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f8855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorFilter f8856c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f8858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8860h;

    public c2(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f8855b = paint;
        paint.setFilterBitmap(true);
        this.d = d9.a();
        this.f8857e = d9.a(10, context);
        this.f8854a = new Rect();
        this.f8856c = new LightingColorFilter(-3355444, 1);
    }

    public void a(Bitmap bitmap, boolean z10) {
        int width;
        this.f8858f = bitmap;
        if (bitmap != null) {
            if (z10) {
                float f10 = this.d > 1.0f ? 2.0f : 1.0f;
                this.f8860h = (int) ((bitmap.getHeight() / f10) * this.d);
                width = (int) ((this.f8858f.getWidth() / f10) * this.d);
            } else {
                this.f8859g = bitmap.getWidth();
                this.f8860h = this.f8858f.getHeight();
            }
            int i10 = this.f8859g;
            int i11 = this.f8857e * 2;
            setMeasuredDimension(i10 + i11, this.f8860h + i11);
            requestLayout();
        }
        width = 0;
        this.f8860h = 0;
        this.f8859g = width;
        int i12 = this.f8859g;
        int i13 = this.f8857e * 2;
        setMeasuredDimension(i12 + i13, this.f8860h + i13);
        requestLayout();
    }

    public int getPadding() {
        return this.f8857e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f8858f;
        if (bitmap != null) {
            Rect rect = this.f8854a;
            int i10 = this.f8857e;
            rect.left = i10;
            rect.top = i10;
            rect.right = this.f8859g + i10;
            rect.bottom = this.f8860h + i10;
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.f8855b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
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
            paint = this.f8855b;
            colorFilter = null;
        } else {
            paint = this.f8855b;
            colorFilter = this.f8856c;
        }
        paint.setColorFilter(colorFilter);
        invalidate();
        return true;
    }
}
