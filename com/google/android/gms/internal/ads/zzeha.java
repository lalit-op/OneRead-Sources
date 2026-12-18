package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.os.SystemClock;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeha extends zzbpe {
    private final String zza;
    private final zzbpc zzb;
    private final zzbzs zzc;
    private final JSONObject zzd;
    private final long zze;

    @GuardedBy("this")
    private boolean zzf;

    public zzeha(String str, zzbpc zzbpcVar, zzbzs zzbzsVar, long j10) {
        JSONObject jSONObject = new JSONObject();
        this.zzd = jSONObject;
        this.zzf = false;
        this.zzc = zzbzsVar;
        this.zza = str;
        this.zzb = zzbpcVar;
        this.zze = j10;
        try {
            jSONObject.put("adapter_version", zzbpcVar.zzf().toString());
            jSONObject.put("sdk_version", zzbpcVar.zzg().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    public static synchronized void zzb(String str, zzbzs zzbzsVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("signal_error", "Adapter failed to instantiate");
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzbt)).booleanValue()) {
                jSONObject.put("signal_error_code", 1);
            }
            zzbzsVar.zzd(jSONObject);
        } catch (JSONException unused) {
        }
    }

    private final synchronized void zzh(String str, int i10) {
        if (this.zzf) {
            return;
        }
        try {
            this.zzd.put("signal_error", str);
            zzbaj zzbajVar = zzbar.zzbu;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                JSONObject jSONObject = this.zzd;
                q.B.f17166j.getClass();
                jSONObject.put("latency", SystemClock.elapsedRealtime() - this.zze);
            }
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzbt)).booleanValue()) {
                this.zzd.put("signal_error_code", i10);
            }
        } catch (JSONException unused) {
        }
        this.zzc.zzd(this.zzd);
        this.zzf = true;
    }

    public final synchronized void zzc() {
        zzh("Signal collection timeout.", 3);
    }

    public final synchronized void zzd() {
        if (this.zzf) {
            return;
        }
        try {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzbt)).booleanValue()) {
                this.zzd.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.zzc.zzd(this.zzd);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbpf
    public final synchronized void zze(String str) {
        if (this.zzf) {
            return;
        }
        if (str == null) {
            zzf("Adapter returned null signals");
            return;
        }
        try {
            this.zzd.put("signals", str);
            zzbaj zzbajVar = zzbar.zzbu;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                JSONObject jSONObject = this.zzd;
                q.B.f17166j.getClass();
                jSONObject.put("latency", SystemClock.elapsedRealtime() - this.zze);
            }
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzbt)).booleanValue()) {
                this.zzd.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.zzc.zzd(this.zzd);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbpf
    public final synchronized void zzf(String str) {
        zzh(str, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzbpf
    public final synchronized void zzg(r2 r2Var) {
        zzh(r2Var.f17768b, 2);
    }
}
