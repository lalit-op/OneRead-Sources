package kotlinx.coroutines;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 extends CoroutineDispatcher implements Closeable {
    static {
        ExecutorCoroutineDispatcher$Key$1 safeCast = new lh.l<CoroutineContext.a, h0>() { // from class: kotlinx.coroutines.ExecutorCoroutineDispatcher$Key$1
            @Override // lh.l
            public final h0 invoke(CoroutineContext.a aVar) {
                if (aVar instanceof h0) {
                    return (h0) aVar;
                }
                return null;
            }
        };
        CoroutineDispatcher.Key baseKey = CoroutineDispatcher.f13535b;
        kotlin.jvm.internal.f.f(baseKey, "baseKey");
        kotlin.jvm.internal.f.f(safeCast, "safeCast");
    }
}
