package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.nonagon.signalgeneration.n;
import com.google.android.gms.ads.nonagon.signalgeneration.w;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import wa.e4;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeou implements zzepn {
    private final String zza;
    private final zzfuu zzb;
    private final ScheduledExecutorService zzc;
    private final Context zzd;
    private final zzeyx zze;
    private final zzcgd zzf;

    public zzeou(zzfuu zzfuuVar, ScheduledExecutorService scheduledExecutorService, String str, Context context, zzeyx zzeyxVar, zzcgd zzcgdVar) {
        this.zzb = zzfuuVar;
        this.zzc = scheduledExecutorService;
        this.zza = str;
        this.zzd = context;
        this.zze = zzeyxVar;
        this.zzf = zzcgdVar;
    }

    public static zzfut zzc(zzeou zzeouVar) {
        String strName = zzeouVar.zza;
        zzbaj zzbajVar = zzbar.zzgI;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            strName = AdFormat.UNKNOWN.name();
        }
        w wVarZzn = zzeouVar.zzf.zzn();
        zzctx zzctxVar = new zzctx();
        zzctxVar.zzd(zzeouVar.zzd);
        zzeyv zzeyvVar = new zzeyv();
        zzeyvVar.zzs("adUnitId");
        zzeyvVar.zzE(zzeouVar.zze.zzd);
        zzeyvVar.zzr(new e4());
        zzctxVar.zzh(zzeyvVar.zzG());
        wVarZzn.zza(zzctxVar.zzi());
        com.google.android.gms.ads.nonagon.signalgeneration.e eVar = new com.google.android.gms.ads.nonagon.signalgeneration.e();
        eVar.f7135a = strName;
        wVarZzn.zzb(new com.google.android.gms.ads.nonagon.signalgeneration.f(eVar));
        new zzczz();
        return zzfuj.zze(zzfuj.zzl((zzfua) zzfuj.zzn(zzfua.zzv(wVarZzn.zzc().zzc()), ((Long) uVar.f17802c.zzb(zzbar.zzgJ)).longValue(), TimeUnit.MILLISECONDS, zzeouVar.zzc), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzeos
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                n nVar = (n) obj;
                return nVar != null ? new zzeov(nVar.f7170a) : new zzeov(null);
            }
        }, zzeouVar.zzb), Exception.class, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzeot
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                zzbza.zzh("", (Exception) obj);
                return new zzeov(null);
            }
        }, zzeouVar.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 33;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return (!((Boolean) u.d.f17802c.zzb(zzbar.zzgH)).booleanValue() || "adUnitId".equals(this.zze.zzf)) ? this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeoq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzeov(null);
            }
        }) : zzfuj.zzk(new zzftp() { // from class: com.google.android.gms.internal.ads.zzeor
            @Override // com.google.android.gms.internal.ads.zzftp
            public final zzfut zza() {
                return zzeou.zzc(this.zza);
            }
        }, this.zzb);
    }
}
