package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import va.q;
import wa.u;
import xa.o;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhc implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzflp zzflpVar;
        o oVar = q.B.f17173q;
        if (!oVar.f18765e || (zzflpVar = oVar.d) == null) {
            x0.a("LastMileDelivery not connected");
            return;
        }
        zzfln zzflnVarZzc = zzflo.zzc();
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjD)).booleanValue() || TextUtils.isEmpty(oVar.f18763b)) {
            String str = oVar.f18762a;
            if (str != null) {
                zzflnVarZzc.zzb(str);
            } else {
                oVar.b("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzflnVarZzc.zza(oVar.f18763b);
        }
        zzflpVar.zzb(zzflnVarZzc.zzc(), oVar.f18766f);
    }
}
