package r5;

import p5.h;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f15737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f15738b;

    public a(b bVar, p pVar) {
        this.f15738b = bVar;
        this.f15737a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVarC = h.c();
        String str = b.d;
        p pVar = this.f15737a;
        hVarC.a(str, String.format("Scheduling work %s", pVar.f18894a), new Throwable[0]);
        this.f15738b.f15739a.a(pVar);
    }
}
