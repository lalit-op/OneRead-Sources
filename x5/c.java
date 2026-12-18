package x5;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Notification f18720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18721c;
    public final /* synthetic */ SystemForegroundService d;

    public c(SystemForegroundService systemForegroundService, int i10, Notification notification, int i11) {
        this.d = systemForegroundService;
        this.f18719a = i10;
        this.f18720b = notification;
        this.f18721c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = Build.VERSION.SDK_INT;
        Notification notification = this.f18720b;
        int i11 = this.f18719a;
        SystemForegroundService systemForegroundService = this.d;
        if (i10 >= 29) {
            systemForegroundService.startForeground(i11, notification, this.f18721c);
        } else {
            systemForegroundService.startForeground(i11, notification);
        }
    }
}
