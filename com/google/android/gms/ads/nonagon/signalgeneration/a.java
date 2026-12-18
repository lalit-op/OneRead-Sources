package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.internal.ads.zzapw;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzdpn;
import com.google.android.gms.internal.ads.zzfff;
import com.google.android.gms.internal.ads.zzfuu;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import ya.a1;
import ya.h1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f7090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzapw f7091c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzdpn f7092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzfuu f7094g = zzbzn.zze;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzfff f7095h;

    public a(WebView webView, zzapw zzapwVar, zzdpn zzdpnVar, zzfff zzfffVar) {
        this.f7090b = webView;
        Context context = webView.getContext();
        this.f7089a = context;
        this.f7091c = zzapwVar;
        this.f7092e = zzdpnVar;
        zzbar.zzc(context);
        zzbaj zzbajVar = zzbar.zziG;
        wa.u uVar = wa.u.d;
        this.d = ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue();
        this.f7093f = ((Boolean) uVar.f17802c.zzb(zzbar.zziH)).booleanValue();
        this.f7095h = zzfffVar;
    }

    @JavascriptInterface
    @TargetApi(21)
    public String getClickSignals(String str) {
        try {
            va.q qVar = va.q.B;
            qVar.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strZze = this.f7091c.zzc().zze(this.f7089a, str, this.f7090b);
            if (this.f7093f) {
                qVar.f17166j.getClass();
                v.c(this.f7092e, null, "csg", new Pair("clat", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
            return strZze;
        } catch (RuntimeException e4) {
            zzbza.zzh("Exception getting click signals. ", e4);
            va.q.B.f17163g.zzu(e4, "TaggingLibraryJsInterface.getClickSignals");
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    @TargetApi(21)
    public String getClickSignalsWithTimeout(String str, int i10) {
        if (i10 <= 0) {
            zzbza.zzg("Invalid timeout for getting click signals. Timeout=" + i10);
            return "";
        }
        try {
            return (String) zzbzn.zza.zzb(new q(this, str)).get(Math.min(i10, this.d), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            zzbza.zzh("Exception getting click signals with timeout. ", e4);
            va.q.B.f17163g.zzu(e4, "TaggingLibraryJsInterface.getClickSignalsWithTimeout");
            return e4 instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    public String getQueryInfo() {
        h1 h1Var = va.q.B.f17160c;
        String string = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        r rVar = new r(this, string);
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zziJ)).booleanValue()) {
            this.f7094g.execute(new a1(this, bundle, rVar));
        } else {
            AdFormat adFormat = AdFormat.BANNER;
            oa.e.a aVar = new oa.e.a();
            aVar.a(bundle);
            eb.a.a(this.f7089a, adFormat, new oa.e(aVar), rVar);
        }
        return string;
    }

    @JavascriptInterface
    @TargetApi(21)
    public String getViewSignals() {
        try {
            va.q qVar = va.q.B;
            qVar.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strZzh = this.f7091c.zzc().zzh(this.f7089a, this.f7090b, null);
            if (this.f7093f) {
                qVar.f17166j.getClass();
                v.c(this.f7092e, null, "vsg", new Pair("vlat", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
            return strZzh;
        } catch (RuntimeException e4) {
            zzbza.zzh("Exception getting view signals. ", e4);
            va.q.B.f17163g.zzu(e4, "TaggingLibraryJsInterface.getViewSignals");
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    @TargetApi(21)
    public String getViewSignalsWithTimeout(int i10) {
        if (i10 <= 0) {
            zzbza.zzg("Invalid timeout for getting view signals. Timeout=" + i10);
            return "";
        }
        try {
            return (String) zzbzn.zza.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.p
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f7179a.getViewSignals();
                }
            }).get(Math.min(i10, this.d), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            zzbza.zzh("Exception getting view signals with timeout. ", e4);
            va.q.B.f17163g.zzu(e4, "TaggingLibraryJsInterface.getViewSignalsWithTimeout");
            return e4 instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    @TargetApi(21)
    public void recordClick(String str) {
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zziN)).booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        zzbzn.zza.execute(new o(0, this, str));
    }

    @JavascriptInterface
    @TargetApi(21)
    public void reportTouchEvent(String str) {
        int i10;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("x");
            int i12 = jSONObject.getInt("y");
            int i13 = jSONObject.getInt("duration_ms");
            float f10 = (float) jSONObject.getDouble("force");
            int i14 = jSONObject.getInt("type");
            if (i14 == 0) {
                i10 = 0;
            } else if (i14 == 1) {
                i10 = 1;
            } else if (i14 != 2) {
                i10 = i14 != 3 ? -1 : 3;
            } else {
                i10 = 2;
            }
            try {
                this.f7091c.zzd(MotionEvent.obtain(0L, i13, i10, i11, i12, f10, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (RuntimeException e4) {
                e = e4;
                zzbza.zzh("Failed to parse the touch string. ", e);
                va.q.B.f17163g.zzu(e, "TaggingLibraryJsInterface.reportTouchEvent");
            } catch (JSONException e10) {
                e = e10;
                zzbza.zzh("Failed to parse the touch string. ", e);
                va.q.B.f17163g.zzu(e, "TaggingLibraryJsInterface.reportTouchEvent");
            }
        } catch (RuntimeException | JSONException e11) {
            e = e11;
        }
    }
}
