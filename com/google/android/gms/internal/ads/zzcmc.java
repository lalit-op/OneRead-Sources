package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.io.IOException;
import java.util.Map;
import va.q;
import wa.u;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmc implements zzcls {
    private final Context zza;
    private final z0 zzb = q.B.f17163g.zzh();

    public zzcmc(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzcls
    public final void zza(Map map) {
        if (map.isEmpty()) {
            return;
        }
        String str = (String) map.get("gad_idless");
        if (str != null) {
            boolean z10 = Boolean.parseBoolean(str);
            map.remove("gad_idless");
            if (z10) {
                try {
                    zzbaj zzbajVar = zzbar.zzcy;
                    u uVar = u.d;
                    if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                        zzfkv.zzj(this.zza).zzk();
                    }
                    if (((Boolean) uVar.f17802c.zzb(zzbar.zzcH)).booleanValue()) {
                        zzfkv.zzj(this.zza).zzl();
                    }
                    if (((Boolean) uVar.f17802c.zzb(zzbar.zzcz)).booleanValue()) {
                        zzfkw.zzi(this.zza).zzj();
                        if (((Boolean) uVar.f17802c.zzb(zzbar.zzcD)).booleanValue()) {
                            zzfkw.zzi(this.zza).zzk();
                        }
                        if (((Boolean) uVar.f17802c.zzb(zzbar.zzcE)).booleanValue()) {
                            zzfkw.zzi(this.zza).zzl();
                        }
                    }
                } catch (IOException e4) {
                    q.B.f17163g.zzu(e4, "SetAppMeasurementConsentConfig.run");
                }
            }
            zzbaj zzbajVar2 = zzbar.zzar;
            u uVar2 = u.d;
            if (((Boolean) uVar2.f17802c.zzb(zzbajVar2)).booleanValue()) {
                this.zzb.f(z10);
                if (((Boolean) uVar2.f17802c.zzb(zzbar.zzfL)).booleanValue() && z10) {
                    this.zza.deleteDatabase("OfflineUpload.db");
                }
            }
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzam)).booleanValue()) {
            q.B.x.zzr(bundle);
        }
    }
}
