package com.google.android.gms.internal.ads;

import android.content.Context;
import va.q;
import wa.s;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezr {
    public static void zza(Context context, boolean z10) {
        String str;
        if (z10) {
            str = "This request is sent from a test device.";
        } else {
            zzbyt zzbytVar = s.f17771f.f17772a;
            str = "Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + zzbyt.zzz(context) + "\")) to get test ads on this device.";
        }
        zzbza.zzi(str);
    }

    public static void zzb(int i10, Throwable th2, String str) {
        zzbza.zzi("Ad failed to load : " + i10);
        x0.b(str, th2);
        if (i10 == 3) {
            return;
        }
        q.B.f17163g.zzt(th2, str);
    }
}
