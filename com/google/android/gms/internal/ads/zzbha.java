package com.google.android.gms.internal.ads;

import java.util.Map;
import va.q;
import xa.o;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbha implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzflp zzflpVar;
        o oVar = q.B.f17173q;
        if (!oVar.f18765e || (zzflpVar = oVar.d) == null) {
            x0.a("LastMileDelivery not connected");
        } else {
            zzflpVar.zzc(oVar.e(), oVar.f18766f);
            oVar.a("onLMDOverlayExpand");
        }
    }
}
