package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import wb.a5;

/* JADX INFO: loaded from: classes2.dex */
final class zzdw extends zzch {
    private final a5 zza;

    public zzdw(a5 a5Var) {
        this.zza = a5Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int zzd() {
        return System.identityHashCode(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void zze(String str, String str2, Bundle bundle, long j10) {
        this.zza.a(str, str2, bundle, j10);
    }
}
