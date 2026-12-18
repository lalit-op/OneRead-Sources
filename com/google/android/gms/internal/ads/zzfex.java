package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfex extends zzgqm implements zzgrx {
    private static final zzfex zzb;
    private zzgqv zzd = zzgqm.zzaM();

    static {
        zzfex zzfexVar = new zzfex();
        zzb = zzfexVar;
        zzgqm.zzaT(zzfex.class, zzfexVar);
    }

    private zzfex() {
    }

    public static zzfeu zzc() {
        return (zzfeu) zzb.zzaA();
    }

    public static /* synthetic */ void zzf(zzfex zzfexVar, zzfew zzfewVar) {
        zzfewVar.getClass();
        zzgqv zzgqvVar = zzfexVar.zzd;
        if (!zzgqvVar.zzc()) {
            zzfexVar.zzd = zzgqm.zzaN(zzgqvVar);
        }
        zzfexVar.zzd.add(zzfewVar);
    }

    public final int zza() {
        return this.zzd.size();
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzfew.class});
        }
        if (i11 == 3) {
            return new zzfex();
        }
        zzfet zzfetVar = null;
        if (i11 == 4) {
            return new zzfeu(zzfetVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
