package com.google.android.gms.internal.ads;

import android.os.Bundle;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeof implements zzepm {
    private final String zza;
    private final String zzb;

    public zzeof(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final void zzh(Object obj) {
        ((Bundle) obj).putString("request_id", ((Boolean) u.d.f17802c.zzb(zzbar.zzgy)).booleanValue() ? this.zzb : this.zza);
    }
}
