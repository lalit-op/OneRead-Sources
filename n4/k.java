package n4;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f14731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f14732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f14733c;

    public k(ViewGroup viewGroup, Runnable runnable) {
        this.f14731a = viewGroup;
        this.f14732b = viewGroup.getViewTreeObserver();
        this.f14733c = runnable;
    }

    public static void a(ViewGroup viewGroup, Runnable runnable) {
        if (viewGroup == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        k kVar = new k(viewGroup, runnable);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(kVar);
        viewGroup.addOnAttachStateChangeListener(kVar);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f14732b.isAlive();
        View view = this.f14731a;
        (zIsAlive ? this.f14732b : view.getViewTreeObserver()).removeOnPreDrawListener(this);
        view.removeOnAttachStateChangeListener(this);
        this.f14733c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f14732b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f14732b.isAlive();
        View view2 = this.f14731a;
        (zIsAlive ? this.f14732b : view2.getViewTreeObserver()).removeOnPreDrawListener(this);
        view2.removeOnAttachStateChangeListener(this);
    }
}
