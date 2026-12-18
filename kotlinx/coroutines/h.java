package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13566c = AtomicIntegerFieldUpdater.newUpdater(h.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public h(kotlin.coroutines.c<?> cVar, Throwable th2, boolean z10) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + cVar + " was cancelled normally");
        }
        super(z10, th2);
        this._resumed = 0;
    }
}
