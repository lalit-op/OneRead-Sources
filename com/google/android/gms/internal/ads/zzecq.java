package com.google.android.gms.internal.ads;

import javax.annotation.concurrent.GuardedBy;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecq extends zzbnk implements zzcvy {

    @GuardedBy("this")
    private zzbnl zza;

    @GuardedBy("this")
    private zzcvx zzb;

    @Override // com.google.android.gms.internal.ads.zzcvy
    public final synchronized void zza(zzcvx zzcvxVar) {
        this.zzb = zzcvxVar;
    }

    public final synchronized void zzc(zzbnl zzbnlVar) {
        this.zza = zzbnlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zze() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzf() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzg(int i10) {
        zzcvx zzcvxVar = this.zzb;
        if (zzcvxVar != null) {
            zzcvxVar.zza(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzh(r2 r2Var) {
        zzcvx zzcvxVar = this.zzb;
        if (zzcvxVar != null) {
            zzcvxVar.zzb(r2Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzi(int i10, String str) {
        zzcvx zzcvxVar = this.zzb;
        if (zzcvxVar != null) {
            zzcvxVar.zzc(i10, str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzj(int i10) {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzj(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzk(r2 r2Var) {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzk(r2Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzl(String str) {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzl(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzm() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzn() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzn();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzo() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzo();
        }
        zzcvx zzcvxVar = this.zzb;
        if (zzcvxVar != null) {
            zzcvxVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzp() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzp();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzq(String str, String str2) {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzq(str, str2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzr(zzber zzberVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzs(zzbup zzbupVar) {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzs(zzbupVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzt(zzbut zzbutVar) {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzt(zzbutVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzu() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzu();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzv() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzw() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzw();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzx() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzx();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final synchronized void zzy() {
        zzbnl zzbnlVar = this.zza;
        if (zzbnlVar != null) {
            zzbnlVar.zzy();
        }
    }
}
