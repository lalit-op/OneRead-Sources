package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeoy implements zzepn {
    private final zzbxf zza;
    private final zzfuu zzb;
    private final Context zzc;

    public zzeoy(zzbxf zzbxfVar, zzfuu zzfuuVar, Context context) {
        this.zza = zzbxfVar;
        this.zzb = zzfuuVar;
        this.zzc = context;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 34;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeox
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    public final zzeoz zzc() {
        Long l10;
        if (!this.zza.zzu(this.zzc)) {
            return new zzeoz(null, null, null, null, null);
        }
        String strZze = this.zza.zze(this.zzc);
        String str = strZze == null ? "" : strZze;
        String strZzc = this.zza.zzc(this.zzc);
        String str2 = strZzc == null ? "" : strZzc;
        String strZza = this.zza.zza(this.zzc);
        String str3 = strZza == null ? "" : strZza;
        String strZzb = this.zza.zzb(this.zzc);
        String str4 = strZzb == null ? "" : strZzb;
        if ("TIME_OUT".equals(str2)) {
            l10 = (Long) u.d.f17802c.zzb(zzbar.zzad);
        } else {
            l10 = null;
        }
        return new zzeoz(str, str2, str3, str4, l10);
    }
}
