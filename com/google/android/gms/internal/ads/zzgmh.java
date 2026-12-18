package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzgmh extends zzgqm implements zzgrx {
    private static final zzgmh zzb;
    private String zzd = "";
    private zzgqv zze = zzgqm.zzaM();

    static {
        zzgmh zzgmhVar = new zzgmh();
        zzb = zzgmhVar;
        zzgqm.zzaT(zzgmh.class, zzgmhVar);
    }

    private zzgmh() {
    }

    public static zzgmh zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", zzglg.class});
        }
        if (i11 == 3) {
            return new zzgmh();
        }
        zzgmf zzgmfVar = null;
        if (i11 == 4) {
            return new zzgmg(zzgmfVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final List zzd() {
        return this.zze;
    }
}
