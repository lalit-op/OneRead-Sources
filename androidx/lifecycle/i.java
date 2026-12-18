package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class i extends Service implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3882a = new n(this);

    @Override // androidx.lifecycle.f
    public final Lifecycle getLifecycle() {
        return this.f3882a.f3885a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.f3882a.a(Lifecycle.Event.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f3882a.a(Lifecycle.Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Lifecycle.Event event = Lifecycle.Event.ON_STOP;
        n nVar = this.f3882a;
        nVar.a(event);
        nVar.a(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i10) {
        this.f3882a.a(Lifecycle.Event.ON_START);
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
