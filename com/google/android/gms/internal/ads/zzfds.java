package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.ads.ADRequestList;
import java.util.List;
import java.util.Map;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfds {
    private final Context zza;
    private final String zzb;
    private final String zzc;

    public zzfds(Context context, zzbzg zzbzgVar) {
        this.zza = context;
        this.zzb = context.getPackageName();
        this.zzc = zzbzgVar.zza;
    }

    public final void zza(Map map) {
        map.put(ADRequestList.SELF, "gmob_sdk");
        map.put("v", "3");
        map.put("os", Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        map.put("device", h1.C());
        map.put("app", this.zzb);
        h1 h1Var2 = qVar.f17160c;
        map.put("is_lite_sdk", true != h1.a(this.zza) ? "0" : "1");
        List listZzb = zzbar.zzb();
        zzbaj zzbajVar = zzbar.zzgw;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            listZzb.addAll(qVar.f17163g.zzh().zzh().zzd());
        }
        map.put("e", TextUtils.join(",", listZzb));
        map.put("sdkVersion", this.zzc);
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzjA)).booleanValue()) {
            h1 h1Var3 = qVar.f17160c;
            map.put("is_bstar", true == h1.H(this.zza) ? "1" : "0");
        }
    }
}
