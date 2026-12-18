package androidx.fragment.app;

import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f3744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f3745c;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            k kVar = k.this;
            if (kVar.f3744b.F() != null) {
                Fragment fragment = kVar.f3744b;
                fragment.v().f3656a = null;
                j jVar = kVar.f3745c;
                Fragment.a aVar = fragment.H;
                jVar.X(fragment, aVar == null ? 0 : aVar.f3658c, 0, 0, false);
            }
        }
    }

    public k(j jVar, ViewGroup viewGroup, Fragment fragment) {
        this.f3745c = jVar;
        this.f3743a = viewGroup;
        this.f3744b = fragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f3743a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
