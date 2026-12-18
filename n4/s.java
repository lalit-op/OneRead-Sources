package n4;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f14751a;

    public s(View view) {
        this.f14751a = new WeakReference<>(view);
    }

    public final void a(float f10) {
        View view = this.f14751a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = this.f14751a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j10) {
        View view = this.f14751a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    public final void d(t tVar) {
        View view = this.f14751a.get();
        if (view != null) {
            if (tVar != null) {
                view.animate().setListener(new q(tVar, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f10) {
        View view = this.f14751a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
