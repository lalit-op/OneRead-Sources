package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public final class s0 extends z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.coroutines.c<eh.d> f13627c;

    public s0(CoroutineContext coroutineContext, lh.p<? super t, ? super kotlin.coroutines.c<? super eh.d>, ? extends Object> pVar) {
        super(coroutineContext, false);
        this.f13627c = a0.a.r(pVar, this, this);
    }

    @Override // kotlinx.coroutines.r0
    public final void K() {
        try {
            a.m.o0(a0.a.E(this.f13627c), Result.m11constructorimpl(eh.d.f10775a), null);
        } catch (Throwable th2) {
            resumeWith(Result.m11constructorimpl(rb.a.s(th2)));
            throw th2;
        }
    }
}
