package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f7678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f7679c;
    public c.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f7680e;

    public interface a {
        void c(Canvas canvas);

        boolean d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f7677a = aVar;
        View view = (View) aVar;
        this.f7678b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f7679c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    public final void a(Canvas canvas) {
        boolean z10;
        c.d dVar = this.d;
        boolean z11 = false;
        if (dVar == null) {
            z10 = true;
        } else {
            if (dVar.f7687c == Float.MAX_VALUE) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        boolean z12 = !z10;
        Paint paint = this.f7679c;
        this.f7677a.c(canvas);
        if (z12) {
            if (Color.alpha(paint.getColor()) != 0) {
                View view = this.f7678b;
                canvas.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            }
        } else {
            if (Color.alpha(paint.getColor()) != 0) {
                View view2 = this.f7678b;
                canvas.drawRect(0.0f, 0.0f, view2.getWidth(), view2.getHeight(), paint);
            }
        }
        Drawable drawable = this.f7680e;
        if (drawable != null && this.d != null) {
            z11 = true;
        }
        if (z11) {
            Rect bounds = drawable.getBounds();
            float fWidth = this.d.f7685a - (bounds.width() / 2.0f);
            float fHeight = this.d.f7686b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f7680e.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    public final int b() {
        return this.f7679c.getColor();
    }

    public final c.d c() {
        c.d dVar = this.d;
        if (dVar == null) {
            return null;
        }
        c.d dVar2 = new c.d(dVar);
        if (dVar2.f7687c == Float.MAX_VALUE) {
            float f10 = dVar2.f7685a;
            float f11 = dVar2.f7686b;
            View view = this.f7678b;
            dVar2.f7687c = fd.b.u(f10, f11, view.getWidth(), view.getHeight());
        }
        return dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    public final boolean d() {
        boolean z10;
        if (!this.f7677a.d()) {
            return false;
        }
        c.d dVar = this.d;
        if (dVar == null) {
            z10 = true;
        } else {
            if (dVar.f7687c == Float.MAX_VALUE) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return !(z10 ^ true);
    }

    public final void e(Drawable drawable) {
        this.f7680e = drawable;
        this.f7678b.invalidate();
    }

    public final void f(int i10) {
        this.f7679c.setColor(i10);
        this.f7678b.invalidate();
    }

    public final void g(c.d dVar) {
        View view = this.f7678b;
        if (dVar == null) {
            this.d = null;
        } else {
            c.d dVar2 = this.d;
            if (dVar2 == null) {
                this.d = new c.d(dVar);
            } else {
                float f10 = dVar.f7685a;
                float f11 = dVar.f7686b;
                float f12 = dVar.f7687c;
                dVar2.f7685a = f10;
                dVar2.f7686b = f11;
                dVar2.f7687c = f12;
            }
            if (dVar.f7687c + 1.0E-4f >= fd.b.u(dVar.f7685a, dVar.f7686b, (float) view.getWidth(), (float) view.getHeight())) {
                this.d.f7687c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
