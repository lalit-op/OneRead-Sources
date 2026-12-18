package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f8026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView f8027b;

    public c(TabLayout.TabView tabView, View view) {
        this.f8027b = tabView;
        this.f8026a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f8026a;
        if (view2.getVisibility() == 0) {
            int i18 = TabLayout.TabView.f7984l;
            this.f8027b.e(view2);
        }
    }
}
