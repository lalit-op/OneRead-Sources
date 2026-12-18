package bc;

import a.j;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f4774c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4775e;

    public h(long j10) {
        this.f4772a = 0L;
        this.f4773b = 300L;
        this.f4774c = null;
        this.d = 0;
        this.f4775e = 1;
        this.f4772a = j10;
        this.f4773b = 150L;
    }

    public h(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f4772a = 0L;
        this.f4773b = 300L;
        this.f4774c = null;
        this.d = 0;
        this.f4775e = 1;
        this.f4772a = j10;
        this.f4773b = j11;
        this.f4774c = timeInterpolator;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f4772a);
        animator.setDuration(this.f4773b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.d);
            valueAnimator.setRepeatMode(this.f4775e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f4774c;
        return timeInterpolator != null ? timeInterpolator : a.f4760b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f4772a == hVar.f4772a && this.f4773b == hVar.f4773b && this.d == hVar.d && this.f4775e == hVar.f4775e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f4772a;
        long j11 = this.f4773b;
        return ((((b().getClass().hashCode() + (((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31) + this.d) * 31) + this.f4775e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(h.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f4772a);
        sb2.append(" duration: ");
        sb2.append(this.f4773b);
        sb2.append(" interpolator: ");
        sb2.append(b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.d);
        sb2.append(" repeatMode: ");
        return j.j(sb2, this.f4775e, "}\n");
    }
}
