package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbbb {
    public static boolean zza(zzbbj zzbbjVar, zzbbg zzbbgVar, String... strArr) {
        if (zzbbgVar == null) {
            return false;
        }
        q.B.f17166j.getClass();
        zzbbjVar.zze(zzbbgVar, SystemClock.elapsedRealtime(), strArr);
        return true;
    }
}
