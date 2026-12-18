package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import va.q;
import wa.u;
import ya.e0;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public class zzcfl extends zzcep {
    public zzcfl(zzcei zzceiVar, zzawe zzaweVar, boolean z10) {
        super(zzceiVar, zzaweVar, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebResourceResponse zzN(WebView webView, String str, Map map) {
        zzbaj zzbajVar;
        if (!(webView instanceof zzcei)) {
            zzbza.zzj("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzcei zzceiVar = (zzcei) webView;
        zzbwb zzbwbVar = this.zza;
        if (zzbwbVar != null) {
            zzbwbVar.zzd(str, map, 1);
        }
        if (!"mraid.js".equalsIgnoreCase(new File(str).getName())) {
            if (map == null) {
                map = Collections.emptyMap();
            }
            return super.zzc(str, map);
        }
        if (zzceiVar.zzN() != null) {
            zzceiVar.zzN().zzE();
        }
        if (zzceiVar.zzO().zzi()) {
            zzbajVar = zzbar.zzM;
        } else {
            zzbajVar = zzceiVar.zzaA() ? zzbar.zzL : zzbar.zzK;
        }
        String str2 = (String) u.d.f17802c.zzb(zzbajVar);
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        Context context = zzceiVar.getContext();
        String str3 = zzceiVar.zzn().zza;
        try {
            HashMap map2 = new HashMap();
            map2.put("User-Agent", qVar.f17160c.t(context, str3));
            map2.put("Cache-Control", "max-stale=3600");
            new e0(context);
            String str4 = (String) e0.a(0, str2, map2, null).get(60L, TimeUnit.SECONDS);
            if (str4 != null) {
                return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str4.getBytes("UTF-8")));
            }
            return null;
        } catch (IOException | InterruptedException | ExecutionException | TimeoutException e4) {
            zzbza.zzk("Could not fetch MRAID JS.", e4);
            return null;
        }
    }
}
