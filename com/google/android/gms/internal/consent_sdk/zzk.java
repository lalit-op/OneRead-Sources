package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import cd.c;
import cd.d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk implements c {
    private final zzam zza;
    private final zzv zzb;
    private final zzba zzc;

    public zzk(zzam zzamVar, zzv zzvVar, zzba zzbaVar) {
        this.zza = zzamVar;
        this.zzb = zzvVar;
        this.zzc = zzbaVar;
    }

    @Override // cd.c
    public final int getConsentStatus() {
        return this.zza.zza();
    }

    @Override // cd.c
    public final boolean isConsentFormAvailable() {
        return this.zzc.zzc();
    }

    @Override // cd.c
    public final void requestConsentInfoUpdate(Activity activity, d dVar, c.b bVar, c.a aVar) {
        this.zzb.zzc(activity, dVar, bVar, aVar);
    }

    public final void reset() {
        this.zzc.zzb(null);
        this.zza.zzd();
    }
}
