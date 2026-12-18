package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgcu {
    private final Class zza;
    private final Map zzb;
    private final Class zzc;

    @SafeVarargs
    public zzgcu(Class cls, zzgds... zzgdsVarArr) {
        this.zza = cls;
        HashMap map = new HashMap();
        for (int i10 = 0; i10 <= 0; i10++) {
            zzgds zzgdsVar = zzgdsVarArr[i10];
            if (map.containsKey(zzgdsVar.zzb())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive ".concat(String.valueOf(zzgdsVar.zzb().getCanonicalName())));
            }
            map.put(zzgdsVar.zzb(), zzgdsVar);
        }
        this.zzc = zzgdsVarArr[0].zzb();
        this.zzb = Collections.unmodifiableMap(map);
    }

    public zzgct zza() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }

    public abstract zzgkx zzb();

    public abstract zzgrw zzc(zzgpe zzgpeVar);

    public abstract String zzd();

    public abstract void zze(zzgrw zzgrwVar);

    public int zzf() {
        return 1;
    }

    public final Class zzi() {
        return this.zzc;
    }

    public final Class zzj() {
        return this.zza;
    }

    public final Object zzk(zzgrw zzgrwVar, Class cls) {
        zzgds zzgdsVar = (zzgds) this.zzb.get(cls);
        if (zzgdsVar != null) {
            return zzgdsVar.zza(zzgrwVar);
        }
        throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.i("Requested primitive class ", cls.getCanonicalName(), " not supported."));
    }

    public final Set zzl() {
        return this.zzb.keySet();
    }
}
