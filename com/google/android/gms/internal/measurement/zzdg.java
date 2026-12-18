package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.l;
import sb.b;

/* JADX INFO: loaded from: classes2.dex */
final class zzdg extends zzdu {
    final /* synthetic */ String zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ zzef zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdg(zzef zzefVar, boolean z10, int i10, String str, Object obj, Object obj2, Object obj3) {
        super(zzefVar, false);
        this.zzc = zzefVar;
        this.zza = str;
        this.zzb = obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final void zza() {
        zzcc zzccVar = this.zzc.zzj;
        l.h(zzccVar);
        zzccVar.logHealthData(5, this.zza, new b(this.zzb), new b(null), new b(null));
    }
}
