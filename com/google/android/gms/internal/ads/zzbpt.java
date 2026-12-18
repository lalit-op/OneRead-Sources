package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpt implements Runnable {
    final /* synthetic */ AdOverlayInfoParcel zza;
    final /* synthetic */ zzbpu zzb;

    public zzbpt(zzbpu zzbpuVar, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.zzb = zzbpuVar;
        this.zza = adOverlayInfoParcel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rb.a aVar = q.B.f17159b;
        rb.a.v0(this.zzb.zza, this.zza, true);
    }
}
