package com.my.target;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class p9 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f9662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9664c;

    public interface a {
        void a(boolean z10);
    }

    public p9(Context context) {
        super(context);
    }

    public final void a() {
        boolean z10;
        a aVar = this.f9662a;
        if (aVar == null) {
            return;
        }
        if (b()) {
            z10 = true;
        } else if (this.f9664c) {
            return;
        } else {
            z10 = false;
        }
        aVar.a(z10);
    }

    public final void a(boolean z10) {
        this.f9663b = z10;
        this.f9664c = hasWindowFocus();
        a();
    }

    public boolean b() {
        return this.f9663b && this.f9664c;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(true);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(false);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(1, 1);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        this.f9664c = z10;
        a();
    }

    public void setStateChangedListener(a aVar) {
        this.f9662a = aVar;
    }
}
