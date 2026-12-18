package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.s1;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdsf implements zzdtd, zzdrq {
    private final zzdsn zza;
    private final zzdte zzb;
    private final zzdrr zzc;
    private final zzdsa zzd;
    private final zzdrp zze;
    private final zzdsz zzf;
    private final String zzg;
    private JSONObject zzm;
    private boolean zzp;
    private int zzq;
    private boolean zzr;
    private final Map zzi = new HashMap();
    private final Map zzj = new HashMap();
    private final Map zzk = new HashMap();
    private String zzl = "{}";
    private long zzn = Long.MAX_VALUE;
    private zzdsb zzo = zzdsb.NONE;
    private zzdse zzs = zzdse.UNKNOWN;
    private final String zzh = "afma-sdk-a-v22.0.0";

    public zzdsf(zzdsn zzdsnVar, zzdte zzdteVar, zzdrr zzdrrVar, Context context, zzbzg zzbzgVar, zzdsa zzdsaVar, zzdsz zzdszVar) {
        this.zza = zzdsnVar;
        this.zzb = zzdteVar;
        this.zzc = zzdrrVar;
        this.zze = new zzdrp(context);
        this.zzg = zzbzgVar.zza;
        this.zzd = zzdsaVar;
        this.zzf = zzdszVar;
        q.B.f17169m.f19219g = this;
    }

    private final synchronized JSONObject zzq() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        for (Map.Entry entry : this.zzi.entrySet()) {
            JSONArray jSONArray = new JSONArray();
            for (zzdrt zzdrtVar : (List) entry.getValue()) {
                if (zzdrtVar.zzg()) {
                    jSONArray.put(zzdrtVar.zzd());
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put((String) entry.getKey(), jSONArray);
            }
        }
        return jSONObject;
    }

    private final void zzr() {
        this.zzr = true;
        this.zzd.zzc();
        this.zza.zzh(this);
        this.zzb.zzc(this);
        this.zzc.zzc(this);
        this.zzf.zzf(this);
        zzx(q.B.f17163g.zzh().zzo());
    }

    private final void zzs() {
        q.B.f17163g.zzh().r(zzd());
    }

    private final synchronized void zzt(zzdsb zzdsbVar, boolean z10) {
        if (this.zzo == zzdsbVar) {
            return;
        }
        if (zzo()) {
            zzv();
        }
        this.zzo = zzdsbVar;
        if (zzo()) {
            zzw();
        }
        if (z10) {
            zzs();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x003d, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x001d, B:13:0x0027, B:18:0x0036, B:14:0x002b, B:16:0x0031), top: B:26:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[Catch: all -> 0x003d, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x001d, B:13:0x0027, B:18:0x0036, B:14:0x002b, B:16:0x0031), top: B:26:0x0001 }] */
    private final synchronized void zzu(boolean z10, boolean z11) {
        if (this.zzp == z10) {
            return;
        }
        this.zzp = z10;
        if (z10) {
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zziu)).booleanValue() || !q.B.f17169m.g()) {
                zzw();
            } else if (!zzo()) {
                zzv();
            }
        } else if (!zzo()) {
            zzv();
        }
        if (z11) {
            zzs();
        }
    }

    private final synchronized void zzv() {
        zzdsb zzdsbVar = zzdsb.NONE;
        int iOrdinal = this.zzo.ordinal();
        if (iOrdinal == 1) {
            this.zzb.zza();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.zzc.zza();
        }
    }

    private final synchronized void zzw() {
        zzdsb zzdsbVar = zzdsb.NONE;
        int iOrdinal = this.zzo.ordinal();
        if (iOrdinal == 1) {
            this.zzb.zzb();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.zzc.zzb();
        }
    }

    private final synchronized void zzx(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            zzu(jSONObject.optBoolean("isTestMode", false), false);
            zzt(zzdsb.zza(jSONObject.optString("gesture", "NONE")), false);
            this.zzl = jSONObject.optString("networkExtras", "{}");
            this.zzn = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
        } catch (JSONException unused) {
        }
    }

    public final zzdsb zza() {
        return this.zzo;
    }

    public final synchronized zzfut zzb(String str) {
        zzbzs zzbzsVar;
        zzbzsVar = new zzbzs();
        if (this.zzj.containsKey(str)) {
            zzbzsVar.zzd((zzdrt) this.zzj.get(str));
        } else {
            if (!this.zzk.containsKey(str)) {
                this.zzk.put(str, new ArrayList());
            }
            ((List) this.zzk.get(str)).add(zzbzsVar);
        }
        return zzbzsVar;
    }

    public final synchronized String zzc() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzif)).booleanValue() && zzo()) {
            long j10 = this.zzn;
            q.B.f17166j.getClass();
            if (j10 < System.currentTimeMillis() / 1000) {
                this.zzl = "{}";
                this.zzn = Long.MAX_VALUE;
                return "";
            }
            if (this.zzl.equals("{}")) {
                return "";
            }
            return this.zzl;
        }
        return "";
    }

    public final synchronized String zzd() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("isTestMode", this.zzp);
            jSONObject.put("gesture", this.zzo);
            long j10 = this.zzn;
            q.B.f17166j.getClass();
            if (j10 > System.currentTimeMillis() / 1000) {
                jSONObject.put("networkExtras", this.zzl);
                jSONObject.put("networkExtrasExpirationSecs", this.zzn);
            }
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final synchronized JSONObject zze() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "ANDROID");
            jSONObject.put("sdkVersion", this.zzh);
            jSONObject.put("internalSdkVersion", this.zzg);
            jSONObject.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("adapters", this.zzd.zza());
            zzbaj zzbajVar = zzbar.zziD;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                String strZzm = q.B.f17163g.zzm();
                if (!TextUtils.isEmpty(strZzm)) {
                    jSONObject.put("plugin", strZzm);
                }
            }
            long j10 = this.zzn;
            q qVar = q.B;
            qVar.f17166j.getClass();
            if (j10 < System.currentTimeMillis() / 1000) {
                this.zzl = "{}";
            }
            jSONObject.put("networkExtras", this.zzl);
            jSONObject.put("adSlots", zzq());
            jSONObject.put("appInfo", this.zze.zza());
            String strZzc = qVar.f17163g.zzh().zzh().zzc();
            if (!TextUtils.isEmpty(strZzc)) {
                jSONObject.put("cld", new JSONObject(strZzc));
            }
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziv)).booleanValue() && (jSONObject2 = this.zzm) != null) {
                zzbza.zze("Server data: " + jSONObject2.toString());
                jSONObject.put("serverData", this.zzm);
            }
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziu)).booleanValue()) {
                jSONObject.put("openAction", this.zzs);
                jSONObject.put("gesture", this.zzo);
            }
        } catch (JSONException e4) {
            q.B.f17163g.zzt(e4, "Inspector.toJson");
            zzbza.zzk("Ad inspector encountered an error", e4);
        }
        return jSONObject;
    }

    public final synchronized void zzf(String str, zzdrt zzdrtVar) {
        zzbaj zzbajVar = zzbar.zzif;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && zzo()) {
            if (this.zzq >= ((Integer) uVar.f17802c.zzb(zzbar.zzih)).intValue()) {
                zzbza.zzj("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            if (!this.zzi.containsKey(str)) {
                this.zzi.put(str, new ArrayList());
            }
            this.zzq++;
            ((List) this.zzi.get(str)).add(zzdrtVar);
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziB)).booleanValue()) {
                String strZzc = zzdrtVar.zzc();
                this.zzj.put(strZzc, zzdrtVar);
                if (this.zzk.containsKey(strZzc)) {
                    List list = (List) this.zzk.get(strZzc);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((zzbzs) it.next()).zzd(zzdrtVar);
                    }
                    list.clear();
                }
            }
        }
    }

    public final void zzg() {
        zzbaj zzbajVar = zzbar.zzif;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziu)).booleanValue() && q.B.f17163g.zzh().zzO()) {
                zzr();
                return;
            }
            String strZzo = q.B.f17163g.zzh().zzo();
            if (TextUtils.isEmpty(strZzo)) {
                return;
            }
            try {
                if (new JSONObject(strZzo).optBoolean("isTestMode", false)) {
                    zzr();
                }
            } catch (JSONException unused) {
            }
        }
    }

    public final synchronized void zzh(s1 s1Var, zzdse zzdseVar) {
        if (!zzo()) {
            try {
                s1Var.zze(zzezx.zzd(18, null, null));
                return;
            } catch (RemoteException unused) {
                zzbza.zzj("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzif)).booleanValue()) {
            this.zzs = zzdseVar;
            this.zza.zzj(s1Var, new zzbih(this), new zzbia(this.zzf));
            return;
        } else {
            try {
                s1Var.zze(zzezx.zzd(1, null, null));
                return;
            } catch (RemoteException unused2) {
                zzbza.zzj("Ad inspector had an internal error.");
                return;
            }
        }
        throw th;
    }

    public final synchronized void zzi(String str, long j10) {
        this.zzl = str;
        this.zzn = j10;
        zzs();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0011  */
    public final void zzj(boolean z10) {
        if (this.zzr) {
            if (z10) {
                if (!this.zzp) {
                    zzw();
                    return;
                }
            }
        } else if (z10) {
            zzr();
            if (!this.zzp) {
                zzw();
                return;
            }
        }
        if (zzo()) {
            return;
        }
        zzv();
    }

    public final void zzk(zzdsb zzdsbVar) {
        zzt(zzdsbVar, true);
    }

    public final synchronized void zzl(JSONObject jSONObject) {
        this.zzm = jSONObject;
    }

    public final void zzm(boolean z10) {
        if (!this.zzr && z10) {
            zzr();
        }
        zzu(z10, true);
    }

    public final boolean zzn() {
        return this.zzm != null;
    }

    public final synchronized boolean zzo() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziu)).booleanValue()) {
            return this.zzp || q.B.f17169m.g();
        }
        return this.zzp;
    }

    public final synchronized boolean zzp() {
        return this.zzp;
    }
}
