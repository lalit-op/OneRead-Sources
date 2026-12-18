package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbbh {
    private final Map zza = new HashMap();
    private final zzbbj zzb;

    public zzbbh(zzbbj zzbbjVar) {
        this.zzb = zzbbjVar;
    }

    public final zzbbj zza() {
        return this.zzb;
    }

    public final void zzb(String str, zzbbg zzbbgVar) {
        this.zza.put(str, zzbbgVar);
    }

    public final void zzc(String str, String str2, long j10) {
        zzbbj zzbbjVar = this.zzb;
        zzbbg zzbbgVar = (zzbbg) this.zza.get(str2);
        String[] strArr = {str};
        if (zzbbgVar != null) {
            zzbbjVar.zze(zzbbgVar, j10, strArr);
        }
        this.zza.put(str, new zzbbg(j10, null, null));
    }
}
