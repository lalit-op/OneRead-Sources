package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhd implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzcei zzceiVar = (zzcei) obj;
        try {
            zzfkv.zzj(zzceiVar.getContext()).zzk();
            zzfkw.zzi(zzceiVar.getContext()).zzj();
        } catch (IOException e4) {
            q.B.f17163g.zzu(e4, "DefaultGmsgHandlers.ResetPaid");
        }
    }
}
