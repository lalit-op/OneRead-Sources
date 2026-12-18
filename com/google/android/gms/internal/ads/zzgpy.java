package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgpy {
    static final zzgpy zza = new zzgpy(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzgpy zzd;
    private final Map zze;

    public zzgpy() {
        this.zze = new HashMap();
    }

    public zzgpy(boolean z10) {
        this.zze = Collections.emptyMap();
    }

    public static zzgpy zza() {
        return zza;
    }

    public static zzgpy zzb() {
        zzgpy zzgpyVar = zzd;
        if (zzgpyVar != null) {
            return zzgpyVar;
        }
        synchronized (zzgpy.class) {
            zzgpy zzgpyVar2 = zzd;
            if (zzgpyVar2 != null) {
                return zzgpyVar2;
            }
            zzgpy zzgpyVarZzb = zzgqg.zzb(zzgpy.class);
            zzd = zzgpyVarZzb;
            return zzgpyVarZzb;
        }
    }

    public final zzgqk zzc(zzgrw zzgrwVar, int i10) {
        return (zzgqk) this.zze.get(new zzgpx(zzgrwVar, i10));
    }
}
