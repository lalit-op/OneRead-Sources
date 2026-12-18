package com.my.target;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import com.my.target.ads.Reward;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class v3 implements g4, a5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f9959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e5 f9960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a5 f9961c;
    public final WeakReference<Activity> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f9962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f9963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f9964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f9965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f9967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f9968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f5 f9969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g4.a f9970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e3 f9971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f9974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9976s;
    public c5 t;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v3.this.i();
        }
    }

    public class b implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.my.target.b f9978a;

        public b(com.my.target.b bVar) {
            this.f9978a = bVar;
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            if (v3.this.f9970m != null) {
                v3.this.f9970m.a(this.f9978a, context);
            }
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v0 f9980a;

        public c(v0 v0Var) {
            this.f9980a = v0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            c9.a("InterstitialMraidPresenter$ShowCloseButtonRunnable: Banner became just closeable");
            this.f9980a.setCloseVisible(true);
        }
    }

    public v3(Context context) {
        this(a5.b("interstitial"), new Handler(Looper.getMainLooper()), new v0(context), context);
    }

    public v3(a5 a5Var, Handler handler, v0 v0Var, Context context) {
        this.f9976s = true;
        this.t = c5.b();
        this.f9961c = a5Var;
        this.f9962e = context.getApplicationContext();
        this.f9963f = handler;
        this.f9959a = v0Var;
        this.d = context instanceof Activity ? new WeakReference<>((Activity) context) : new WeakReference<>(null);
        this.f9966i = "loading";
        this.f9960b = e5.e();
        v0Var.setOnCloseListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.g0(this, 14));
        this.f9964g = new c(v0Var);
        this.f9965h = new i(context);
        a5Var.a(this);
    }

    public static v3 a(Context context) {
        return new v3(context);
    }

    @Override // com.my.target.w3
    public void a() {
        this.f9972o = false;
        f5 f5Var = this.f9969l;
        if (f5Var != null) {
            f5Var.e();
        }
        long j10 = this.f9973p;
        if (j10 > 0) {
            a(j10);
        }
    }

    @Override // com.my.target.g4
    public void a(int i10) {
        f5 f5Var;
        this.f9963f.removeCallbacks(this.f9964g);
        if (!this.f9972o) {
            this.f9972o = true;
            if (i10 <= 0 && (f5Var = this.f9969l) != null) {
                f5Var.a(true);
            }
        }
        ViewParent parent = this.f9959a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f9959a);
        }
        this.f9961c.a();
        f5 f5Var2 = this.f9969l;
        if (f5Var2 != null) {
            f5Var2.a(i10);
            this.f9969l = null;
        }
        this.f9959a.removeAllViews();
    }

    public final void a(long j10) {
        this.f9963f.removeCallbacks(this.f9964g);
        this.f9974q = System.currentTimeMillis();
        this.f9963f.postDelayed(this.f9964g, j10);
    }

    @Override // com.my.target.a5.b
    public void a(a5 a5Var, WebView webView) {
        e3 e3Var;
        this.f9966i = Reward.DEFAULT;
        n();
        ArrayList<String> arrayList = new ArrayList<>();
        if (l()) {
            arrayList.add("'inlineVideo'");
        }
        arrayList.add("'vpaid'");
        a5Var.a(arrayList);
        a5Var.d("interstitial");
        a5Var.a(a5Var.c());
        c(Reward.DEFAULT);
        a5Var.d();
        a5Var.a(this.f9960b);
        g4.a aVar = this.f9970m;
        if (aVar == null || (e3Var = this.f9971n) == null) {
            return;
        }
        aVar.a(e3Var, this.f9959a);
        this.f9970m.a(webView);
    }

    public final void a(com.my.target.b bVar) {
        com.my.target.c adChoices = bVar.getAdChoices();
        if (adChoices == null) {
            this.f9965h.setVisibility(8);
            return;
        }
        if (this.f9965h.getParent() != null) {
            return;
        }
        int iA = d9.a(10, this.f9962e);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(iA, iA, iA, iA);
        this.f9959a.addView(this.f9965h, layoutParams);
        this.f9965h.setImageBitmap(adChoices.c().getBitmap());
        this.f9965h.setOnClickListener(new a());
        List<com.my.target.c.a> listA = adChoices.a();
        if (listA == null) {
            return;
        }
        f fVarA = f.a(listA, new b1());
        this.f9968k = fVarA;
        fVarA.a(new b(bVar));
    }

    @Override // com.my.target.g4
    public void a(g4.a aVar) {
        this.f9970m = aVar;
    }

    @Override // com.my.target.g4
    public void a(o3 o3Var, e3 e3Var) {
        this.f9971n = e3Var;
        long allowCloseDelay = (long) (e3Var.getAllowCloseDelay() * 1000.0f);
        this.f9973p = allowCloseDelay;
        if (allowCloseDelay > 0) {
            this.f9959a.setCloseVisible(false);
            c9.a("InterstitialMraidPresenter: Banner will be allowed to close in " + this.f9973p + " millis");
            a(this.f9973p);
        } else {
            c9.a("InterstitialMraidPresenter: Banner is allowed to close");
            this.f9959a.setCloseVisible(true);
        }
        String source = e3Var.getSource();
        if (source != null) {
            b(source);
        }
        a(e3Var);
    }

    @Override // com.my.target.a5.b
    public void a(boolean z10) {
        this.f9961c.a(z10);
    }

    @Override // com.my.target.a5.b
    public boolean a(float f10, float f11) {
        g4.a aVar;
        e3 e3Var;
        if (!this.f9975r) {
            this.f9961c.a("playheadEvent", "Calling VPAID command before VPAID init");
            return false;
        }
        if (f10 < 0.0f || f11 < 0.0f || (aVar = this.f9970m) == null || (e3Var = this.f9971n) == null) {
            return true;
        }
        aVar.a(e3Var, f10, f11, this.f9962e);
        return true;
    }

    public final boolean a(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    @Override // com.my.target.a5.b
    public boolean a(int i10, int i11, int i12, int i13, boolean z10, int i14) {
        c9.a("InterstitialMraidPresenter: SetResizeProperties method not used with interstitials");
        return false;
    }

    @Override // com.my.target.a5.b
    public boolean a(Uri uri) {
        c9.a("InterstitialMraidPresenter: Expand method not used with interstitials");
        return false;
    }

    @Override // com.my.target.a5.b
    public boolean a(ConsoleMessage consoleMessage, a5 a5Var) {
        c9.a("InterstitialMraidPresenter: Console message - " + consoleMessage.message());
        return true;
    }

    public boolean a(c5 c5Var) {
        if ("none".equals(c5Var.toString())) {
            return true;
        }
        Activity activity = this.d.get();
        if (activity == null) {
            return false;
        }
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
            int i10 = activityInfo.screenOrientation;
            if (i10 != -1) {
                return i10 == c5Var.a();
            }
            return a(activityInfo.configChanges, 128) && a(activityInfo.configChanges, 1024);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.my.target.a5.b
    public boolean a(String str) {
        if (!this.f9975r) {
            this.f9961c.a("vpaidEvent", "Calling VPAID command before VPAID init");
            return false;
        }
        g4.a aVar = this.f9970m;
        boolean z10 = aVar != null;
        e3 e3Var = this.f9971n;
        if ((e3Var != null) & z10) {
            aVar.b(e3Var, str, this.f9962e);
        }
        return true;
    }

    @Override // com.my.target.a5.b
    public boolean a(String str, JsResult jsResult) {
        c9.a("InterstitialMraidPresenter: JS Alert - " + str);
        jsResult.confirm();
        return true;
    }

    @Override // com.my.target.a5.b
    public boolean a(boolean z10, c5 c5Var) {
        if (a(c5Var)) {
            this.f9976s = z10;
            this.t = c5Var;
            return h();
        }
        this.f9961c.a("setOrientationProperties", "Unable to force orientation to " + c5Var);
        return false;
    }

    @Override // com.my.target.w3
    public void b() {
        this.f9972o = true;
        f5 f5Var = this.f9969l;
        if (f5Var != null) {
            f5Var.a(false);
        }
        this.f9963f.removeCallbacks(this.f9964g);
        if (this.f9974q > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f9974q;
            if (jCurrentTimeMillis > 0) {
                long j10 = this.f9973p;
                if (jCurrentTimeMillis < j10) {
                    this.f9973p = j10 - jCurrentTimeMillis;
                    return;
                }
            }
            this.f9973p = 0L;
        }
    }

    @Override // com.my.target.a5.b
    public void b(Uri uri) {
        g4.a aVar = this.f9970m;
        if (aVar != null) {
            aVar.a(this.f9971n, uri.toString(), this.f9959a.getContext());
        }
    }

    public void b(String str) {
        f5 f5Var = new f5(this.f9962e);
        this.f9969l = f5Var;
        this.f9961c.a(f5Var);
        this.f9959a.addView(this.f9969l, new FrameLayout.LayoutParams(-1, -1));
        this.f9961c.f(str);
    }

    public boolean b(int i10) {
        Activity activity = this.d.get();
        if (activity != null && a(this.t)) {
            if (this.f9967j == null) {
                this.f9967j = Integer.valueOf(activity.getRequestedOrientation());
            }
            activity.setRequestedOrientation(i10);
            return true;
        }
        this.f9961c.a("setOrientationProperties", "Attempted to lock orientation to unsupported value: " + this.t.toString());
        return false;
    }

    @Override // com.my.target.a5.b
    public void c() {
        n();
    }

    public final void c(String str) {
        c9.a("InterstitialMraidPresenter: MRAID state set to " + str);
        this.f9966i = str;
        this.f9961c.e(str);
        if (CellUtil.HIDDEN.equals(str)) {
            c9.a("InterstitialMraidPresenter: Mraid on close");
            g4.a aVar = this.f9970m;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    @Override // com.my.target.a5.b
    public void d() {
        k();
    }

    @Override // com.my.target.w3
    public void destroy() {
        a(0);
    }

    @Override // com.my.target.w3
    public void e() {
        this.f9972o = true;
        f5 f5Var = this.f9969l;
        if (f5Var != null) {
            f5Var.a(false);
        }
    }

    @Override // com.my.target.a5.b
    public boolean f() {
        c9.a("InterstitialMraidPresenter: Resize method not used with interstitials");
        return false;
    }

    @Override // com.my.target.a5.b
    public void g() {
        this.f9975r = true;
    }

    @Override // com.my.target.w3
    public View getCloseButton() {
        return null;
    }

    public boolean h() {
        if (!"none".equals(this.t.toString())) {
            return b(this.t.a());
        }
        if (this.f9976s) {
            m();
            return true;
        }
        Activity activity = this.d.get();
        if (activity != null) {
            return b(d9.a(activity));
        }
        this.f9961c.a("setOrientationProperties", "Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
        return false;
    }

    public void i() {
        com.my.target.c adChoices;
        e3 e3Var = this.f9971n;
        if (e3Var == null || (adChoices = e3Var.getAdChoices()) == null) {
            return;
        }
        f fVar = this.f9968k;
        if (fVar == null || !fVar.b()) {
            Activity activity = this.d.get();
            if (fVar == null || activity == null) {
                y2.a(adChoices.b(), this.f9962e);
            } else {
                fVar.a(activity);
            }
        }
    }

    @Override // com.my.target.w3
    public View j() {
        return this.f9959a;
    }

    public void k() {
        if (this.f9969l == null || "loading".equals(this.f9966i) || CellUtil.HIDDEN.equals(this.f9966i)) {
            return;
        }
        m();
        if (Reward.DEFAULT.equals(this.f9966i)) {
            this.f9959a.setVisibility(4);
            c(CellUtil.HIDDEN);
        }
    }

    public final boolean l() {
        f5 f5Var;
        Activity activity = this.d.get();
        if (activity == null || (f5Var = this.f9969l) == null) {
            return false;
        }
        return d9.a(activity, f5Var);
    }

    public void m() {
        Integer num;
        Activity activity = this.d.get();
        if (activity != null && (num = this.f9967j) != null) {
            activity.setRequestedOrientation(num.intValue());
        }
        this.f9967j = null;
    }

    public final void n() {
        DisplayMetrics displayMetrics = this.f9962e.getResources().getDisplayMetrics();
        this.f9960b.a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f9960b.b(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f9960b.a(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f9960b.c(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }
}
