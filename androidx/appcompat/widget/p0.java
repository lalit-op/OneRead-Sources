package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScrollingTabContainerView f2471b;

    public p0(ScrollingTabContainerView scrollingTabContainerView, View view) {
        this.f2471b = scrollingTabContainerView;
        this.f2470a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f2470a;
        int left = view.getLeft();
        ScrollingTabContainerView scrollingTabContainerView = this.f2471b;
        scrollingTabContainerView.smoothScrollTo(left - ((scrollingTabContainerView.getWidth() - view.getWidth()) / 2), 0);
        scrollingTabContainerView.f2084a = null;
    }
}
