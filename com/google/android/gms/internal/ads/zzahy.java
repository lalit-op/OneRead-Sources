package com.google.android.gms.internal.ads;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahy implements zzahn {
    private final zzaio zza;
    private String zzb;
    private zzabb zzc;
    private zzahx zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzaic zzg = new zzaic(32, 128);
    private final zzaic zzh = new zzaic(33, 128);
    private final zzaic zzi = new zzaic(34, 128);
    private final zzaic zzj = new zzaic(39, 128);
    private final zzaic zzk = new zzaic(40, 128);
    private long zzm = -9223372036854775807L;
    private final zzen zzn = new zzen();

    public zzahy(zzaio zzaioVar) {
        this.zza = zzaioVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i10, int i11) {
        this.zzd.zzb(bArr, i10, i11);
        if (!this.zze) {
            this.zzg.zza(bArr, i10, i11);
            this.zzh.zza(bArr, i10, i11);
            this.zzi.zza(bArr, i10, i11);
        }
        this.zzj.zza(bArr, i10, i11);
        this.zzk.zza(bArr, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0329  */
    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        int i10;
        long j10;
        long j11;
        int i11;
        zzdl.zzb(this.zzc);
        int i12 = zzew.zza;
        while (zzenVar.zza() > 0) {
            int iZzc = zzenVar.zzc();
            int iZzd = zzenVar.zzd();
            byte[] bArrZzH = zzenVar.zzH();
            this.zzl += (long) zzenVar.zza();
            this.zzc.zzq(zzenVar, zzenVar.zza());
            while (iZzc < iZzd) {
                int iZza = zzaar.zza(bArrZzH, iZzc, iZzd, this.zzf);
                if (iZza == iZzd) {
                    zzf(bArrZzH, iZzc, iZzd);
                    return;
                }
                int i13 = iZza + 3;
                int i14 = bArrZzH[i13] & 126;
                int i15 = iZza - iZzc;
                if (i15 > 0) {
                    zzf(bArrZzH, iZzc, iZza);
                }
                int i16 = iZzd - iZza;
                long j12 = this.zzl - ((long) i16);
                int i17 = i15 < 0 ? -i15 : 0;
                long j13 = this.zzm;
                this.zzd.zza(j12, i16, this.zze);
                if (this.zze) {
                    i10 = i14;
                    j10 = j13;
                } else {
                    this.zzg.zzd(i17);
                    this.zzh.zzd(i17);
                    this.zzi.zzd(i17);
                    zzaic zzaicVar = this.zzg;
                    if (zzaicVar.zze()) {
                        zzaic zzaicVar2 = this.zzh;
                        if (zzaicVar2.zze()) {
                            zzaic zzaicVar3 = this.zzi;
                            if (zzaicVar3.zze()) {
                                zzabb zzabbVar = this.zzc;
                                String str = this.zzb;
                                int i18 = zzaicVar.zzb;
                                byte[] bArr = new byte[zzaicVar2.zzb + i18 + zzaicVar3.zzb];
                                System.arraycopy(zzaicVar.zza, 0, bArr, 0, i18);
                                System.arraycopy(zzaicVar2.zza, 0, bArr, zzaicVar.zzb, zzaicVar2.zzb);
                                System.arraycopy(zzaicVar3.zza, 0, bArr, zzaicVar.zzb + zzaicVar2.zzb, zzaicVar3.zzb);
                                zzaat zzaatVar = new zzaat(zzaicVar2.zza, 0, zzaicVar2.zzb);
                                zzaatVar.zze(44);
                                int iZza2 = zzaatVar.zza(3);
                                zzaatVar.zzd();
                                int iZza3 = zzaatVar.zza(2);
                                boolean zZzf = zzaatVar.zzf();
                                int iZza4 = zzaatVar.zza(5);
                                int i19 = 0;
                                for (int i20 = 0; i20 < 32; i20++) {
                                    if (zzaatVar.zzf()) {
                                        i19 |= 1 << i20;
                                    }
                                }
                                int[] iArr = new int[6];
                                for (int i21 = 0; i21 < 6; i21++) {
                                    iArr[i21] = zzaatVar.zza(8);
                                }
                                int iZza5 = zzaatVar.zza(8);
                                int i22 = 0;
                                for (int i23 = 0; i23 < iZza2; i23++) {
                                    if (zzaatVar.zzf()) {
                                        i22 += 89;
                                    }
                                    if (zzaatVar.zzf()) {
                                        i22 += 8;
                                    }
                                }
                                zzaatVar.zze(i22);
                                if (iZza2 > 0) {
                                    int i24 = 8 - iZza2;
                                    zzaatVar.zze(i24 + i24);
                                }
                                zzaatVar.zzc();
                                int iZzc2 = zzaatVar.zzc();
                                if (iZzc2 == 3) {
                                    zzaatVar.zzd();
                                    iZzc2 = 3;
                                }
                                int iZzc3 = zzaatVar.zzc();
                                int iZzc4 = zzaatVar.zzc();
                                if (zzaatVar.zzf()) {
                                    int iZzc5 = zzaatVar.zzc();
                                    int iZzc6 = zzaatVar.zzc();
                                    int iZzc7 = zzaatVar.zzc();
                                    int iZzc8 = zzaatVar.zzc();
                                    if (iZzc2 == 1) {
                                        i11 = 2;
                                    } else if (iZzc2 == 2) {
                                        iZzc2 = 2;
                                        i11 = 2;
                                    } else {
                                        i11 = 1;
                                    }
                                    iZzc3 -= (iZzc5 + iZzc6) * i11;
                                    iZzc4 -= (iZzc7 + iZzc8) * (iZzc2 == 1 ? 2 : 1);
                                }
                                zzaatVar.zzc();
                                zzaatVar.zzc();
                                int iZzc9 = zzaatVar.zzc();
                                int i25 = true != zzaatVar.zzf() ? iZza2 : 0;
                                while (true) {
                                    zzaatVar.zzc();
                                    zzaatVar.zzc();
                                    zzaatVar.zzc();
                                    if (i25 > iZza2) {
                                        break;
                                    } else {
                                        i25++;
                                    }
                                }
                                zzaatVar.zzc();
                                zzaatVar.zzc();
                                zzaatVar.zzc();
                                if (zzaatVar.zzf() && zzaatVar.zzf()) {
                                    int i26 = 0;
                                    for (int i27 = 4; i26 < i27; i27 = 4) {
                                        int i28 = 0;
                                        int i29 = 6;
                                        while (i28 < i29) {
                                            if (zzaatVar.zzf()) {
                                                int iMin = Math.min(64, 1 << ((i26 + i26) + 4));
                                                if (i26 > 1) {
                                                    zzaatVar.zzb();
                                                }
                                                for (int i30 = 0; i30 < iMin; i30++) {
                                                    zzaatVar.zzb();
                                                }
                                            } else {
                                                zzaatVar.zzc();
                                            }
                                            i28 += i26 == 3 ? 3 : 1;
                                            i29 = 6;
                                            i14 = i14;
                                            j13 = j13;
                                        }
                                        i26++;
                                    }
                                }
                                i10 = i14;
                                j10 = j13;
                                zzaatVar.zze(2);
                                if (zzaatVar.zzf()) {
                                    zzaatVar.zze(8);
                                    zzaatVar.zzc();
                                    zzaatVar.zzc();
                                    zzaatVar.zzd();
                                }
                                int i31 = 0;
                                boolean zZzf2 = false;
                                int i32 = 0;
                                for (int iZzc10 = zzaatVar.zzc(); i31 < iZzc10; iZzc10 = iZzc10) {
                                    if (i31 != 0) {
                                        zZzf2 = zzaatVar.zzf();
                                    }
                                    if (zZzf2) {
                                        zzaatVar.zzd();
                                        zzaatVar.zzc();
                                        for (int i33 = 0; i33 <= i32; i33++) {
                                            if (zzaatVar.zzf()) {
                                                zzaatVar.zzd();
                                            }
                                        }
                                    } else {
                                        int iZzc11 = zzaatVar.zzc();
                                        int iZzc12 = zzaatVar.zzc();
                                        int i34 = iZzc11 + iZzc12;
                                        for (int i35 = 0; i35 < iZzc11; i35++) {
                                            zzaatVar.zzc();
                                            zzaatVar.zzd();
                                        }
                                        for (int i36 = 0; i36 < iZzc12; i36++) {
                                            zzaatVar.zzc();
                                            zzaatVar.zzd();
                                        }
                                        i32 = i34;
                                    }
                                    i31++;
                                }
                                if (zzaatVar.zzf()) {
                                    for (int i37 = 0; i37 < zzaatVar.zzc(); i37++) {
                                        zzaatVar.zze(iZzc9 + 5);
                                    }
                                }
                                zzaatVar.zze(2);
                                float f10 = 1.0f;
                                if (zzaatVar.zzf()) {
                                    if (zzaatVar.zzf()) {
                                        int iZza6 = zzaatVar.zza(8);
                                        if (iZza6 == 255) {
                                            int iZza7 = zzaatVar.zza(16);
                                            int iZza8 = zzaatVar.zza(16);
                                            if (iZza7 != 0 && iZza8 != 0) {
                                                f10 = iZza7 / iZza8;
                                            }
                                        } else if (iZza6 < 17) {
                                            f10 = zzaar.zzb[iZza6];
                                        } else {
                                            zzee.zze("H265Reader", "Unexpected aspect_ratio_idc value: " + iZza6);
                                        }
                                    }
                                    if (zzaatVar.zzf()) {
                                        zzaatVar.zzd();
                                    }
                                    if (zzaatVar.zzf()) {
                                        zzaatVar.zze(4);
                                        if (zzaatVar.zzf()) {
                                            zzaatVar.zze(24);
                                        }
                                    }
                                    if (zzaatVar.zzf()) {
                                        zzaatVar.zzc();
                                        zzaatVar.zzc();
                                    }
                                    zzaatVar.zzd();
                                    if (zzaatVar.zzf()) {
                                        iZzc4 += iZzc4;
                                    }
                                }
                                String strZzb = zzdn.zzb(iZza3, zZzf, iZza4, i19, iArr, iZza5);
                                zzad zzadVar = new zzad();
                                zzadVar.zzH(str);
                                zzadVar.zzS("video/hevc");
                                zzadVar.zzx(strZzb);
                                zzadVar.zzX(iZzc3);
                                zzadVar.zzF(iZzc4);
                                zzadVar.zzP(f10);
                                zzadVar.zzI(Collections.singletonList(bArr));
                                zzabbVar.zzk(zzadVar.zzY());
                                this.zze = true;
                            } else {
                                i10 = i14;
                                j10 = j13;
                            }
                        } else {
                            i10 = i14;
                            j10 = j13;
                        }
                    } else {
                        i10 = i14;
                        j10 = j13;
                    }
                }
                if (this.zzj.zzd(i17)) {
                    zzaic zzaicVar4 = this.zzj;
                    this.zzn.zzD(this.zzj.zza, zzaar.zzb(zzaicVar4.zza, zzaicVar4.zzb));
                    this.zzn.zzG(5);
                    j11 = j10;
                    this.zza.zza(j11, this.zzn);
                } else {
                    j11 = j10;
                }
                if (this.zzk.zzd(i17)) {
                    zzaic zzaicVar5 = this.zzk;
                    this.zzn.zzD(this.zzk.zza, zzaar.zzb(zzaicVar5.zza, zzaicVar5.zzb));
                    this.zzn.zzG(5);
                    this.zza.zza(j11, this.zzn);
                }
                int i38 = i10 >> 1;
                this.zzd.zzd(j12, i16, i38, this.zzm, this.zze);
                if (!this.zze) {
                    this.zzg.zzc(i38);
                    this.zzh.zzc(i38);
                    this.zzi.zzc(i38);
                }
                this.zzj.zzc(i38);
                this.zzk.zzc(i38);
                iZzc = i13;
                iZzd = iZzd;
                bArrZzH = bArrZzH;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zzb = zzaizVar.zzb();
        zzabb zzabbVarZzv = zzzxVar.zzv(zzaizVar.zza(), 2);
        this.zzc = zzabbVarZzv;
        this.zzd = new zzahx(zzabbVarZzv);
        this.zza.zzb(zzzxVar, zzaizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.zzm = j10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        this.zzl = 0L;
        this.zzm = -9223372036854775807L;
        zzaar.zze(this.zzf);
        this.zzg.zzb();
        this.zzh.zzb();
        this.zzi.zzb();
        this.zzj.zzb();
        this.zzk.zzb();
        zzahx zzahxVar = this.zzd;
        if (zzahxVar != null) {
            zzahxVar.zzc();
        }
    }
}
