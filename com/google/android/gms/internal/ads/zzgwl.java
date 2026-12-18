package com.google.android.gms.internal.ads;

import a.j;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwl extends zzgwq {
    final String zza;

    public zzgwl(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgwq
    public final void zza(String str) {
        String str2 = this.zza;
        StringBuilder sb2 = new StringBuilder(j.f(str, j.f(str2, 1)));
        sb2.append(str2);
        sb2.append(":");
        sb2.append(str);
        Log.d("isoparser", sb2.toString());
    }
}
