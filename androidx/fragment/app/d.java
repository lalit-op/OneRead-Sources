package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f3699a;

    public d(Fragment fragment) {
        this.f3699a = fragment;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final View A(int i10) {
        View view = this.f3699a.D;
        if (view != null) {
            return view.findViewById(i10);
        }
        throw new IllegalStateException("Fragment " + this + " does not have a view");
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final boolean D() {
        return this.f3699a.D != null;
    }
}
