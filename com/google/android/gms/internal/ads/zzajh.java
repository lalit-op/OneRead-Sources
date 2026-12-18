package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Pair;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajh implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzajd
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzajh()};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private zzzx zzb;
    private zzabb zzc;
    private zzajf zzf;
    private int zzd = 0;
    private long zze = -1;
    private int zzg = -1;
    private long zzh = -1;

    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu, EOFException, InterruptedIOException {
        int iZzn;
        zzajf zzajgVar;
        zzdl.zzb(this.zzc);
        int i10 = zzew.zza;
        int i11 = this.zzd;
        if (i11 == 0) {
            zzdl.zzf(zzzvVar.zzf() == 0);
            int i12 = this.zzg;
            if (i12 != -1) {
                ((zzzk) zzzvVar).zzo(i12, false);
                this.zzd = 4;
            } else {
                if (!zzajk.zzc(zzzvVar)) {
                    throw zzbu.zza("Unsupported or unrecognized wav file type.", null);
                }
                ((zzzk) zzzvVar).zzo((int) (zzzvVar.zze() - zzzvVar.zzf()), false);
                this.zzd = 1;
            }
            return 0;
        }
        long jZzp = -1;
        if (i11 == 1) {
            zzen zzenVar = new zzen(8);
            zzajj zzajjVarZza = zzajj.zza(zzzvVar, zzenVar);
            if (zzajjVarZza.zza != 1685272116) {
                zzzvVar.zzj();
            } else {
                zzzk zzzkVar = (zzzk) zzzvVar;
                zzzkVar.zzl(8, false);
                zzenVar.zzF(0);
                zzzkVar.zzm(zzenVar.zzH(), 0, 8, false);
                jZzp = zzenVar.zzp();
                zzzkVar.zzo(((int) zzajjVarZza.zzb) + 8, false);
            }
            this.zze = jZzp;
            this.zzd = 2;
            return 0;
        }
        if (i11 == 2) {
            zzaji zzajiVarZzb = zzajk.zzb(zzzvVar);
            int i13 = zzajiVarZzb.zza;
            if (i13 == 17) {
                zzajgVar = new zzaje(this.zzb, this.zzc, zzajiVarZzb);
            } else if (i13 == 6) {
                zzajgVar = new zzajg(this.zzb, this.zzc, zzajiVarZzb, "audio/g711-alaw", -1);
            } else if (i13 == 7) {
                zzajgVar = new zzajg(this.zzb, this.zzc, zzajiVarZzb, "audio/g711-mlaw", -1);
            } else {
                int i14 = zzajiVarZzb.zze;
                if (i13 == 1) {
                    iZzn = zzew.zzn(i14);
                } else {
                    if (i13 != 3) {
                        if (i13 == 65534) {
                            iZzn = zzew.zzn(i14);
                        }
                    } else if (i14 == 32) {
                        iZzn = 4;
                    }
                    iZzn = 0;
                }
                if (iZzn == 0) {
                    throw zzbu.zzc("Unsupported WAV format type: " + i13);
                }
                zzajgVar = new zzajg(this.zzb, this.zzc, zzajiVarZzb, "audio/raw", iZzn);
            }
            this.zzf = zzajgVar;
            this.zzd = 3;
            return 0;
        }
        if (i11 != 3) {
            zzdl.zzf(this.zzh != -1);
            long jZzf = this.zzh - zzzvVar.zzf();
            zzajf zzajfVar = this.zzf;
            zzajfVar.getClass();
            return zzajfVar.zzc(zzzvVar, jZzf) ? -1 : 0;
        }
        Pair pairZza = zzajk.zza(zzzvVar);
        this.zzg = ((Long) pairZza.first).intValue();
        long jLongValue = ((Long) pairZza.second).longValue();
        long j10 = this.zze;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        long j11 = ((long) this.zzg) + jLongValue;
        this.zzh = j11;
        long jZzd = zzzvVar.zzd();
        if (jZzd != -1 && j11 > jZzd) {
            zzee.zze("WavExtractor", "Data exceeds input length: " + j11 + ", " + jZzd);
            this.zzh = jZzd;
            j11 = jZzd;
        }
        zzajf zzajfVar2 = this.zzf;
        zzajfVar2.getClass();
        zzajfVar2.zza(this.zzg, j11);
        this.zzd = 4;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzb = zzzxVar;
        this.zzc = zzzxVar.zzv(0, 1);
        zzzxVar.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzd = j10 == 0 ? 0 : 4;
        zzajf zzajfVar = this.zzf;
        if (zzajfVar != null) {
            zzajfVar.zzb(j11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        return zzajk.zzc(zzzvVar);
    }
}
