package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes2.dex */
final class zzcw extends zzdu {
    final /* synthetic */ long zza;
    final /* synthetic */ zzef zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(zzef zzefVar, long j10) {
        super(zzefVar, true);
        this.zzb = zzefVar;
        this.zza = j10;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final void zza() {
        zzcc zzccVar = this.zzb.zzj;
        l.h(zzccVar);
        zzccVar.setSessionTimeoutDuration(this.zza);
    }
}
