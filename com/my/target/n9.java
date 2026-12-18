package com.my.target;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class n9 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x8 f9523c;
    public final w7 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f9528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WeakReference<View> f9529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<p9> f9530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f9531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9537r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<w8> f9539u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f9538s = 0;
    public float t = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f9521a = new defpackage.b(this, 21);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f9522b = new a.h(this, 13);

    public static abstract class a {
        public void a() {
        }

        public void a(boolean z10) {
        }
    }

    public n9(l9 l9Var, x8 x8Var, boolean z10) {
        this.f9526g = l9Var.c() * 100.0f;
        this.f9527h = (long) (l9Var.a() * 1000.0f);
        this.f9523c = x8Var;
        this.f9524e = z10;
        float fB = l9Var.b();
        this.d = fB == 1.0f ? w7.d : w7.a((int) (fB * 1000.0f));
        ArrayList<w8> arrayListB = x8Var.b("viewabilityDuration");
        this.f9539u = arrayListB;
        this.f9525f = !arrayListB.isEmpty();
    }

    public static double a(View view) {
        if (view == null || view.getVisibility() != 0 || view.getWindowVisibility() != 0 || view.getParent() == null || view.getAlpha() < 0.5f) {
            return 0.0d;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (height <= 0 || width <= 0) {
            return 0.0d;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return 0.0d;
        }
        return ((double) (rect.height() * rect.width())) / (((double) (width * height)) / 100.0d);
    }

    public static n9 a(l9 l9Var, x8 x8Var) {
        return new n9(l9Var, x8Var, true);
    }

    public static n9 a(l9 l9Var, x8 x8Var, boolean z10) {
        return new n9(l9Var, x8Var, z10);
    }

    public final long a() {
        return System.currentTimeMillis() - this.f9538s;
    }

    public final void a(float f10, long j10, Context context) {
        this.f9534o = false;
        this.f9537r = true;
        float fMin = Math.min(j10, 60000L) / 1000.0f;
        String strValueOf = String.valueOf((int) f10);
        String str = String.format(Locale.getDefault(), "%.1f", Float.valueOf(fMin));
        HashMap map = new HashMap();
        map.put("viewability_percent", strValueOf);
        map.put("viewability_duration", str);
        c9.a("ViewabilityTracker: Sending ViewabilityDuration stat (percent = " + strValueOf + ", duration = " + str + " sec)");
        y8.c(this.f9539u, map, context);
    }

    public final void a(Context context) {
        String strD = d9.d(context);
        if (strD != null) {
            y8.a(this.f9523c.a(strD), context);
        }
        y8.a(this.f9523c.b("show"), context);
        a aVar = this.f9528i;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void a(ViewGroup viewGroup) {
        d();
        try {
            p9 p9Var = new p9(viewGroup.getContext());
            d9.b(p9Var, "viewability_view");
            viewGroup.addView(p9Var);
            p9Var.setStateChangedListener(new q8.m(this, 8));
            this.f9530k = new WeakReference<>(p9Var);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("NativeAdViewController: Unable to add Viewability View - "));
            this.f9530k = null;
        }
    }

    public void a(a aVar) {
        this.f9528i = aVar;
    }

    public final void a(boolean z10) {
        if (this.f9532m == z10) {
            return;
        }
        this.f9532m = z10;
        a aVar = this.f9528i;
        if (aVar != null) {
            aVar.a(z10);
        }
    }

    public void b() {
        WeakReference<View> weakReference = this.f9529j;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null) {
            c9.a("ViewabilityTracker: Tracking view disappeared");
            h();
            return;
        }
        float fA = (float) a(view);
        this.t = Math.max(this.t, fA);
        a(k1.a(fA, this.f9526g) != -1);
        if (this.f9535p) {
            return;
        }
        if (!this.f9532m) {
            this.f9538s = 0L;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f9538s == 0) {
            this.f9538s = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.f9538s < this.f9527h) {
            c9.a("ViewabilityTracker: not enough time for show");
            return;
        }
        this.f9535p = true;
        if (this.f9525f) {
            f();
        }
        if (this.f9524e) {
            if (this.f9525f) {
                g();
            } else {
                h();
            }
        }
        a(view.getContext());
    }

    public void b(View view) {
        if (this.f9533n) {
            return;
        }
        if (this.f9535p && this.f9524e) {
            return;
        }
        this.f9533n = true;
        this.f9538s = 0L;
        this.f9529j = new WeakReference<>(view);
        this.f9531l = view.getContext().getApplicationContext();
        if (!this.f9536q) {
            y8.a(this.f9523c.b("render"), view.getContext());
            this.f9536q = true;
        }
        b();
        if (this.f9535p && this.f9524e) {
            return;
        }
        this.d.a(this.f9521a);
        if (view instanceof ViewGroup) {
            a((ViewGroup) view);
        }
    }

    public void b(boolean z10) {
        WeakReference<p9> weakReference = this.f9530k;
        if (weakReference == null) {
            c9.a("ViewabilityTracker: weak reference of help view is null");
            return;
        }
        p9 p9Var = weakReference.get();
        if (p9Var == null) {
            c9.a("ViewabilityTracker: help view is null");
            this.f9530k = null;
            return;
        }
        WeakReference<View> weakReference2 = this.f9529j;
        View view = weakReference2 != null ? weakReference2.get() : null;
        ViewParent parent = p9Var.getParent();
        if (parent == null || parent != view) {
            c9.a("ViewabilityTracker: onStateChanged viewParent is null or not equals to rootView");
            p9Var.setStateChangedListener(null);
            this.f9530k.clear();
            this.f9530k = null;
            return;
        }
        if (!z10) {
            c(true);
            a(false);
            g();
            return;
        }
        if (this.f9535p && !this.f9537r) {
            c();
            if (!this.f9533n) {
                return;
            }
        }
        b();
        if (e()) {
            return;
        }
        this.d.a(this.f9521a);
    }

    public void c() {
        c(false);
    }

    public final void c(boolean z10) {
        Context context;
        if (!this.f9525f || this.f9537r || !this.f9535p || (context = this.f9531l) == null) {
            return;
        }
        long jA = a();
        if (!z10) {
            WeakReference<View> weakReference = this.f9529j;
            View view = weakReference != null ? weakReference.get() : null;
            if (view == null) {
                c9.a("ViewabilityTracker: Tracking view disappeared");
                h();
                return;
            }
            float fA = (float) a(view);
            this.t = Math.max(this.t, fA);
            if (k1.a(fA, this.f9526g) != -1 && jA < 60000) {
                c9.a("ViewabilityTracker: No need sendViewabilityDuration");
                return;
            }
        }
        a(this.t, jA, context);
        if (e()) {
            h();
        } else {
            i();
        }
    }

    public final void d() {
        WeakReference<p9> weakReference = this.f9530k;
        if (weakReference == null) {
            return;
        }
        p9 p9Var = weakReference.get();
        this.f9530k = null;
        if (p9Var == null) {
            return;
        }
        p9Var.setStateChangedListener(null);
        ViewParent parent = p9Var.getParent();
        if (parent == null) {
            return;
        }
        ((ViewGroup) parent).removeView(p9Var);
    }

    public final boolean e() {
        return (this.f9535p && this.f9524e) && (this.f9537r || !this.f9525f);
    }

    public final void f() {
        if (this.f9534o || this.f9537r) {
            return;
        }
        this.f9534o = true;
        this.d.a(this.f9522b);
    }

    public final void g() {
        this.d.b(this.f9521a);
    }

    public void h() {
        c(true);
        this.f9532m = false;
        this.f9533n = false;
        g();
        i();
        d();
        this.f9529j = null;
        this.f9531l = null;
    }

    public final void i() {
        this.f9534o = false;
        this.d.b(this.f9522b);
    }
}
