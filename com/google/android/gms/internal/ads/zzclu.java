package com.google.android.gms.internal.ads;

import java.util.Map;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzclu implements zzcls {
    private final z0 zza;

    public zzclu(z0 z0Var) {
        this.zza = z0Var;
    }

    @Override // com.google.android.gms.internal.ads.zzcls
    public final void zza(Map map) {
        this.zza.q(Boolean.parseBoolean((String) map.get("content_url_opted_out")));
    }
}
