package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzayu extends zzgqm implements zzgrx {
    private static final zzayu zzb;
    private int zzd;
    private int zze = 1000;
    private int zzf = 1000;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private zzayw zzo;

    static {
        zzayu zzayuVar = new zzayu();
        zzb = zzayuVar;
        zzgqm.zzaT(zzayu.class, zzayuVar);
    }

    private zzayu() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgqq zzgqqVar = zzaxr.zza;
            return zzgqm.zzaQ(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bဉ\n", new Object[]{"zzd", "zze", zzgqqVar, "zzf", zzgqqVar, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i11 == 3) {
            return new zzayu();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzayt(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
