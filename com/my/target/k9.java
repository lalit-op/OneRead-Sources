package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class k9 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f9365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9367c;
    public final d9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f9368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9374k;

    public k9(Context context) {
        super(context);
        this.f9365a = new Paint();
        this.f9366b = new Paint();
        this.f9367c = new Paint();
        this.f9368e = new RectF();
        this.f9369f = 0L;
        this.f9370g = 0.0f;
        this.f9371h = 0.0f;
        this.f9372i = 230.0f;
        this.f9373j = false;
        this.d = d9.e(context);
    }

    public final void a() {
        this.f9365a.setColor(-1);
        this.f9365a.setAntiAlias(true);
        this.f9365a.setStyle(Paint.Style.STROKE);
        this.f9365a.setStrokeWidth(this.d.b(1));
        this.f9366b.setColor(-2013265920);
        this.f9366b.setAntiAlias(true);
        this.f9366b.setStyle(Paint.Style.FILL);
        this.f9366b.setStrokeWidth(this.d.b(4));
    }

    public final void a(int i10, int i11) {
        this.f9368e = new RectF(this.d.b(1) + getPaddingLeft(), this.d.b(1) + getPaddingTop(), (i10 - getPaddingRight()) - this.d.b(1), (i11 - getPaddingBottom()) - this.d.b(1));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z10;
        super.onDraw(canvas);
        canvas.drawOval(this.f9368e, this.f9366b);
        if (this.f9370g != this.f9371h) {
            this.f9370g = Math.min(this.f9370g + (((SystemClock.uptimeMillis() - this.f9369f) / 1000.0f) * this.f9372i), this.f9371h);
            this.f9369f = SystemClock.uptimeMillis();
            z10 = true;
        } else {
            z10 = false;
        }
        canvas.drawArc(this.f9368e, -90.0f, isInEditMode() ? 360.0f : this.f9370g, false, this.f9365a);
        this.f9367c.setColor(-1);
        this.f9367c.setTextSize(this.d.b(12));
        this.f9367c.setTextAlign(Paint.Align.CENTER);
        this.f9367c.setAntiAlias(true);
        canvas.drawText(String.valueOf(this.f9374k), (int) this.f9368e.centerX(), (int) (this.f9368e.centerY() - ((this.f9367c.ascent() + this.f9367c.descent()) / 2.0f)), this.f9367c);
        if (z10) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.d.b(28);
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.d.b(28);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            paddingRight = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingRight = Math.min(paddingRight, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingBottom = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingBottom = Math.min(paddingBottom, size2);
        }
        setMeasuredDimension(paddingRight, paddingBottom);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        a(i10, i11);
        a();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            this.f9369f = SystemClock.uptimeMillis();
        }
    }

    public void setDigit(int i10) {
        this.f9374k = i10;
    }

    public void setMax(float f10) {
        if (f10 > 0.0f) {
            this.f9372i = 360.0f / f10;
        }
    }

    public void setProgress(float f10) {
        if (this.f9373j) {
            this.f9370g = 0.0f;
            this.f9373j = false;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        } else if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        float f11 = this.f9371h;
        if (f10 == f11) {
            return;
        }
        if (this.f9370g == f11) {
            this.f9369f = SystemClock.uptimeMillis();
        }
        this.f9371h = Math.min(f10 * 360.0f, 360.0f);
        invalidate();
    }
}
