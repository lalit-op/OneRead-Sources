package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzebj implements zzeba {
    private final Context zza;
    private final zzcny zzb;
    private final Executor zzc;

    public zzebj(Context context, zzcny zzcnyVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcnyVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzeba
    public final /* bridge */ /* synthetic */ Object zza(zzeyo zzeyoVar, zzeyc zzeycVar, final zzeaw zzeawVar) {
        zzcnv zzcnvVarZza = this.zzb.zza(new zzcrb(zzeyoVar, zzeycVar, zzeawVar.zza), new zzdcz(new zzdee() { // from class: com.google.android.gms.internal.ads.zzebi
            @Override // com.google.android.gms.internal.ads.zzdee
            public final void zza(boolean z10, Context context, zzcvb zzcvbVar) throws zzded {
                zzeaw zzeawVar2 = zzeawVar;
                try {
                    ((zzezs) zzeawVar2.zzb).zzv(z10);
                    ((zzezs) zzeawVar2.zzb).zzw(context);
                } catch (zzezc e4) {
                    throw new zzded(e4.getCause());
                }
            }
        }, null), new zzcnw(zzeycVar.zzab));
        zzcnvVarZza.zzd().zzm(new zzcmm((zzezs) zzeawVar.zzb), this.zzc);
        ((zzecq) zzeawVar.zzc).zzc(zzcnvVarZza.zzj());
        return zzcnvVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzeba
    public final void zzb(zzeyo zzeyoVar, zzeyc zzeycVar, zzeaw zzeawVar) throws zzezc {
        ((zzezs) zzeawVar.zzb).zzl(this.zza, zzeyoVar.zza.zza.zzd, zzeycVar.zzw.toString(), (zzbnl) zzeawVar.zzc);
    }
}
