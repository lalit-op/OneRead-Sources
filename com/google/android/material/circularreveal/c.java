package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends com.google.android.material.circularreveal.b.a {

    public static class a implements TypeEvaluator<d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7681b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f7682a = new d();

        @Override // android.animation.TypeEvaluator
        public final d evaluate(float f10, d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            float f11 = dVar3.f7685a;
            float f12 = 1.0f - f10;
            float f13 = (dVar4.f7685a * f10) + (f11 * f12);
            float f14 = dVar3.f7686b;
            float f15 = (dVar4.f7686b * f10) + (f14 * f12);
            float f16 = dVar3.f7687c;
            float f17 = (f10 * dVar4.f7687c) + (f12 * f16);
            d dVar5 = this.f7682a;
            dVar5.f7685a = f13;
            dVar5.f7686b = f15;
            dVar5.f7687c = f17;
            return dVar5;
        }
    }

    public static class b extends Property<c, d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f7683a = new b();

        public b() {
            super(d.class, "circularReveal");
        }

        @Override // android.util.Property
        public final d get(c cVar) {
            return cVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(c cVar, d dVar) {
            cVar.setRevealInfo(dVar);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.c$c, reason: collision with other inner class name */
    public static class C0077c extends Property<c, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0077c f7684a = new C0077c();

        public C0077c() {
            super(Integer.class, "circularRevealScrimColor");
        }

        @Override // android.util.Property
        public final Integer get(c cVar) {
            return Integer.valueOf(cVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(c cVar, Integer num) {
            cVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f7685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f7687c;

        public d() {
        }

        public d(float f10, float f11, float f12) {
            this.f7685a = f10;
            this.f7686b = f11;
            this.f7687c = f12;
        }

        public d(d dVar) {
            this(dVar.f7685a, dVar.f7686b, dVar.f7687c);
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(d dVar);
}
