package j8;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class n implements l8.b<Executor> {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f12967a = new n();
    }

    @Override // dh.a
    public final Object get() {
        return new p(Executors.newSingleThreadExecutor());
    }
}
