package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import va.q;
import xa.n;
import xa.o;

/* JADX INFO: loaded from: classes2.dex */
final class zzbgy implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzcei zzceiVar = (zzcei) obj;
        o oVar = q.B.f17173q;
        Context context = zzceiVar.getContext();
        synchronized (oVar) {
            oVar.f18764c = zzceiVar;
            if (oVar.d(context)) {
                HashMap map2 = new HashMap();
                map2.put("action", "fetch_completed");
                zzbzn.zze.execute(new n(oVar, "on_play_store_bind", map2));
            } else {
                oVar.b("Unable to bind", "on_play_store_bind");
            }
        }
    }
}
