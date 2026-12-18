package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.google.ads.ADRequestList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbax {
    private final String zza = (String) zzbce.zzb.zze();
    private final Map zzb;
    private final Context zzc;
    private final String zzd;

    public zzbax(Context context, String str) {
        this.zzc = context;
        this.zzd = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        linkedHashMap.put(ADRequestList.SELF, "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        linkedHashMap.put("device", h1.C());
        linkedHashMap.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        h1 h1Var2 = qVar.f17160c;
        linkedHashMap.put("is_lite_sdk", true != h1.a(context) ? "0" : "1");
        Future futureZzb = qVar.f17170n.zzb(context);
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((zzbts) futureZzb.get()).zzk));
            linkedHashMap.put("network_fine", Integer.toString(((zzbts) futureZzb.get()).zzl));
        } catch (Exception e4) {
            q.B.f17163g.zzu(e4, "CsiConfiguration.CsiConfiguration");
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzjA)).booleanValue()) {
            Map map = this.zzb;
            h1 h1Var3 = q.B.f17160c;
            map.put("is_bstar", true == h1.H(context) ? "1" : "0");
        }
    }

    public final Context zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zza;
    }

    public final Map zzd() {
        return this.zzb;
    }
}
