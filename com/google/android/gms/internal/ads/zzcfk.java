package com.google.android.gms.internal.ads;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcfk extends zzcfl {
    public zzcfk(zzcei zzceiVar, zzawe zzaweVar, boolean z10) {
        super(zzceiVar, zzaweVar, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcep, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzN(webView, str, null);
    }
}
