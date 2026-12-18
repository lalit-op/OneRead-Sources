package sd;

import a5.n;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import wd.j0;
import wd.u;
import wd.w;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f16071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f16072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.a f16073c;

    public d(boolean z10, w wVar, com.google.firebase.crashlytics.internal.settings.a aVar) {
        this.f16071a = z10;
        this.f16072b = wVar;
        this.f16073c = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        if (!this.f16071a) {
            return null;
        }
        w wVar = this.f16072b;
        wVar.getClass();
        u uVar = new u(wVar, this.f16073c);
        ExecutorService executorService = j0.f18581a;
        h hVar = new h();
        ExecutorService executorService2 = wVar.f18622m;
        executorService2.execute(new n(2, uVar, executorService2, hVar));
        return null;
    }
}
