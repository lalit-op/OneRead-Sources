package r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f15674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f15675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f15676c;

    public j(ViewGroup viewGroup, lh.a aVar, lh.a aVar2) {
        this.f15674a = aVar;
        this.f15675b = viewGroup;
        this.f15676c = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("E24HbQR0M29u", "Uvv9qjSI"));
        this.f15675b.setVisibility(8);
        lh.a<eh.d> aVar = this.f15676c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("WW4sbVJ0L29u", "UF8E3F7I"));
        lh.a<eh.d> aVar = this.f15674a;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
