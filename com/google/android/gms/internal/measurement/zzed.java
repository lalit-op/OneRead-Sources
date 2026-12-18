package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.l;
import sb.b;

/* JADX INFO: loaded from: classes2.dex */
final class zzed extends zzdu {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzee zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzed(zzee zzeeVar, Activity activity) {
        super(zzeeVar.zza, true);
        this.zzb = zzeeVar;
        this.zza = activity;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final void zza() {
        zzcc zzccVar = this.zzb.zza.zzj;
        l.h(zzccVar);
        zzccVar.onActivityDestroyed(new b(this.zza), this.zzi);
    }
}
