package x5;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Notification f18723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f18724c;

    public d(SystemForegroundService systemForegroundService, int i10, Notification notification) {
        this.f18724c = systemForegroundService;
        this.f18722a = i10;
        this.f18723b = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18724c.f4464e.notify(this.f18722a, this.f18723b);
    }
}
