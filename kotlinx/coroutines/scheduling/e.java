package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.h0;

/* JADX INFO: loaded from: classes2.dex */
public class e extends h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineScheduler f13649c;

    public e(int i10, int i11, long j10) {
        this.f13649c = new CoroutineScheduler(i10, i11, j10, "DefaultDispatcher");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void W(CoroutineContext coroutineContext, Runnable runnable) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f13628h;
        this.f13649c.b(runnable, j.f13658f, false);
    }
}
