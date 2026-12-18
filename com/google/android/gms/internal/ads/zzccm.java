package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import va.q;
import wa.u;
import ya.h1;
import ya.v;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccm extends v {
    final zzcbj zza;
    final zzccu zzb;
    private final String zzc;
    private final String[] zzd;

    public zzccm(zzcbj zzcbjVar, zzccu zzccuVar, String str, String[] strArr) {
        this.zza = zzcbjVar;
        this.zzb = zzccuVar;
        this.zzc = str;
        this.zzd = strArr;
        q.B.f17180z.zzb(this);
    }

    @Override // ya.v
    public final void zza() {
        try {
            this.zzb.zzu(this.zzc, this.zzd);
        } finally {
            h1.f19160i.post(new zzccl(this));
        }
    }

    @Override // ya.v
    public final zzfut zzb() {
        return (((Boolean) u.d.f17802c.zzb(zzbar.zzbM)).booleanValue() && (this.zzb instanceof zzcdd)) ? zzbzn.zze.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzcck
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzd();
            }
        }) : super.zzb();
    }

    public final /* synthetic */ Boolean zzd() {
        return Boolean.valueOf(this.zzb.zzw(this.zzc, this.zzd, this));
    }

    public final String zze() {
        return this.zzc;
    }
}
