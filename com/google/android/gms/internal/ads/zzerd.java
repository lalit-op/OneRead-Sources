package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import wa.u;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerd implements zzepn {
    private final zzbyj zza;
    private final String zzb;
    private final ScheduledExecutorService zzc;
    private final zzfuu zzd;
    private final zzavh zze;

    public zzerd(String str, zzavh zzavhVar, zzbyj zzbyjVar, ScheduledExecutorService scheduledExecutorService, zzfuu zzfuuVar, byte[] bArr) {
        this.zzb = str;
        this.zze = zzavhVar;
        this.zza = zzbyjVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 43;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzbaj zzbajVar = zzbar.zzcq;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzcv)).booleanValue()) {
                zzfut zzfutVarZzm = zzfuj.zzm(zzfkz.zza(j.e(null)), new zzftq() { // from class: com.google.android.gms.internal.ads.zzerb
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        hb.b bVar = (hb.b) obj;
                        return bVar == null ? zzfuj.zzh(new zzere(null, -1)) : zzfuj.zzh(new zzere(bVar.f12229a, bVar.f12230b));
                    }
                }, this.zzd);
                if (((Boolean) zzbbz.zza.zze()).booleanValue()) {
                    zzfutVarZzm = zzfuj.zzn(zzfutVarZzm, ((Long) zzbbz.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzfuj.zze(zzfutVarZzm, Exception.class, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzerc
                    @Override // com.google.android.gms.internal.ads.zzfnj
                    public final Object apply(Object obj) {
                        return this.zza.zzc((Exception) obj);
                    }
                }, this.zzd);
            }
        }
        return zzfuj.zzh(new zzere(null, -1));
    }

    public final /* synthetic */ zzere zzc(Exception exc) {
        this.zza.zzu(exc, "AppSetIdInfoGmscoreSignal");
        return new zzere(null, -1);
    }
}
