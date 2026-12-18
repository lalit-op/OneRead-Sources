package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjd extends zzgqm implements zzgrx {
    private static final zzgjd zzb;
    private zzgld zzd;

    static {
        zzgjd zzgjdVar = new zzgjd();
        zzb = zzgjdVar;
        zzgqm.zzaT(zzgjd.class, zzgjdVar);
    }

    private zzgjd() {
    }

    public static zzgjc zza() {
        return (zzgjc) zzb.zzaA();
    }

    public static zzgjd zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzf(zzgjd zzgjdVar, zzgld zzgldVar) {
        zzgldVar.getClass();
        zzgjdVar.zzd = zzgldVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new zzgjd();
        }
        zzgjb zzgjbVar = null;
        if (i11 == 4) {
            return new zzgjc(zzgjbVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgld zze() {
        zzgld zzgldVar = this.zzd;
        return zzgldVar == null ? zzgld.zzd() : zzgldVar;
    }
}
