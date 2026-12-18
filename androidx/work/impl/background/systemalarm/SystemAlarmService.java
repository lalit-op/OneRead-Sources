package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.i;
import java.util.HashMap;
import java.util.WeakHashMap;
import p5.h;
import z5.m;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends i implements d.c {
    public static final String d = h.e("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f4425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4426c;

    public final void a() {
        d dVar = new d(this);
        this.f4425b = dVar;
        if (dVar.f4451j == null) {
            dVar.f4451j = this;
        } else {
            h.c().b(d.f4442k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        }
    }

    public final void b() {
        this.f4426c = true;
        h.c().a(d, "All commands completed in dispatcher", new Throwable[0]);
        String str = m.f19733a;
        HashMap map = new HashMap();
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = m.f19734b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                h.c().f(m.f19733a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
        this.f4426c = false;
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f4426c = true;
        this.f4425b.e();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f4426c) {
            h.c().d(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f4425b.e();
            a();
            this.f4426c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f4425b.a(intent, i11);
        return 3;
    }
}
