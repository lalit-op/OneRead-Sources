package n6;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import c6.e;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f14780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f14781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f14782c;
    public final Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f14783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f14784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f14789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f14791m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PointF f14792n;

    public a(e eVar, T t, T t10, Interpolator interpolator, float f10, Float f11) {
        this.f14785g = -3987645.8f;
        this.f14786h = -3987645.8f;
        this.f14787i = 784923401;
        this.f14788j = 784923401;
        this.f14789k = Float.MIN_VALUE;
        this.f14790l = Float.MIN_VALUE;
        this.f14791m = null;
        this.f14792n = null;
        this.f14780a = eVar;
        this.f14781b = t;
        this.f14782c = t10;
        this.d = interpolator;
        this.f14783e = f10;
        this.f14784f = f11;
    }

    public a(T t) {
        this.f14785g = -3987645.8f;
        this.f14786h = -3987645.8f;
        this.f14787i = 784923401;
        this.f14788j = 784923401;
        this.f14789k = Float.MIN_VALUE;
        this.f14790l = Float.MIN_VALUE;
        this.f14791m = null;
        this.f14792n = null;
        this.f14780a = null;
        this.f14781b = t;
        this.f14782c = t;
        this.d = null;
        this.f14783e = Float.MIN_VALUE;
        this.f14784f = Float.valueOf(Float.MAX_VALUE);
    }

    public final float a() {
        e eVar = this.f14780a;
        if (eVar == null) {
            return 1.0f;
        }
        if (this.f14790l == Float.MIN_VALUE) {
            if (this.f14784f == null) {
                this.f14790l = 1.0f;
            } else {
                this.f14790l = ((this.f14784f.floatValue() - this.f14783e) / (eVar.f4912l - eVar.f4911k)) + b();
            }
        }
        return this.f14790l;
    }

    public final float b() {
        e eVar = this.f14780a;
        if (eVar == null) {
            return 0.0f;
        }
        if (this.f14789k == Float.MIN_VALUE) {
            float f10 = eVar.f4911k;
            this.f14789k = (this.f14783e - f10) / (eVar.f4912l - f10);
        }
        return this.f14789k;
    }

    public final boolean c() {
        return this.d == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f14781b + ", endValue=" + this.f14782c + ", startFrame=" + this.f14783e + ", endFrame=" + this.f14784f + ", interpolator=" + this.d + '}';
    }
}
