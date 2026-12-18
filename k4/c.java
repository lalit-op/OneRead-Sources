package k4;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0.a f13222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f13223b;

    public c(g4.d.a aVar, Handler handler) {
        this.f13222a = aVar;
        this.f13223b = handler;
    }

    public final void a(j.a aVar) {
        int i10 = aVar.f13241b;
        boolean z10 = i10 == 0;
        Handler handler = this.f13223b;
        a0.a aVar2 = this.f13222a;
        if (z10) {
            handler.post(new a(aVar2, aVar.f13240a));
        } else {
            handler.post(new b(aVar2, i10));
        }
    }
}
