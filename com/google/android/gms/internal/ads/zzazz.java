package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazz extends zzgqm implements zzgrx {
    private static final zzazz zzb;
    private int zzd;
    private boolean zze;
    private int zzf;

    static {
        zzazz zzazzVar = new zzazz();
        zzb = zzazzVar;
        zzgqm.zzaT(zzazz.class, zzazzVar);
    }

    private zzazz() {
    }

    public static zzazy zza() {
        return (zzazy) zzb.zzaA();
    }

    public static /* synthetic */ void zzd(zzazz zzazzVar, boolean z10) {
        zzazzVar.zzd |= 1;
        zzazzVar.zze = z10;
    }

    public static /* synthetic */ void zze(zzazz zzazzVar, int i10) {
        zzazzVar.zzd |= 2;
        zzazzVar.zzf = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzazz();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzazy(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zzf() {
        return this.zze;
    }
}
