package z2;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f19671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19673c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19679j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f19681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f19682m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public GestureDetector f19684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19685p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19683n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19680k = 10;

    public interface a {
    }

    public e(Context context, a aVar) {
        this.f19671a = aVar;
        this.f19679j = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i10 = context.getApplicationInfo().targetSdkVersion;
        if (i10 > 18) {
            this.d = true;
            if (this.f19684o == null) {
                this.f19684o = new GestureDetector(context, new d(this), null);
            }
        }
        if (i10 > 22) {
            this.f19674e = true;
        }
    }

    public final float a() {
        if (!b()) {
            float f10 = this.f19676g;
            if (f10 > 0.0f) {
                return this.f19675f / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.f19685p;
        boolean z11 = (z10 && this.f19675f < this.f19676g) || (!z10 && this.f19675f > this.f19676g);
        float fAbs = Math.abs(1.0f - (this.f19675f / this.f19676g)) * 0.5f;
        if (this.f19676g <= this.f19679j) {
            return 1.0f;
        }
        return z11 ? 1.0f + fAbs : 1.0f - fAbs;
    }

    public final boolean b() {
        return this.f19683n != 0;
    }
}
