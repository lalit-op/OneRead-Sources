package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class j9 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f9305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9307c;
    public final d9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f9308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9315l;

    public j9(Context context) {
        super(context);
        this.f9305a = new Paint();
        this.f9306b = new Paint();
        this.f9307c = new Paint();
        this.f9308e = new RectF();
        this.f9309f = 0L;
        this.f9310g = 0.0f;
        this.f9311h = 0.0f;
        this.f9312i = 230.0f;
        this.f9313j = false;
        d9 d9VarE = d9.e(context);
        this.d = d9VarE;
        this.f9315l = d9VarE.b(28);
    }

    public final void a() {
        this.f9305a.setColor(-1);
        this.f9305a.setAntiAlias(true);
        this.f9305a.setStyle(Paint.Style.STROKE);
        this.f9305a.setStrokeWidth(this.d.b(1));
        this.f9306b.setColor(-2013265920);
        this.f9306b.setAntiAlias(true);
        this.f9306b.setStyle(Paint.Style.FILL);
        this.f9306b.setStrokeWidth(this.d.b(4));
    }

    public final void a(int i10, int i11) {
        this.f9308e = new RectF(this.d.b(1) + getPaddingLeft(), this.d.b(1) + getPaddingTop(), (i10 - getPaddingRight()) - this.d.b(1), (i11 - getPaddingBottom()) - this.d.b(1));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z10;
        super.onDraw(canvas);
        canvas.drawOval(this.f9308e, this.f9306b);
        if (this.f9310g != this.f9311h) {
            this.f9310g = Math.min(this.f9310g + (((SystemClock.uptimeMillis() - this.f9309f) / 1000.0f) * this.f9312i), this.f9311h);
            this.f9309f = SystemClock.uptimeMillis();
            z10 = true;
        } else {
            z10 = false;
        }
        canvas.drawArc(this.f9308e, -90.0f, isInEditMode() ? 360.0f : this.f9310g, false, this.f9305a);
        this.f9307c.setColor(-1);
        this.f9307c.setTextSize(this.d.b(12));
        this.f9307c.setTextAlign(Paint.Align.CENTER);
        this.f9307c.setAntiAlias(true);
        canvas.drawText(String.valueOf(this.f9314k), (int) this.f9308e.centerX(), (int) (this.f9308e.centerY() - ((this.f9307c.ascent() + this.f9307c.descent()) / 2.0f)), this.f9307c);
        if (z10) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.f9315l;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f9315l;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            paddingRight = Math.min(paddingRight, size);
        } else if (mode == 1073741824) {
            paddingRight = size;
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
            this.f9309f = SystemClock.uptimeMillis();
        }
    }

    public void setDigit(int i10) {
        this.f9314k = i10;
    }

    public void setMax(float f10) {
        if (f10 > 0.0f) {
            this.f9312i = 360.0f / f10;
        }
    }

    public void setProgress(float f10) {
        if (this.f9313j) {
            this.f9310g = 0.0f;
            this.f9313j = false;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        } else if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        float f11 = this.f9311h;
        if (f10 == f11) {
            return;
        }
        if (this.f9310g == f11) {
            this.f9309f = SystemClock.uptimeMillis();
        }
        this.f9311h = Math.min(f10 * 360.0f, 360.0f);
        invalidate();
    }

    public void setSize(int i10) {
        this.f9315l = i10;
    }
}
