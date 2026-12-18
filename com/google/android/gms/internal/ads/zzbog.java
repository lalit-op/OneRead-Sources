package com.google.android.gms.internal.ads;

import ab.o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbog extends zzbnn {
    private final o zza;

    public zzbog(o oVar) {
        this.zza = oVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbno
    public final sb.a zze() {
        return new sb.b(this.zza.getView());
    }

    @Override // com.google.android.gms.internal.ads.zzbno
    public final boolean zzf() {
        return this.zza.a();
    }
}
