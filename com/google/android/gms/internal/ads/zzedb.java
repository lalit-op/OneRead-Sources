package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import wa.u;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedb implements zzeba {
    private final Context zza;
    private final zzddw zzb;
    private final zzbzg zzc;
    private final Executor zzd;

    public zzedb(Context context, zzbzg zzbzgVar, zzddw zzddwVar, Executor executor) {
        this.zza = context;
        this.zzc = zzbzgVar;
        this.zzb = zzddwVar;
        this.zzd = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzeba
    public final /* bridge */ /* synthetic */ Object zza(zzeyo zzeyoVar, zzeyc zzeycVar, final zzeaw zzeawVar) {
        zzdcw zzdcwVarZze = this.zzb.zze(new zzcrb(zzeyoVar, zzeycVar, zzeawVar.zza), new zzdcz(new zzdee() { // from class: com.google.android.gms.internal.ads.zzeda
            @Override // com.google.android.gms.internal.ads.zzdee
            public final void zza(boolean z10, Context context, zzcvb zzcvbVar) throws zzded {
                this.zza.zzc(zzeawVar, z10, context, zzcvbVar);
            }
        }, null));
        zzdcwVarZze.zzd().zzm(new zzcmm((zzezs) zzeawVar.zzb), this.zzd);
        ((zzecq) zzeawVar.zzc).zzc(zzdcwVarZze.zzj());
        return zzdcwVarZze.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzeba
    public final void zzb(zzeyo zzeyoVar, zzeyc zzeycVar, zzeaw zzeawVar) throws zzezc {
        ((zzezs) zzeawVar.zzb).zzo(this.zza, zzeyoVar.zza.zza.zzd, zzeycVar.zzw.toString(), i0.j(zzeycVar.zzt), (zzbnl) zzeawVar.zzc);
    }

    public final void zzc(zzeaw zzeawVar, boolean z10, Context context, zzcvb zzcvbVar) throws zzded {
        try {
            ((zzezs) zzeawVar.zzb).zzv(z10);
            if (this.zzc.zzc < ((Integer) u.d.f17802c.zzb(zzbar.zzaB)).intValue()) {
                ((zzezs) zzeawVar.zzb).zzx();
            } else {
                ((zzezs) zzeawVar.zzb).zzy(context);
            }
        } catch (zzezc e4) {
            zzbza.zzi("Cannot show interstitial.");
            throw new zzded(e4.getCause());
        }
    }
}
