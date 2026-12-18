package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.circularreveal.c f8150a;

    public c(com.google.android.material.circularreveal.c cVar) {
        this.f8150a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        com.google.android.material.circularreveal.c cVar = this.f8150a;
        com.google.android.material.circularreveal.c.d revealInfo = cVar.getRevealInfo();
        revealInfo.f7687c = Float.MAX_VALUE;
        cVar.setRevealInfo(revealInfo);
    }
}
