package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public final class r extends eb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f7184b;

    public r(a aVar, String str) {
        this.f7184b = aVar;
        this.f7183a = str;
    }

    @Override // eb.b
    public final void a(String str) {
        zzbza.zzj("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
        this.f7184b.f7090b.evaluateJavascript(String.format("window.postMessage({'paw_id': '%1$s', 'error': '%2$s'}, '*');", this.f7183a, str), null);
    }
}
