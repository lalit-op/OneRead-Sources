package com.google.android.gms.internal.appset;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import hb.b;
import hb.e;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
final class zzo extends zze {
    final /* synthetic */ h zza;

    public zzo(zzp zzpVar, h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.appset.zzf
    public final void zzb(Status status, e eVar) {
        b bVar = eVar != null ? new b(eVar.f12233a, eVar.f12234b) : null;
        h hVar = this.zza;
        if (status.f7228b <= 0) {
            hVar.b(bVar);
        } else {
            hVar.a(new ApiException(status));
        }
    }
}
