package r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f15677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f15678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f15679c;

    public k(ViewGroup viewGroup, lh.a<eh.d> aVar, lh.a<eh.d> aVar2) {
        this.f15677a = viewGroup;
        this.f15678b = aVar;
        this.f15679c = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("BW4kbQV0JG9u", "Z6xP2PPZ"));
        lh.a<eh.d> aVar = this.f15679c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("BW4kbQV0JG9u", "WMtoLzWN"));
        this.f15677a.setVisibility(0);
        lh.a<eh.d> aVar = this.f15678b;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
