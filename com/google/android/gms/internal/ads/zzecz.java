package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzecz implements zzdee {
    private final zzeyc zza;
    private final zzbpc zzb;
    private final AdFormat zzc;
    private zzcvg zzd = null;

    public zzecz(zzeyc zzeycVar, zzbpc zzbpcVar, AdFormat adFormat) {
        this.zza = zzeycVar;
        this.zzb = zzbpcVar;
        this.zzc = adFormat;
    }

    @Override // com.google.android.gms.internal.ads.zzdee
    public final void zza(boolean z10, Context context, zzcvb zzcvbVar) throws zzded {
        boolean zZzs;
        try {
            int iOrdinal = this.zzc.ordinal();
            if (iOrdinal == 1) {
                zZzs = this.zzb.zzs(new sb.b(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 6) {
                        zZzs = this.zzb.zzr(new sb.b(context));
                    }
                    throw new zzded("Adapter failed to show.");
                }
                zZzs = this.zzb.zzt(new sb.b(context));
            }
            if (zZzs) {
                if (this.zzd == null) {
                    return;
                }
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzbp)).booleanValue() || this.zza.zzZ != 2) {
                    return;
                }
                this.zzd.zza();
                return;
            }
            throw new zzded("Adapter failed to show.");
        } catch (Throwable th2) {
            throw new zzded(th2);
        }
    }

    public final void zzb(zzcvg zzcvgVar) {
        this.zzd = zzcvgVar;
    }
}
