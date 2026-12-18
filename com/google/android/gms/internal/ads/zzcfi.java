package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcfi {
    private final zzcfj zza;
    private final zzcfh zzb;

    public zzcfi(zzcfj zzcfjVar, zzcfh zzcfhVar, byte[] bArr) {
        this.zzb = zzcfhVar;
        this.zza = zzcfjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.zzcfj, com.google.android.gms.internal.ads.zzcfq] */
    @JavascriptInterface
    public String getClickSignals(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "Click string is empty, not proceeding.";
        } else {
            ?? r0 = this.zza;
            zzapw zzapwVarZzI = r0.zzI();
            if (zzapwVarZzI == null) {
                str2 = "Signal utils is empty, ignoring.";
            } else {
                zzaps zzapsVarZzc = zzapwVarZzI.zzc();
                if (zzapsVarZzc == null) {
                    str2 = "Signals object is empty, ignoring.";
                } else {
                    if (r0.getContext() != null) {
                        Context context = this.zza.getContext();
                        zzcfj zzcfjVar = this.zza;
                        return zzapsVarZzc.zzf(context, str, (View) zzcfjVar, zzcfjVar.zzi());
                    }
                    str2 = "Context is null, ignoring.";
                }
            }
        }
        x0.a(str2);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.zzcfj, com.google.android.gms.internal.ads.zzcfq] */
    @JavascriptInterface
    public String getViewSignals() {
        String str;
        ?? r0 = this.zza;
        zzapw zzapwVarZzI = r0.zzI();
        if (zzapwVarZzI == null) {
            str = "Signal utils is empty, ignoring.";
        } else {
            zzaps zzapsVarZzc = zzapwVarZzI.zzc();
            if (zzapsVarZzc == null) {
                str = "Signals object is empty, ignoring.";
            } else {
                if (r0.getContext() != null) {
                    Context context = this.zza.getContext();
                    zzcfj zzcfjVar = this.zza;
                    return zzapsVarZzc.zzh(context, (View) zzcfjVar, zzcfjVar.zzi());
                }
                str = "Context is null, ignoring.";
            }
        }
        x0.a(str);
        return "";
    }

    @JavascriptInterface
    public void notify(final String str) {
        if (TextUtils.isEmpty(str)) {
            zzbza.zzj("URL is empty, ignoring message");
        } else {
            h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfg
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(str);
                }
            });
        }
    }

    public final /* synthetic */ void zza(String str) {
        zzcfh zzcfhVar = this.zzb;
        Uri uri = Uri.parse(str);
        zzcep zzcepVarZzaJ = ((zzcfb) zzcfhVar.zza).zzaJ();
        if (zzcepVarZzaJ == null) {
            zzbza.zzg("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
        } else {
            zzcepVarZzaJ.zzj(uri);
        }
    }
}
