package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.initialization.AdapterStatus$State;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjt {
    private final AdapterStatus$State zza;
    private final String zzb;
    private final int zzc;

    public zzbjt(AdapterStatus$State adapterStatus$State, String str, int i10) {
        this.zza = adapterStatus$State;
        this.zzb = str;
        this.zzc = i10;
    }

    public final String getDescription() {
        return this.zzb;
    }

    public final AdapterStatus$State getInitializationState() {
        return this.zza;
    }

    public final int getLatency() {
        return this.zzc;
    }
}
