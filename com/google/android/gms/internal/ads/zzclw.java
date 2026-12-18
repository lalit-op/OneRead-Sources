package com.google.android.gms.internal.ads;

import java.util.Map;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzclw implements zzcls {
    private final z0 zza;

    public zzclw(z0 z0Var) {
        this.zza = z0Var;
    }

    @Override // com.google.android.gms.internal.ads.zzcls
    public final void zza(Map map) {
        this.zza.zzz(Boolean.parseBoolean((String) map.get("content_vertical_opted_out")));
    }
}
