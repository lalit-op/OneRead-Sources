package com.google.android.gms.internal.ads;

import android.view.View;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzegn implements va.f {

    @GuardedBy("this")
    private va.f zza;

    @Override // va.f
    public final synchronized void zza(View view) {
        va.f fVar = this.zza;
        if (fVar != null) {
            fVar.zza(view);
        }
    }

    @Override // va.f
    public final synchronized void zzb() {
        va.f fVar = this.zza;
        if (fVar != null) {
            fVar.zzb();
        }
    }

    @Override // va.f
    public final synchronized void zzc() {
        va.f fVar = this.zza;
        if (fVar != null) {
            fVar.zzc();
        }
    }

    public final synchronized void zzd(va.f fVar) {
        this.zza = fVar;
    }
}
