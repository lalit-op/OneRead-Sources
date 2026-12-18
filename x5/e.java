package x5;

import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f18726b;

    public e(SystemForegroundService systemForegroundService, int i10) {
        this.f18726b = systemForegroundService;
        this.f18725a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18726b.f4464e.cancel(this.f18725a);
    }
}
