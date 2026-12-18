package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.google.android.gms.internal.ads.zzbar;
import com.my.target.ads.Reward;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import lb.h;
import org.json.JSONException;
import org.json.JSONObject;
import qb.i;
import va.k;
import va.q;
import wa.s;
import wa.u;
import xa.g;
import ya.h0;
import ya.h1;
import ya.p0;
import ya.s0;
import ya.w0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
@SuppressLint({"ViewConstructor"})
final class zzcfb extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, zzcei {
    public static final /* synthetic */ int zza = 0;

    @GuardedBy("this")
    private boolean zzA;

    @GuardedBy("this")
    private boolean zzB;

    @GuardedBy("this")
    private zzbdk zzC;

    @GuardedBy("this")
    private zzbdi zzD;

    @GuardedBy("this")
    private zzaus zzE;

    @GuardedBy("this")
    private int zzF;

    @GuardedBy("this")
    private int zzG;
    private zzbbg zzH;
    private final zzbbg zzI;
    private zzbbg zzJ;
    private final zzbbh zzK;
    private int zzL;

    @GuardedBy("this")
    private com.google.android.gms.ads.internal.overlay.b zzM;

    @GuardedBy("this")
    private boolean zzN;
    private final w0 zzO;
    private int zzP;
    private int zzQ;
    private int zzR;
    private int zzS;
    private Map zzT;
    private final WindowManager zzU;
    private final zzawe zzV;
    private final zzcfw zzb;
    private final zzapw zzc;
    private final zzbbt zzd;
    private final zzbzg zze;
    private k zzf;
    private final va.a zzg;
    private final DisplayMetrics zzh;
    private final float zzi;
    private zzeyc zzj;
    private zzeyf zzk;
    private boolean zzl;
    private boolean zzm;
    private zzcep zzn;

    @GuardedBy("this")
    private com.google.android.gms.ads.internal.overlay.b zzo;

    @GuardedBy("this")
    private sb.a zzp;

    @GuardedBy("this")
    private zzcfx zzq;

    @GuardedBy("this")
    private final String zzr;

    @GuardedBy("this")
    private boolean zzs;

    @GuardedBy("this")
    private boolean zzt;

    @GuardedBy("this")
    private boolean zzu;

    @GuardedBy("this")
    private boolean zzv;

    @GuardedBy("this")
    private Boolean zzw;

    @GuardedBy("this")
    private boolean zzx;

    @GuardedBy("this")
    private final String zzy;

    @GuardedBy("this")
    private zzcfe zzz;

    public zzcfb(zzcfw zzcfwVar, zzcfx zzcfxVar, String str, boolean z10, boolean z11, zzapw zzapwVar, zzbbt zzbbtVar, zzbzg zzbzgVar, zzbbj zzbbjVar, k kVar, va.a aVar, zzawe zzaweVar, zzeyc zzeycVar, zzeyf zzeyfVar) {
        zzeyf zzeyfVar2;
        super(zzcfwVar);
        this.zzl = false;
        this.zzm = false;
        this.zzx = true;
        this.zzy = "";
        this.zzP = -1;
        this.zzQ = -1;
        this.zzR = -1;
        this.zzS = -1;
        this.zzb = zzcfwVar;
        this.zzq = zzcfxVar;
        this.zzr = str;
        this.zzu = z10;
        this.zzc = zzapwVar;
        this.zzd = zzbbtVar;
        this.zze = zzbzgVar;
        this.zzf = kVar;
        this.zzg = aVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.zzU = windowManager;
        h1 h1Var = q.B.f17160c;
        DisplayMetrics displayMetricsD = h1.D(windowManager);
        this.zzh = displayMetricsD;
        this.zzi = displayMetricsD.density;
        this.zzV = zzaweVar;
        this.zzj = zzeycVar;
        this.zzk = zzeyfVar;
        this.zzO = new w0(zzcfwVar.zza(), this, this);
        setBackgroundColor(0);
        final WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e4) {
            zzbza.zzh("Unable to enable Javascript.", e4);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        zzbaj zzbajVar = zzbar.zzjK;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        q qVar = q.B;
        settings.setUserAgentString(qVar.f17160c.t(zzcfwVar, zzbzgVar.zza));
        final Context context = getContext();
        p0.a(context, new Callable() { // from class: ya.d1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y0 y0Var = h1.f19160i;
                String absolutePath = context.getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath();
                WebSettings webSettings = settings;
                webSettings.setDatabasePath(absolutePath);
                webSettings.setDatabaseEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setDisplayZoomControls(false);
                webSettings.setBuiltInZoomControls(true);
                webSettings.setSupportZoom(true);
                if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzaE)).booleanValue()) {
                    webSettings.setTextZoom(100);
                }
                webSettings.setAllowContentAccess(false);
                return Boolean.TRUE;
            }
        });
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        zzaS();
        Context contextCreatePackageContext = null;
        addJavascriptInterface(new zzcfi(this, new zzcfh(this), null), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        zzba();
        zzbbh zzbbhVar = new zzbbh(new zzbbj(true, "make_wv", this.zzr));
        this.zzK = zzbbhVar;
        zzbbhVar.zza().zzc(null);
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzbG)).booleanValue() && (zzeyfVar2 = this.zzk) != null && zzeyfVar2.zzb != null) {
            zzbbhVar.zza().zzd("gqi", this.zzk.zzb);
        }
        zzbbhVar.zza();
        zzbbg zzbbgVarZzf = zzbbj.zzf();
        this.zzI = zzbbgVarZzf;
        zzbbhVar.zzb("native:view_create", zzbbgVarZzf);
        this.zzJ = null;
        this.zzH = null;
        if (s0.f19220b == null) {
            s0.f19220b = new s0();
        }
        s0 s0Var = s0.f19220b;
        s0Var.getClass();
        x0.a("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(zzcfwVar);
        if (!defaultUserAgent.equals(s0Var.f19221a)) {
            AtomicBoolean atomicBoolean = h.f13926a;
            try {
                contextCreatePackageContext = zzcfwVar.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (contextCreatePackageContext == null) {
                zzcfwVar.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(zzcfwVar)).apply();
            }
            s0Var.f19221a = defaultUserAgent;
        }
        x0.a("User agent is updated.");
        qVar.f17163g.zzr();
    }

    private final synchronized void zzaS() {
        zzeyc zzeycVar = this.zzj;
        if (zzeycVar != null && zzeycVar.zzan) {
            zzbza.zze("Disabling hardware acceleration on an overlay.");
            zzaU();
            return;
        }
        if (!this.zzu && !this.zzq.zzi()) {
            zzbza.zze("Enabling hardware acceleration on an AdView.");
            zzaW();
            return;
        }
        zzbza.zze("Enabling hardware acceleration on an overlay.");
        zzaW();
    }

    private final synchronized void zzaT() {
        if (this.zzN) {
            return;
        }
        this.zzN = true;
        q.B.f17163g.zzq();
    }

    private final synchronized void zzaU() {
        if (!this.zzv) {
            setLayerType(1, null);
        }
        this.zzv = true;
    }

    private final void zzaV(boolean z10) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z10 ? "0" : "1");
        zzd("onAdVisibilityChanged", map);
    }

    private final synchronized void zzaW() {
        if (this.zzv) {
            setLayerType(0, null);
        }
        this.zzv = false;
    }

    private final synchronized void zzaX(String str) {
        try {
            super.loadUrl("about:blank");
        } catch (Throwable th2) {
            q.B.f17163g.zzu(th2, "AdWebViewImpl.loadUrlUnsafe");
            zzbza.zzk("Could not call loadUrl in destroy(). ", th2);
        }
    }

    private final void zzaY() {
        zzbbb.zza(this.zzK.zza(), this.zzI, "aeh2");
    }

    private final synchronized void zzaZ() {
        Map map = this.zzT;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((zzccu) it.next()).release();
            }
        }
        this.zzT = null;
    }

    private final void zzba() {
        zzbbh zzbbhVar = this.zzK;
        if (zzbbhVar == null) {
            return;
        }
        zzbbj zzbbjVarZza = zzbbhVar.zza();
        zzbaz zzbazVarZzf = q.B.f17163g.zzf();
        if (zzbazVarZzf != null) {
            zzbazVarZzf.zzf(zzbbjVarZza);
        }
    }

    private final synchronized void zzbb() {
        Boolean boolZzk = q.B.f17163g.zzk();
        this.zzw = boolZzk;
        if (boolZzk == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                zzaQ(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                zzaQ(Boolean.FALSE);
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final synchronized void destroy() {
        View decorView;
        zzba();
        w0 w0Var = this.zzO;
        w0Var.f19236e = false;
        Activity activity = w0Var.f19234b;
        if (activity != null && w0Var.f19235c) {
            Window window = activity.getWindow();
            ViewTreeObserver viewTreeObserver = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(w0Var.f19237f);
            }
            w0Var.f19235c = false;
        }
        com.google.android.gms.ads.internal.overlay.b bVar = this.zzo;
        if (bVar != null) {
            bVar.zzb();
            this.zzo.zzl();
            this.zzo = null;
        }
        this.zzp = null;
        this.zzn.zzh();
        this.zzE = null;
        this.zzf = null;
        setOnClickListener(null);
        setOnTouchListener(null);
        if (this.zzt) {
            return;
        }
        q.B.f17180z.zzd(this);
        zzaZ();
        this.zzt = true;
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjg)).booleanValue()) {
            x0.a("Destroying the WebView immediately...");
            zzU();
        } else {
            x0.a("Initiating WebView self destruct sequence in 3...");
            x0.a("Loading blank page in WebView, 2...");
            zzaX("about:blank");
        }
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (!zzaz()) {
            super.evaluateJavascript(str, valueCallback);
            return;
        }
        zzbza.zzl("#004 The webview is destroyed. Ignoring action.", null);
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.zzt) {
                        this.zzn.zzh();
                        q.B.f17180z.zzd(this);
                        zzaZ();
                        zzaT();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.finalize();
        } catch (Throwable th3) {
            super.finalize();
            throw th3;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final synchronized void loadData(String str, String str2, String str3) {
        if (zzaz()) {
            zzbza.zzj("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (zzaz()) {
            zzbza.zzj("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final synchronized void loadUrl(String str) {
        if (zzaz()) {
            zzbza.zzj("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            super.loadUrl(str);
        } catch (Throwable th2) {
            q.B.f17163g.zzu(th2, "AdWebViewImpl.loadUrl");
            zzbza.zzk("Could not call loadUrl. ", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei, wa.a
    public final void onAdClicked() {
        zzcep zzcepVar = this.zzn;
        if (zzcepVar != null) {
            zzcepVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z10 = true;
        if (!zzaz()) {
            w0 w0Var = this.zzO;
            w0Var.d = true;
            if (w0Var.f19236e) {
                w0Var.a();
            }
        }
        boolean z11 = this.zzA;
        zzcep zzcepVar = this.zzn;
        if (zzcepVar == null || !zzcepVar.zzL()) {
            z10 = z11;
        } else {
            if (!this.zzB) {
                this.zzn.zza();
                this.zzn.zzb();
                this.zzB = true;
            }
            zzaR();
        }
        zzaV(z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        zzcep zzcepVar;
        View decorView;
        synchronized (this) {
            try {
                if (!zzaz()) {
                    w0 w0Var = this.zzO;
                    w0Var.d = false;
                    Activity activity = w0Var.f19234b;
                    if (activity != null && w0Var.f19235c) {
                        Window window = activity.getWindow();
                        ViewTreeObserver viewTreeObserver = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.removeOnGlobalLayoutListener(w0Var.f19237f);
                        }
                        w0Var.f19235c = false;
                    }
                }
                super.onDetachedFromWindow();
                if (this.zzB && (zzcepVar = this.zzn) != null && zzcepVar.zzL() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    this.zzn.zza();
                    this.zzn.zzb();
                    this.zzB = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        zzaV(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            h1 h1Var = q.B.f17160c;
            h1.n(getContext(), intent);
        } catch (ActivityNotFoundException unused) {
            zzbza.zze("Couldn't find an Activity to view url/mimetype: " + str + " / " + str4);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    @TargetApi(21)
    public final void onDraw(Canvas canvas) {
        if (zzaz()) {
            return;
        }
        if (Build.VERSION.SDK_INT == 21 && canvas.isHardwareAccelerated() && !isAttachedToWindow()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zZzaR = zzaR();
        com.google.android.gms.ads.internal.overlay.b bVarZzL = zzL();
        if (bVarZzL != null && zZzaR && bVarZzL.f7069l) {
            bVarZzL.f7069l = false;
            bVarZzL.f7061c.zzX();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0084 A[Catch: all -> 0x01e2, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:9:0x000f, B:11:0x0015, B:13:0x0019, B:16:0x0023, B:18:0x002b, B:21:0x0030, B:23:0x0038, B:25:0x004a, B:28:0x004f, B:30:0x0056, B:34:0x0060, B:37:0x0065, B:40:0x0077, B:48:0x008e, B:42:0x007f, B:45:0x0084, B:51:0x009b, B:53:0x00a3, B:55:0x00b5, B:58:0x00ba, B:60:0x00d6, B:62:0x00df, B:61:0x00db, B:65:0x00e4, B:67:0x00ec, B:70:0x00f7, B:79:0x011d, B:81:0x0124, B:86:0x012c, B:88:0x013e, B:90:0x014c, B:94:0x0159, B:97:0x015e, B:99:0x01a4, B:100:0x01a8, B:102:0x01af, B:107:0x01bc, B:109:0x01c2, B:110:0x01c5, B:112:0x01c9, B:113:0x01d2, B:116:0x01dd), top: B:122:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final synchronized void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        if (zzaz()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.zzu && !this.zzq.zzf()) {
            if (this.zzq.zzh()) {
                super.onMeasure(i10, i11);
                return;
            }
            if (this.zzq.zzj()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzds)).booleanValue()) {
                    super.onMeasure(i10, i11);
                    return;
                }
                zzcfe zzcfeVarZzq = zzq();
                float fZze = zzcfeVarZzq != null ? zzcfeVarZzq.zze() : 0.0f;
                if (fZze == 0.0f) {
                    super.onMeasure(i10, i11);
                    return;
                }
                int size = View.MeasureSpec.getSize(i10);
                int size2 = View.MeasureSpec.getSize(i11);
                float f10 = size2 * fZze;
                int i16 = (int) (size / fZze);
                if (size2 != 0) {
                    i12 = (int) f10;
                    if (size == 0) {
                        i15 = size;
                    } else if (i12 != 0) {
                        i16 = (int) (i12 / fZze);
                        i13 = size2;
                        i14 = i12;
                        i15 = i14;
                    }
                    i13 = size2;
                    i14 = i12;
                } else if (i16 != 0) {
                    i14 = (int) (i16 * fZze);
                    i15 = size;
                    i13 = i16;
                } else {
                    size2 = 0;
                    i12 = (int) f10;
                    if (size == 0) {
                        i15 = size;
                    } else if (i12 != 0) {
                        i16 = (int) (i12 / fZze);
                        i13 = size2;
                        i14 = i12;
                        i15 = i14;
                    }
                    i13 = size2;
                    i14 = i12;
                }
                setMeasuredDimension(Math.min(i14, i15), Math.min(i16, i13));
                return;
            }
            if (this.zzq.zzg()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzdy)).booleanValue()) {
                    super.onMeasure(i10, i11);
                    return;
                }
                zzad("/contentHeight", new zzcez(this));
                zzaO("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f11 = this.zzh.density;
                int size3 = View.MeasureSpec.getSize(i10);
                int i17 = this.zzG;
                setMeasuredDimension(size3, i17 != -1 ? (int) (i17 * f11) : View.MeasureSpec.getSize(i11));
                return;
            }
            if (this.zzq.zzi()) {
                DisplayMetrics displayMetrics = this.zzh;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i10);
            int size4 = View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size5 = View.MeasureSpec.getSize(i11);
            int i18 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            int i19 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i18 = size5;
            }
            zzcfx zzcfxVar = this.zzq;
            boolean z10 = zzcfxVar.zzb > i19 || zzcfxVar.zza > i18;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzeW)).booleanValue()) {
                zzcfx zzcfxVar2 = this.zzq;
                float f12 = zzcfxVar2.zzb;
                float f13 = this.zzi;
                z10 &= f12 / f13 <= ((float) i19) / f13 && ((float) zzcfxVar2.zza) / f13 <= ((float) i18) / f13;
            }
            if (!z10) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.zzm) {
                    this.zzV.zzc(Constants.CP_MAC_CHINESE_TRADITIONAL);
                    this.zzm = true;
                }
                zzcfx zzcfxVar3 = this.zzq;
                setMeasuredDimension(zzcfxVar3.zzb, zzcfxVar3.zza);
                return;
            }
            zzcfx zzcfxVar4 = this.zzq;
            float f14 = zzcfxVar4.zzb;
            float f15 = this.zzi;
            zzbza.zzj("Not enough space to show ad. Needs " + ((int) (f14 / f15)) + "x" + ((int) (zzcfxVar4.zza / f15)) + " dp, but only has " + ((int) (size4 / f15)) + "x" + ((int) (size5 / f15)) + " dp.");
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            if (this.zzl) {
                return;
            }
            this.zzV.zzc(Constants.CP_MAC_JAPAN);
            this.zzl = true;
            return;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final void onPause() {
        if (zzaz()) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception e4) {
            zzbza.zzh("Could not pause webview.", e4);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final void onResume() {
        if (zzaz()) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception e4) {
            zzbza.zzh("Could not resume webview.", e4);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.zzn.zzL() || this.zzn.zzJ()) {
            zzapw zzapwVar = this.zzc;
            if (zzapwVar != null) {
                zzapwVar.zzd(motionEvent);
            }
            zzbbt zzbbtVar = this.zzd;
            if (zzbbtVar != null) {
                zzbbtVar.zzb(motionEvent);
            }
        } else {
            synchronized (this) {
                zzbdk zzbdkVar = this.zzC;
                if (zzbdkVar != null) {
                    zzbdkVar.zzd(motionEvent);
                }
            }
        }
        if (zzaz()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcei
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof zzcep) {
            this.zzn = (zzcep) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (zzaz()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e4) {
            zzbza.zzh("Could not stop loading webview.", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final synchronized void zzA(int i10) {
        this.zzL = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzB(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final synchronized void zzC(zzcfe zzcfeVar) {
        if (this.zzz != null) {
            zzbza.zzg("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.zzz = zzcfeVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcdz
    public final zzeyc zzD() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final Context zzE() {
        return this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfs
    public final View zzF() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final WebView zzG() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final WebViewClient zzH() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfq
    public final zzapw zzI() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized zzaus zzJ() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized zzbdk zzK() {
        return this.zzC;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized com.google.android.gms.ads.internal.overlay.b zzL() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized com.google.android.gms.ads.internal.overlay.b zzM() {
        return this.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final /* synthetic */ zzcfv zzN() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfp
    public final synchronized zzcfx zzO() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcff
    public final zzeyf zzP() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized sb.a zzQ() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final zzfut zzR() {
        zzbbt zzbbtVar = this.zzd;
        return zzbbtVar == null ? zzfuj.zzh(null) : zzbbtVar.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized String zzS() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzT(zzeyc zzeycVar, zzeyf zzeyfVar) {
        this.zzj = zzeycVar;
        this.zzk = zzeyfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzU() {
        x0.a("Destroying WebView!");
        zzaT();
        h1.f19160i.post(new zzcfa(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzV() {
        zzaY();
        HashMap map = new HashMap(1);
        map.put("version", this.zze.zza);
        zzd("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzW(int i10) {
        if (i10 == 0) {
            zzbbb.zza(this.zzK.zza(), this.zzI, "aebb2");
        }
        zzaY();
        this.zzK.zza();
        this.zzK.zza().zzd("close_type", String.valueOf(i10));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i10));
        map.put("version", this.zze.zza);
        zzd("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzX() {
        if (this.zzH == null) {
            zzbbb.zza(this.zzK.zza(), this.zzI, "aes2");
            this.zzK.zza();
            zzbbg zzbbgVarZzf = zzbbj.zzf();
            this.zzH = zzbbgVarZzf;
            this.zzK.zzb("native:view_show", zzbbgVarZzf);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.zze.zza);
        zzd("onshow", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzY() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzZ(boolean z10) {
        this.zzn.zzi(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zza(String str) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized boolean zzaA() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzaB() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized boolean zzaC() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaD(g gVar, boolean z10) {
        this.zzn.zzt(gVar, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaE(h0 h0Var, zzeaf zzeafVar, zzdpi zzdpiVar, zzfdk zzfdkVar, String str, String str2, int i10) {
        this.zzn.zzu(h0Var, zzeafVar, zzdpiVar, zzfdkVar, str, str2, 14);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaF(boolean z10, int i10, boolean z11) {
        this.zzn.zzv(z10, i10, z11);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaG(boolean z10, int i10, String str, boolean z11) {
        this.zzn.zzx(z10, i10, str, z11);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaH(boolean z10, int i10, String str, String str2, boolean z11) {
        this.zzn.zzy(z10, i10, str, str2, z11);
    }

    public final zzcep zzaJ() {
        return this.zzn;
    }

    public final synchronized Boolean zzaK() {
        return this.zzw;
    }

    public final synchronized void zzaN(String str, ValueCallback valueCallback) {
        if (zzaz()) {
            zzbza.zzj("#004 The webview is destroyed. Ignoring action.");
        } else {
            evaluateJavascript(str, null);
        }
    }

    public final void zzaO(String str) {
        if (zzaK() == null) {
            zzbb();
        }
        if (zzaK().booleanValue()) {
            zzaN(str, null);
        } else {
            zzaP("javascript:".concat(str));
        }
    }

    public final synchronized void zzaP(String str) {
        if (zzaz()) {
            zzbza.zzj("#004 The webview is destroyed. Ignoring action.");
        } else {
            loadUrl(str);
        }
    }

    public final void zzaQ(Boolean bool) {
        synchronized (this) {
            this.zzw = bool;
        }
        q.B.f17163g.zzv(bool);
    }

    public final boolean zzaR() {
        int i10;
        int iZzw;
        if (!this.zzn.zzK() && !this.zzn.zzL()) {
            return false;
        }
        s sVar = s.f17771f;
        zzbyt zzbytVar = sVar.f17772a;
        DisplayMetrics displayMetrics = this.zzh;
        int iZzw2 = zzbyt.zzw(displayMetrics, displayMetrics.widthPixels);
        zzbyt zzbytVar2 = sVar.f17772a;
        DisplayMetrics displayMetrics2 = this.zzh;
        int iZzw3 = zzbyt.zzw(displayMetrics2, displayMetrics2.heightPixels);
        Activity activityZza = this.zzb.zza();
        if (activityZza == null || activityZza.getWindow() == null) {
            i10 = iZzw2;
            iZzw = iZzw3;
        } else {
            h1 h1Var = q.B.f17160c;
            int[] iArrK = h1.k(activityZza);
            zzbyt zzbytVar3 = sVar.f17772a;
            int iZzw4 = zzbyt.zzw(this.zzh, iArrK[0]);
            zzbyt zzbytVar4 = sVar.f17772a;
            iZzw = zzbyt.zzw(this.zzh, iArrK[1]);
            i10 = iZzw4;
        }
        int i11 = this.zzQ;
        if (i11 == iZzw2 && this.zzP == iZzw3 && this.zzR == i10 && this.zzS == iZzw) {
            return false;
        }
        boolean z10 = (i11 == iZzw2 && this.zzP == iZzw3) ? false : true;
        this.zzQ = iZzw2;
        this.zzP = iZzw3;
        this.zzR = i10;
        this.zzS = iZzw;
        new zzbqf(this, "").zzi(iZzw2, iZzw3, i10, iZzw, this.zzh.density, this.zzU.getDefaultDisplay().getRotation());
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzaa() {
        w0 w0Var = this.zzO;
        w0Var.f19236e = true;
        if (w0Var.d) {
            w0Var.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzab(String str, String str2, String str3) {
        String str4;
        if (zzaz()) {
            zzbza.zzj("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        String[] strArr = new String[1];
        String str5 = (String) u.d.f17802c.zzb(zzbar.zzN);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", str5);
            jSONObject.put("sdk", "Google Mobile Ads");
            jSONObject.put("sdkVersion", "12.4.51-000");
            str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
        } catch (JSONException e4) {
            zzbza.zzk("Unable to build MRAID_ENV", e4);
            str4 = null;
        }
        strArr[0] = str4;
        super.loadDataWithBaseURL(str, zzcfo.zza(str2, strArr), "text/html", "UTF-8", null);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzac() {
        if (this.zzJ == null) {
            this.zzK.zza();
            zzbbg zzbbgVarZzf = zzbbj.zzf();
            this.zzJ = zzbbgVarZzf;
            this.zzK.zzb("native:view_load", zzbbgVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzad(String str, zzbhp zzbhpVar) {
        zzcep zzcepVar = this.zzn;
        if (zzcepVar != null) {
            zzcepVar.zzz(str, zzbhpVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzae() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzaf(com.google.android.gms.ads.internal.overlay.b bVar) {
        this.zzo = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzag(zzcfx zzcfxVar) {
        this.zzq = zzcfxVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzah(zzaus zzausVar) {
        this.zzE = zzausVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzai(boolean z10) {
        this.zzx = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzaj() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzak(Context context) {
        this.zzb.setBaseContext(context);
        this.zzO.f19234b = this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzal(boolean z10) {
        com.google.android.gms.ads.internal.overlay.b bVar = this.zzo;
        if (bVar != null) {
            bVar.L(this.zzn.zzK(), z10);
        } else {
            this.zzs = z10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzam(zzbdi zzbdiVar) {
        this.zzD = zzbdiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzan(boolean z10) {
        boolean z11 = this.zzu;
        this.zzu = z10;
        zzaS();
        if (z10 != z11) {
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzO)).booleanValue() || !this.zzq.zzi()) {
                new zzbqf(this, "").zzk(true != z10 ? Reward.DEFAULT : "expanded");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzao(zzbdk zzbdkVar) {
        this.zzC = zzbdkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzap(sb.a aVar) {
        this.zzp = aVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzaq(int i10) {
        com.google.android.gms.ads.internal.overlay.b bVar = this.zzo;
        if (bVar != null) {
            bVar.M(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzar(com.google.android.gms.ads.internal.overlay.b bVar) {
        this.zzM = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzas(boolean z10) {
        com.google.android.gms.ads.internal.overlay.b bVar;
        int i10 = this.zzF + (true != z10 ? -1 : 1);
        this.zzF = i10;
        if (i10 > 0 || (bVar = this.zzo) == null) {
            return;
        }
        bVar.zzC();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[Catch: all -> 0x001b, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0007, B:9:0x000d, B:11:0x0014, B:10:0x0010), top: B:19:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0019 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:8:0x000b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:9:0x000d A[Catch: all -> 0x001b, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0007, B:9:0x000d, B:11:0x0014, B:10:0x0010), top: B:19:0x0004 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x0019, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized void zzat(boolean z10) {
        com.google.android.gms.ads.internal.overlay.b bVar;
        xa.h hVar;
        int i10 = 0;
        if (!z10) {
            bVar = this.zzo;
            if (bVar != null) {
                if (z10) {
                    hVar = bVar.f7068k;
                } else {
                    hVar = bVar.f7068k;
                    i10 = -16777216;
                }
                hVar.setBackgroundColor(i10);
                return;
            }
            return;
        }
        setBackgroundColor(0);
        bVar = this.zzo;
        if (bVar != null) {
            if (z10) {
                hVar = bVar.f7068k;
            } else {
                hVar = bVar.f7068k;
                i10 = -16777216;
            }
            hVar.setBackgroundColor(i10);
            return;
        }
        return;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzau(String str, zzbhp zzbhpVar) {
        zzcep zzcepVar = this.zzn;
        if (zzcepVar != null) {
            zzcepVar.zzH(str, zzbhpVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzav(String str, i iVar) {
        zzcep zzcepVar = this.zzn;
        if (zzcepVar != null) {
            zzcepVar.zzI(str, iVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized boolean zzaw() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized boolean zzax() {
        return this.zzF > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzay(final boolean z10, final int i10) {
        destroy();
        this.zzV.zzb(new zzawd() { // from class: com.google.android.gms.internal.ads.zzcey
            @Override // com.google.android.gms.internal.ads.zzawd
            public final void zza(zzaxt zzaxtVar) {
                boolean z11 = z10;
                int i11 = i10;
                int i12 = zzcfb.zza;
                zzazy zzazyVarZza = zzazz.zza();
                if (zzazyVarZza.zzc() != z11) {
                    zzazyVarZza.zza(z11);
                }
                zzazyVarZza.zzb(i11);
                zzaxtVar.zzj((zzazz) zzazyVarZza.zzal());
            }
        });
        this.zzV.zzc(Constants.CP_MAC_KOREAN);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final synchronized boolean zzaz() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zzb(String str, String str2) {
        zzaO(str + "(" + str2 + ");");
    }

    @Override // com.google.android.gms.internal.ads.zzcei, va.k
    public final synchronized void zzbj() {
        k kVar = this.zzf;
        if (kVar != null) {
            kVar.zzbj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei, va.k
    public final synchronized void zzbk() {
        k kVar = this.zzf;
        if (kVar != null) {
            kVar.zzbk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final synchronized String zzbl() {
        zzeyf zzeyfVar = this.zzk;
        if (zzeyfVar == null) {
            return null;
        }
        return zzeyfVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final synchronized String zzbm() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzatf
    public final void zzc(zzate zzateVar) {
        boolean z10;
        synchronized (this) {
            z10 = zzateVar.zzj;
            this.zzA = z10;
        }
        zzaV(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzbki
    public final void zzd(String str, Map map) {
        try {
            zze(str, s.f17771f.f17772a.zzj(map));
        } catch (JSONException unused) {
            zzbza.zzj("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbki
    public final void zze(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder sbL = a.a.l("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        zzbza.zze("Dispatching AFMA event: ".concat(sbL.toString()));
        zzaO(sbL.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final synchronized int zzf() {
        return this.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final int zzg() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final int zzh() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfj, com.google.android.gms.internal.ads.zzcbj
    public final Activity zzi() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final va.a zzj() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final zzbbg zzk() {
        return this.zzI;
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zzl(String str, JSONObject jSONObject) {
        zzb(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final zzbbh zzm() {
        return this.zzK;
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfr, com.google.android.gms.internal.ads.zzcbj
    public final zzbzg zzn() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final zzcay zzo() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final synchronized zzccu zzp(String str) {
        Map map = this.zzT;
        if (map == null) {
            return null;
        }
        return (zzccu) map.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final synchronized zzcfe zzq() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzr() {
        zzcep zzcepVar = this.zzn;
        if (zzcepVar != null) {
            zzcepVar.zzr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzs() {
        zzcep zzcepVar = this.zzn;
        if (zzcepVar != null) {
            zzcepVar.zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final synchronized void zzt(String str, zzccu zzccuVar) {
        if (this.zzT == null) {
            this.zzT = new HashMap();
        }
        this.zzT.put(str, zzccuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzu() {
        com.google.android.gms.ads.internal.overlay.b bVarZzL = zzL();
        if (bVarZzL != null) {
            bVarZzL.f7068k.f18756b = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzv(boolean z10, long j10) {
        HashMap map = new HashMap(2);
        map.put("success", true != z10 ? "0" : "1");
        map.put("duration", Long.toString(j10));
        zzd("onCacheAccessComplete", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final synchronized void zzw() {
        zzbdi zzbdiVar = this.zzD;
        if (zzbdiVar != null) {
            final zzdkg zzdkgVar = (zzdkg) zzbdiVar;
            h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdke
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        zzdkgVar.zzd();
                    } catch (RemoteException e4) {
                        zzbza.zzl("#007 Could not call remote method.", e4);
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzx(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzy(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzz(boolean z10) {
        this.zzn.zzC(false);
    }
}
