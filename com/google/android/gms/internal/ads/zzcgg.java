package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import va.h;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcgg {
    private final zzbzg zza;
    private final Context zzb;
    private final WeakReference zzc;

    public /* synthetic */ zzcgg(zzcge zzcgeVar, zzcgf zzcgfVar) {
        this.zza = zzcgeVar.zza;
        this.zzb = zzcgeVar.zzb;
        this.zzc = zzcgeVar.zzc;
    }

    public final Context zza() {
        return this.zzb;
    }

    public final zzapw zzb() {
        return new zzapw(new h(this.zzb, this.zza));
    }

    public final zzbde zzc() {
        return new zzbde(this.zzb);
    }

    public final zzbzg zzd() {
        return this.zza;
    }

    public final String zze() {
        return q.B.f17160c.t(this.zzb, this.zza.zza);
    }

    public final WeakReference zzf() {
        return this.zzc;
    }
}
