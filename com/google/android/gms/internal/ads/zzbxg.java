package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.u;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbxg {
    static zzbxg zza;

    public static synchronized zzbxg zzd(Context context) {
        zzbxg zzbxgVar = zza;
        if (zzbxgVar != null) {
            return zzbxgVar;
        }
        Context applicationContext = context.getApplicationContext();
        zzbar.zzc(applicationContext);
        q qVar = q.B;
        z0 z0VarZzh = qVar.f17163g.zzh();
        z0VarZzh.l(applicationContext);
        zzbwk zzbwkVar = new zzbwk(null);
        zzbwkVar.zzb(applicationContext);
        zzbwkVar.zzc(qVar.f17166j);
        zzbwkVar.zza(z0VarZzh);
        zzbwkVar.zzd(qVar.x);
        zzbxg zzbxgVarZze = zzbwkVar.zze();
        zza = zzbxgVarZze;
        zzbxgVarZze.zza().zza();
        zza.zzb().zzc();
        zzbxk zzbxkVarZzc = zza.zzc();
        zzbaj zzbajVar = zzbar.zzao;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject((String) uVar.f17802c.zzb(zzbar.zzaq));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i10);
                            if (strOptString != null) {
                                hashSet.add(strOptString);
                            }
                        }
                        map.put(next, hashSet);
                    }
                }
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    zzbxkVarZzc.zzc((String) it.next());
                }
                zzbxkVarZzc.zzd(new zzbxi(zzbxkVarZzc, map));
            } catch (JSONException e4) {
                zzbza.zzf("Failed to parse listening list", e4);
            }
        }
        return zza;
    }

    public abstract zzbwd zza();

    public abstract zzbwh zzb();

    public abstract zzbxk zzc();
}
