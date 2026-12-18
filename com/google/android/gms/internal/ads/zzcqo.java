package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcqo implements zzcqp {
    private final Map zza;

    public zzcqo(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzcqp
    public final zzeat zza(int i10, String str) {
        return (zzeat) this.zza.get(str);
    }
}
