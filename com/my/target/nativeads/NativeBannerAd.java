package com.my.target.nativeads;

import a5.d;
import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.h;
import android.content.Context;
import android.view.View;
import com.my.target.a6;
import com.my.target.c9;
import com.my.target.common.BaseAd;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.m6;
import com.my.target.n5;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.o4;
import com.my.target.t4;
import com.my.target.u5;
import com.my.target.w5;
import com.my.target.y4;
import com.my.target.z1;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeBannerAd extends BaseAd implements INativeAd {
    private NativeBannerAdChoicesListener adChoicesListener;
    private NativeBannerAdChoicesOptionListener adChoicesOptionListener;
    private int adChoicesPlacement;
    private final Context appContext;
    private z1 engine;
    private NativeBannerAdListener listener;
    private NativeBannerAdMediaListener mediaListener;
    private MenuFactory menuFactory;

    public interface NativeBannerAdChoicesListener {
        void onAdChoicesIconLoad(ImageData imageData, boolean z10, NativeBannerAd nativeBannerAd);
    }

    public interface NativeBannerAdChoicesOptionListener {
        void closeIfAutomaticallyDisabled(NativeBannerAd nativeBannerAd);

        void onCloseAutomatically(NativeBannerAd nativeBannerAd);

        boolean shouldCloseAutomatically();
    }

    public interface NativeBannerAdListener {
        void onClick(NativeBannerAd nativeBannerAd);

        void onLoad(NativeBanner nativeBanner, NativeBannerAd nativeBannerAd);

        void onNoAd(String str, NativeBannerAd nativeBannerAd);

        void onShow(NativeBannerAd nativeBannerAd);
    }

    public interface NativeBannerAdMediaListener {
        void onIconLoad(NativeBannerAd nativeBannerAd);
    }

    public NativeBannerAd(int i10, Context context) {
        super(i10, "nativebanner");
        this.adChoicesPlacement = 0;
        this.appContext = context.getApplicationContext();
        c9.c("Native banner ad created. Version - 5.16.5");
    }

    public NativeBannerAd(int i10, MenuFactory menuFactory, Context context) {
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
            m6 m6VarA = m6.a(this, n5VarE, this.menuFactory, this.appContext);
            this.engine = m6VarA;
            m6VarA.a(this.mediaListener);
            NativeBanner nativeBannerH = this.engine.h();
            if (nativeBannerH != null) {
                this.listener.onLoad(nativeBannerH, this);
                return;
            }
            return;
        }
        if (o4VarB != null) {
            t4 t4VarA = t4.a(this, o4VarB, this.adConfig, this.metricFactory, this.menuFactory);
            this.engine = t4VarA;
            t4VarA.b(this.appContext);
        } else {
            NativeBannerAdListener nativeBannerAdListener = this.listener;
            if (str == null) {
                str = "no ad";
            }
            nativeBannerAdListener.onNoAd(str, this);
        }
    }

    public NativeBannerAdChoicesListener getAdChoicesListener() {
        return this.adChoicesListener;
    }

    public NativeBannerAdChoicesOptionListener getAdChoicesOptionListener() {
        return this.adChoicesOptionListener;
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getAdChoicesPlacement() {
        return this.adChoicesPlacement;
    }

    public String getAdSource() {
        z1 z1Var = this.engine;
        if (z1Var != null) {
            return z1Var.c();
        }
        return null;
    }

    public float getAdSourcePriority() {
        z1 z1Var = this.engine;
        if (z1Var != null) {
            return z1Var.d();
        }
        return 0.0f;
    }

    public NativeBanner getBanner() {
        z1 z1Var = this.engine;
        if (z1Var == null) {
            return null;
        }
        return z1Var.h();
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeBannerAdListener getListener() {
        return this.listener;
    }

    public NativeBannerAdMediaListener getMediaListener() {
        return this.mediaListener;
    }

    public void handleAdChoicesClick(Context context) {
        z1 z1Var = this.engine;
        if (z1Var == null) {
            return;
        }
        z1Var.handleAdChoicesClick(context);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void handleData(String str) {
        u5.a(str, this.adConfig, this.metricFactory).a(new d(this, 11)).a(this.metricFactory.a(), this.appContext);
    }

    public final void handleSection(a6 a6Var) {
        y4.a aVarA = y4.a(this.adConfig.getSlotId());
        u5.a(a6Var, this.adConfig, aVarA).a(new g0(this, 13)).a(aVarA.a(), this.appContext);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void load() {
        if (isLoadCalled()) {
            c9.a("NativeBannerAd: Doesn't support multiple load");
        } else {
            u5.a(this.adConfig, this.metricFactory).a(new h(this, 12)).a(this.metricFactory.a(), this.appContext);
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
        z1 z1Var = this.engine;
        if (z1Var != null) {
            z1Var.registerView(view, list, this.adChoicesPlacement);
        }
    }

    public void setAdChoicesListener(NativeBannerAdChoicesListener nativeBannerAdChoicesListener) {
        this.adChoicesListener = nativeBannerAdChoicesListener;
    }

    public void setAdChoicesOptionListener(NativeBannerAdChoicesOptionListener nativeBannerAdChoicesOptionListener) {
        this.adChoicesOptionListener = nativeBannerAdChoicesOptionListener;
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setAdChoicesPlacement(int i10) {
        this.adChoicesPlacement = i10;
    }

    public void setBanner(n5 n5Var) {
        this.engine = m6.a(this, n5Var, this.menuFactory, this.appContext);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setCachePolicy(int i10) {
        this.adConfig.setCachePolicy(i10);
    }

    public void setListener(NativeBannerAdListener nativeBannerAdListener) {
        this.listener = nativeBannerAdListener;
    }

    public void setMediaListener(NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        this.mediaListener = nativeBannerAdMediaListener;
        z1 z1Var = this.engine;
        if (z1Var != null) {
            z1Var.a(nativeBannerAdMediaListener);
        }
    }

    public void setMediationEnabled(boolean z10) {
        this.adConfig.setMediationEnabled(z10);
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void unregisterView() {
        w5.a(this);
        z1 z1Var = this.engine;
        if (z1Var != null) {
            z1Var.unregisterView();
        }
    }
}
