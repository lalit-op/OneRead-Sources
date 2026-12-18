package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcaw implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcax zzb;

    public zzcaw(zzcax zzcaxVar, boolean z10) {
        this.zzb = zzcaxVar;
        this.zza = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzK("windowVisibilityChanged", "isVisible", String.valueOf(this.zza));
    }
}
