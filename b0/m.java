package b0;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f4612a;

    public class a extends n4.u {
        public a() {
        }

        @Override // n4.t
        public final void a() {
            m mVar = m.this;
            mVar.f4612a.f4573p.setAlpha(1.0f);
            j jVar = mVar.f4612a;
            jVar.f4576s.d(null);
            jVar.f4576s = null;
        }

        @Override // n4.u, n4.t
        public final void c() {
            m.this.f4612a.f4573p.setVisibility(0);
        }
    }

    public m(j jVar) {
        this.f4612a = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        ViewGroup viewGroup;
        j jVar = this.f4612a;
        jVar.f4574q.showAtLocation(jVar.f4573p, 55, 0, 0);
        n4.s sVar = jVar.f4576s;
        if (sVar != null) {
            sVar.b();
        }
        if (!jVar.f4577u || (viewGroup = jVar.f4578v) == null) {
            z10 = false;
        } else {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if (n4.n.f.c(viewGroup)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            jVar.f4573p.setAlpha(1.0f);
            jVar.f4573p.setVisibility(0);
            return;
        }
        jVar.f4573p.setAlpha(0.0f);
        n4.s sVarA = n4.n.a(jVar.f4573p);
        sVarA.a(1.0f);
        jVar.f4576s = sVarA;
        sVarA.d(new a());
    }
}
