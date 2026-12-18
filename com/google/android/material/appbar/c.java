package com.google.android.material.appbar;

import android.view.View;
import o4.d;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f7449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7450b;

    public c(AppBarLayout appBarLayout, boolean z10) {
        this.f7449a = appBarLayout;
        this.f7450b = z10;
    }

    @Override // o4.d
    public final boolean a(View view) {
        this.f7449a.setExpanded(this.f7450b);
        return true;
    }
}
