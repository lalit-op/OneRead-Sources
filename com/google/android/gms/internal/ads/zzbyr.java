package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzbyr extends Thread {
    final /* synthetic */ String zza;

    public zzbyr(zzbyt zzbytVar, String str) {
        this.zza = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzbzf(null).zza(this.zza);
    }
}
