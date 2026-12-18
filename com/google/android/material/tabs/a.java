package com.google.android.material.tabs;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TabLayout.f f8023c;

    public a(TabLayout.f fVar, int i10, int i11) {
        this.f8023c = fVar;
        this.f8021a = i10;
        this.f8022b = i11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        TabLayout.f fVar = this.f8023c;
        int i10 = fVar.f8007j;
        LinearInterpolator linearInterpolator = bc.a.f4759a;
        int iRound = Math.round((this.f8021a - i10) * animatedFraction) + i10;
        int i11 = fVar.f8008k;
        int iRound2 = Math.round(animatedFraction * (this.f8022b - i11)) + i11;
        if (iRound == fVar.f8004g && iRound2 == fVar.f8005h) {
            return;
        }
        fVar.f8004g = iRound;
        fVar.f8005h = iRound2;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.k(fVar);
    }
}
