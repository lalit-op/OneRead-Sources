package com.my.target;

import android.content.Context;
import android.view.View;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m6 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBannerAd f9432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n5 f9433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0 f9434c = u0.a();
    public final n6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final NativeBanner f9435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u6 f9436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public NativeBannerAd.NativeBannerAdMediaListener f9437g;

    public static class a implements n6.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m6 f9438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final NativeBannerAd f9439b;

        public a(m6 m6Var, NativeBannerAd nativeBannerAd) {
            this.f9438a = m6Var;
            this.f9439b = nativeBannerAd;
        }

        @Override // com.my.target.n6.b
        public void a(View view) {
            this.f9438a.b(view);
        }

        @Override // com.my.target.d2.a
        public void a(boolean z10) {
            NativeBannerAd.NativeBannerAdChoicesListener adChoicesListener = this.f9439b.getAdChoicesListener();
            if (adChoicesListener == null) {
                return;
            }
            if (!z10) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f9439b);
                return;
            }
            NativeBanner banner = this.f9439b.getBanner();
            if (banner == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f9439b);
                return;
            }
            ImageData adChoicesIcon = banner.getAdChoicesIcon();
            if (adChoicesIcon == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f9439b);
            } else {
                adChoicesListener.onAdChoicesIconLoad(adChoicesIcon, true, this.f9439b);
            }
        }

        @Override // com.my.target.n6.b
        public void b() {
            NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener = this.f9438a.f9437g;
            if (nativeBannerAdMediaListener != null) {
                nativeBannerAdMediaListener.onIconLoad(this.f9439b);
            }
        }

        @Override // com.my.target.n6.b
        public void b(Context context) {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f9439b.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                this.f9438a.a(context);
                c9.a("NativeBannerAdEngine: there is no NativeBannerAdChoicesOptionListener, default behaviour for closing the ad.");
            } else if (!adChoicesOptionListener.shouldCloseAutomatically()) {
                c9.a("NativeBannerAdEngine: Ad shouldn't close automatically.");
                adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f9439b);
            } else {
                this.f9438a.a(context);
                adChoicesOptionListener.onCloseAutomatically(this.f9439b);
                c9.a("NativeBannerAdEngine: Ad should close automatically.");
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f9438a.a(view);
        }
    }

    public m6(NativeBannerAd nativeBannerAd, n5 n5Var, MenuFactory menuFactory, Context context) {
        this.f9432a = nativeBannerAd;
        this.f9433b = n5Var;
        this.f9435e = NativeBanner.newBanner(n5Var);
        this.d = n6.a(n5Var, new a(this, nativeBannerAd), menuFactory);
        this.f9436f = u6.a(n5Var, 2, null, context);
    }

    public static m6 a(NativeBannerAd nativeBannerAd, n5 n5Var, MenuFactory menuFactory, Context context) {
        return new m6(nativeBannerAd, n5Var, menuFactory, context);
    }

    public void a(Context context) {
        this.d.b(context);
    }

    public void a(View view) {
        c9.a("NativeBannerAdEngine: Click received by native banner ad");
        if (view != null) {
            a(this.f9433b, view);
        }
    }

    public final void a(b bVar, View view) {
        Context context;
        if (bVar != null && (context = view.getContext()) != null) {
            this.f9434c.a(bVar, context);
        }
        NativeBannerAd.NativeBannerAdListener listener = this.f9432a.getListener();
        if (listener != null) {
            listener.onClick(this.f9432a);
        }
    }

    @Override // com.my.target.z1
    public void a(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        this.f9437g = nativeBannerAdMediaListener;
    }

    public void b(View view) {
        u6 u6Var = this.f9436f;
        if (u6Var != null) {
            u6Var.c();
        }
        y8.a(this.f9433b.getStatHolder().b("playbackStarted"), view.getContext());
        NativeBannerAd.NativeBannerAdListener listener = this.f9432a.getListener();
        c9.a("NativeBannerAdEngine: Ad shown, banner Id = " + this.f9433b.getId());
        if (listener != null) {
            listener.onShow(this.f9432a);
        }
    }

    @Override // com.my.target.z1
    public String c() {
        return "myTarget";
    }

    @Override // com.my.target.z1
    public float d() {
        return 0.0f;
    }

    @Override // com.my.target.z1
    public NativeBanner h() {
        return this.f9435e;
    }

    @Override // com.my.target.z1
    public void handleAdChoicesClick(Context context) {
        this.d.c(context);
    }

    @Override // com.my.target.z1
    public void registerView(View view, List<View> list, int i10) {
        unregisterView();
        u6 u6Var = this.f9436f;
        if (u6Var != null) {
            u6Var.a(view, new u6.c[0]);
        }
        this.d.a(view, list, i10);
    }

    @Override // com.my.target.z1
    public void unregisterView() {
        this.d.b();
        u6 u6Var = this.f9436f;
        if (u6Var != null) {
            u6Var.a();
        }
    }
}
