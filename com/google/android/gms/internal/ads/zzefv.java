package com.google.android.gms.internal.ads;

import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzefv implements zzcvx {
    boolean zza = false;
    final /* synthetic */ zzeaw zzb;
    final /* synthetic */ zzbzs zzc;
    final /* synthetic */ zzefw zzd;

    public zzefv(zzefw zzefwVar, zzeaw zzeawVar, zzbzs zzbzsVar) {
        this.zzd = zzefwVar;
        this.zzb = zzeawVar;
        this.zzc = zzbzsVar;
    }

    private final synchronized void zze(r2 r2Var) {
        int i10 = 1;
        if (true == ((Boolean) u.d.f17802c.zzb(zzbar.zzeY)).booleanValue()) {
            i10 = 3;
        }
        this.zzc.zze(new zzeax(i10, r2Var));
    }

    @Override // com.google.android.gms.internal.ads.zzcvx
    public final synchronized void zza(int i10) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        zze(new r2(i10, zzefw.zze(this.zzb.zza, i10), "undefined", null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcvx
    public final synchronized void zzb(r2 r2Var) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        zze(r2Var);
    }

    @Override // com.google.android.gms.internal.ads.zzcvx
    public final synchronized void zzc(int i10, String str) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        if (str == null) {
            str = zzefw.zze(this.zzb.zza, i10);
        }
        zze(new r2(i10, str, "undefined", null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcvx
    public final synchronized void zzd() {
        this.zzc.zzd(null);
    }
}
