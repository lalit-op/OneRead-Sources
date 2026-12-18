package zb;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
