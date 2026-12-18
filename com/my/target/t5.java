package com.my.target;

import android.content.Context;
import android.view.View;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.MediaAdView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class t5 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAd f9891a;
    public final n5 d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d6 f9895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NativePromoBanner f9896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u6 f9897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NativeAd.NativeAdMediaListener f9898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9899j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<p5> f9892b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<p5> f9893c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0 f9894e = u0.a();

    public static class a implements d6.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t5 f9900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final NativeAd f9901b;

        public a(t5 t5Var, NativeAd nativeAd) {
            this.f9900a = t5Var;
            this.f9901b = nativeAd;
        }

        @Override // com.my.target.c6.b
        public void a() {
            this.f9900a.e();
        }

        @Override // com.my.target.g7.a
        public void a(int i10, Context context) {
            this.f9900a.a(i10, context);
        }

        @Override // com.my.target.d6.c
        public void a(Context context) {
            String str;
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f9901b.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                this.f9900a.a(context);
                c9.a("NativeAdEngine: there is no NativeAdChoicesOptionListener, default behaviour for closing the ad.");
                return;
            }
            if (adChoicesOptionListener.shouldCloseAutomatically()) {
                this.f9900a.a(context);
                adChoicesOptionListener.onCloseAutomatically(this.f9901b);
                str = "NativeAdEngine: Ad should close automatically.";
            } else {
                adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f9901b);
                str = "NativeAdEngine: Ad shouldn't close automatically.";
            }
            c9.a(str);
        }

        @Override // com.my.target.d6.c
        public void a(View view) {
            this.f9900a.b(view);
        }

        @Override // com.my.target.g7.a
        public void a(View view, int i10) {
            this.f9900a.a(view, i10);
        }

        @Override // com.my.target.s5.a
        public void a(r5 r5Var, String str, Context context) {
            this.f9900a.a(r5Var, str, context);
        }

        @Override // com.my.target.d2.a
        public void a(boolean z10) {
            NativeAd.NativeAdChoicesListener adChoicesListener = this.f9901b.getAdChoicesListener();
            if (adChoicesListener == null) {
                return;
            }
            if (!z10) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f9901b);
                return;
            }
            NativePromoBanner banner = this.f9901b.getBanner();
            if (banner == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f9901b);
                return;
            }
            ImageData adChoicesIcon = banner.getAdChoicesIcon();
            if (adChoicesIcon == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f9901b);
            } else {
                adChoicesListener.onAdChoicesIconLoad(adChoicesIcon, true, this.f9901b);
            }
        }

        @Override // com.my.target.g7.a
        public void a(int[] iArr, Context context) {
            this.f9900a.a(iArr, context);
        }

        @Override // com.my.target.d6.c
        public void b() {
            NativeAd.NativeAdMediaListener nativeAdMediaListener = this.f9900a.f9898i;
            if (nativeAdMediaListener != null) {
                nativeAdMediaListener.onIconLoad(this.f9901b);
            }
        }

        @Override // com.my.target.c6.b
        public void c() {
            this.f9900a.b();
        }

        @Override // com.my.target.c6.b
        public void d() {
            this.f9900a.a();
        }

        @Override // com.my.target.c6.b
        public void e() {
            this.f9900a.f();
        }

        @Override // com.my.target.d6.c
        public void f() {
            NativeAd.NativeAdMediaListener nativeAdMediaListener = this.f9900a.f9898i;
            if (nativeAdMediaListener != null) {
                nativeAdMediaListener.onImageLoad(this.f9901b);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f9900a.a(view);
        }
    }

    public t5(NativeAd nativeAd, n5 n5Var, MenuFactory menuFactory, Context context) {
        this.f9891a = nativeAd;
        this.d = n5Var;
        this.f9896g = NativePromoBanner.newBanner(n5Var);
        k4<VideoData> videoBanner = n5Var.getVideoBanner();
        u6 u6VarA = u6.a(n5Var, videoBanner != null ? 3 : 2, videoBanner, context);
        this.f9897h = u6VarA;
        o6 o6VarA = o6.a(u6VarA, context);
        o6VarA.a(nativeAd.isUseExoPlayer());
        this.f9895f = d6.a(n5Var, new a(this, nativeAd), o6VarA, menuFactory);
    }

    public static t5 a(NativeAd nativeAd, n5 n5Var, MenuFactory menuFactory, Context context) {
        return new t5(nativeAd, n5Var, menuFactory, context);
    }

    public void a() {
        NativeAd.NativeAdListener listener = this.f9891a.getListener();
        if (listener != null) {
            listener.onVideoComplete(this.f9891a);
        }
    }

    public void a(int i10, Context context) {
        List<p5> nativeAdCards = this.d.getNativeAdCards();
        p5 p5Var = (i10 < 0 || i10 >= nativeAdCards.size()) ? null : nativeAdCards.get(i10);
        if (p5Var == null || this.f9893c.contains(p5Var)) {
            return;
        }
        y8.a(p5Var.getStatHolder().b("render"), context);
        this.f9893c.add(p5Var);
    }

    public void a(Context context) {
        this.f9895f.b(context);
    }

    public void a(View view) {
        c9.a("NativeAdEngine: Click received by native ad");
        if (view != null) {
            a(this.d, view.getContext());
        }
    }

    public void a(View view, int i10) {
        c9.a("NativeAdEngine: Click on native card received");
        List<p5> nativeAdCards = this.d.getNativeAdCards();
        if (i10 >= 0 && i10 < nativeAdCards.size()) {
            a(nativeAdCards.get(i10), view.getContext());
        }
        x8 statHolder = this.d.getStatHolder();
        Context context = view.getContext();
        if (context != null) {
            y8.a(statHolder.b("click"), context);
        }
    }

    @Override // com.my.target.y1
    public void a(View view, List<View> list, int i10, MediaAdView mediaAdView) {
        unregisterView();
        u6 u6Var = this.f9897h;
        if (u6Var != null) {
            u6Var.a(view, new u6.c[0]);
        }
        this.f9895f.a(view, list, i10, mediaAdView);
    }

    public final void a(b bVar, Context context) {
        a(bVar, (String) null, context);
    }

    public final void a(b bVar, String str, Context context) {
        if (bVar != null) {
            if (str != null) {
                this.f9894e.a(bVar, str, context);
            } else {
                this.f9894e.a(bVar, context);
            }
        }
        NativeAd.NativeAdListener listener = this.f9891a.getListener();
        if (listener != null) {
            listener.onClick(this.f9891a);
        }
    }

    @Override // com.my.target.y1
    public void a(NativeAd.NativeAdMediaListener nativeAdMediaListener) {
        this.f9898i = nativeAdMediaListener;
    }

    public void a(r5 r5Var, String str, Context context) {
        c9.a("NativeAdEngine: Click on native content received");
        a((b) r5Var, str, context);
        y8.a(this.d.getStatHolder().b("click"), context);
    }

    public void a(int[] iArr, Context context) {
        if (this.f9899j) {
            String strD = d9.d(context);
            List<p5> nativeAdCards = this.d.getNativeAdCards();
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArr[i10];
                p5 p5Var = (i11 < 0 || i11 >= nativeAdCards.size()) ? null : nativeAdCards.get(i11);
                if (p5Var != null && !this.f9892b.contains(p5Var)) {
                    x8 statHolder = p5Var.getStatHolder();
                    if (strD != null) {
                        y8.a(statHolder.a(strD), context);
                    }
                    y8.a(statHolder.b("playbackStarted"), context);
                    y8.a(statHolder.b("show"), context);
                    this.f9892b.add(p5Var);
                }
            }
        }
    }

    public void b() {
        c9.a("NativeAdEngine: Video error");
        this.f9895f.a();
    }

    public void b(View view) {
        u6 u6Var = this.f9897h;
        if (u6Var != null) {
            u6Var.c();
        }
        if (this.f9899j) {
            return;
        }
        this.f9899j = true;
        y8.a(this.d.getStatHolder().b("playbackStarted"), view.getContext());
        int[] iArrB = this.f9895f.b();
        if (iArrB != null) {
            a(iArrB, view.getContext());
        }
        NativeAd.NativeAdListener listener = this.f9891a.getListener();
        c9.a("NativeAdEngine: Ad shown, banner id = " + this.d.getId());
        if (listener != null) {
            listener.onShow(this.f9891a);
        }
    }

    @Override // com.my.target.y1
    public String c() {
        return "myTarget";
    }

    @Override // com.my.target.y1
    public float d() {
        return 0.0f;
    }

    public void e() {
        NativeAd.NativeAdListener listener = this.f9891a.getListener();
        if (listener != null) {
            listener.onVideoPause(this.f9891a);
        }
    }

    public void f() {
        NativeAd.NativeAdListener listener = this.f9891a.getListener();
        if (listener != null) {
            listener.onVideoPlay(this.f9891a);
        }
    }

    @Override // com.my.target.y1
    public NativePromoBanner g() {
        return this.f9896g;
    }

    @Override // com.my.target.y1
    public void handleAdChoicesClick(Context context) {
        this.f9895f.c(context);
    }

    @Override // com.my.target.y1
    public void unregisterView() {
        this.f9895f.g();
        u6 u6Var = this.f9897h;
        if (u6Var != null) {
            u6Var.a();
        }
    }
}
