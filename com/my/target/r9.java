package com.my.target;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.net.URI;

/* JADX INFO: loaded from: classes2.dex */
public class r9 extends LinearLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f9753n = d9.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f9754o = d9.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d9 f9755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageButton f9756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f9757c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f9758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f9759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f9760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f9761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageButton f9762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RelativeLayout f9763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f9764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ProgressBar f9765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f9766m;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            r9.this.d.setText(r9.this.a(str));
            return true;
        }
    }

    public class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            if (i10 < 100 && r9.this.f9765l.getVisibility() == 8) {
                r9.this.f9765l.setVisibility(0);
                r9.this.f9760g.setVisibility(8);
            }
            r9.this.f9765l.setProgress(i10);
            if (i10 >= 100) {
                r9.this.f9765l.setVisibility(8);
                r9.this.f9760g.setVisibility(0);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            r9.this.f9758e.setText(webView.getTitle());
            r9.this.f9758e.setVisibility(0);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        public /* synthetic */ c(r9 r9Var, a aVar) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == r9.this.f9756b) {
                if (r9.this.f9766m != null) {
                    r9.this.f9766m.a();
                }
            } else if (view == r9.this.f9762i) {
                r9.this.e();
            }
        }
    }

    public interface d {
        void a();
    }

    public r9(Context context) {
        super(context);
        this.f9763j = new RelativeLayout(context);
        this.f9764k = new d0(context);
        this.f9756b = new ImageButton(context);
        this.f9757c = new LinearLayout(context);
        this.d = new TextView(context);
        this.f9758e = new TextView(context);
        this.f9759f = new FrameLayout(context);
        this.f9761h = new FrameLayout(context);
        this.f9762i = new ImageButton(context);
        this.f9765l = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
        this.f9760g = new View(context);
        this.f9755a = d9.e(context);
    }

    public final String a(String str) {
        try {
            URI uri = new URI(str);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return str;
        }
    }

    public boolean a() {
        return this.f9764k.a();
    }

    public void b() {
        this.f9764k.setWebChromeClient(null);
        this.f9764k.a(0);
    }

    public void c() {
        this.f9764k.b();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void d() {
        WebSettings settings = this.f9764k.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            settings.setDomStorageEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
        }
        this.f9764k.setWebViewClient(new a());
        this.f9764k.setWebChromeClient(new b());
        f();
    }

    public final void e() {
        String url = this.f9764k.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            if (!(getContext() instanceof Activity)) {
                intent.addFlags(268435456);
            }
            getContext().startActivity(intent);
        } catch (Throwable unused) {
            c9.a("WebViewBrowser: Unable to open url " + url);
        }
    }

    public final void f() {
        setOrientation(1);
        setGravity(16);
        c cVar = new c(this, null);
        this.f9764k.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        TypedValue typedValue = new TypedValue();
        int iB = this.f9755a.b(50);
        if (getContext().getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true)) {
            iB = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        this.f9763j.setLayoutParams(new LinearLayout.LayoutParams(-1, iB));
        this.f9759f.setLayoutParams(new LinearLayout.LayoutParams(iB, iB));
        FrameLayout frameLayout = this.f9759f;
        int i10 = f9753n;
        frameLayout.setId(i10);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f9756b.setLayoutParams(layoutParams);
        this.f9756b.setImageBitmap(c0.a(iB / 4, this.f9755a.b(2)));
        this.f9756b.setContentDescription("Close");
        this.f9756b.setOnClickListener(cVar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iB, iB);
        layoutParams2.addRule(21);
        this.f9761h.setLayoutParams(layoutParams2);
        FrameLayout frameLayout2 = this.f9761h;
        int i11 = f9754o;
        frameLayout2.setId(i11);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        this.f9762i.setLayoutParams(layoutParams3);
        this.f9762i.setImageBitmap(c0.b(getContext()));
        this.f9762i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f9762i.setContentDescription("Open outside");
        this.f9762i.setOnClickListener(cVar);
        d9.a(this.f9756b, 0, -3355444);
        d9.a(this.f9762i, 0, -3355444);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15, -1);
        layoutParams4.addRule(1, i10);
        layoutParams4.addRule(0, i11);
        this.f9757c.setLayoutParams(layoutParams4);
        this.f9757c.setOrientation(1);
        this.f9757c.setPadding(this.f9755a.b(4), this.f9755a.b(4), this.f9755a.b(4), this.f9755a.b(4));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        this.f9758e.setVisibility(8);
        this.f9758e.setLayoutParams(layoutParams5);
        this.f9758e.setTextColor(-16777216);
        this.f9758e.setTextSize(2, 18.0f);
        this.f9758e.setSingleLine();
        this.f9758e.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.d.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.d.setSingleLine();
        this.d.setTextSize(2, 12.0f);
        this.d.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ClipDrawable clipDrawable = new ClipDrawable(new ColorDrawable(-16537100), 8388611, 1);
        ColorDrawable colorDrawable = new ColorDrawable(-1968642);
        LayerDrawable layerDrawable = (LayerDrawable) this.f9765l.getProgressDrawable();
        layerDrawable.setDrawableByLayerId(android.R.id.background, colorDrawable);
        layerDrawable.setDrawableByLayerId(android.R.id.progress, clipDrawable);
        this.f9765l.setProgressDrawable(layerDrawable);
        this.f9765l.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f9755a.b(2)));
        this.f9765l.setProgress(0);
        this.f9757c.addView(this.f9758e);
        this.f9757c.addView(this.d);
        this.f9759f.addView(this.f9756b);
        this.f9761h.addView(this.f9762i);
        this.f9763j.addView(this.f9759f);
        this.f9763j.addView(this.f9757c);
        this.f9763j.addView(this.f9761h);
        addView(this.f9763j);
        this.f9760g.setBackgroundColor(-5592406);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, 1);
        this.f9760g.setVisibility(8);
        this.f9760g.setLayoutParams(layoutParams6);
        addView(this.f9765l);
        addView(this.f9760g);
        addView(this.f9764k);
    }

    public void setListener(d dVar) {
        this.f9766m = dVar;
    }

    public void setUrl(String str) {
        this.f9764k.a(str);
        this.d.setText(a(str));
    }
}
