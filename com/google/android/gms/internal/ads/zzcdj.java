package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzcdj implements zzfg {
    private final zzfg zza;
    private final long zzb;
    private final zzfg zzc;
    private long zzd;
    private Uri zze;

    public zzcdj(zzfg zzfgVar, int i10, zzfg zzfgVar2) {
        this.zza = zzfgVar;
        this.zzb = i10;
        this.zzc = zzfgVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) {
        int i12;
        long j10 = this.zzd;
        long j11 = this.zzb;
        if (j10 < j11) {
            int iZza = this.zza.zza(bArr, i10, (int) Math.min(i11, j11 - j10));
            long j12 = this.zzd + ((long) iZza);
            this.zzd = j12;
            i12 = iZza;
            j10 = j12;
        } else {
            i12 = 0;
        }
        if (j10 < this.zzb) {
            return i12;
        }
        int iZza2 = this.zzc.zza(bArr, i10 + i12, i11 - i12);
        int i13 = i12 + iZza2;
        this.zzd += (long) iZza2;
        return i13;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) {
        zzfl zzflVar2;
        this.zze = zzflVar.zza;
        long j10 = zzflVar.zzf;
        long j11 = this.zzb;
        zzfl zzflVar3 = null;
        if (j10 >= j11) {
            zzflVar2 = null;
        } else {
            long j12 = zzflVar.zzg;
            long jMin = j11 - j10;
            if (j12 != -1) {
                jMin = Math.min(j12, jMin);
            }
            zzflVar2 = new zzfl(zzflVar.zza, null, j10, j10, jMin, null, 0);
        }
        long j13 = zzflVar.zzg;
        if (j13 == -1 || zzflVar.zzf + j13 > this.zzb) {
            long jMax = Math.max(this.zzb, zzflVar.zzf);
            long j14 = zzflVar.zzg;
            zzflVar3 = new zzfl(zzflVar.zza, null, jMax, jMax, j14 != -1 ? Math.min(j14, (zzflVar.zzf + j14) - this.zzb) : -1L, null, 0);
        }
        long jZzb = zzflVar2 != null ? this.zza.zzb(zzflVar2) : 0L;
        long jZzb2 = zzflVar3 != null ? this.zzc.zzb(zzflVar3) : 0L;
        this.zzd = zzflVar.zzf;
        if (jZzb == -1 || jZzb2 == -1) {
            return -1L;
        }
        return jZzb + jZzb2;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() {
        this.zza.zzd();
        this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Map zze() {
        return zzfqn.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzf(zzgi zzgiVar) {
    }
}
