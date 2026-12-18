package androidx.work.impl.foreground;

import a6.b;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import p5.d;
import p5.h;
import q5.j;
import x5.c;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends i implements a.InterfaceC0035a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f4461f = h.e("SystemFgService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f4462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4463c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public NotificationManager f4464e;

    public final void a() {
        this.f4462b = new Handler(Looper.getMainLooper());
        this.f4464e = (NotificationManager) getApplicationContext().getSystemService("notification");
        a aVar = new a(getApplicationContext());
        this.d = aVar;
        if (aVar.f4473i == null) {
            aVar.f4473i = this;
        } else {
            h.c().b(a.f4465j, "A callback already exists.", new Throwable[0]);
        }
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.d;
        aVar.f4473i = null;
        synchronized (aVar.f4468c) {
            aVar.f4472h.d();
        }
        aVar.f4466a.f15432f.f(aVar);
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        boolean z10 = this.f4463c;
        String str = f4461f;
        int i12 = 0;
        if (z10) {
            h.c().d(str, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            a aVar = this.d;
            aVar.f4473i = null;
            synchronized (aVar.f4468c) {
                aVar.f4472h.d();
            }
            aVar.f4466a.f15432f.f(aVar);
            a();
            this.f4463c = false;
        }
        if (intent != null) {
            a aVar2 = this.d;
            aVar2.getClass();
            String action = intent.getAction();
            boolean zEquals = "ACTION_START_FOREGROUND".equals(action);
            String str2 = a.f4465j;
            j jVar = aVar2.f4466a;
            if (zEquals) {
                h.c().d(str2, String.format("Started foreground service %s", intent), new Throwable[0]);
                ((b) aVar2.f4467b).a(new x5.b(aVar2, jVar.f15430c, intent.getStringExtra("KEY_WORKSPEC_ID")));
            } else if (!"ACTION_NOTIFY".equals(action)) {
                if ("ACTION_CANCEL_WORK".equals(action)) {
                    h.c().d(str2, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
                    String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
                    if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
                        UUID uuidFromString = UUID.fromString(stringExtra);
                        jVar.getClass();
                        ((b) jVar.d).a(new z5.a(jVar, uuidFromString));
                    }
                } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
                    h.c().d(str2, "Stopping foreground service", new Throwable[0]);
                    a.InterfaceC0035a interfaceC0035a = aVar2.f4473i;
                    if (interfaceC0035a != null) {
                        SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0035a;
                        systemForegroundService.f4463c = true;
                        h.c().a(str, "All commands completed.", new Throwable[0]);
                        if (Build.VERSION.SDK_INT >= 26) {
                            systemForegroundService.stopForeground(true);
                        }
                        systemForegroundService.stopSelf();
                    }
                }
            }
            int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
            int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
            String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
            Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
            h.c().a(str2, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra2, Integer.valueOf(intExtra2)), new Throwable[0]);
            if (notification != null && aVar2.f4473i != null) {
                d dVar = new d(intExtra, intExtra2, notification);
                LinkedHashMap linkedHashMap = aVar2.f4469e;
                linkedHashMap.put(stringExtra2, dVar);
                if (TextUtils.isEmpty(aVar2.d)) {
                    aVar2.d = stringExtra2;
                    SystemForegroundService systemForegroundService2 = (SystemForegroundService) aVar2.f4473i;
                    systemForegroundService2.f4462b.post(new c(systemForegroundService2, intExtra, notification, intExtra2));
                } else {
                    SystemForegroundService systemForegroundService3 = (SystemForegroundService) aVar2.f4473i;
                    systemForegroundService3.f4462b.post(new x5.d(systemForegroundService3, intExtra, notification));
                    if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                        Iterator it = linkedHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            i12 |= ((d) ((Map.Entry) it.next()).getValue()).f15205b;
                        }
                        d dVar2 = (d) linkedHashMap.get(aVar2.d);
                        if (dVar2 != null) {
                            SystemForegroundService systemForegroundService4 = (SystemForegroundService) aVar2.f4473i;
                            systemForegroundService4.f4462b.post(new c(systemForegroundService4, dVar2.f15204a, dVar2.f15206c, i12));
                        }
                    }
                }
            }
        }
        return 3;
    }
}
