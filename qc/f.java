package qc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f15568a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f15569b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15570c = new a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            f fVar = f.this;
            if (fVar.f15569b == animator) {
                fVar.f15569b = null;
            }
        }
    }

    public static class b {
        public b(int[] iArr, ValueAnimator valueAnimator) {
        }
    }

    public final void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f15570c);
        this.f15568a.add(bVar);
    }
}
