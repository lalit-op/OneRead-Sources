package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.f f7798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f7799c;

    public c(d dVar, boolean z10, a aVar) {
        this.f7799c = dVar;
        this.f7797a = z10;
        this.f7798b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f7799c;
        dVar.t = 0;
        dVar.f7812n = null;
        d.f fVar = this.f7798b;
        if (fVar != null) {
            ((a) fVar).f7792a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.f7799c;
        dVar.x.b(0, this.f7797a);
        dVar.t = 2;
        dVar.f7812n = animator;
    }
}
