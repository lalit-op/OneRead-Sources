package m6;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c6.e f14379j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14373c = 1.0f;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14374e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14375f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14376g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14377h = -2.1474836E9f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f14378i = 2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14380k = false;

    public final float c() {
        c6.e eVar = this.f14379j;
        if (eVar == null) {
            return 0.0f;
        }
        float f10 = this.f14378i;
        return f10 == 2.1474836E9f ? eVar.f4912l : f10;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f14370b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        f(true);
    }

    public final float d() {
        c6.e eVar = this.f14379j;
        if (eVar == null) {
            return 0.0f;
        }
        float f10 = this.f14377h;
        return f10 == -2.1474836E9f ? eVar.f4911k : f10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        if (this.f14380k) {
            f(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        c6.e eVar = this.f14379j;
        if (eVar == null || !this.f14380k) {
            return;
        }
        long j11 = this.f14374e;
        float fAbs = (j11 != 0 ? j10 - j11 : 0L) / ((1.0E9f / eVar.f4913m) / Math.abs(this.f14373c));
        float f10 = this.f14375f;
        if (e()) {
            fAbs = -fAbs;
        }
        float f11 = f10 + fAbs;
        this.f14375f = f11;
        float fD = d();
        float fC = c();
        PointF pointF = f.f14382a;
        boolean z10 = !(f11 >= fD && f11 <= fC);
        this.f14375f = f.b(this.f14375f, d(), c());
        this.f14374e = j10;
        b();
        if (z10) {
            if (getRepeatCount() == -1 || this.f14376g < getRepeatCount()) {
                Iterator it = this.f14370b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f14376g++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    this.f14373c = -this.f14373c;
                } else {
                    this.f14375f = e() ? c() : d();
                }
                this.f14374e = j10;
            } else {
                this.f14375f = this.f14373c < 0.0f ? d() : c();
                f(true);
                a(e());
            }
        }
        if (this.f14379j != null) {
            float f12 = this.f14375f;
            if (f12 < this.f14377h || f12 > this.f14378i) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f14377h), Float.valueOf(this.f14378i), Float.valueOf(this.f14375f)));
            }
        }
        fd.b.v();
    }

    public final boolean e() {
        return this.f14373c < 0.0f;
    }

    public final void f(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f14380k = false;
        }
    }

    public final void g(float f10) {
        if (this.f14375f == f10) {
            return;
        }
        this.f14375f = f.b(f10, d(), c());
        this.f14374e = 0L;
        b();
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fC;
        float fD;
        if (this.f14379j == null) {
            return 0.0f;
        }
        if (e()) {
            fC = c();
            fD = this.f14375f;
        } else {
            fC = this.f14375f;
            fD = d();
        }
        return (fC - fD) / (c() - d());
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        float f10;
        c6.e eVar = this.f14379j;
        if (eVar == null) {
            f10 = 0.0f;
        } else {
            float f11 = this.f14375f;
            float f12 = eVar.f4911k;
            f10 = (f11 - f12) / (eVar.f4912l - f12);
        }
        return Float.valueOf(f10);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        c6.e eVar = this.f14379j;
        if (eVar == null) {
            return 0L;
        }
        return (long) eVar.b();
    }

    public final void h(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        c6.e eVar = this.f14379j;
        float f12 = eVar == null ? -3.4028235E38f : eVar.f4911k;
        float f13 = eVar == null ? Float.MAX_VALUE : eVar.f4912l;
        this.f14377h = f.b(f10, f12, f13);
        this.f14378i = f.b(f11, f12, f13);
        g((int) f.b(this.f14375f, f10, f11));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f14380k;
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.d) {
            return;
        }
        this.d = false;
        this.f14373c = -this.f14373c;
    }
}
