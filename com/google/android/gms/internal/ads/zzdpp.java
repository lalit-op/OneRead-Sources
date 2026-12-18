package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public class zzdpp {
    protected final String zza = (String) zzbce.zzb.zze();
    protected final Map zzb = new HashMap();
    protected final Executor zzc;
    protected final zzbzf zzd;
    protected final boolean zze;
    private final zzfdu zzf;
    private final boolean zzg;
    private final boolean zzh;

    public zzdpp(Executor executor, zzbzf zzbzfVar, zzfdu zzfduVar) {
        this.zzc = executor;
        this.zzd = zzbzfVar;
        zzbaj zzbajVar = zzbar.zzbN;
        u uVar = u.d;
        this.zze = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        this.zzf = zzfduVar;
        this.zzg = ((Boolean) uVar.f17802c.zzb(zzbar.zzbQ)).booleanValue();
        this.zzh = ((Boolean) uVar.f17802c.zzb(zzbar.zzgD)).booleanValue();
    }

    private final void zza(Map map, boolean z10) {
        if (map.isEmpty()) {
            zzbza.zze("Empty paramMap.");
            return;
        }
        final String strZza = this.zzf.zza(map);
        x0.a(strZza);
        boolean z11 = Boolean.parseBoolean((String) map.get("scar"));
        if (this.zze) {
            if (!z10 || this.zzg) {
                if (!z11 || this.zzh) {
                    this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpo
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzdpp zzdppVar = this.zza;
                            zzdppVar.zzd.zza(strZza);
                        }
                    });
                }
            }
        }
    }

    public final String zzb(Map map) {
        return this.zzf.zza(map);
    }

    public final ConcurrentHashMap zzc() {
        return new ConcurrentHashMap(this.zzb);
    }

    public final void zzd(Map map) {
        zza(map, true);
    }

    public final void zze(Map map) {
        zza(map, false);
    }
}
