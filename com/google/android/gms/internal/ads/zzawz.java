package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzawz extends zzgqm implements zzgrx {
    private static final zzawz zzb;
    private zzgqv zzd = zzgqm.zzaM();

    static {
        zzawz zzawzVar = new zzawz();
        zzb = zzawzVar;
        zzgqm.zzaT(zzawz.class, zzawzVar);
    }

    private zzawz() {
    }

    public static zzawt zza() {
        return (zzawt) zzb.zzaA();
    }

    public static /* synthetic */ void zzd(zzawz zzawzVar, zzaws zzawsVar) {
        zzawsVar.getClass();
        zzgqv zzgqvVar = zzawzVar.zzd;
        if (!zzgqvVar.zzc()) {
            zzawzVar.zzd = zzgqm.zzaN(zzgqvVar);
        }
        zzawzVar.zzd.add(zzawsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzaws.class});
        }
        if (i11 == 3) {
            return new zzawz();
        }
        zzawl zzawlVar = null;
        if (i11 == 4) {
            return new zzawt(zzawlVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
