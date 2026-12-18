package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import n4.n;
import n4.s;
import qb.i;
import va.q;
import wa.u;
import xa.g;
import xa.k;
import xa.r;
import ya.h0;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public class zzcep extends WebViewClient implements zzcfv {
    public static final /* synthetic */ int zzb = 0;
    private boolean zzA;
    private final HashSet zzB;
    private View.OnAttachStateChangeListener zzC;
    protected zzbwb zza;
    private final zzcei zzc;
    private final zzawe zzd;
    private final HashMap zze;
    private final Object zzf;
    private wa.a zzg;
    private k zzh;
    private zzcft zzi;
    private zzcfu zzj;
    private zzbgi zzk;
    private zzbgk zzl;
    private zzdcc zzm;
    private boolean zzn;
    private boolean zzo;

    @GuardedBy("lock")
    private boolean zzp;

    @GuardedBy("lock")
    private boolean zzq;

    @GuardedBy("lock")
    private boolean zzr;
    private r zzs;
    private zzbqe zzt;
    private va.b zzu;
    private zzbpz zzv;
    private zzfff zzw;
    private boolean zzx;
    private boolean zzy;
    private int zzz;

    public zzcep(zzcei zzceiVar, zzawe zzaweVar, boolean z10) {
        zzbqe zzbqeVar = new zzbqe(zzceiVar, zzceiVar.zzE(), new zzbab(zzceiVar.getContext()));
        this.zze = new HashMap();
        this.zzf = new Object();
        this.zzd = zzaweVar;
        this.zzc = zzceiVar;
        this.zzp = z10;
        this.zzt = zzbqeVar;
        this.zzv = null;
        this.zzB = new HashSet(Arrays.asList(((String) u.d.f17802c.zzb(zzbar.zzfh)).split(",")));
    }

    private static WebResourceResponse zzN() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzaD)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    private final WebResourceResponse zzO(String str, Map map) throws IOException {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i10 = 0;
            while (true) {
                i10++;
                if (i10 > 20) {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
                uRLConnectionOpenConnection.setReadTimeout(Constants.CP_MAC_ROMAN);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                q.B.f17160c.u(this.zzc.getContext(), this.zzc.zzn().zza, httpURLConnection, 60000);
                zzbyz zzbyzVar = new zzbyz(null);
                zzbyzVar.zzc(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                zzbyzVar.zze(httpURLConnection, responseCode);
                if (responseCode < 300 || responseCode >= 400) {
                    WebResourceResponse webResourceResponseJ = h1.j(httpURLConnection);
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseJ;
                }
                String headerField = httpURLConnection.getHeaderField("Location");
                if (headerField == null) {
                    throw new IOException("Missing Location header in redirect");
                }
                if (headerField.startsWith("tel:")) {
                    TrafficStats.clearThreadStatsTag();
                    return null;
                }
                URL url2 = new URL(url, headerField);
                String protocol = url2.getProtocol();
                if (protocol == null) {
                    zzbza.zzj("Protocol is null");
                    WebResourceResponse webResourceResponseZzN = zzN();
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseZzN;
                }
                if (!protocol.equals("http") && !protocol.equals("https")) {
                    zzbza.zzj("Unsupported scheme: " + protocol);
                    WebResourceResponse webResourceResponseZzN2 = zzN();
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseZzN2;
                }
                zzbza.zze("Redirecting to " + headerField);
                httpURLConnection.disconnect();
                url = url2;
            }
        } catch (Throwable th2) {
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzP(Map map, List list, String str) {
        if (x0.c()) {
            x0.a("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                x0.a("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbhp) it.next()).zza(this.zzc, map);
        }
    }

    private final void zzQ() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzC;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zzc).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzR(final View view, final zzbwb zzbwbVar, final int i10) {
        if (!zzbwbVar.zzi() || i10 <= 0) {
            return;
        }
        zzbwbVar.zzg(view);
        if (zzbwbVar.zzi()) {
            h1.f19160i.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcel
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzo(view, zzbwbVar, i10);
                }
            }, 100L);
        }
    }

    private static final boolean zzS(boolean z10, zzcei zzceiVar) {
        return (!z10 || zzceiVar.zzO().zzi() || zzceiVar.zzS().equals("interstitial_mb")) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv, wa.a
    public final void onAdClicked() {
        wa.a aVar = this.zzg;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        x0.a("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            zzj(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.zzf) {
            if (this.zzc.zzaz()) {
                x0.a("Blank page loaded, 1...");
                this.zzc.zzU();
                return;
            }
            this.zzx = true;
            zzcfu zzcfuVar = this.zzj;
            if (zzcfuVar != null) {
                zzcfuVar.zza();
                this.zzj = null;
            }
            zzg();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.zzo = true;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zzc.zzay(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzc(str, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                    case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                    case 128:
                    case 129:
                    case ShapeTypes.DOUBLE_WAVE /* 130 */:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        x0.a("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriZza = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriZza.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriZza.getHost())) {
            zzj(uriZza);
        } else {
            if (this.zzn && webView == this.zzc.zzG()) {
                String scheme = uriZza.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    wa.a aVar = this.zzg;
                    if (aVar != null) {
                        aVar.onAdClicked();
                        zzbwb zzbwbVar = this.zza;
                        if (zzbwbVar != null) {
                            zzbwbVar.zzh(str);
                        }
                        this.zzg = null;
                    }
                    zzdcc zzdccVar = this.zzm;
                    if (zzdccVar != null) {
                        zzdccVar.zzr();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            if (this.zzc.zzG().willNotDraw()) {
                zzbza.zzj("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    zzapw zzapwVarZzI = this.zzc.zzI();
                    if (zzapwVarZzI != null && zzapwVarZzI.zzf(uriZza)) {
                        Context context = this.zzc.getContext();
                        zzcei zzceiVar = this.zzc;
                        uriZza = zzapwVarZzI.zza(uriZza, context, (View) zzceiVar, zzceiVar.zzi());
                    }
                } catch (zzapx unused) {
                    zzbza.zzj("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                va.b bVar = this.zzu;
                if (bVar == null || bVar.b()) {
                    zzt(new g("android.intent.action.VIEW", uriZza.toString(), null, null, null, null, null, null), true);
                } else {
                    this.zzu.a(str);
                }
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzA(zzcft zzcftVar) {
        this.zzi = zzcftVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzB(int i10, int i11) {
        zzbpz zzbpzVar = this.zzv;
        if (zzbpzVar != null) {
            zzbpzVar.zzd(i10, i11);
        }
    }

    public final void zzC(boolean z10) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzD(boolean z10) {
        synchronized (this.zzf) {
            this.zzr = z10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzE() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzp = true;
            zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcek
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzn();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzF(boolean z10) {
        synchronized (this.zzf) {
            this.zzq = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzG(zzcfu zzcfuVar) {
        this.zzj = zzcfuVar;
    }

    public final void zzH(String str, zzbhp zzbhpVar) {
        synchronized (this.zzf) {
            List list = (List) this.zze.get(str);
            if (list == null) {
                return;
            }
            list.remove(zzbhpVar);
        }
    }

    public final void zzI(String str, i iVar) {
        synchronized (this.zzf) {
            List<zzbhp> list = (List) this.zze.get(str);
            if (list == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (zzbhp zzbhpVar : list) {
                if (iVar.apply(zzbhpVar)) {
                    arrayList.add(zzbhpVar);
                }
            }
            list.removeAll(arrayList);
        }
    }

    public final boolean zzJ() {
        boolean z10;
        synchronized (this.zzf) {
            z10 = this.zzr;
        }
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final boolean zzK() {
        boolean z10;
        synchronized (this.zzf) {
            z10 = this.zzp;
        }
        return z10;
    }

    public final boolean zzL() {
        boolean z10;
        synchronized (this.zzf) {
            z10 = this.zzq;
        }
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzM(wa.a aVar, zzbgi zzbgiVar, k kVar, zzbgk zzbgkVar, r rVar, boolean z10, zzbhr zzbhrVar, va.b bVar, zzbqg zzbqgVar, zzbwb zzbwbVar, final zzeaf zzeafVar, final zzfff zzfffVar, zzdpi zzdpiVar, zzfdk zzfdkVar, zzbih zzbihVar, final zzdcc zzdccVar, zzbig zzbigVar, zzbia zzbiaVar) {
        zzbhp zzbhpVar;
        va.b bVar2 = bVar == null ? new va.b(this.zzc.getContext(), zzbwbVar) : bVar;
        this.zzv = new zzbpz(this.zzc, zzbqgVar);
        this.zza = zzbwbVar;
        zzbaj zzbajVar = zzbar.zzaL;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            zzz("/adMetadata", new zzbgh(zzbgiVar));
        }
        if (zzbgkVar != null) {
            zzz("/appEvent", new zzbgj(zzbgkVar));
        }
        zzz("/backButton", zzbho.zzj);
        zzz("/refresh", zzbho.zzk);
        zzz("/canOpenApp", zzbho.zzb);
        zzz("/canOpenURLs", zzbho.zza);
        zzz("/canOpenIntents", zzbho.zzc);
        zzz("/close", zzbho.zzd);
        zzz("/customClose", zzbho.zze);
        zzz("/instrument", zzbho.zzn);
        zzz("/delayPageLoaded", zzbho.zzp);
        zzz("/delayPageClosed", zzbho.zzq);
        zzz("/getLocationInfo", zzbho.zzr);
        zzz("/log", zzbho.zzg);
        zzz("/mraid", new zzbhv(bVar2, this.zzv, zzbqgVar));
        zzbqe zzbqeVar = this.zzt;
        if (zzbqeVar != null) {
            zzz("/mraidLoaded", zzbqeVar);
        }
        va.b bVar3 = bVar2;
        zzz("/open", new zzbhz(bVar2, this.zzv, zzeafVar, zzdpiVar, zzfdkVar));
        zzz("/precache", new zzccv());
        zzz("/touch", zzbho.zzi);
        zzz("/video", zzbho.zzl);
        zzz("/videoMeta", zzbho.zzm);
        if (zzeafVar == null || zzfffVar == null) {
            zzz("/click", zzbho.zza(zzdccVar));
            zzbhpVar = zzbho.zzf;
        } else {
            zzz("/click", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzeze
                @Override // com.google.android.gms.internal.ads.zzbhp
                public final void zza(Object obj, Map map) {
                    zzdcc zzdccVar2 = zzdccVar;
                    zzfff zzfffVar2 = zzfffVar;
                    zzeaf zzeafVar2 = zzeafVar;
                    zzcei zzceiVar = (zzcei) obj;
                    zzbho.zzd(map, zzdccVar2);
                    String str = (String) map.get("u");
                    if (str == null) {
                        zzbza.zzj("URL missing from click GMSG.");
                    } else {
                        zzfuj.zzq(zzbho.zzb(zzceiVar, str), new zzezf(zzceiVar, zzfffVar2, zzeafVar2), zzbzn.zza);
                    }
                }
            });
            zzbhpVar = new zzbhp() { // from class: com.google.android.gms.internal.ads.zzezd
                @Override // com.google.android.gms.internal.ads.zzbhp
                public final void zza(Object obj, Map map) {
                    zzfff zzfffVar2 = zzfffVar;
                    zzeaf zzeafVar2 = zzeafVar;
                    zzcdz zzcdzVar = (zzcdz) obj;
                    String str = (String) map.get("u");
                    if (str == null) {
                        zzbza.zzj("URL missing from httpTrack GMSG.");
                    } else if (!zzcdzVar.zzD().zzaj) {
                        zzfffVar2.zzc(str, null);
                    } else {
                        q.B.f17166j.getClass();
                        zzeafVar2.zzd(new zzeah(System.currentTimeMillis(), ((zzcff) zzcdzVar).zzP().zzb, str, 2));
                    }
                }
            };
        }
        zzz("/httpTrack", zzbhpVar);
        if (q.B.x.zzu(this.zzc.getContext())) {
            zzz("/logScionEvent", new zzbhu(this.zzc.getContext()));
        }
        if (zzbhrVar != null) {
            zzz("/setInterstitialProperties", new zzbhq(zzbhrVar, null));
        }
        zzbap zzbapVar = uVar.f17802c;
        if (zzbihVar != null && ((Boolean) zzbapVar.zzb(zzbar.zzif)).booleanValue()) {
            zzz("/inspectorNetworkExtras", zzbihVar);
        }
        if (((Boolean) zzbapVar.zzb(zzbar.zziy)).booleanValue() && zzbigVar != null) {
            zzz("/shareSheet", zzbigVar);
        }
        if (((Boolean) zzbapVar.zzb(zzbar.zziB)).booleanValue() && zzbiaVar != null) {
            zzz("/inspectorOutOfContextTest", zzbiaVar);
        }
        if (((Boolean) zzbapVar.zzb(zzbar.zzjE)).booleanValue()) {
            zzz("/bindPlayStoreOverlay", zzbho.zzu);
            zzz("/presentPlayStoreOverlay", zzbho.zzv);
            zzz("/expandPlayStoreOverlay", zzbho.zzw);
            zzz("/collapsePlayStoreOverlay", zzbho.zzx);
            zzz("/closePlayStoreOverlay", zzbho.zzy);
            if (((Boolean) zzbapVar.zzb(zzbar.zzcL)).booleanValue()) {
                zzz("/setPAIDPersonalizationEnabled", zzbho.zzA);
                zzz("/resetPAID", zzbho.zzz);
            }
        }
        this.zzg = aVar;
        this.zzh = kVar;
        this.zzk = zzbgiVar;
        this.zzl = zzbgkVar;
        this.zzs = rVar;
        this.zzu = bVar3;
        this.zzm = zzdccVar;
        this.zzn = z10;
        this.zzw = zzfffVar;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final WebResourceResponse zzc(String str, Map map) {
        zzavn zzavnVarZzb;
        try {
            if (((Boolean) zzbcm.zza.zze()).booleanValue() && this.zzw != null && "oda".equals(Uri.parse(str).getScheme())) {
                this.zzw.zzc(str, null);
                return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
            }
            String strZzc = zzbxh.zzc(str, this.zzc.getContext(), this.zzA);
            if (!strZzc.equals(str)) {
                return zzO(strZzc, map);
            }
            zzavq zzavqVarZza = zzavq.zza(Uri.parse(str));
            if (zzavqVarZza != null && (zzavnVarZzb = q.B.f17165i.zzb(zzavqVarZza)) != null && zzavnVarZzb.zze()) {
                return new WebResourceResponse("", "", zzavnVarZzb.zzc());
            }
            if (zzbyz.zzl() && ((Boolean) zzbcg.zzb.zze()).booleanValue()) {
                return zzO(str, map);
            }
            return null;
        } catch (Exception e4) {
            e = e4;
            q.B.f17163g.zzu(e, "AdWebViewClient.interceptRequest");
            return zzN();
        } catch (NoClassDefFoundError e10) {
            e = e10;
            q.B.f17163g.zzu(e, "AdWebViewClient.interceptRequest");
            return zzN();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final va.b zzd() {
        return this.zzu;
    }

    public final void zzg() {
        if (this.zzi != null && ((this.zzx && this.zzz <= 0) || this.zzy || this.zzo)) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue() && this.zzc.zzm() != null) {
                zzbbb.zza(this.zzc.zzm().zza(), this.zzc.zzk(), "awfllc");
            }
            zzcft zzcftVar = this.zzi;
            boolean z10 = false;
            if (!this.zzy && !this.zzo) {
                z10 = true;
            }
            zzcftVar.zza(z10);
            this.zzi = null;
        }
        this.zzc.zzac();
    }

    public final void zzh() {
        zzbwb zzbwbVar = this.zza;
        if (zzbwbVar != null) {
            zzbwbVar.zze();
            this.zza = null;
        }
        zzQ();
        synchronized (this.zzf) {
            this.zze.clear();
            this.zzg = null;
            this.zzh = null;
            this.zzi = null;
            this.zzj = null;
            this.zzk = null;
            this.zzl = null;
            this.zzn = false;
            this.zzp = false;
            this.zzq = false;
            this.zzs = null;
            this.zzu = null;
            this.zzt = null;
            zzbpz zzbpzVar = this.zzv;
            if (zzbpzVar != null) {
                zzbpzVar.zza(true);
                this.zzv = null;
            }
            this.zzw = null;
        }
    }

    public final void zzi(boolean z10) {
        this.zzA = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzj(final Uri uri) {
        String path = uri.getPath();
        List list = (List) this.zze.get(path);
        if (path == null || list == null) {
            x0.a("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzgo)).booleanValue() || q.B.f17163g.zzf() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zzbzn.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcej
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String str = strSubstring;
                    int i10 = zzcep.zzb;
                    q.B.f17163g.zzf().zze(str);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        zzbaj zzbajVar = zzbar.zzfg;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && this.zzB.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) uVar.f17802c.zzb(zzbar.zzfi)).intValue()) {
                x0.a("Parsing gmsg query params on BG thread: ".concat(path));
                h1 h1Var = q.B.f17160c;
                h1Var.getClass();
                zzfuj.zzq(zzfuj.zzj(new Callable() { // from class: ya.c1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        y0 y0Var = h1.f19160i;
                        h1 h1Var2 = va.q.B.f17160c;
                        return h1.i(uri);
                    }
                }, h1Var.f19167h), new zzcen(this, list, path, uri), zzbzn.zze);
                return;
            }
        }
        h1 h1Var2 = q.B.f17160c;
        zzP(h1.i(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzk() {
        zzawe zzaweVar = this.zzd;
        if (zzaweVar != null) {
            zzaweVar.zzc(Constants.CP_MAC_HEBREW);
        }
        this.zzy = true;
        zzg();
        this.zzc.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzl() {
        synchronized (this.zzf) {
        }
        this.zzz++;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzm() {
        this.zzz--;
        zzg();
    }

    public final void zzn() {
        this.zzc.zzaa();
        com.google.android.gms.ads.internal.overlay.b bVarZzL = this.zzc.zzL();
        if (bVarZzL != null) {
            bVarZzL.f7068k.removeView(bVarZzL.f7062e);
            bVarZzL.K(true);
        }
    }

    public final /* synthetic */ void zzo(View view, zzbwb zzbwbVar, int i10) {
        zzR(view, zzbwbVar, i10 - 1);
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzp(int i10, int i11, boolean z10) {
        zzbqe zzbqeVar = this.zzt;
        if (zzbqeVar != null) {
            zzbqeVar.zzb(i10, i11);
        }
        zzbpz zzbpzVar = this.zzv;
        if (zzbpzVar != null) {
            zzbpzVar.zzc(i10, i11, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfv
    public final void zzq() {
        zzbwb zzbwbVar = this.zza;
        if (zzbwbVar != null) {
            WebView webViewZzG = this.zzc.zzG();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.f.b(webViewZzG)) {
                zzR(webViewZzG, zzbwbVar, 10);
                return;
            }
            zzQ();
            zzcem zzcemVar = new zzcem(this, zzbwbVar);
            this.zzC = zzcemVar;
            ((View) this.zzc).addOnAttachStateChangeListener(zzcemVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzr() {
        zzdcc zzdccVar = this.zzm;
        if (zzdccVar != null) {
            zzdccVar.zzr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzs() {
        zzdcc zzdccVar = this.zzm;
        if (zzdccVar != null) {
            zzdccVar.zzs();
        }
    }

    public final void zzt(g gVar, boolean z10) {
        boolean zZzaA = this.zzc.zzaA();
        boolean zZzS = zzS(zZzaA, this.zzc);
        boolean z11 = true;
        if (!zZzS && z10) {
            z11 = false;
        }
        zzw(new AdOverlayInfoParcel(gVar, zZzS ? null : this.zzg, zZzaA ? null : this.zzh, this.zzs, this.zzc.zzn(), this.zzc, z11 ? null : this.zzm));
    }

    public final void zzu(h0 h0Var, zzeaf zzeafVar, zzdpi zzdpiVar, zzfdk zzfdkVar, String str, String str2, int i10) {
        zzcei zzceiVar = this.zzc;
        zzw(new AdOverlayInfoParcel(zzceiVar, zzceiVar.zzn(), h0Var, zzeafVar, zzdpiVar, zzfdkVar, str, str2));
    }

    public final void zzv(boolean z10, int i10, boolean z11) {
        boolean zZzS = zzS(this.zzc.zzaA(), this.zzc);
        boolean z12 = true;
        if (!zZzS && z11) {
            z12 = false;
        }
        wa.a aVar = zZzS ? null : this.zzg;
        k kVar = this.zzh;
        r rVar = this.zzs;
        zzcei zzceiVar = this.zzc;
        zzw(new AdOverlayInfoParcel(aVar, kVar, rVar, zzceiVar, z10, i10, zzceiVar.zzn(), z12 ? null : this.zzm));
    }

    public final void zzw(AdOverlayInfoParcel adOverlayInfoParcel) {
        g gVar;
        zzbpz zzbpzVar = this.zzv;
        boolean zZze = zzbpzVar != null ? zzbpzVar.zze() : false;
        rb.a aVar = q.B.f17159b;
        rb.a.v0(this.zzc.getContext(), adOverlayInfoParcel, !zZze);
        zzbwb zzbwbVar = this.zza;
        if (zzbwbVar != null) {
            String str = adOverlayInfoParcel.f7043l;
            if (str == null && (gVar = adOverlayInfoParcel.f7033a) != null) {
                str = gVar.f18747b;
            }
            zzbwbVar.zzh(str);
        }
    }

    public final void zzx(boolean z10, int i10, String str, boolean z11) {
        boolean zZzaA = this.zzc.zzaA();
        boolean zZzS = zzS(zZzaA, this.zzc);
        boolean z12 = true;
        if (!zZzS && z11) {
            z12 = false;
        }
        wa.a aVar = zZzS ? null : this.zzg;
        zzceo zzceoVar = zZzaA ? null : new zzceo(this.zzc, this.zzh);
        zzbgi zzbgiVar = this.zzk;
        zzbgk zzbgkVar = this.zzl;
        r rVar = this.zzs;
        zzcei zzceiVar = this.zzc;
        zzw(new AdOverlayInfoParcel(aVar, zzceoVar, zzbgiVar, zzbgkVar, rVar, zzceiVar, z10, i10, str, zzceiVar.zzn(), z12 ? null : this.zzm));
    }

    public final void zzy(boolean z10, int i10, String str, String str2, boolean z11) {
        boolean zZzaA = this.zzc.zzaA();
        boolean zZzS = zzS(zZzaA, this.zzc);
        boolean z12 = true;
        if (!zZzS && z11) {
            z12 = false;
        }
        wa.a aVar = zZzS ? null : this.zzg;
        zzceo zzceoVar = zZzaA ? null : new zzceo(this.zzc, this.zzh);
        zzbgi zzbgiVar = this.zzk;
        zzbgk zzbgkVar = this.zzl;
        r rVar = this.zzs;
        zzcei zzceiVar = this.zzc;
        zzw(new AdOverlayInfoParcel(aVar, zzceoVar, zzbgiVar, zzbgkVar, rVar, zzceiVar, z10, i10, str, str2, zzceiVar.zzn(), z12 ? null : this.zzm));
    }

    public final void zzz(String str, zzbhp zzbhpVar) {
        synchronized (this.zzf) {
            List copyOnWriteArrayList = (List) this.zze.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                this.zze.put(str, copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(zzbhpVar);
        }
    }
}
