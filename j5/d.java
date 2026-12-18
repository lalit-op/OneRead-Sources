package j5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends x {

    public static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f12772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12773b = false;

        public a(View view) {
            this.f12772a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            s sVar = q.f12828a;
            View view = this.f12772a;
            sVar.x0(view, 1.0f);
            if (this.f12773b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            View view = this.f12772a;
            if (n4.n.c.h(view) && view.getLayerType() == 0) {
                this.f12773b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public d() {
    }

    public d(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.x = i10;
    }

    public final ObjectAnimator J(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        q.f12828a.x0(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, q.f12829b, f11);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new c(view));
        return objectAnimatorOfFloat;
    }

    @Override // j5.h
    public final void g(o oVar) {
        H(oVar);
        oVar.f12824a.put("android:fade:transitionAlpha", Float.valueOf(q.f12828a.w0(oVar.f12825b)));
    }
}
