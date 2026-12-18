package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahw implements zzahn {
    private final zzaio zza;
    private long zze;
    private String zzg;
    private zzabb zzh;
    private zzahv zzi;
    private boolean zzj;
    private boolean zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzaic zzb = new zzaic(7, 128);
    private final zzaic zzc = new zzaic(8, 128);
    private final zzaic zzd = new zzaic(6, 128);
    private long zzk = -9223372036854775807L;
    private final zzen zzm = new zzen();

    public zzahw(zzaio zzaioVar, boolean z10, boolean z11) {
        this.zza = zzaioVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i10, int i11) {
        if (!this.zzj) {
            this.zzb.zza(bArr, i10, i11);
            this.zzc.zza(bArr, i10, i11);
        }
        this.zzd.zza(bArr, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        int i10;
        int i11;
        zzaic zzaicVar;
        zzdl.zzb(this.zzh);
        int i12 = zzew.zza;
        int iZzc = zzenVar.zzc();
        int iZzd = zzenVar.zzd();
        byte[] bArrZzH = zzenVar.zzH();
        this.zze += (long) zzenVar.zza();
        this.zzh.zzq(zzenVar, zzenVar.zza());
        while (true) {
            int iZza = zzaar.zza(bArrZzH, iZzc, iZzd, this.zzf);
            if (iZza == iZzd) {
                zzf(bArrZzH, iZzc, iZzd);
                return;
            }
            int i13 = iZza + 3;
            int i14 = bArrZzH[i13] & 31;
            int i15 = iZza - iZzc;
            if (i15 > 0) {
                zzf(bArrZzH, iZzc, iZza);
            }
            int i16 = iZzd - iZza;
            long j10 = this.zze - ((long) i16);
            int i17 = i15 < 0 ? -i15 : 0;
            long j11 = this.zzk;
            if (this.zzj) {
                i10 = iZzd;
                i11 = i13;
            } else {
                this.zzb.zzd(i17);
                this.zzc.zzd(i17);
                if (this.zzj) {
                    i10 = iZzd;
                    i11 = i13;
                    zzaic zzaicVar2 = this.zzb;
                    if (zzaicVar2.zze()) {
                        this.zzi.zzb(zzaar.zzd(zzaicVar2.zza, 4, zzaicVar2.zzb));
                        zzaicVar = this.zzb;
                        zzaicVar.zzb();
                    } else {
                        zzaic zzaicVar3 = this.zzc;
                        if (zzaicVar3.zze()) {
                            this.zzi.zza(zzaar.zzc(zzaicVar3.zza, 4, zzaicVar3.zzb));
                        }
                    }
                } else if (this.zzb.zze() && this.zzc.zze()) {
                    ArrayList arrayList = new ArrayList();
                    zzaic zzaicVar4 = this.zzb;
                    arrayList.add(Arrays.copyOf(zzaicVar4.zza, zzaicVar4.zzb));
                    zzaic zzaicVar5 = this.zzc;
                    arrayList.add(Arrays.copyOf(zzaicVar5.zza, zzaicVar5.zzb));
                    zzaic zzaicVar6 = this.zzb;
                    zzaaq zzaaqVarZzd = zzaar.zzd(zzaicVar6.zza, 4, zzaicVar6.zzb);
                    zzaic zzaicVar7 = this.zzc;
                    zzaap zzaapVarZzc = zzaar.zzc(zzaicVar7.zza, 4, zzaicVar7.zzb);
                    i11 = i13;
                    String strZza = zzdn.zza(zzaaqVarZzd.zza, zzaaqVarZzd.zzb, zzaaqVarZzd.zzc);
                    zzabb zzabbVar = this.zzh;
                    zzad zzadVar = new zzad();
                    i10 = iZzd;
                    zzadVar.zzH(this.zzg);
                    zzadVar.zzS("video/avc");
                    zzadVar.zzx(strZza);
                    zzadVar.zzX(zzaaqVarZzd.zze);
                    zzadVar.zzF(zzaaqVarZzd.zzf);
                    zzadVar.zzP(zzaaqVarZzd.zzg);
                    zzadVar.zzI(arrayList);
                    zzabbVar.zzk(zzadVar.zzY());
                    this.zzj = true;
                    this.zzi.zzb(zzaaqVarZzd);
                    this.zzi.zza(zzaapVarZzc);
                    this.zzb.zzb();
                } else {
                    i10 = iZzd;
                    i11 = i13;
                }
                zzaicVar = this.zzc;
                zzaicVar.zzb();
            }
            if (this.zzd.zzd(i17)) {
                zzaic zzaicVar8 = this.zzd;
                this.zzm.zzD(this.zzd.zza, zzaar.zzb(zzaicVar8.zza, zzaicVar8.zzb));
                this.zzm.zzF(4);
                this.zza.zza(j11, this.zzm);
            }
            if (this.zzi.zze(j10, i16, this.zzj, this.zzl)) {
                this.zzl = false;
            }
            long j12 = this.zzk;
            if (!this.zzj) {
                this.zzb.zzc(i14);
                this.zzc.zzc(i14);
            }
            this.zzd.zzc(i14);
            this.zzi.zzd(j10, i14, j12);
            iZzc = i11;
            iZzd = i10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zzg = zzaizVar.zzb();
        zzabb zzabbVarZzv = zzzxVar.zzv(zzaizVar.zza(), 2);
        this.zzh = zzabbVarZzv;
        this.zzi = new zzahv(zzabbVarZzv, false, false);
        this.zza.zzb(zzzxVar, zzaizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.zzk = j10;
        }
        this.zzl |= (i10 & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        this.zze = 0L;
        this.zzl = false;
        this.zzk = -9223372036854775807L;
        zzaar.zze(this.zzf);
        this.zzb.zzb();
        this.zzc.zzb();
        this.zzd.zzb();
        zzahv zzahvVar = this.zzi;
        if (zzahvVar != null) {
            zzahvVar.zzc();
        }
    }
}
