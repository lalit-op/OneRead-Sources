package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends q0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.c<eh.d> f13669e;

    public y0(g gVar) {
        this.f13669e = gVar;
    }

    @Override // lh.l
    public final /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
        k(th2);
        return eh.d.f10775a;
    }

    @Override // kotlinx.coroutines.p
    public final void k(Throwable th2) {
        this.f13669e.resumeWith(Result.m11constructorimpl(eh.d.f10775a));
    }
}
