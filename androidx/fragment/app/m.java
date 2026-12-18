package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f3752c;

    public m(ViewGroup viewGroup, View view, Fragment fragment) {
        this.f3750a = viewGroup;
        this.f3751b = view;
        this.f3752c = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3750a.endViewTransition(this.f3751b);
        animator.removeListener(this);
        Fragment fragment = this.f3752c;
        View view = fragment.D;
        if (view == null || !fragment.x) {
            return;
        }
        view.setVisibility(8);
    }
}
