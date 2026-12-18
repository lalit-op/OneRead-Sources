package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
import wa.e4;
import wa.h2;
import wa.t3;
import wa.u;
import ya.o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzebv implements zzeat {
    private final zzcph zza;
    private final Context zzb;
    private final zzdmq zzc;
    private final zzeyx zzd;
    private final Executor zze;
    private final zzfnj zzf;

    public zzebv(zzcph zzcphVar, Context context, Executor executor, zzdmq zzdmqVar, zzeyx zzeyxVar, zzfnj zzfnjVar) {
        this.zzb = context;
        this.zza = zzcphVar;
        this.zze = executor;
        this.zzc = zzdmqVar;
        this.zzd = zzeyxVar;
        this.zzf = zzfnjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final zzfut zza(final zzeyo zzeyoVar, final zzeyc zzeycVar) {
        return zzfuj.zzm(zzfuj.zzh(null), new zzftq() { // from class: com.google.android.gms.internal.ads.zzebp
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zzc(zzeyoVar, zzeycVar, obj);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final boolean zzb(zzeyo zzeyoVar, zzeyc zzeycVar) {
        zzeyh zzeyhVar = zzeycVar.zzt;
        return (zzeyhVar == null || zzeyhVar.zza == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzfut zzc(zzeyo zzeyoVar, zzeyc zzeycVar, Object obj) {
        View zzdmtVar;
        e4 e4VarZza = zzezb.zza(this.zzb, zzeycVar.zzv);
        final zzcei zzceiVarZza = this.zzc.zza(e4VarZza, zzeycVar, zzeyoVar.zzb.zzb);
        zzceiVarZza.zzZ(zzeycVar.zzX);
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhh)).booleanValue() && zzeycVar.zzah) {
            zzdmtVar = zzcpy.zza(this.zzb, (View) zzceiVarZza, zzeycVar);
        } else {
            zzdmtVar = new zzdmt(this.zzb, (View) zzceiVarZza, (o) this.zzf.apply(zzeycVar));
        }
        final zzcol zzcolVarZza = this.zza.zza(new zzcrb(zzeyoVar, zzeycVar, null), new zzcor(zzdmtVar, zzceiVarZza, new zzcqk() { // from class: com.google.android.gms.internal.ads.zzebq
            @Override // com.google.android.gms.internal.ads.zzcqk
            public final h2 zza() {
                return zzceiVarZza.zzq();
            }
        }, zzezb.zzb(e4VarZza)));
        zzcolVarZza.zzh().zzi(zzceiVarZza, false, null);
        zzcvg zzcvgVarZzc = zzcolVarZza.zzc();
        zzcvi zzcviVar = new zzcvi() { // from class: com.google.android.gms.internal.ads.zzebr
            @Override // com.google.android.gms.internal.ads.zzcvi
            public final void zzl() {
                zzcei zzceiVar = zzceiVarZza;
                if (zzceiVar.zzN() != null) {
                    zzceiVar.zzN().zzq();
                }
            }
        };
        zzfuu zzfuuVar = zzbzn.zzf;
        zzcvgVarZzc.zzm(zzcviVar, zzfuuVar);
        zzcolVarZza.zzh();
        zzeyh zzeyhVar = zzeycVar.zzt;
        zzfut zzfutVarZzj = zzdmp.zzj(zzceiVarZza, zzeyhVar.zzb, zzeyhVar.zza);
        if (zzeycVar.zzN) {
            zzfutVarZzj.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzebs
                @Override // java.lang.Runnable
                public final void run() {
                    zzceiVarZza.zzae();
                }
            }, this.zze);
        }
        zzfutVarZzj.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzebt
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd(zzceiVarZza);
            }
        }, this.zze);
        return zzfuj.zzl(zzfutVarZzj, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzebu
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj2) {
                return zzcolVarZza.zza();
            }
        }, zzfuuVar);
    }

    public final /* synthetic */ void zzd(zzcei zzceiVar) {
        zzceiVar.zzY();
        zzcfe zzcfeVarZzq = zzceiVar.zzq();
        t3 t3Var = this.zzd.zza;
        if (t3Var == null || zzcfeVarZzq == null) {
            return;
        }
        zzcfeVarZzq.zzs(t3Var);
    }
}
