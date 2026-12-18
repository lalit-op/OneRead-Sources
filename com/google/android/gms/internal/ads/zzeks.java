package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import wa.u;
import zb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeks implements zzepn {
    final zzbyj zza;
    hb.a zzb;
    private final ScheduledExecutorService zzc;
    private final zzfuu zzd;
    private final Context zze;

    public zzeks(Context context, zzbyj zzbyjVar, ScheduledExecutorService scheduledExecutorService, zzfuu zzfuuVar) {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzcu)).booleanValue()) {
            this.zzb = new com.google.android.gms.internal.appset.zzr(context);
        }
        this.zze = context;
        this.zza = zzbyjVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 11;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzbaj zzbajVar = zzbar.zzcq;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzcv)).booleanValue()) {
                if (!((Boolean) uVar.f17802c.zzb(zzbar.zzcr)).booleanValue()) {
                    return zzfuj.zzl(zzfkz.zza(this.zzb.getAppSetIdInfo()), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzekp
                        @Override // com.google.android.gms.internal.ads.zzfnj
                        public final Object apply(Object obj) {
                            hb.b bVar = (hb.b) obj;
                            return new zzekt(bVar.f12229a, bVar.f12230b);
                        }
                    }, zzbzn.zzf);
                }
                g<hb.b> gVarZza = ((Boolean) uVar.f17802c.zzb(zzbar.zzcu)).booleanValue() ? zzfaa.zza(this.zze) : this.zzb.getAppSetIdInfo();
                if (gVarZza == null) {
                    return zzfuj.zzh(new zzekt(null, -1));
                }
                zzfut zzfutVarZzm = zzfuj.zzm(zzfkz.zza(gVarZza), new zzftq() { // from class: com.google.android.gms.internal.ads.zzekq
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        hb.b bVar = (hb.b) obj;
                        return bVar == null ? zzfuj.zzh(new zzekt(null, -1)) : zzfuj.zzh(new zzekt(bVar.f12229a, bVar.f12230b));
                    }
                }, zzbzn.zzf);
                if (((Boolean) uVar.f17802c.zzb(zzbar.zzcs)).booleanValue()) {
                    zzfutVarZzm = zzfuj.zzn(zzfutVarZzm, ((Long) uVar.f17802c.zzb(zzbar.zzct)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzfuj.zze(zzfutVarZzm, Exception.class, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzekr
                    @Override // com.google.android.gms.internal.ads.zzfnj
                    public final Object apply(Object obj) {
                        this.zza.zza.zzu((Exception) obj, "AppSetIdInfoSignal");
                        return new zzekt(null, -1);
                    }
                }, this.zzd);
            }
        }
        return zzfuj.zzh(new zzekt(null, -1));
    }
}
