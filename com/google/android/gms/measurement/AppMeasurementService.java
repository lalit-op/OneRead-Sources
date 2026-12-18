package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.ads.nonagon.signalgeneration.o;
import v4.a;
import wb.d7;
import wb.i3;
import wb.l4;
import wb.o6;
import wb.p6;
import wb.u4;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMeasurementService extends Service implements o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p6 f7386a;

    @Override // wb.o6
    public final void a(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = a.f17000a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray<PowerManager.WakeLock> sparseArray2 = a.f17000a;
        synchronized (sparseArray2) {
            PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                sparseArray2.remove(intExtra);
            } else {
                Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            }
        }
    }

    @Override // wb.o6
    public final void b(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final p6 c() {
        if (this.f7386a == null) {
            this.f7386a = new p6(this);
        }
        return this.f7386a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        p6 p6VarC = c();
        if (intent == null) {
            p6VarC.c().f18035f.a("onBind called with null intent");
        } else {
            p6VarC.getClass();
            String action = intent.getAction();
            if ("com.google.android.gms.measurement.START".equals(action)) {
                return new u4(d7.J(p6VarC.f18260a));
            }
            p6VarC.c().f18038i.b(action, "onBind received unknown action");
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        i3 i3Var = l4.o(c().f18260a, null, null).f18131i;
        l4.g(i3Var);
        i3Var.f18043n.a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        i3 i3Var = l4.o(c().f18260a, null, null).f18131i;
        l4.g(i3Var);
        i3Var.f18043n.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        c().a(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, final int i11) {
        final p6 p6VarC = c();
        final i3 i3Var = l4.o(p6VarC.f18260a, null, null).f18131i;
        l4.g(i3Var);
        if (intent == null) {
            i3Var.f18038i.a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        i3Var.f18043n.c(Integer.valueOf(i11), "Local AppMeasurementService called. startId, action", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable runnable = new Runnable() { // from class: wb.n6
            @Override // java.lang.Runnable
            public final void run() {
                p6 p6Var = p6VarC;
                o6 o6Var = (o6) p6Var.f18260a;
                int i12 = i11;
                if (o6Var.zzc(i12)) {
                    i3Var.f18043n.b(Integer.valueOf(i12), "Local AppMeasurementService processed last upload request. StartId");
                    p6Var.c().f18043n.a("Completed wakeful intent.");
                    o6Var.a(intent);
                }
            }
        };
        d7 d7VarJ = d7.J(p6VarC.f18260a);
        d7VarJ.zzaB().k(new o(d7VarJ, runnable));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        c().b(intent);
        return true;
    }

    @Override // wb.o6
    public final boolean zzc(int i10) {
        return stopSelfResult(i10);
    }
}
