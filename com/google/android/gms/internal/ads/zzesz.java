package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.HashMap;
import java.util.concurrent.Callable;
import wa.u;
import ya.v0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesz implements zzepn {
    private final zzfuu zza;

    public zzesz(zzfuu zzfuuVar) {
        this.zza = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 51;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzesy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                HashMap map = new HashMap();
                zzbaj zzbajVar = zzbar.zzI;
                u uVar = u.d;
                String str = (String) uVar.f17802c.zzb(zzbajVar);
                if (str != null && !str.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) uVar.f17802c.zzb(zzbar.zzJ)).intValue()) {
                        for (String str2 : str.split(",", -1)) {
                            map.put(str2, v0.a(str2));
                        }
                    }
                }
                return new zzeta(map);
            }
        });
    }
}
