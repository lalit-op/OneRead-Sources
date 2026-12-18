package h5;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f11766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f11767b;

    public c(d dVar, d.a aVar) {
        this.f11767b = dVar;
        this.f11766a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        d dVar = this.f11767b;
        d.a aVar = this.f11766a;
        dVar.a(1.0f, aVar, true);
        aVar.f11785k = aVar.f11779e;
        aVar.f11786l = aVar.f11780f;
        aVar.f11787m = aVar.f11781g;
        aVar.a((aVar.f11784j + 1) % aVar.f11783i.length);
        if (!dVar.f11775f) {
            dVar.f11774e += 1.0f;
            return;
        }
        dVar.f11775f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (aVar.f11788n) {
            aVar.f11788n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f11767b.f11774e = 0.0f;
    }
}
