package b0;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n extends n4.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f4614a;

    public n(j jVar) {
        this.f4614a = jVar;
    }

    @Override // n4.t
    public final void a() {
        j jVar = this.f4614a;
        jVar.f4573p.setAlpha(1.0f);
        jVar.f4576s.d(null);
        jVar.f4576s = null;
    }

    @Override // n4.u, n4.t
    public final void c() {
        j jVar = this.f4614a;
        jVar.f4573p.setVisibility(0);
        jVar.f4573p.sendAccessibilityEvent(32);
        if (jVar.f4573p.getParent() instanceof View) {
            View view = (View) jVar.f4573p.getParent();
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.g.c(view);
        }
    }
}
