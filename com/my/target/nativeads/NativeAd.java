package com.my.target.nativeads;

import a5.d;
import alldocumentreader.office.viewer.filereader.viewer.pdf.h;
import android.content.Context;
import android.view.View;
import com.my.target.a6;
import com.my.target.c9;
import com.my.target.common.BaseAd;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.d8;
import com.my.target.n5;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.o4;
import com.my.target.s4;
import com.my.target.t5;
import com.my.target.u5;
import com.my.target.w5;
import com.my.target.y1;
import java.util.List;
import s6.b;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAd extends BaseAd implements INativeAd {
    private NativeAdChoicesListener adChoicesListener;
    private NativeAdChoicesOptionListener adChoicesOptionListener;
    private int adChoicesPlacement;
    private final Context appContext;
    private y1 engine;
    private NativeAdListener listener;
    private NativeAdMediaListener mediaListener;
    private MenuFactory menuFactory;
    private boolean useExoPlayer;

    public interface NativeAdChoicesListener {
        void onAdChoicesIconLoad(ImageData imageData, boolean z10, NativeAd nativeAd);
    }

    public interface NativeAdChoicesOptionListener {
        void closeIfAutomaticallyDisabled(NativeAd nativeAd);

        void onCloseAutomatically(NativeAd nativeAd);

        boolean shouldCloseAutomatically();
    }

    public interface NativeAdListener {
        void onClick(NativeAd nativeAd);

        void onLoad(NativePromoBanner nativePromoBanner, NativeAd nativeAd);

        void onNoAd(String str, NativeAd nativeAd);

        void onShow(NativeAd nativeAd);

        void onVideoComplete(NativeAd nativeAd);

        void onVideoPause(NativeAd nativeAd);

        void onVideoPlay(NativeAd nativeAd);
    }

    public interface NativeAdMediaListener {
        void onIconLoad(NativeAd nativeAd);

        void onImageLoad(NativeAd nativeAd);
    }

    public NativeAd(int i10, Context context) {
        super(i10, "nativeads");
        this.adChoicesPlacement = 0;
        this.useExoPlayer = true;
        this.appContext = context.getApplicationContext();
        this.menuFactory = null;
        c9.c("Native ad created. Version - 5.16.5");
    }

    public NativeAd(int i10, MenuFactory menuFactory, Context context) {
        this(i10, context);
        this.menuFactory = menuFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(a6 a6Var, String str) {
        n5 n5VarE;
        o4 o4VarB;
        if (this.listener == null) {
            return;
        }
        if (a6Var != null) {
            n5VarE = a6Var.e();
            o4VarB = a6Var.b();
        } else {
            n5VarE = null;
            o4VarB = null;
        }
        if (n5VarE != null) {
            t5 t5VarA = t5.a(this, n5VarE, this.menuFactory, this.appContext);
            this.engine = t5VarA;
            t5VarA.a(this.mediaListener);
            if (this.engine.g() != null) {
                this.listener.onLoad(this.engine.g(), this);
                return;
            }
            return;
        }
        if (o4VarB != null) {
            s4 s4VarA = s4.a(this, o4VarB, this.adConfig, this.metricFactory, this.menuFactory);
            this.engine = s4VarA;
            s4VarA.b(this.appContext);
        } else {
            NativeAdListener nativeAdListener = this.listener;
            if (str == null) {
                str = "no ad";
            }
            nativeAdListener.onNoAd(str, this);
        }
    }

    public NativeAdChoicesListener getAdChoicesListener() {
        return this.adChoicesListener;
    }

    public NativeAdChoicesOptionListener getAdChoicesOptionListener() {
        return this.adChoicesOptionListener;
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getAdChoicesPlacement() {
        return this.adChoicesPlacement;
    }

    public String getAdSource() {
        y1 y1Var = this.engine;
        if (y1Var != null) {
            return y1Var.c();
        }
        return null;
    }

    public float getAdSourcePriority() {
        y1 y1Var = this.engine;
        if (y1Var != null) {
            return y1Var.d();
        }
        return 0.0f;
    }

    public NativePromoBanner getBanner() {
        y1 y1Var = this.engine;
        if (y1Var == null) {
            return null;
        }
        return y1Var.g();
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeAdListener getListener() {
        return this.listener;
    }

    public NativeAdMediaListener getMediaListener() {
        return this.mediaListener;
    }

    public void handleAdChoicesClick(Context context) {
        y1 y1Var = this.engine;
        if (y1Var == null) {
            return;
        }
        y1Var.handleAdChoicesClick(context);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void handleData(String str) {
        u5.a(str, this.adConfig, this.metricFactory).a(new d(this, 10)).a(this.metricFactory.a(), this.appContext);
    }

    public final void handleSection(a6 a6Var) {
        u5.a(a6Var, this.adConfig, this.metricFactory).a(new b(this, 19)).a(this.metricFactory.a(), this.appContext);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public boolean isUseExoPlayer() {
        return this.useExoPlayer;
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void load() {
        if (isLoadCalled()) {
            c9.a("NativeAd: Doesn't support multiple load");
        } else {
            u5.a(this.adConfig, this.metricFactory).a(new h(this, 11)).a(this.metricFactory.a(), this.appContext);
        }
    }

    @Override // com.my.target.nativeads.INativeAd
    public void loadFromBid(String str) {
        this.adConfig.setBidId(str);
        load();
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void registerView(View view) {
        registerView(view, null);
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void registerView(View view, List<View> list) {
        w5.a(view, this);
        y1 y1Var = this.engine;
        if (y1Var != null) {
            y1Var.a(view, list, this.adChoicesPlacement, null);
        }
    }

    public void registerView(View view, List<View> list, MediaAdView mediaAdView) {
        w5.a(view, this);
        y1 y1Var = this.engine;
        if (y1Var != null) {
            y1Var.a(view, list, this.adChoicesPlacement, mediaAdView);
        }
    }

    public void setAdChoicesListener(NativeAdChoicesListener nativeAdChoicesListener) {
        this.adChoicesListener = nativeAdChoicesListener;
    }

    public void setAdChoicesOptionListener(NativeAdChoicesOptionListener nativeAdChoicesOptionListener) {
        this.adChoicesOptionListener = nativeAdChoicesOptionListener;
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setAdChoicesPlacement(int i10) {
        this.adChoicesPlacement = i10;
    }

    public void setBanner(n5 n5Var) {
        this.engine = t5.a(this, n5Var, this.menuFactory, this.appContext);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setCachePolicy(int i10) {
        this.adConfig.setCachePolicy(i10);
    }

    public void setListener(NativeAdListener nativeAdListener) {
        this.listener = nativeAdListener;
    }

    public void setMediaListener(NativeAdMediaListener nativeAdMediaListener) {
        this.mediaListener = nativeAdMediaListener;
        y1 y1Var = this.engine;
        if (y1Var != null) {
            y1Var.a(nativeAdMediaListener);
        }
    }

    public void setMediationEnabled(boolean z10) {
        this.adConfig.setMediationEnabled(z10);
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void unregisterView() {
        w5.a(this);
        y1 y1Var = this.engine;
        if (y1Var != null) {
            y1Var.unregisterView();
        }
    }

    public void useExoPlayer(boolean z10) {
        this.useExoPlayer = z10;
        if (z10) {
            return;
        }
        d8.g();
    }
}
