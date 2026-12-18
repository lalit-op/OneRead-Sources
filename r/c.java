package r;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lh.a f15655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lh.a f15656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lh.a f15657c;

    public c(lh.a aVar, lh.a aVar2, lh.a aVar3) {
        this.f15655a = aVar;
        this.f15656b = aVar2;
        this.f15657c = aVar3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("JG5ebQN0C3I=", "qgE7bdVB"));
        lh.a aVar = this.f15656b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("E24HbQR0NXI=", "0VfPyaat"));
        lh.a aVar = this.f15655a;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("E24HbQR0NXI=", "anK7CKyT"));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("NG4mbRN0VnI=", "FDUOr9fD"));
        lh.a aVar = this.f15657c;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
