package com.google.android.gms.internal.ads;

import wa.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzatt extends t0 {
    private final pa.d zza;

    public zzatt(pa.d dVar) {
        this.zza = dVar;
    }

    public final pa.d zzb() {
        return this.zza;
    }

    @Override // wa.u0
    public final void zzc(String str, String str2) {
        this.zza.onAppEvent(str, str2);
    }
}
