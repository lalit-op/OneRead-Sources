package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzeeg implements zzfuf {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzeyc zzc;
    final /* synthetic */ zzeyf zzd;
    final /* synthetic */ zzffb zze;
    final /* synthetic */ zzeyo zzf;
    final /* synthetic */ zzeeh zzg;

    public zzeeg(zzeeh zzeehVar, long j10, String str, zzeyc zzeycVar, zzeyf zzeyfVar, zzffb zzffbVar, zzeyo zzeyoVar) {
        this.zzg = zzeehVar;
        this.zza = j10;
        this.zzb = str;
        this.zzc = zzeycVar;
        this.zzd = zzeyfVar;
        this.zze = zzffbVar;
        this.zzf = zzeyoVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        Integer numValueOf;
        int i10;
        r2 r2VarZzb;
        zzeeh zzeehVar;
        r2 r2VarZza;
        int i11;
        r2 r2Var;
        zzeax zzeaxVar;
        long jA = this.zzg.zza.a() - this.zza;
        if (!(th2 instanceof TimeoutException)) {
            if (th2 instanceof zzedw) {
                numValueOf = null;
                i10 = 3;
            } else if (th2 instanceof CancellationException) {
                i10 = 4;
            } else if (th2 instanceof zzezc) {
                i10 = 5;
            } else {
                if (th2 instanceof zzdtf) {
                    int i12 = zzezx.zza(th2).f17767a == 3 ? 1 : 6;
                    if (((Boolean) u.d.f17802c.zzb(zzbar.zzbv)).booleanValue() && (th2 instanceof zzeax) && (r2VarZzb = ((zzeax) th2).zzb()) != null) {
                        numValueOf = Integer.valueOf(r2VarZzb.f17767a);
                        i10 = i12;
                    } else {
                        i10 = i12;
                    }
                } else {
                    numValueOf = null;
                    i10 = 6;
                }
            }
            zzeeh.zzg(this.zzg, this.zzb, i10, jA, this.zzc.zzag, numValueOf);
            zzeehVar = this.zzg;
            if (zzeehVar.zze) {
                zzeei zzeeiVar = zzeehVar.zzb;
                zzeyf zzeyfVar = this.zzd;
                zzeyc zzeycVar = this.zzc;
                if (th2 instanceof zzeax) {
                    zzeaxVar = (zzeax) th2;
                } else {
                    zzeaxVar = null;
                }
                zzeeiVar.zza(zzeyfVar, zzeycVar, i10, zzeaxVar, jA);
            }
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzhI)).booleanValue()) {
                zzfff zzfffVar = this.zzg.zzc;
                zzffb zzffbVar = this.zze;
                zzeyo zzeyoVar = this.zzf;
                zzeyc zzeycVar2 = this.zzc;
                zzfffVar.zzd(zzffbVar.zzc(zzeyoVar, zzeycVar2, zzeycVar2.zzo));
            }
            r2VarZza = zzezx.zza(th2);
            i11 = r2VarZza.f17767a;
            if ((i11 != 3 || i11 == 0) && (r2Var = r2VarZza.d) != null && !r2Var.f17769c.equals("com.google.android.gms.ads")) {
            }
            this.zzg.zzf.zze(this.zzc, jA, r2VarZza);
        }
        i10 = 2;
        numValueOf = null;
        zzeeh.zzg(this.zzg, this.zzb, i10, jA, this.zzc.zzag, numValueOf);
        zzeehVar = this.zzg;
        if (zzeehVar.zze) {
            zzeei zzeeiVar2 = zzeehVar.zzb;
            zzeyf zzeyfVar2 = this.zzd;
            zzeyc zzeycVar3 = this.zzc;
            if (th2 instanceof zzeax) {
                zzeaxVar = (zzeax) th2;
            } else {
                zzeaxVar = null;
            }
            zzeeiVar2.zza(zzeyfVar2, zzeycVar3, i10, zzeaxVar, jA);
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhI)).booleanValue()) {
            zzfff zzfffVar2 = this.zzg.zzc;
            zzffb zzffbVar2 = this.zze;
            zzeyo zzeyoVar2 = this.zzf;
            zzeyc zzeycVar4 = this.zzc;
            zzfffVar2.zzd(zzffbVar2.zzc(zzeyoVar2, zzeycVar4, zzeycVar4.zzo));
        }
        r2VarZza = zzezx.zza(th2);
        i11 = r2VarZza.f17767a;
        r2VarZza = i11 != 3 ? zzezx.zza(new zzeax(13, r2VarZza.d)) : zzezx.zza(new zzeax(13, r2VarZza.d));
        this.zzg.zzf.zze(this.zzc, jA, r2VarZza);
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(Object obj) {
        long jA = this.zzg.zza.a() - this.zza;
        zzeeh.zzg(this.zzg, this.zzb, 0, jA, this.zzc.zzag, null);
        zzeeh zzeehVar = this.zzg;
        if (zzeehVar.zze) {
            zzeehVar.zzb.zza(this.zzd, this.zzc, 0, null, jA);
        }
        this.zzg.zzf.zzf(this.zzc, jA, null);
    }
}
