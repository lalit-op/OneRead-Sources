package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class zzgwt {
    final LinkedHashMap zza;

    public zzgwt(int i10) {
        this.zza = zzgwv.zzb(i10);
    }

    public final zzgwt zza(Object obj, zzgxl zzgxlVar) {
        LinkedHashMap linkedHashMap = this.zza;
        zzgxg.zza(obj, "key");
        zzgxg.zza(zzgxlVar, "provider");
        linkedHashMap.put(obj, zzgxlVar);
        return this;
    }
}
