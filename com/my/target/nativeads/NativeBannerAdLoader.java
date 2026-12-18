package com.my.target.nativeads;

import a5.g;
import android.content.Context;
import com.my.target.a6;
import com.my.target.c9;
import com.my.target.common.BaseAd;
import com.my.target.common.menu.MenuFactory;
import com.my.target.l;
import com.my.target.n5;
import com.my.target.u5;
import com.my.target.y4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeBannerAdLoader extends BaseAd {
    private l<a6> adFactory;
    private final Context appContext;
    private final MenuFactory menuFactory;
    private OnLoad onLoad;

    public interface OnLoad {
        void onLoad(List<NativeBannerAd> list);
    }

    private NativeBannerAdLoader(int i10, int i11, Context context, MenuFactory menuFactory) {
        super(i10, "nativebanner");
        if (i11 < 1) {
            c9.a("NativeBannerAdLoader: Invalid bannersCount < 1, bannersCount set to 1");
            i11 = 1;
        }
        this.adConfig.setBannersCount(i11);
        this.adConfig.setMediationEnabled(false);
        this.appContext = context.getApplicationContext();
        this.menuFactory = menuFactory;
        c9.c("Native banner ad loader created. Version - 5.16.5");
    }

    private void handleResult(a6 a6Var, String str) {
        OnLoad onLoad;
        ArrayList arrayList;
        if (this.onLoad == null) {
            return;
        }
        List<n5> listC = a6Var == null ? null : a6Var.c();
        if (listC == null || listC.size() < 1) {
            onLoad = this.onLoad;
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            for (n5 n5Var : listC) {
                NativeBannerAd nativeBannerAd = new NativeBannerAd(this.adConfig.getSlotId(), this.menuFactory, this.appContext);
                nativeBannerAd.setCachePolicy(this.adConfig.getCachePolicy());
                nativeBannerAd.setBanner(n5Var);
                arrayList.add(nativeBannerAd);
            }
            onLoad = this.onLoad;
        }
        onLoad.onLoad(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0(l lVar, a6 a6Var, String str) {
        if (lVar == this.adFactory) {
            this.adFactory = null;
            handleResult(a6Var, str);
        }
    }

    public static NativeBannerAdLoader newLoader(int i10, int i11, Context context) {
        return new NativeBannerAdLoader(i10, i11, context, null);
    }

    public static NativeBannerAdLoader newLoader(int i10, int i11, Context context, MenuFactory menuFactory) {
        return new NativeBannerAdLoader(i10, i11, context, menuFactory);
    }

    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeBannerAdLoader load() {
        y4 y4VarA = this.metricFactory.a();
        l<a6> lVarA = u5.a(this.adConfig, this.metricFactory);
        this.adFactory = lVarA;
        lVarA.a(new g(8, this, lVarA)).a(y4VarA, this.appContext);
        return this;
    }

    public void setCachePolicy(int i10) {
        this.adConfig.setCachePolicy(i10);
    }

    public NativeBannerAdLoader setOnLoad(OnLoad onLoad) {
        this.onLoad = onLoad;
        return this;
    }
}
