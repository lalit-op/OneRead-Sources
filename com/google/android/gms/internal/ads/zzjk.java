package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjk {
    public zzkh zza;
    public int zzb;
    public boolean zzc;
    public int zzd;
    public boolean zze;
    public int zzf;
    private boolean zzg;

    public zzjk(zzkh zzkhVar) {
        this.zza = zzkhVar;
    }

    public final void zza(int i10) {
        this.zzg = 1 == ((this.zzg ? 1 : 0) | i10);
        this.zzb += i10;
    }

    public final void zzb(int i10) {
        this.zzg = true;
        this.zze = true;
        this.zzf = i10;
    }

    public final void zzc(zzkh zzkhVar) {
        this.zzg |= this.zza != zzkhVar;
        this.zza = zzkhVar;
    }

    public final void zzd(int i10) {
        if (this.zzc && this.zzd != 5) {
            zzdl.zzd(i10 == 5);
            return;
        }
        this.zzg = true;
        this.zzc = true;
        this.zzd = i10;
    }
}
