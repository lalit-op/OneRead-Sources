package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import va.q;
import wa.d2;
import wa.i4;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcuh extends d2 {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;
    private final zzeay zzh;
    private final Bundle zzi;

    public zzcuh(zzeyc zzeycVar, String str, zzeay zzeayVar, zzeyf zzeyfVar, String str2) {
        String string = null;
        this.zzb = zzeycVar == null ? null : zzeycVar.zzac;
        this.zzc = str2;
        this.zzd = zzeyfVar == null ? null : zzeyfVar.zzb;
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
            try {
                string = zzeycVar.zzw.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.zza = string != null ? string : str;
        this.zze = zzeayVar.zzc();
        this.zzh = zzeayVar;
        q.B.f17166j.getClass();
        this.zzf = System.currentTimeMillis() / 1000;
        zzbaj zzbajVar = zzbar.zzgs;
        u uVar = u.d;
        this.zzi = (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() || zzeyfVar == null) ? new Bundle() : zzeyfVar.zzj;
        this.zzg = (!((Boolean) uVar.f17802c.zzb(zzbar.zziw)).booleanValue() || zzeyfVar == null || TextUtils.isEmpty(zzeyfVar.zzh)) ? "" : zzeyfVar.zzh;
    }

    public final long zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzg;
    }

    @Override // wa.e2
    public final Bundle zze() {
        return this.zzi;
    }

    @Override // wa.e2
    public final i4 zzf() {
        zzeay zzeayVar = this.zzh;
        if (zzeayVar != null) {
            return zzeayVar.zza();
        }
        return null;
    }

    @Override // wa.e2
    public final String zzg() {
        return this.zza;
    }

    @Override // wa.e2
    public final String zzh() {
        return this.zzc;
    }

    @Override // wa.e2
    public final String zzi() {
        return this.zzb;
    }

    @Override // wa.e2
    public final List zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzd;
    }
}
