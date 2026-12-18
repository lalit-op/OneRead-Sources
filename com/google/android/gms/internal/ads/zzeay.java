package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import wa.i4;
import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeay {
    private final String zzc;
    private zzeyf zzd = null;
    private zzeyc zze = null;
    private i4 zzf = null;
    private final Map zzb = Collections.synchronizedMap(new HashMap());
    private final List zza = Collections.synchronizedList(new ArrayList());

    public zzeay(String str) {
        this.zzc = str;
    }

    private final void zzh(zzeyc zzeycVar, long j10, r2 r2Var, boolean z10) {
        String str = zzeycVar.zzx;
        if (this.zzb.containsKey(str)) {
            if (this.zze == null) {
                this.zze = zzeycVar;
            }
            i4 i4Var = (i4) this.zzb.get(str);
            i4Var.f17693b = j10;
            i4Var.f17694c = r2Var;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzgr)).booleanValue() && z10) {
                this.zzf = i4Var;
            }
        }
    }

    public final i4 zza() {
        return this.zzf;
    }

    public final zzcuh zzb() {
        return new zzcuh(this.zze, "", this, this.zzd, this.zzc);
    }

    public final List zzc() {
        return this.zza;
    }

    public final void zzd(zzeyc zzeycVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = zzeycVar.zzx;
        if (this.zzb.containsKey(str5)) {
            return;
        }
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = zzeycVar.zzw.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                bundle.putString(next, zzeycVar.zzw.getString(next));
            } catch (JSONException unused) {
            }
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzgq)).booleanValue()) {
            String str6 = zzeycVar.zzG;
            String str7 = zzeycVar.zzH;
            str = str6;
            str2 = str7;
            str3 = zzeycVar.zzI;
            str4 = zzeycVar.zzJ;
        } else {
            str = "";
            str2 = str;
            str3 = str2;
            str4 = str3;
        }
        i4 i4Var = new i4(zzeycVar.zzF, 0L, null, bundle, str, str2, str3, str4);
        this.zza.add(i4Var);
        this.zzb.put(str5, i4Var);
    }

    public final void zze(zzeyc zzeycVar, long j10, r2 r2Var) {
        zzh(zzeycVar, j10, r2Var, false);
    }

    public final void zzf(zzeyc zzeycVar, long j10, r2 r2Var) {
        zzh(zzeycVar, j10, null, true);
    }

    public final void zzg(zzeyf zzeyfVar) {
        this.zzd = zzeyfVar;
    }
}
