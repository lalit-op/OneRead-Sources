package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import t2.f;
import wb.z4;

/* JADX INFO: loaded from: classes2.dex */
final class zzdv extends zzch {
    private final z4 zza;

    public zzdv(z4 z4Var) {
        this.zza = z4Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int zzd() {
        return System.identityHashCode(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void zze(String str, String str2, Bundle bundle, long j10) {
        ((f) this.zza).c(str, str2, bundle, j10);
    }
}
