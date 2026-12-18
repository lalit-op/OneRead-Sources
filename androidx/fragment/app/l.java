package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f3749c;
    public final /* synthetic */ j d;

    public l(j jVar, ViewGroup viewGroup, View view, Fragment fragment) {
        this.d = jVar;
        this.f3747a = viewGroup;
        this.f3748b = view;
        this.f3749c = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f3747a;
        View view = this.f3748b;
        viewGroup.endViewTransition(view);
        Fragment fragment = this.f3749c;
        Animator animatorI = fragment.I();
        fragment.v().f3657b = null;
        if (animatorI == null || viewGroup.indexOfChild(view) >= 0) {
            return;
        }
        j jVar = this.d;
        Fragment.a aVar = fragment.H;
        jVar.X(fragment, aVar == null ? 0 : aVar.f3658c, 0, 0, false);
    }
}
