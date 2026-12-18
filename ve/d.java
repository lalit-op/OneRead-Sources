package ve;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f17299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f17300b;

    public d(Executor executor) {
        this.f17300b = executor;
        this.f17299a = executor == null ? new Handler(Looper.getMainLooper()) : null;
    }
}
