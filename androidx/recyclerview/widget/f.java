package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.d0 f4059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f4060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f4061c;
    public final /* synthetic */ k d;

    public f(View view, ViewPropertyAnimator viewPropertyAnimator, k kVar, RecyclerView.d0 d0Var) {
        this.d = kVar;
        this.f4059a = d0Var;
        this.f4060b = viewPropertyAnimator;
        this.f4061c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f4060b.setListener(null);
        this.f4061c.setAlpha(1.0f);
        k kVar = this.d;
        RecyclerView.d0 d0Var = this.f4059a;
        kVar.c(d0Var);
        kVar.f4086q.remove(d0Var);
        kVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.d.getClass();
    }
}
