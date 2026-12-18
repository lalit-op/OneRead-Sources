package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.google.android.gms.internal.ads.zzawe;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbgk;
import com.google.android.gms.internal.ads.zzbqf;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzcei;
import com.google.android.gms.internal.ads.zzceu;
import com.google.android.gms.internal.ads.zzcfv;
import com.google.android.gms.internal.ads.zzcfx;
import com.google.android.gms.internal.ads.zzcvb;
import com.google.android.gms.internal.ads.zzdcc;
import com.google.android.gms.internal.ads.zzean;
import f3.r;
import java.util.Collections;
import va.i;
import va.q;
import wa.d3;
import wa.u;
import xa.c;
import xa.h;
import xa.k;
import ya.h1;
import ya.i1;
import ya.y0;

/* JADX INFO: loaded from: classes.dex */
public class b extends zzbrb implements c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f7058u = Color.argb(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f7059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AdOverlayInfoParcel f7060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zzcei f7061c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public zzr f7062e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f7064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WebChromeClient.CustomViewCallback f7065h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f7068k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d3 f7071n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7072o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7073p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7063f = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7066i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7067j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7069l = false;
    public int t = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f7070m = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7074q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7075r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7076s = true;

    public b(Activity activity) {
        this.f7059a = activity;
    }

    public final void I() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        k kVar;
        if (!this.f7059a.isFinishing() || this.f7074q) {
            return;
        }
        this.f7074q = true;
        zzcei zzceiVar = this.f7061c;
        if (zzceiVar != null) {
            zzceiVar.zzW(this.t - 1);
            synchronized (this.f7070m) {
                try {
                    if (!this.f7072o && this.f7061c.zzax()) {
                        zzbaj zzbajVar = zzbar.zzer;
                        u uVar = u.d;
                        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && !this.f7075r && (adOverlayInfoParcel = this.f7060b) != null && (kVar = adOverlayInfoParcel.f7035c) != null) {
                            kVar.zzby();
                        }
                        d3 d3Var = new d3(this, 2);
                        this.f7071n = d3Var;
                        h1.f19160i.postDelayed(d3Var, ((Long) uVar.f17802c.zzb(zzbar.zzaR)).longValue());
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        zzc();
    }

    public final void J(Configuration configuration) {
        i iVar;
        int i10;
        i iVar2;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = (adOverlayInfoParcel == null || (iVar2 = adOverlayInfoParcel.f7046o) == null || !iVar2.f17135b) ? false : true;
        i1 i1Var = q.B.f17161e;
        Activity activity = this.f7059a;
        boolean zA = i1Var.a(activity, configuration);
        if ((!this.f7067j || z12) && !zA) {
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f7060b;
            if (adOverlayInfoParcel2 != null && (iVar = adOverlayInfoParcel2.f7046o) != null && iVar.f17139g) {
                z11 = true;
            }
        } else {
            z10 = false;
        }
        Window window = activity.getWindow();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzaY)).booleanValue()) {
            View decorView = window.getDecorView();
            if (z10) {
                i10 = z11 ? 5894 : 5380;
            } else {
                i10 = 256;
            }
            decorView.setSystemUiVisibility(i10);
            return;
        }
        if (!z10) {
            window.addFlags(2048);
            window.clearFlags(1024);
            return;
        }
        window.addFlags(1024);
        window.clearFlags(2048);
        if (z11) {
            window.getDecorView().setSystemUiVisibility(4098);
        }
    }

    public final void K(boolean z10) {
        zzbaj zzbajVar = zzbar.zzev;
        u uVar = u.d;
        int iIntValue = ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue();
        boolean z11 = ((Boolean) uVar.f17802c.zzb(zzbar.zzaU)).booleanValue() || z10;
        r rVar = new r();
        rVar.f10962e = 50;
        rVar.f10960b = true != z11 ? 0 : iIntValue;
        rVar.f10961c = true != z11 ? iIntValue : 0;
        rVar.d = iIntValue;
        this.f7062e = new zzr(this.f7059a, rVar, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z11 ? 9 : 11);
        L(z10, this.f7060b.f7038g);
        this.f7068k.addView(this.f7062e, layoutParams);
    }

    public final void L(boolean z10, boolean z11) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        i iVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        i iVar2;
        zzbaj zzbajVar = zzbar.zzaS;
        u uVar = u.d;
        boolean z12 = true;
        boolean z13 = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && (adOverlayInfoParcel2 = this.f7060b) != null && (iVar2 = adOverlayInfoParcel2.f7046o) != null && iVar2.f17140h;
        boolean z14 = ((Boolean) uVar.f17802c.zzb(zzbar.zzaT)).booleanValue() && (adOverlayInfoParcel = this.f7060b) != null && (iVar = adOverlayInfoParcel.f7046o) != null && iVar.f17141i;
        if (z10 && z11 && z13 && !z14) {
            new zzbqf(this.f7061c, "useCustomClose").zzg("Custom close has been disabled for interstitial ads in this ad slot.");
        }
        zzr zzrVar = this.f7062e;
        if (zzrVar != null) {
            if (!z14 && (!z11 || z13)) {
                z12 = false;
            }
            ImageButton imageButton = zzrVar.f7077a;
            if (!z12) {
                imageButton.setVisibility(0);
                return;
            }
            imageButton.setVisibility(8);
            if (((Long) uVar.f17802c.zzb(zzbar.zzaW)).longValue() > 0) {
                imageButton.animate().cancel();
                imageButton.clearAnimation();
            }
        }
    }

    public final void M(int i10) {
        Activity activity = this.f7059a;
        int i11 = activity.getApplicationInfo().targetSdkVersion;
        zzbaj zzbajVar = zzbar.zzfA;
        u uVar = u.d;
        if (i11 >= ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue()) {
            if (activity.getApplicationInfo().targetSdkVersion <= ((Integer) uVar.f17802c.zzb(zzbar.zzfB)).intValue()) {
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= ((Integer) uVar.f17802c.zzb(zzbar.zzfC)).intValue()) {
                    if (i12 <= ((Integer) uVar.f17802c.zzb(zzbar.zzfD)).intValue()) {
                        return;
                    }
                }
            }
        }
        try {
            activity.setRequestedOrientation(i10);
        } catch (Throwable th2) {
            q.B.f17163g.zzt(th2, "AdOverlay.setRequestedOrientation");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    public final void r(boolean z10) throws zzf {
        h hVar;
        int i10;
        boolean z11 = this.f7073p;
        Activity activity = this.f7059a;
        if (!z11) {
            activity.requestWindowFeature(1);
        }
        Window window = activity.getWindow();
        if (window == null) {
            throw new zzf("Invalid activity, no window available.");
        }
        zzcei zzceiVar = this.f7060b.d;
        zzcfv zzcfvVarZzN = zzceiVar != null ? zzceiVar.zzN() : null;
        boolean z12 = false;
        boolean z13 = zzcfvVarZzN != null && zzcfvVarZzN.zzK();
        this.f7069l = false;
        if (z13) {
            int i11 = this.f7060b.f7041j;
            if (i11 == 6) {
                if (activity.getResources().getConfiguration().orientation == 1) {
                    z12 = true;
                }
                this.f7069l = z12;
            } else if (i11 == 7) {
                if (activity.getResources().getConfiguration().orientation == 2) {
                    z12 = true;
                }
                this.f7069l = z12;
            }
        }
        zzbza.zze("Delay onShow to next orientation change: " + z12);
        M(this.f7060b.f7041j);
        window.setFlags(16777216, 16777216);
        zzbza.zze("Hardware acceleration on the AdActivity window enabled.");
        if (this.f7067j) {
            hVar = this.f7068k;
            i10 = f7058u;
        } else {
            hVar = this.f7068k;
            i10 = -16777216;
        }
        hVar.setBackgroundColor(i10);
        activity.setContentView(this.f7068k);
        this.f7073p = true;
        if (z10) {
            try {
                zzceu zzceuVar = q.B.d;
                Activity activity2 = this.f7059a;
                zzcei zzceiVar2 = this.f7060b.d;
                zzcfx zzcfxVarZzO = zzceiVar2 != null ? zzceiVar2.zzO() : null;
                zzcei zzceiVar3 = this.f7060b.d;
                String strZzS = zzceiVar3 != null ? zzceiVar3.zzS() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
                zzbzg zzbzgVar = adOverlayInfoParcel.f7044m;
                zzcei zzceiVar4 = adOverlayInfoParcel.d;
                zzcei zzceiVarZza = zzceu.zza(activity2, zzcfxVarZzO, strZzS, true, z13, null, null, zzbzgVar, null, null, zzceiVar4 != null ? zzceiVar4.zzj() : null, zzawe.zza(), null, null);
                this.f7061c = zzceiVarZza;
                zzcfv zzcfvVarZzN2 = zzceiVarZza.zzN();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f7060b;
                zzbgi zzbgiVar = adOverlayInfoParcel2.f7047p;
                zzbgk zzbgkVar = adOverlayInfoParcel2.f7036e;
                xa.r rVar = adOverlayInfoParcel2.f7040i;
                zzcei zzceiVar5 = adOverlayInfoParcel2.d;
                zzcfvVarZzN2.zzM(null, zzbgiVar, null, zzbgkVar, rVar, true, null, zzceiVar5 != null ? zzceiVar5.zzN().zzd() : null, null, null, null, null, null, null, null, null, null, null);
                this.f7061c.zzN().zzA(new j3.c(this));
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.f7060b;
                String str = adOverlayInfoParcel3.f7043l;
                if (str != null) {
                    this.f7061c.loadUrl(str);
                } else {
                    String str2 = adOverlayInfoParcel3.f7039h;
                    if (str2 == null) {
                        throw new zzf("No URL or HTML to display in ad overlay.");
                    }
                    this.f7061c.loadDataWithBaseURL(adOverlayInfoParcel3.f7037f, str2, "text/html", "UTF-8", null);
                }
                zzcei zzceiVar6 = this.f7060b.d;
                if (zzceiVar6 != null) {
                    zzceiVar6.zzar(this);
                }
            } catch (Exception e4) {
                zzbza.zzh("Error obtaining webview.", e4);
                throw new zzf("Could not obtain webview for the overlay.", e4);
            }
        } else {
            zzcei zzceiVar7 = this.f7060b.d;
            this.f7061c = zzceiVar7;
            zzceiVar7.zzak(activity);
        }
        this.f7061c.zzaf(this);
        zzcei zzceiVar8 = this.f7060b.d;
        if (zzceiVar8 != null) {
            sb.a aVarZzQ = zzceiVar8.zzQ();
            h hVar2 = this.f7068k;
            if (aVarZzQ != null && hVar2 != null) {
                q.B.f17178w.zzc(aVarZzQ, hVar2);
            }
        }
        if (this.f7060b.f7042k != 5) {
            ViewParent parent = this.f7061c.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.f7061c.zzF());
            }
            if (this.f7067j) {
                this.f7061c.zzaj();
            }
            this.f7068k.addView(this.f7061c.zzF(), -1, -1);
        }
        if (!z10 && !this.f7069l) {
            this.f7061c.zzX();
        }
        AdOverlayInfoParcel adOverlayInfoParcel4 = this.f7060b;
        if (adOverlayInfoParcel4.f7042k == 5) {
            zzean.zzh(this.f7059a, this, adOverlayInfoParcel4.f7051u, adOverlayInfoParcel4.f7049r, adOverlayInfoParcel4.f7050s, adOverlayInfoParcel4.t, adOverlayInfoParcel4.f7048q, adOverlayInfoParcel4.f7052v);
            return;
        }
        K(z13);
        if (this.f7061c.zzaw()) {
            L(z13, true);
        }
    }

    public final void zzC() {
        synchronized (this.f7070m) {
            this.f7072o = true;
            d3 d3Var = this.f7071n;
            if (d3Var != null) {
                y0 y0Var = h1.f19160i;
                y0Var.removeCallbacks(d3Var);
                y0Var.post(this.f7071n);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final boolean zzE() {
        this.t = 1;
        if (this.f7061c == null) {
            return true;
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzif)).booleanValue() && this.f7061c.canGoBack()) {
            this.f7061c.goBack();
            return false;
        }
        boolean zZzaC = this.f7061c.zzaC();
        if (!zZzaC) {
            this.f7061c.zzd("onbackblocked", Collections.emptyMap());
        }
        return zZzaC;
    }

    public final void zzb() {
        this.t = 3;
        Activity activity = this.f7059a;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.f7042k != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
    }

    public final void zzc() {
        zzcei zzceiVar;
        k kVar;
        if (this.f7075r) {
            return;
        }
        this.f7075r = true;
        zzcei zzceiVar2 = this.f7061c;
        if (zzceiVar2 != null) {
            this.f7068k.removeView(zzceiVar2.zzF());
            a aVar = this.d;
            if (aVar != null) {
                this.f7061c.zzak(aVar.d);
                this.f7061c.zzan(false);
                ViewGroup viewGroup = this.d.f7057c;
                View viewZzF = this.f7061c.zzF();
                a aVar2 = this.d;
                viewGroup.addView(viewZzF, aVar2.f7055a, aVar2.f7056b);
                this.d = null;
            } else {
                Activity activity = this.f7059a;
                if (activity.getApplicationContext() != null) {
                    this.f7061c.zzak(activity.getApplicationContext());
                }
            }
            this.f7061c = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f7035c) != null) {
            kVar.zzf(this.t);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f7060b;
        if (adOverlayInfoParcel2 == null || (zzceiVar = adOverlayInfoParcel2.d) == null) {
            return;
        }
        sb.a aVarZzQ = zzceiVar.zzQ();
        View viewZzF2 = this.f7060b.d.zzF();
        if (aVarZzQ == null || viewZzF2 == null) {
            return;
        }
        q.B.f17178w.zzc(aVarZzQ, viewZzF2);
    }

    public final void zzf() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        if (adOverlayInfoParcel != null && this.f7063f) {
            M(adOverlayInfoParcel.f7041j);
        }
        if (this.f7064g != null) {
            this.f7059a.setContentView(this.f7068k);
            this.f7073p = true;
            this.f7064g.removeAllViews();
            this.f7064g = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f7065h;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.f7065h = null;
        }
        this.f7063f = false;
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzg(int i10, int i11, Intent intent) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzh() {
        this.t = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzj(sb.a aVar) {
        J((Configuration) sb.b.I(aVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public void zzk(Bundle bundle) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        Activity activity = this.f7059a;
        activity.requestWindowFeature(1);
        this.f7066i = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
        try {
            try {
                Bundle bundleExtra = activity.getIntent().getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
                bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
                adOverlayInfoParcel = (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            } catch (Exception unused) {
                adOverlayInfoParcel = null;
            }
            this.f7060b = adOverlayInfoParcel;
            if (adOverlayInfoParcel == null) {
                throw new zzf("Could not get info for ad overlay.");
            }
            if (adOverlayInfoParcel.f7044m.zzc > 7500000) {
                this.t = 4;
            }
            if (activity.getIntent() != null) {
                this.f7076s = activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f7060b;
            i iVar = adOverlayInfoParcel2.f7046o;
            int i10 = adOverlayInfoParcel2.f7042k;
            if (iVar != null) {
                boolean z10 = iVar.f17134a;
                this.f7067j = z10;
                if (z10) {
                    if (i10 != 5 && iVar.f17138f != -1) {
                        new xa.i(this).zzb();
                    }
                }
            } else if (i10 == 5) {
                this.f7067j = true;
                if (i10 != 5) {
                    new xa.i(this).zzb();
                }
            } else {
                this.f7067j = false;
            }
            if (bundle == null) {
                if (this.f7076s) {
                    zzcvb zzcvbVar = this.f7060b.x;
                    if (zzcvbVar != null) {
                        zzcvbVar.zze();
                    }
                    k kVar = this.f7060b.f7035c;
                    if (kVar != null) {
                        kVar.zzb();
                    }
                }
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.f7060b;
                if (adOverlayInfoParcel3.f7042k != 1) {
                    wa.a aVar = adOverlayInfoParcel3.f7034b;
                    if (aVar != null) {
                        aVar.onAdClicked();
                    }
                    zzdcc zzdccVar = this.f7060b.f7054y;
                    if (zzdccVar != null) {
                        zzdccVar.zzr();
                    }
                }
            }
            AdOverlayInfoParcel adOverlayInfoParcel4 = this.f7060b;
            h hVar = new h(activity, adOverlayInfoParcel4.f7045n, adOverlayInfoParcel4.f7044m.zza, adOverlayInfoParcel4.f7053w);
            this.f7068k = hVar;
            hVar.setId(1000);
            q.B.f17161e.f(activity);
            AdOverlayInfoParcel adOverlayInfoParcel5 = this.f7060b;
            int i11 = adOverlayInfoParcel5.f7042k;
            if (i11 == 1) {
                r(false);
                return;
            }
            if (i11 == 2) {
                this.d = new a(adOverlayInfoParcel5.d);
                r(false);
            } else if (i11 == 3) {
                r(true);
            } else {
                if (i11 != 5) {
                    throw new zzf("Could not determine ad overlay type.");
                }
                r(false);
            }
        } catch (zzf e4) {
            zzbza.zzj(e4.getMessage());
            this.t = 4;
            activity.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzl() {
        zzcei zzceiVar = this.f7061c;
        if (zzceiVar != null) {
            try {
                this.f7068k.removeView(zzceiVar.zzF());
            } catch (NullPointerException unused) {
            }
        }
        I();
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzn() {
        k kVar;
        zzf();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f7035c) != null) {
            kVar.zzbo();
        }
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzet)).booleanValue() && this.f7061c != null && (!this.f7059a.isFinishing() || this.d == null)) {
            this.f7061c.onPause();
        }
        I();
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzo() {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzp() {
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f7035c) != null) {
            kVar.zzbF();
        }
        J(this.f7059a.getResources().getConfiguration());
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzet)).booleanValue()) {
            return;
        }
        zzcei zzceiVar = this.f7061c;
        if (zzceiVar == null || zzceiVar.zzaz()) {
            zzbza.zzj("The webview does not exist. Ignoring action.");
        } else {
            this.f7061c.onResume();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzq(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f7066i);
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzr() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzet)).booleanValue()) {
            zzcei zzceiVar = this.f7061c;
            if (zzceiVar == null || zzceiVar.zzaz()) {
                zzbza.zzj("The webview does not exist. Ignoring action.");
            } else {
                this.f7061c.onResume();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzs() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzet)).booleanValue() && this.f7061c != null && (!this.f7059a.isFinishing() || this.d == null)) {
            this.f7061c.onPause();
        }
        I();
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzt() {
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f7060b;
        if (adOverlayInfoParcel == null || (kVar = adOverlayInfoParcel.f7035c) == null) {
            return;
        }
        kVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzv() {
        this.f7073p = true;
    }
}
