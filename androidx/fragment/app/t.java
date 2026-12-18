package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f3805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f3806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3807c;
    public final /* synthetic */ View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f3808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f3809f;

    public t(Fragment fragment, Fragment fragment2, boolean z10, t3.b bVar, View view, b0 b0Var, Rect rect) {
        this.f3805a = fragment;
        this.f3806b = fragment2;
        this.f3807c = z10;
        this.d = view;
        this.f3808e = b0Var;
        this.f3809f = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        (this.f3807c ? this.f3806b : this.f3805a).getClass();
        View view = this.d;
        if (view != null) {
            this.f3808e.getClass();
            b0.i(view, this.f3809f);
        }
    }
}
