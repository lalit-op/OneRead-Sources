package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbaj {
    private final int zza;
    private final String zzb;
    private final Object zzc;

    public zzbaj(int i10, String str, Object obj, zzbai zzbaiVar) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = obj;
        u.d.f17800a.zzd(this);
    }

    public static zzbaj zzf(int i10, String str, float f10) {
        return new zzbag(1, str, Float.valueOf(f10));
    }

    public static zzbaj zzg(int i10, String str, int i11) {
        return new zzbae(1, str, Integer.valueOf(i11));
    }

    public static zzbaj zzh(int i10, String str, long j10) {
        return new zzbaf(1, str, Long.valueOf(j10));
    }

    public static zzbaj zzi(int i10, String str, Boolean bool) {
        return new zzbad(i10, str, bool);
    }

    public static zzbaj zzj(int i10, String str, String str2) {
        return new zzbah(1, str, str2);
    }

    public static zzbaj zzk(int i10, String str) {
        zzbaj zzbajVarZzj = zzj(1, "gads:sdk_core_constants:experiment_id", null);
        u.d.f17800a.zzc(zzbajVarZzj);
        return zzbajVarZzj;
    }

    public abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public abstract void zzd(SharedPreferences.Editor editor, Object obj);

    public final int zze() {
        return this.zza;
    }

    public final Object zzl() {
        return u.d.f17802c.zzb(this);
    }

    public final Object zzm() {
        return this.zzc;
    }

    public final String zzn() {
        return this.zzb;
    }
}
