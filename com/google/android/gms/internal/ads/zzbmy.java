package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicBoolean;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmy {
    private static zzbmy zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    public static zzbmy zza() {
        if (zza == null) {
            zza = new zzbmy();
        }
        return zza;
    }

    public final Thread zzb(final Context context, final String str) {
        if (!this.zzb.compareAndSet(false, true)) {
            return null;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbmx
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                String str2 = str;
                zzbar.zzc(context2);
                Bundle bundle = new Bundle();
                zzbaj zzbajVar = zzbar.zzaf;
                u uVar = u.d;
                bundle.putBoolean("measurementEnabled", ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue());
                if (((Boolean) uVar.f17802c.zzb(zzbar.zzam)).booleanValue()) {
                    bundle.putString("ad_storage", "denied");
                    bundle.putString("analytics_storage", "denied");
                }
                try {
                    ((zzcgc) zzbze.zzb(context2, "com.google.android.gms.ads.measurement.DynamiteMeasurementManager", new zzbzc() { // from class: com.google.android.gms.internal.ads.zzbmw
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.google.android.gms.internal.ads.zzbzc
                        public final Object zza(Object obj) {
                            return zzcgb.zzb(obj);
                        }
                    })).zze(new sb.b(context2), new zzbmv(com.google.android.gms.internal.measurement.zzef.zzg(context2, "FA-Ads", "am", str2, bundle).zzd()));
                } catch (RemoteException | zzbzd | NullPointerException e4) {
                    zzbza.zzl("#007 Could not call remote method.", e4);
                }
            }
        });
        thread.start();
        return thread;
    }
}
