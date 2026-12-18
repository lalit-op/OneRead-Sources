package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdna {

    @GuardedBy("this")
    private final Map zza = new HashMap();

    @Nullable
    public final synchronized zzdmz zza(String str) {
        return (zzdmz) this.zza.get(str);
    }

    @Nullable
    public final zzdmz zzb(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzdmz zzdmzVarZza = zza((String) it.next());
            if (zzdmzVarZza != null) {
                return zzdmzVarZza;
            }
        }
        return null;
    }

    public final String zzc(String str) {
        zzbpq zzbpqVar;
        zzdmz zzdmzVarZza = zza(str);
        return (zzdmzVarZza == null || (zzbpqVar = zzdmzVarZza.zzb) == null) ? "" : zzbpqVar.toString();
    }

    public final synchronized void zzd(String str, @Nullable zzezs zzezsVar) {
        zzbpq zzbpqVarZze;
        if (this.zza.containsKey(str)) {
            return;
        }
        zzbpq zzbpqVarZzf = null;
        if (zzezsVar == null) {
            zzbpqVarZze = null;
        } else {
            try {
                zzbpqVarZze = zzezsVar.zze();
            } catch (zzezc unused) {
                zzbpqVarZze = null;
            }
        }
        if (zzezsVar != null) {
            try {
                zzbpqVarZzf = zzezsVar.zzf();
            } catch (zzezc unused2) {
            }
        }
        boolean z10 = true;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziA)).booleanValue()) {
            if (zzezsVar == null) {
                z10 = false;
            } else {
                try {
                    zzezsVar.zzC();
                } catch (zzezc unused3) {
                    z10 = false;
                }
            }
        }
        this.zza.put(str, new zzdmz(str, zzbpqVarZze, zzbpqVarZzf, z10));
    }

    public final synchronized void zze(String str, zzbpc zzbpcVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdmz(str, zzbpcVar.zzf(), zzbpcVar.zzg(), true));
        } catch (Throwable unused) {
        }
    }
}
