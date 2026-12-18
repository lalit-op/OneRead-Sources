package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeiz implements zzepn {
    private final Context zza;

    public zzeiz(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzeja zzejaVar;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcx)).booleanValue()) {
            zzejaVar = new zzeja(androidx.core.content.a.a(this.zza, "com.google.android.gms.permission.AD_ID") == 0);
        } else {
            zzejaVar = null;
        }
        return zzfuj.zzh(zzejaVar);
    }
}
