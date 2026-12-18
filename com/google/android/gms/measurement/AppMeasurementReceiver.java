package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import v4.a;
import wb.a4;
import wb.b4;
import wb.g3;
import wb.i3;
import wb.l4;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMeasurementReceiver extends a implements a4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b4 f7385c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        g3 g3Var;
        String str;
        if (this.f7385c == null) {
            this.f7385c = new b4(this);
        }
        b4 b4Var = this.f7385c;
        b4Var.getClass();
        i3 i3Var = l4.o(context, null, null).f18131i;
        l4.g(i3Var);
        if (intent == null) {
            g3Var = i3Var.f18038i;
            str = "Receiver called with null intent";
        } else {
            String action = intent.getAction();
            i3Var.f18043n.b(action, "Local receiver got");
            if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
                Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
                className.setAction("com.google.android.gms.measurement.UPLOAD");
                i3Var.f18043n.a("Starting wakeful intent.");
                ((AppMeasurementReceiver) b4Var.f17875a).getClass();
                SparseArray<PowerManager.WakeLock> sparseArray = a.f17000a;
                synchronized (sparseArray) {
                    int i10 = a.f17001b;
                    int i11 = i10 + 1;
                    a.f17001b = i11;
                    if (i11 <= 0) {
                        a.f17001b = 1;
                    }
                    className.putExtra("androidx.contentpager.content.wakelockid", i10);
                    ComponentName componentNameStartService = context.startService(className);
                    if (componentNameStartService != null) {
                        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                        wakeLockNewWakeLock.setReferenceCounted(false);
                        wakeLockNewWakeLock.acquire(60000L);
                        sparseArray.put(i10, wakeLockNewWakeLock);
                    }
                }
                return;
            }
            if (!"com.android.vending.INSTALL_REFERRER".equals(action)) {
                return;
            }
            g3Var = i3Var.f18038i;
            str = "Install Referrer Broadcasts are deprecated";
        }
        g3Var.a(str);
    }
}
