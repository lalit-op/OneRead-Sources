package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.f f7796c;
    public final /* synthetic */ d d;

    public b(d dVar, boolean z10, a aVar) {
        this.d = dVar;
        this.f7795b = z10;
        this.f7796c = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7794a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.d;
        dVar.t = 0;
        dVar.f7812n = null;
        if (this.f7794a) {
            return;
        }
        boolean z10 = this.f7795b;
        dVar.x.b(z10 ? 8 : 4, z10);
        d.f fVar = this.f7796c;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f7792a.a(aVar.f7793b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.d;
        dVar.x.b(0, this.f7795b);
        dVar.t = 1;
        dVar.f7812n = animator;
        this.f7794a = false;
    }
}
