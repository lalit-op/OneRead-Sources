package zb;

import android.os.Looper;
import com.google.android.gms.internal.tasks.zza;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zza f19943a = new zza(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f19943a.post(runnable);
    }
}
