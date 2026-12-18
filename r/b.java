package r;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lh.a f15652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f15653c;
    public final /* synthetic */ lh.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lh.a f15654e;

    public b(View view, lh.a aVar, View view2, lh.a aVar2, lh.a aVar3) {
        this.f15651a = view;
        this.f15652b = aVar;
        this.f15653c = view2;
        this.d = aVar2;
        this.f15654e = aVar3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("BW4kbQV0InI=", "VTAJIGwE"));
        this.f15653c.setVisibility(8);
        lh.a aVar = this.d;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("E24HbQR0NXI=", "XtHJY0En"));
        this.f15651a.setVisibility(8);
        lh.a aVar = this.f15652b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("BW4kbQV0InI=", "IBhPVjYV"));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.f.g(animator, fd.b.t("NW4hbSV0NnI=", "OvTHDY73"));
        lh.a aVar = this.f15654e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
