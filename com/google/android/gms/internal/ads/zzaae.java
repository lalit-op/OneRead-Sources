package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaae {
    public static zzbq zza(zzzv zzzvVar, boolean z10) throws Throwable {
        zzbq zzbqVarZza = new zzaal().zza(zzzvVar, z10 ? null : zzado.zza);
        if (zzbqVarZza == null || zzbqVarZza.zza() == 0) {
            return null;
        }
        return zzbqVarZza;
    }

    public static zzaag zzb(zzen zzenVar) {
        zzenVar.zzG(1);
        int iZzm = zzenVar.zzm();
        long jZzc = zzenVar.zzc();
        long j10 = iZzm;
        int i10 = iZzm / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jZzr = zzenVar.zzr();
            if (jZzr == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jZzr;
            jArrCopyOf2[i11] = zzenVar.zzr();
            zzenVar.zzG(2);
        }
        zzenVar.zzG((int) ((jZzc + j10) - ((long) zzenVar.zzc())));
        return new zzaag(jArrCopyOf, jArrCopyOf2);
    }
}
