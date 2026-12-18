package n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f14636a;

    public c(lh.a<eh.d> aVar) {
        this.f14636a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("IG5QbRh0AG9u", "OZA9yinV"));
        this.f14636a.invoke();
    }
}
