package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.internal.l;
import javax.annotation.concurrent.GuardedBy;
import zb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfaa {

    @GuardedBy("lock")
    static g zza;

    @GuardedBy("lock")
    public static hb.a zzb;
    private static final Object zzc = new Object();

    public static g zza(Context context) {
        g gVar;
        zzb(context, false);
        synchronized (zzc) {
            gVar = zza;
        }
        return gVar;
    }

    public static void zzb(Context context, boolean z10) {
        synchronized (zzc) {
            if (zzb == null) {
                zzb = new com.google.android.gms.internal.appset.zzr(context);
            }
            g gVar = zza;
            if (gVar == null || ((gVar.n() && !zza.o()) || (z10 && zza.n()))) {
                hb.a aVar = zzb;
                l.i(aVar, "the appSetIdClient shouldn't be null");
                zza = aVar.getAppSetIdInfo();
            }
        }
    }
}
