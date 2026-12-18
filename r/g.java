package r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f15667b;

    public g(View view, lh.a<eh.d> aVar) {
        this.f15666a = view;
        this.f15667b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("J24mbQt0GG9u", "gEFOjqOw"));
        lh.a<eh.d> aVar = this.f15667b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("E24HbQR0M29u", "z1SalV0F"));
        this.f15666a.setVisibility(0);
    }
}
