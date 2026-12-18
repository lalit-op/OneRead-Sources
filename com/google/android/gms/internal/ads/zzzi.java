package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzi implements zzaax {
    public final int zza;
    public final int[] zzb;
    public final long[] zzc;
    public final long[] zzd;
    public final long[] zze;
    private final long zzf;

    public zzzi(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.zzb = iArr;
        this.zzc = jArr;
        this.zzd = jArr2;
        this.zze = jArr3;
        int length = iArr.length;
        this.zza = length;
        if (length <= 0) {
            this.zzf = 0L;
        } else {
            int i10 = length - 1;
            this.zzf = jArr2[i10] + jArr3[i10];
        }
    }

    public final String toString() {
        int i10 = this.zza;
        String string = Arrays.toString(this.zzb);
        String string2 = Arrays.toString(this.zzc);
        String string3 = Arrays.toString(this.zze);
        String string4 = Arrays.toString(this.zzd);
        StringBuilder sb2 = new StringBuilder("ChunkIndex(length=");
        sb2.append(i10);
        sb2.append(", sizes=");
        sb2.append(string);
        sb2.append(", offsets=");
        sb2.append(string2);
        sb2.append(", timeUs=");
        sb2.append(string3);
        sb2.append(", durationsUs=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, string4, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        int iZzd = zzew.zzd(this.zze, j10, true, true);
        zzaay zzaayVar = new zzaay(this.zze[iZzd], this.zzc[iZzd]);
        if (zzaayVar.zzb >= j10 || iZzd == this.zza - 1) {
            return new zzaav(zzaayVar, zzaayVar);
        }
        int i10 = iZzd + 1;
        return new zzaav(zzaayVar, new zzaay(this.zze[i10], this.zzc[i10]));
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
