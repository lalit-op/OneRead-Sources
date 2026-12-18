package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhe implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzcei zzceiVar = (zzcei) obj;
        try {
            String str = (String) map.get("enabled");
            if (!zzfnb.zzc("true", str) && !zzfnb.zzc("false", str)) {
                return;
            }
            zzfkw.zzi(zzceiVar.getContext()).zzm(Boolean.parseBoolean(str));
        } catch (IOException e4) {
            q.B.f17163g.zzu(e4, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
