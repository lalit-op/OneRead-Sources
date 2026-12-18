package androidx.fragment.app;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements androidx.lifecycle.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.g f3698a = null;

    public final void a(Lifecycle.Event event) {
        this.f3698a.e(event);
    }

    @Override // androidx.lifecycle.f
    public final Lifecycle getLifecycle() {
        if (this.f3698a == null) {
            this.f3698a = new androidx.lifecycle.g(this);
        }
        return this.f3698a;
    }
}
