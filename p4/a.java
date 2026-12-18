package p4;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f15152q = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0176a f15153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f15154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f15155c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f15156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f15157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f15160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f15161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f15162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15164m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15165n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f15166o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f15167p;

    /* JADX INFO: renamed from: p4.a$a, reason: collision with other inner class name */
    public static class C0176a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f15170c;
        public float d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f15174h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f15175i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f15171e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f15173g = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f15172f = 0;

        public final float a(long j10) {
            long j11 = this.f15171e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f15173g;
            if (j12 < 0 || j10 < j12) {
                return a.b((j10 - j11) / this.f15168a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f15174h;
            return (a.b((j10 - j12) / this.f15175i, 0.0f, 1.0f) * f10) + (1.0f - f10);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f15166o) {
                boolean z10 = aVar.f15164m;
                C0176a c0176a = aVar.f15153a;
                if (z10) {
                    aVar.f15164m = false;
                    c0176a.getClass();
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0176a.f15171e = jCurrentAnimationTimeMillis;
                    c0176a.f15173g = -1L;
                    c0176a.f15172f = jCurrentAnimationTimeMillis;
                    c0176a.f15174h = 0.5f;
                }
                if ((c0176a.f15173g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0176a.f15173g + ((long) c0176a.f15175i)) || !aVar.e()) {
                    aVar.f15166o = false;
                    return;
                }
                boolean z11 = aVar.f15165n;
                View view = aVar.f15155c;
                if (z11) {
                    aVar.f15165n = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0176a.f15172f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0176a.a(jCurrentAnimationTimeMillis2);
                long j10 = jCurrentAnimationTimeMillis2 - c0176a.f15172f;
                c0176a.f15172f = jCurrentAnimationTimeMillis2;
                ((e) aVar).f15179r.scrollListBy((int) (j10 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c0176a.d));
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.m(view, this);
            }
        }
    }

    public a(View view) {
        C0176a c0176a = new C0176a();
        this.f15153a = c0176a;
        this.f15154b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f15156e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f15157f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f15160i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f15161j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f15162k = fArr5;
        this.f15155c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f15158g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f15159h = f15152q;
        c0176a.f15168a = 500;
        c0176a.f15169b = 500;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    public final float a(float f10, float f11, float f12, int i10) {
        float fB;
        float interpolation;
        float fB2 = b(this.f15156e[i10] * f11, 0.0f, this.f15157f[i10]);
        float fC = c(f11 - f10, fB2) - c(f10, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f15154b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f13 = this.f15160i[i10];
            float f14 = this.f15161j[i10];
            float f15 = this.f15162k[i10];
            float f16 = f13 * f12;
            return fB > 0.0f ? b(fB * f16, f14, f15) : -b((-fB) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f15160i[i10];
        float f18 = this.f15161j[i10];
        float f19 = this.f15162k[i10];
        float f110 = f17 * f12;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f15158g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f15166o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    public final void d() {
        int i10 = 0;
        if (this.f15164m) {
            this.f15166o = false;
            return;
        }
        C0176a c0176a = this.f15153a;
        c0176a.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i11 = (int) (jCurrentAnimationTimeMillis - c0176a.f15171e);
        int i12 = c0176a.f15169b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        c0176a.f15175i = i10;
        c0176a.f15174h = c0176a.a(jCurrentAnimationTimeMillis);
        c0176a.f15173g = jCurrentAnimationTimeMillis;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final boolean e() {
        boolean z10;
        C0176a c0176a = this.f15153a;
        float f10 = c0176a.d;
        int iAbs = (int) (f10 / Math.abs(f10));
        float f11 = c0176a.f15170c;
        if (iAbs == 0) {
            return false;
        }
        ListView listView = ((e) this).f15179r;
        int count = listView.getCount();
        if (count == 0) {
            z10 = false;
        } else {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) : i10 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        if (!this.f15167p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    d();
                }
            }
            return false;
        }
        this.f15165n = true;
        this.f15163l = false;
        float x = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f15155c;
        float fA = a(x, width, view2.getWidth(), 0);
        float fA2 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        C0176a c0176a = this.f15153a;
        c0176a.f15170c = fA;
        c0176a.d = fA2;
        if (!this.f15166o && e()) {
            if (this.d == null) {
                this.d = new b();
            }
            this.f15166o = true;
            this.f15164m = true;
            if (this.f15163l || (i10 = this.f15159h) <= 0) {
                this.d.run();
            } else {
                b bVar = this.d;
                long j10 = i10;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.n(view2, bVar, j10);
            }
            this.f15163l = true;
        }
        return false;
    }
}
