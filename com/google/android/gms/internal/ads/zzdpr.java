package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import va.q;
import wa.u;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdpr {
    private final String zze;
    private final zzdpn zzf;
    private final List zzb = new ArrayList();
    private boolean zzc = false;
    private boolean zzd = false;
    private final z0 zza = q.B.f17163g.zzh();

    public zzdpr(String str, zzdpn zzdpnVar) {
        this.zze = str;
        this.zzf = zzdpnVar;
    }

    private final Map zzg() {
        Map mapZza = this.zzf.zza();
        q.B.f17166j.getClass();
        mapZza.put("tms", Long.toString(SystemClock.elapsedRealtime(), 10));
        mapZza.put("tid", this.zza.zzP() ? "" : this.zze);
        return mapZza;
    }

    public final synchronized void zza(String str) {
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                Map mapZzg = zzg();
                mapZzg.put("action", "aaia");
                mapZzg.put("aair", "MalformedJson");
                this.zzb.add(mapZzg);
            }
        }
    }

    public final synchronized void zzb(String str, String str2) {
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                Map mapZzg = zzg();
                mapZzg.put("action", "adapter_init_finished");
                mapZzg.put("ancn", str);
                mapZzg.put("rqe", str2);
                this.zzb.add(mapZzg);
            }
        }
    }

    public final synchronized void zzc(String str) {
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                Map mapZzg = zzg();
                mapZzg.put("action", "adapter_init_started");
                mapZzg.put("ancn", str);
                this.zzb.add(mapZzg);
            }
        }
    }

    public final synchronized void zzd(String str) {
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                Map mapZzg = zzg();
                mapZzg.put("action", "adapter_init_finished");
                mapZzg.put("ancn", str);
                this.zzb.add(mapZzg);
            }
        }
    }

    public final synchronized void zze() {
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                if (this.zzd) {
                    return;
                }
                Map mapZzg = zzg();
                mapZzg.put("action", "init_finished");
                this.zzb.add(mapZzg);
                Iterator it = this.zzb.iterator();
                while (it.hasNext()) {
                    this.zzf.zze((Map) it.next());
                }
                this.zzd = true;
            }
        }
    }

    public final synchronized void zzf() {
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                if (this.zzc) {
                    return;
                }
                Map mapZzg = zzg();
                mapZzg.put("action", "init_started");
                this.zzb.add(mapZzg);
                this.zzc = true;
            }
        }
    }
}
