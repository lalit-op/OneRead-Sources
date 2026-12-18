package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcfa implements Runnable {
    final /* synthetic */ zzcfb zza;

    public zzcfa(zzcfb zzcfbVar) {
        this.zza = zzcfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*android.webkit.WebView*/.destroy();
    }
}
