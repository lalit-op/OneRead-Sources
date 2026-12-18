package com.google.android.gms.internal.ads;

import android.os.Bundle;
import wa.k4;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzekj implements zzepm {
    private final k4 zza;
    private final zzbzg zzb;
    private final boolean zzc;

    public zzekj(k4 k4Var, zzbzg zzbzgVar, boolean z10) {
        this.zza = k4Var;
        this.zzb = zzbzgVar;
        this.zzc = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final void zzh(Object obj) {
        String str;
        Bundle bundle = (Bundle) obj;
        zzbaj zzbajVar = zzbar.zzeN;
        u uVar = u.d;
        if (this.zzb.zzc >= ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue()) {
            bundle.putString("app_open_version", "2");
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzeO)).booleanValue()) {
            bundle.putBoolean("app_switched", this.zzc);
        }
        k4 k4Var = this.zza;
        if (k4Var != null) {
            int i10 = k4Var.f17707a;
            if (i10 == 1) {
                str = "p";
            } else if (i10 != 2) {
                return;
            } else {
                str = "l";
            }
            bundle.putString("avo", str);
        }
    }
}
