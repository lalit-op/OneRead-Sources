package r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lh.a<eh.d> f15665b;

    public f(View view, lh.a<eh.d> aVar) {
        this.f15664a = view;
        this.f15665b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("BW4kbQV0JG9u", "mJmiZ1ct"));
        this.f15664a.setVisibility(8);
        lh.a<eh.d> aVar = this.f15665b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.f.f(animator, fd.b.t("BW4kbQV0JG9u", "ooljmEEo"));
    }
}
