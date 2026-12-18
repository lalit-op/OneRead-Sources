package com.my.target;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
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

/* JADX INFO: loaded from: classes2.dex */
public class d5 implements u8, k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f8947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e5 f8949c;
    public final v0.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f8950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a5.b f8951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a5 f8952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakReference<Activity> f8953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a5 f8955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f5 f8956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u8.a f8957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f8958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l8 f8959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public v0 f8961p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public k f8962q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ViewGroup f8963r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f8964s;
    public f5 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Uri f8965u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f8966v;

    public final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a5 f8967a;

        public a(a5 a5Var) {
            this.f8967a = a5Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            d5 d5Var = d5.this;
            d5Var.f8964s = null;
            d5Var.d();
            this.f8967a.a(d5.this.f8949c);
        }
    }

    public final class b implements v0.a {
        public b() {
        }

        @Override // com.my.target.v0.a
        public void d() {
            k kVar = d5.this.f8962q;
            if (kVar != null) {
                kVar.dismiss();
            }
        }
    }

    public interface c {
        void a();

        void a(float f10, float f11, l8 l8Var, Context context);

        void a(String str, l8 l8Var, Context context);

        void b();

        void onLoad();

        void onNoAd(String str);
    }

    public static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a5 f8970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l8 f8971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f8972c;
        public final k d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Uri f8973e;

        public d(l8 l8Var, k kVar, Uri uri, a5 a5Var, Context context) {
            this.f8971b = l8Var;
            this.f8972c = context.getApplicationContext();
            this.d = kVar;
            this.f8973e = uri;
            this.f8970a = a5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f8970a.f(str);
            } else {
                this.f8970a.a("expand", "Failed to handling mraid");
                this.d.dismiss();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            q1 q1VarD = q1.d();
            q1VarD.a(this.f8973e.toString(), null, this.f8972c);
            z.c(new a.b(9, this, w0.a(this.f8971b.getMraidJs(), q1VarD.b())));
        }
    }

    public final class e implements a5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a5 f8974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8975b;

        public e(a5 a5Var, String str) {
            this.f8974a = a5Var;
            this.f8975b = str;
        }

        public void a() {
            d5 d5Var = d5.this;
            v0 v0Var = d5Var.f8961p;
            if (v0Var == null || d5Var.f8956k == null) {
                return;
            }
            if (v0Var.getParent() != null) {
                ((ViewGroup) d5.this.f8961p.getParent()).removeView(d5.this.f8961p);
                d5.this.f8961p.removeAllViews();
                d5.this.f8961p.setOnCloseListener(null);
                d5 d5Var2 = d5.this;
                d5Var2.f8961p = null;
                d5Var2.a(d5Var2.f8956k);
                d5.this.b(Reward.DEFAULT);
            }
            c cVar = d5.this.f8958m;
            if (cVar != null) {
                cVar.a();
            }
        }

        @Override // com.my.target.a5.b
        public void a(a5 a5Var, WebView webView) {
            d5 d5Var;
            String str;
            StringBuilder sb2 = new StringBuilder("MraidPresenter$MyMraidBridgeListener: onPageLoaded callback from ");
            sb2.append(a5Var == d5.this.f8955j ? " second " : " primary ");
            sb2.append("webview");
            c9.a(sb2.toString());
            ArrayList<String> arrayList = new ArrayList<>();
            if (d5.this.c()) {
                arrayList.add("'inlineVideo'");
            }
            arrayList.add("'vpaid'");
            a5Var.a(arrayList);
            a5Var.d(this.f8975b);
            a5Var.a(a5Var.c());
            k kVar = d5.this.f8962q;
            if (kVar == null || !kVar.isShowing()) {
                d5Var = d5.this;
                str = Reward.DEFAULT;
            } else {
                d5Var = d5.this;
                str = "expanded";
            }
            d5Var.b(str);
            a5Var.d();
            d5 d5Var2 = d5.this;
            if (a5Var != d5Var2.f8955j) {
                c cVar = d5Var2.f8958m;
                if (cVar != null) {
                    cVar.onLoad();
                }
                u8.a aVar = d5.this.f8957l;
                if (aVar != null) {
                    aVar.a(webView);
                }
            }
        }

        @Override // com.my.target.a5.b
        public void a(boolean z10) {
            if (!z10 || d5.this.f8962q == null) {
                this.f8974a.a(z10);
            }
        }

        @Override // com.my.target.a5.b
        public boolean a(float f10, float f11) {
            c cVar;
            l8 l8Var;
            d5 d5Var = d5.this;
            if (!d5Var.f8960o) {
                this.f8974a.a("playheadEvent", "Calling VPAID command before VPAID init");
                return false;
            }
            if (f10 < 0.0f || f11 < 0.0f || (cVar = d5Var.f8958m) == null || (l8Var = d5Var.f8959n) == null) {
                return true;
            }
            cVar.a(f10, f11, l8Var, d5Var.f8948b);
            return true;
        }

        @Override // com.my.target.a5.b
        public boolean a(int i10, int i11, int i12, int i13, boolean z10, int i14) {
            a5 a5Var;
            String str;
            d5.this.f8964s = new f();
            d5 d5Var = d5.this;
            if (d5Var.f8963r == null) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to set resize properties: container view for resize is not defined");
                a5Var = this.f8974a;
                str = "container view for resize is not defined";
            } else if (i10 < 50 || i11 < 50) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to set resize properties: properties cannot be less than closeable container");
                a5Var = this.f8974a;
                str = "properties cannot be less than closeable container";
            } else {
                d9 d9VarE = d9.e(d5Var.f8948b);
                d5.this.f8964s.a(z10);
                d5.this.f8964s.a(d9VarE.b(i10), d9VarE.b(i11), d9VarE.b(i12), d9VarE.b(i13), i14);
                if (z10) {
                    return true;
                }
                Rect rect = new Rect();
                d5.this.f8963r.getGlobalVisibleRect(rect);
                if (d5.this.f8964s.a(rect)) {
                    return true;
                }
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to set resize properties: allowOffscreen is false, maxSize is (" + rect.width() + "," + rect.height() + ") resize properties: (" + d5.this.f8964s.b() + "," + d5.this.f8964s.a() + ")");
                a5Var = this.f8974a;
                str = "resize properties with allowOffscreen false out of viewport";
            }
            a5Var.a("setResizeProperties", str);
            d5.this.f8964s = null;
            return false;
        }

        @Override // com.my.target.a5.b
        public boolean a(Uri uri) {
            return d5.this.a(uri);
        }

        @Override // com.my.target.a5.b
        public boolean a(ConsoleMessage consoleMessage, a5 a5Var) {
            StringBuilder sb2 = new StringBuilder("MraidPresenter$MyMraidBridgeListener: Console message: from ");
            sb2.append(a5Var == d5.this.f8955j ? " second " : " primary ");
            sb2.append("webview: ");
            sb2.append(consoleMessage.message());
            c9.a(sb2.toString());
            return true;
        }

        @Override // com.my.target.a5.b
        public boolean a(String str) {
            l8 l8Var;
            d5 d5Var = d5.this;
            if (!d5Var.f8960o) {
                this.f8974a.a("vpaidEvent", "Calling VPAID command before VPAID init");
                return false;
            }
            c cVar = d5Var.f8958m;
            if (cVar == null || (l8Var = d5Var.f8959n) == null) {
                return true;
            }
            cVar.a(str, l8Var, d5Var.f8948b);
            return true;
        }

        @Override // com.my.target.a5.b
        public boolean a(String str, JsResult jsResult) {
            c9.a("MraidPresenter$MyMraidBridgeListener: JS Alert - " + str);
            jsResult.confirm();
            return true;
        }

        @Override // com.my.target.a5.b
        public boolean a(boolean z10, c5 c5Var) {
            c9.a("MraidPresenter$MyMraidBridgeListener: Orientation properties isn't supported in standard banners");
            return false;
        }

        @Override // com.my.target.a5.b
        public void b(Uri uri) {
            l8 l8Var;
            d5 d5Var = d5.this;
            u8.a aVar = d5Var.f8957l;
            if (aVar == null || (l8Var = d5Var.f8959n) == null) {
                return;
            }
            aVar.a(l8Var, uri.toString());
        }

        @Override // com.my.target.a5.b
        public void c() {
        }

        @Override // com.my.target.a5.b
        public void d() {
            k kVar = d5.this.f8962q;
            if (kVar != null) {
                kVar.dismiss();
            }
        }

        @Override // com.my.target.a5.b
        public boolean f() {
            f5 f5Var;
            if (!d5.this.f8954i.equals(Reward.DEFAULT)) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to resize - wrong state for resize - " + d5.this.f8954i);
                this.f8974a.a("resize", "wrong state for resize " + d5.this.f8954i);
                return false;
            }
            d5 d5Var = d5.this;
            f fVar = d5Var.f8964s;
            if (fVar == null) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to resize - resize properties not set");
                this.f8974a.a("resize", "resize properties not set");
                return false;
            }
            ViewGroup viewGroup = d5Var.f8963r;
            if (viewGroup == null || (f5Var = d5Var.f8956k) == null) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to resize - views not initialized");
                this.f8974a.a("resize", "views not initialized");
                return false;
            }
            if (!fVar.a(viewGroup, f5Var)) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to resize - views not visible");
                this.f8974a.a("resize", "views not visible");
                return false;
            }
            d5.this.f8961p = new v0(d5.this.f8948b);
            d5 d5Var2 = d5.this;
            d5Var2.f8964s.a(d5Var2.f8961p);
            d5 d5Var3 = d5.this;
            if (!d5Var3.f8964s.b(d5Var3.f8961p)) {
                c9.a("MraidPresenter$MyMraidBridgeListener: Unable to resize - close button is out of visible range");
                this.f8974a.a("resize", "close button is out of visible range");
                d5.this.f8961p = null;
                return false;
            }
            ViewGroup viewGroup2 = (ViewGroup) d5.this.f8956k.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(d5.this.f8956k);
            }
            d5 d5Var4 = d5.this;
            d5Var4.f8961p.addView(d5Var4.f8956k, new FrameLayout.LayoutParams(-1, -1));
            d5.this.f8961p.setOnCloseListener(new a5.d(this, 9));
            d5 d5Var5 = d5.this;
            d5Var5.f8963r.addView(d5Var5.f8961p);
            d5.this.b("resized");
            c cVar = d5.this.f8958m;
            if (cVar == null) {
                return true;
            }
            cVar.b();
            return true;
        }

        @Override // com.my.target.a5.b
        public void g() {
            d5.this.f8960o = true;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8977a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8979c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8980e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8981f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8982g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f8983h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f8984i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Rect f8985j;

        public int a() {
            return this.f8980e;
        }

        public void a(int i10, int i11, int i12, int i13, int i14) {
            this.d = i10;
            this.f8980e = i11;
            this.f8978b = i12;
            this.f8979c = i13;
            this.f8981f = i14;
        }

        public void a(v0 v0Var) {
            Rect rect;
            Rect rect2 = this.f8985j;
            if (rect2 == null || (rect = this.f8984i) == null) {
                c9.a("MraidPresenter$ResizeHelper: Setup views before resizing");
                return;
            }
            int i10 = (rect2.top - rect.top) + this.f8979c;
            this.f8982g = i10;
            this.f8983h = (rect2.left - rect.left) + this.f8978b;
            if (!this.f8977a) {
                if (i10 + this.f8980e > rect.height()) {
                    c9.a("MraidPresenter$ResizeHelper: Try to reposition creative vertically because of resize allowOffscreen:false and out of max size properties");
                    this.f8982g = this.f8984i.height() - this.f8980e;
                }
                if (this.f8983h + this.d > this.f8984i.width()) {
                    c9.a("MraidPresenter$ResizeHelper: Try to reposition creative horizontally because of resize allowOffscreen:false and out of max size properties");
                    this.f8983h = this.f8984i.width() - this.d;
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d, this.f8980e);
            layoutParams.topMargin = this.f8982g;
            layoutParams.leftMargin = this.f8983h;
            v0Var.setLayoutParams(layoutParams);
            v0Var.setCloseGravity(this.f8981f);
        }

        public void a(boolean z10) {
            this.f8977a = z10;
        }

        public boolean a(Rect rect) {
            return this.d <= rect.width() && this.f8980e <= rect.height();
        }

        public boolean a(ViewGroup viewGroup, f5 f5Var) {
            this.f8984i = new Rect();
            this.f8985j = new Rect();
            return viewGroup.getGlobalVisibleRect(this.f8984i) && f5Var.getGlobalVisibleRect(this.f8985j);
        }

        public int b() {
            return this.d;
        }

        public boolean b(v0 v0Var) {
            if (this.f8984i == null) {
                return false;
            }
            int i10 = this.f8983h;
            int i11 = this.f8982g;
            Rect rect = this.f8984i;
            Rect rect2 = new Rect(i10, i11, rect.right, rect.bottom);
            int i12 = this.f8983h;
            int i13 = this.f8982g;
            Rect rect3 = new Rect(i12, i13, this.d + i12, this.f8980e + i13);
            Rect rect4 = new Rect();
            v0Var.b(this.f8981f, rect3, rect4);
            return rect2.contains(rect4);
        }
    }

    public d5(ViewGroup viewGroup) {
        this(a5.b("inline"), new f5(viewGroup.getContext()), new a1(viewGroup.getContext()), viewGroup);
    }

    public d5(a5 a5Var, f5 f5Var, a1 a1Var, ViewGroup viewGroup) {
        View rootView;
        this.d = new b();
        this.f8952g = a5Var;
        this.f8956k = f5Var;
        this.f8947a = a1Var;
        Context context = viewGroup.getContext();
        this.f8948b = context;
        if (!(context instanceof Activity)) {
            this.f8953h = new WeakReference<>(null);
            rootView = viewGroup.getRootView();
            if (rootView != null) {
                ViewGroup viewGroup2 = (ViewGroup) rootView.findViewById(android.R.id.content);
                this.f8963r = viewGroup2;
                if (viewGroup2 == null) {
                }
            }
            this.f8954i = "loading";
            this.f8949c = e5.e();
            e eVar = new e(a5Var, "inline");
            this.f8951f = eVar;
            a5Var.a(eVar);
            a aVar = new a(a5Var);
            this.f8950e = aVar;
            this.f8956k.addOnLayoutChangeListener(aVar);
            a(f5Var);
        }
        Activity activity = (Activity) context;
        this.f8953h = new WeakReference<>(activity);
        rootView = activity.getWindow().getDecorView().findViewById(android.R.id.content);
        this.f8963r = (ViewGroup) rootView;
        this.f8954i = "loading";
        this.f8949c = e5.e();
        e eVar2 = new e(a5Var, "inline");
        this.f8951f = eVar2;
        a5Var.a(eVar2);
        a aVar2 = new a(a5Var);
        this.f8950e = aVar2;
        this.f8956k.addOnLayoutChangeListener(aVar2);
        a(f5Var);
    }

    public static d5 a(ViewGroup viewGroup) {
        return new d5(viewGroup);
    }

    @Override // com.my.target.u8
    public void a() {
        f5 f5Var;
        if ((this.f8962q == null || this.f8955j != null) && (f5Var = this.f8956k) != null) {
            f5Var.e();
        }
    }

    @Override // com.my.target.u8
    public void a(int i10) {
        b(CellUtil.HIDDEN);
        a((c) null);
        a((u8.a) null);
        this.f8952g.a();
        v0 v0Var = this.f8961p;
        if (v0Var != null) {
            v0Var.removeAllViews();
            this.f8961p.setOnCloseListener(null);
            ViewParent parent = this.f8961p.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f8961p);
            }
            this.f8961p = null;
        }
        f5 f5Var = this.f8956k;
        if (f5Var != null) {
            if (i10 <= 0) {
                f5Var.a(true);
            }
            if (this.f8956k.getParent() != null) {
                ((ViewGroup) this.f8956k.getParent()).removeView(this.f8956k);
            }
            this.f8956k.a(i10);
            this.f8956k = null;
        }
        a5 a5Var = this.f8955j;
        if (a5Var != null) {
            a5Var.a();
            this.f8955j = null;
        }
        f5 f5Var2 = this.t;
        if (f5Var2 != null) {
            f5Var2.a(true);
            if (this.t.getParent() != null) {
                ((ViewGroup) this.t.getParent()).removeView(this.t);
            }
            this.t.a(0);
            this.t = null;
        }
    }

    public void a(a5 a5Var, f5 f5Var, v0 v0Var) {
        Uri uri;
        e eVar = new e(a5Var, "inline");
        this.f8966v = eVar;
        a5Var.a(eVar);
        v0Var.addView(f5Var, new ViewGroup.LayoutParams(-1, -1));
        a5Var.a(f5Var);
        k kVar = this.f8962q;
        if (kVar == null) {
            return;
        }
        l8 l8Var = this.f8959n;
        if (l8Var == null || (uri = this.f8965u) == null) {
            kVar.dismiss();
        } else {
            z.a(new d(l8Var, kVar, uri, a5Var, this.f8948b));
        }
    }

    public void a(c cVar) {
        this.f8958m = cVar;
    }

    public void a(f5 f5Var) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        this.f8947a.addView(f5Var, 0);
        f5Var.setLayoutParams(layoutParams);
    }

    @Override // com.my.target.k.a
    public void a(k kVar, FrameLayout frameLayout) {
        this.f8962q = kVar;
        v0 v0Var = this.f8961p;
        if (v0Var != null && v0Var.getParent() != null) {
            ((ViewGroup) this.f8961p.getParent()).removeView(this.f8961p);
        }
        v0 v0Var2 = new v0(this.f8948b);
        this.f8961p = v0Var2;
        a(v0Var2, frameLayout);
    }

    @Override // com.my.target.u8
    public void a(l8 l8Var) {
        f5 f5Var;
        this.f8959n = l8Var;
        String source = l8Var.getSource();
        if (source == null || (f5Var = this.f8956k) == null) {
            a("failed to load, failed MRAID initialization");
        } else {
            this.f8952g.a(f5Var);
            this.f8952g.f(source);
        }
    }

    @Override // com.my.target.u8
    public void a(u8.a aVar) {
        this.f8957l = aVar;
    }

    public void a(v0 v0Var, FrameLayout frameLayout) {
        this.f8947a.setVisibility(8);
        frameLayout.addView(v0Var, new ViewGroup.LayoutParams(-1, -1));
        if (this.f8965u != null) {
            this.f8955j = a5.b("inline");
            f5 f5Var = new f5(this.f8948b);
            this.t = f5Var;
            a(this.f8955j, f5Var, v0Var);
        } else {
            f5 f5Var2 = this.f8956k;
            if (f5Var2 != null && f5Var2.getParent() != null) {
                ((ViewGroup) this.f8956k.getParent()).removeView(this.f8956k);
                v0Var.addView(this.f8956k, new ViewGroup.LayoutParams(-1, -1));
                b("expanded");
            }
        }
        v0Var.setCloseVisible(true);
        v0Var.setOnCloseListener(this.d);
        c cVar = this.f8958m;
        if (cVar != null && this.f8965u == null) {
            cVar.b();
        }
        c9.a("MraidPresenter: MRAID dialog create");
    }

    public final void a(String str) {
        c cVar = this.f8958m;
        if (cVar != null) {
            cVar.onNoAd(str);
        }
    }

    @Override // com.my.target.u8
    public void a(boolean z10) {
        f5 f5Var;
        if ((this.f8962q == null || this.f8955j != null) && (f5Var = this.f8956k) != null) {
            f5Var.a(z10);
        }
    }

    public boolean a(Uri uri) {
        if (this.f8956k == null) {
            c9.a("MraidPresenter: Cannot expand - webview destroyed");
            return false;
        }
        if (!this.f8954i.equals(Reward.DEFAULT) && !this.f8954i.equals("resized")) {
            return false;
        }
        this.f8965u = uri;
        k.a(this, this.f8948b).show();
        return true;
    }

    @Override // com.my.target.u8
    public void b() {
        f5 f5Var;
        if ((this.f8962q == null || this.f8955j != null) && (f5Var = this.f8956k) != null) {
            f5Var.a(false);
        }
    }

    public void b(String str) {
        c9.a("MraidPresenter: MRAID state set to " + str);
        this.f8954i = str;
        this.f8952g.e(str);
        a5 a5Var = this.f8955j;
        if (a5Var != null) {
            a5Var.e(str);
        }
        if (CellUtil.HIDDEN.equals(str)) {
            c9.a("MraidPresenter: Mraid on close");
        }
    }

    @Override // com.my.target.k.a
    public void b(boolean z10) {
        a5 a5Var = this.f8955j;
        if (a5Var == null) {
            a5Var = this.f8952g;
        }
        a5Var.a(z10);
        f5 f5Var = this.t;
        if (f5Var == null) {
            return;
        }
        if (z10) {
            f5Var.e();
        } else {
            f5Var.a(false);
        }
    }

    public boolean c() {
        f5 f5Var;
        Activity activity = this.f8953h.get();
        if (activity == null || (f5Var = this.f8956k) == null) {
            return false;
        }
        return d9.a(activity, f5Var);
    }

    public void d() {
        e5 e5Var;
        int i10;
        int i11;
        int measuredWidth;
        int i12;
        f5 f5Var;
        int[] iArr = new int[2];
        DisplayMetrics displayMetrics = this.f8948b.getResources().getDisplayMetrics();
        this.f8949c.a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        ViewGroup viewGroup = this.f8963r;
        if (viewGroup != null) {
            viewGroup.getLocationOnScreen(iArr);
            e5 e5Var2 = this.f8949c;
            int i13 = iArr[0];
            e5Var2.c(i13, iArr[1], this.f8963r.getMeasuredWidth() + i13, this.f8963r.getMeasuredHeight() + iArr[1]);
        }
        if (!this.f8954i.equals("expanded") && !this.f8954i.equals("resized")) {
            this.f8947a.getLocationOnScreen(iArr);
            e5 e5Var3 = this.f8949c;
            int i14 = iArr[0];
            e5Var3.b(i14, iArr[1], this.f8947a.getMeasuredWidth() + i14, this.f8947a.getMeasuredHeight() + iArr[1]);
        }
        f5 f5Var2 = this.t;
        if (f5Var2 != null) {
            f5Var2.getLocationOnScreen(iArr);
            e5Var = this.f8949c;
            i10 = iArr[0];
            i11 = iArr[1];
            measuredWidth = this.t.getMeasuredWidth() + i10;
            i12 = iArr[1];
            f5Var = this.t;
        } else {
            f5 f5Var3 = this.f8956k;
            if (f5Var3 == null) {
                return;
            }
            f5Var3.getLocationOnScreen(iArr);
            e5Var = this.f8949c;
            i10 = iArr[0];
            i11 = iArr[1];
            measuredWidth = this.f8956k.getMeasuredWidth() + i10;
            i12 = iArr[1];
            f5Var = this.f8956k;
        }
        e5Var.a(i10, i11, measuredWidth, f5Var.getMeasuredHeight() + i12);
    }

    @Override // com.my.target.u8
    public void f() {
        l8 l8Var;
        u8.a aVar = this.f8957l;
        if (aVar == null || (l8Var = this.f8959n) == null) {
            return;
        }
        aVar.a(l8Var);
    }

    @Override // com.my.target.u8
    public a1 getView() {
        return this.f8947a;
    }

    @Override // com.my.target.k.a
    public void q() {
        this.f8947a.setVisibility(0);
        if (this.f8965u != null) {
            this.f8965u = null;
            a5 a5Var = this.f8955j;
            if (a5Var != null) {
                a5Var.a(false);
                this.f8955j.e(CellUtil.HIDDEN);
                this.f8955j.a();
                this.f8955j = null;
                this.f8952g.a(true);
            }
            f5 f5Var = this.t;
            if (f5Var != null) {
                f5Var.a(true);
                if (this.t.getParent() != null) {
                    ((ViewGroup) this.t.getParent()).removeView(this.t);
                }
                this.t.a(0);
                this.t = null;
            }
        } else {
            f5 f5Var2 = this.f8956k;
            if (f5Var2 != null) {
                if (f5Var2.getParent() != null) {
                    ((ViewGroup) this.f8956k.getParent()).removeView(this.f8956k);
                }
                a(this.f8956k);
            }
        }
        v0 v0Var = this.f8961p;
        if (v0Var != null && v0Var.getParent() != null) {
            ((ViewGroup) this.f8961p.getParent()).removeView(this.f8961p);
        }
        this.f8961p = null;
        b(Reward.DEFAULT);
        c cVar = this.f8958m;
        if (cVar != null) {
            cVar.a();
        }
        d();
        this.f8952g.a(this.f8949c);
        f5 f5Var3 = this.f8956k;
        if (f5Var3 != null) {
            f5Var3.e();
        }
    }
}
