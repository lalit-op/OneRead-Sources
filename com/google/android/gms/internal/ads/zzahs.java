package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahs implements zzahn {
    private static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final zzajc zzb;
    private final zzen zzc;
    private final boolean[] zzd;
    private final zzahq zze;
    private final zzaic zzf;
    private zzahr zzg;
    private long zzh;
    private String zzi;
    private zzabb zzj;
    private boolean zzk;
    private long zzl;

    public zzahs() {
        this(null);
    }

    public zzahs(zzajc zzajcVar) {
        this.zzb = zzajcVar;
        this.zzd = new boolean[4];
        this.zze = new zzahq(128);
        this.zzl = -9223372036854775807L;
        this.zzf = new zzaic(ShapeTypes.MATH_MULTIPLY, 128);
        this.zzc = new zzen();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        int i10;
        float f10;
        float f11;
        zzdl.zzb(this.zzg);
        zzdl.zzb(this.zzj);
        int iZzc = zzenVar.zzc();
        int iZzd = zzenVar.zzd();
        byte[] bArrZzH = zzenVar.zzH();
        this.zzh += (long) zzenVar.zza();
        this.zzj.zzq(zzenVar, zzenVar.zza());
        while (true) {
            int iZza = zzaar.zza(bArrZzH, iZzc, iZzd, this.zzd);
            if (iZza == iZzd) {
                break;
            }
            int i11 = iZza + 3;
            int i12 = zzenVar.zzH()[i11] & 255;
            int i13 = iZza - iZzc;
            if (!this.zzk) {
                if (i13 > 0) {
                    this.zze.zza(bArrZzH, iZzc, iZza);
                }
                if (this.zze.zzc(i12, i13 < 0 ? -i13 : 0)) {
                    zzabb zzabbVar = this.zzj;
                    zzahq zzahqVar = this.zze;
                    int i14 = zzahqVar.zzb;
                    String str = this.zzi;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(zzahqVar.zzc, zzahqVar.zza);
                    zzem zzemVar = new zzem(bArrCopyOf, bArrCopyOf.length);
                    zzemVar.zzm(i14);
                    zzemVar.zzm(4);
                    zzemVar.zzk();
                    zzemVar.zzl(8);
                    if (zzemVar.zzn()) {
                        zzemVar.zzl(4);
                        zzemVar.zzl(3);
                    }
                    int iZzd2 = zzemVar.zzd(4);
                    if (iZzd2 == 15) {
                        int iZzd3 = zzemVar.zzd(8);
                        int iZzd4 = zzemVar.zzd(8);
                        if (iZzd4 == 0) {
                            zzee.zze("H263Reader", "Invalid aspect ratio");
                            f11 = 1.0f;
                        } else {
                            f10 = iZzd3 / iZzd4;
                            f11 = f10;
                        }
                    } else if (iZzd2 < 7) {
                        f10 = zza[iZzd2];
                        f11 = f10;
                    } else {
                        zzee.zze("H263Reader", "Invalid aspect ratio");
                        f11 = 1.0f;
                    }
                    if (zzemVar.zzn()) {
                        zzemVar.zzl(2);
                        zzemVar.zzl(1);
                        if (zzemVar.zzn()) {
                            zzemVar.zzl(15);
                            zzemVar.zzk();
                            zzemVar.zzl(15);
                            zzemVar.zzk();
                            zzemVar.zzl(15);
                            zzemVar.zzk();
                            zzemVar.zzl(3);
                            zzemVar.zzl(11);
                            zzemVar.zzk();
                            zzemVar.zzl(15);
                            zzemVar.zzk();
                        }
                    }
                    if (zzemVar.zzd(2) != 0) {
                        zzee.zze("H263Reader", "Unhandled video object layer shape");
                    }
                    zzemVar.zzk();
                    int iZzd5 = zzemVar.zzd(16);
                    zzemVar.zzk();
                    if (zzemVar.zzn()) {
                        if (iZzd5 == 0) {
                            zzee.zze("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            int i15 = iZzd5 - 1;
                            int i16 = 0;
                            while (i15 > 0) {
                                i15 >>= 1;
                                i16++;
                            }
                            zzemVar.zzl(i16);
                        }
                    }
                    zzemVar.zzk();
                    int iZzd6 = zzemVar.zzd(13);
                    zzemVar.zzk();
                    int iZzd7 = zzemVar.zzd(13);
                    zzemVar.zzk();
                    zzemVar.zzk();
                    zzad zzadVar = new zzad();
                    zzadVar.zzH(str);
                    zzadVar.zzS("video/mp4v-es");
                    zzadVar.zzX(iZzd6);
                    zzadVar.zzF(iZzd7);
                    zzadVar.zzP(f11);
                    zzadVar.zzI(Collections.singletonList(bArrCopyOf));
                    zzabbVar.zzk(zzadVar.zzY());
                    this.zzk = true;
                }
            }
            this.zzg.zza(bArrZzH, iZzc, iZza);
            zzaic zzaicVar = this.zzf;
            if (i13 > 0) {
                zzaicVar.zza(bArrZzH, iZzc, iZza);
                i10 = 0;
            } else {
                i10 = -i13;
            }
            if (this.zzf.zzd(i10)) {
                zzaic zzaicVar2 = this.zzf;
                int iZzb = zzaar.zzb(zzaicVar2.zza, zzaicVar2.zzb);
                zzen zzenVar2 = this.zzc;
                int i17 = zzew.zza;
                zzenVar2.zzD(this.zzf.zza, iZzb);
                this.zzb.zza(this.zzl, this.zzc);
            }
            if (i12 == 178) {
                if (zzenVar.zzH()[iZza + 2] == 1) {
                    this.zzf.zzc(ShapeTypes.MATH_MULTIPLY);
                }
                i12 = ShapeTypes.MATH_MULTIPLY;
            }
            int i18 = iZzd - iZza;
            this.zzg.zzb(this.zzh - ((long) i18), i18, this.zzk);
            this.zzg.zzc(i12, this.zzl);
            iZzc = i11;
        }
        if (!this.zzk) {
            this.zze.zza(bArrZzH, iZzc, iZzd);
        }
        this.zzg.zza(bArrZzH, iZzc, iZzd);
        this.zzf.zza(bArrZzH, iZzc, iZzd);
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zzi = zzaizVar.zzb();
        zzabb zzabbVarZzv = zzzxVar.zzv(zzaizVar.zza(), 2);
        this.zzj = zzabbVarZzv;
        this.zzg = new zzahr(zzabbVarZzv);
        this.zzb.zzb(zzzxVar, zzaizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.zzl = j10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        zzaar.zze(this.zzd);
        this.zze.zzb();
        zzahr zzahrVar = this.zzg;
        if (zzahrVar != null) {
            zzahrVar.zzd();
        }
        this.zzf.zzb();
        this.zzh = 0L;
        this.zzl = -9223372036854775807L;
    }
}
