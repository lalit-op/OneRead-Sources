package com.my.target;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f9034a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f9035b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f9036c = new Rect();
    public final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f9037e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f9038f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f9039g = new Rect();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f9040h = new Rect();

    public static void a(Rect rect, Rect rect2) {
        rect2.set(d9.c(rect.left), d9.c(rect.top), d9.c(rect.right), d9.c(rect.bottom));
    }

    public static e5 e() {
        return new e5();
    }

    public Rect a() {
        return this.d;
    }

    public void a(int i10, int i11) {
        this.f9034a.set(0, 0, i10, i11);
        a(this.f9034a, this.f9035b);
    }

    public void a(int i10, int i11, int i12, int i13) {
        this.f9036c.set(i10, i11, i12, i13);
        a(this.f9036c, this.d);
    }

    public Rect b() {
        return this.f9038f;
    }

    public void b(int i10, int i11, int i12, int i13) {
        this.f9037e.set(i10, i11, i12, i13);
        a(this.f9037e, this.f9038f);
    }

    public Rect c() {
        return this.f9040h;
    }

    public void c(int i10, int i11, int i12, int i13) {
        this.f9039g.set(i10, i11, i12, i13);
        a(this.f9039g, this.f9040h);
    }

    public Rect d() {
        return this.f9035b;
    }
}
