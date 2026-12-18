package com.google.android.gms.internal.consent_sdk;

import cd.b;
import cd.e;
import cd.f;
import cd.g;

/* JADX INFO: loaded from: classes2.dex */
final class zzax implements g, f {
    private final g zza;
    private final f zzb;

    public /* synthetic */ zzax(g gVar, f fVar, zzav zzavVar) {
        this.zza = gVar;
        this.zzb = fVar;
    }

    @Override // cd.f
    public final void onConsentFormLoadFailure(e eVar) {
        this.zzb.onConsentFormLoadFailure(eVar);
    }

    @Override // cd.g
    public final void onConsentFormLoadSuccess(b bVar) {
        this.zza.onConsentFormLoadSuccess(bVar);
    }
}
