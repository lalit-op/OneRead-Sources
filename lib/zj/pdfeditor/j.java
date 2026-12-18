package lib.zj.pdfeditor;

import android.content.Context;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import th.v;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f14234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14235c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14242k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14243l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14244m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14245n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public GestureDetector f14246o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14247p;

    public interface a {
        boolean a(j jVar);

        void b();

        void c(j jVar);
    }

    public j(Context context, a aVar) {
        this.f14233a = aVar;
        this.f14241j = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f14242k = 10;
        }
        int i10 = context.getApplicationInfo().targetSdkVersion;
        if (i10 > 18) {
            this.d = true;
            if (this.f14246o == null) {
                this.f14246o = new GestureDetector(context, new v(this), null);
            }
        }
        if (i10 > 22) {
            this.f14236e = true;
        }
    }

    public final float a() {
        if (!b()) {
            float f10 = this.f14238g;
            if (f10 > 0.0f) {
                return this.f14237f / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.f14247p;
        boolean z11 = (z10 && this.f14237f < this.f14238g) || (!z10 && this.f14237f > this.f14238g);
        float fAbs = Math.abs(1.0f - (this.f14237f / this.f14238g)) * 0.5f;
        if (this.f14238g <= this.f14241j) {
            return 1.0f;
        }
        return z11 ? 1.0f + fAbs : 1.0f - fAbs;
    }

    public final boolean b() {
        return this.f14245n != 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0059 A[RETURN] */
    public final void c(MotionEvent motionEvent) {
        float f10;
        float f11;
        motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.d) {
            this.f14246o.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean z10 = (motionEvent.getButtonState() & 32) != 0;
        boolean z11 = this.f14245n == 2 && !z10;
        boolean z12 = actionMasked == 1 || actionMasked == 3 || z11;
        float f12 = 0.0f;
        a aVar = this.f14233a;
        if (actionMasked == 0 || z12) {
            if (this.f14240i) {
                aVar.b();
            } else {
                if (b() && z12) {
                }
                if (z12) {
                    return;
                }
            }
            this.f14240i = false;
            this.f14239h = 0.0f;
            this.f14245n = 0;
            if (z12) {
                return;
            }
        }
        if (!this.f14240i && this.f14236e && !b() && !z12 && z10) {
            this.f14243l = motionEvent.getX();
            this.f14244m = motionEvent.getY();
            this.f14245n = 2;
            this.f14239h = 0.0f;
        }
        boolean z13 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z11;
        boolean z14 = actionMasked == 6;
        int actionIndex = z14 ? motionEvent.getActionIndex() : -1;
        int i10 = z14 ? pointerCount - 1 : pointerCount;
        if (b()) {
            f11 = this.f14243l;
            f10 = this.f14244m;
            if (motionEvent.getY() < f10) {
                this.f14247p = true;
            } else {
                this.f14247p = false;
            }
        } else {
            float x = 0.0f;
            float y7 = 0.0f;
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (actionIndex != i11) {
                    x += motionEvent.getX(i11);
                    y7 += motionEvent.getY(i11);
                }
            }
            float f13 = i10;
            float f14 = x / f13;
            f10 = y7 / f13;
            f11 = f14;
        }
        float fAbs = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                float fAbs2 = Math.abs(motionEvent.getX(i12) - f11) + f12;
                fAbs = Math.abs(motionEvent.getY(i12) - f10) + fAbs;
                f12 = fAbs2;
            }
        }
        float f15 = i10;
        float f16 = (f12 / f15) * 2.0f;
        float fHypot = (fAbs / f15) * 2.0f;
        if (!b()) {
            fHypot = (float) Math.hypot(f16, fHypot);
        }
        boolean z15 = this.f14240i;
        this.f14234b = f11;
        this.f14235c = f10;
        boolean zB = b();
        int i13 = this.f14242k;
        if (!zB && this.f14240i && (fHypot < i13 || z13)) {
            aVar.b();
            this.f14240i = false;
            this.f14239h = fHypot;
        }
        if (z13) {
            this.f14237f = fHypot;
            this.f14238g = fHypot;
            this.f14239h = fHypot;
        }
        boolean zB2 = b();
        int i14 = this.f14241j;
        if (zB2) {
            i13 = i14;
        }
        if (!this.f14240i && fHypot >= i13 && (z15 || Math.abs(fHypot - this.f14239h) > i14)) {
            this.f14237f = fHypot;
            this.f14238g = fHypot;
            aVar.c(this);
            this.f14240i = true;
        }
        if (actionMasked == 2) {
            this.f14237f = fHypot;
            if (this.f14240i ? aVar.a(this) : true) {
                this.f14238g = this.f14237f;
            }
        }
    }
}
