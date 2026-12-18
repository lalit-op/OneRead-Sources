package com.my.target.nativeads;

import alldocumentreader.office.viewer.filereader.pages.d;
import android.content.Context;
import android.widget.ImageView;
import com.my.target.c9;
import com.my.target.common.BaseAd;
import com.my.target.common.models.ImageData;
import com.my.target.d2;
import com.my.target.e6;
import com.my.target.g6;
import com.my.target.h6;
import com.my.target.k6;
import com.my.target.nativeads.banners.NativeAppwallBanner;
import com.my.target.nativeads.views.AppwallAdView;
import com.my.target.r6;
import com.my.target.u0;
import com.my.target.y8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAppwallAd extends BaseAd {
    private static final String DEFAULT_TITLE = "Apps";
    private static final int DEFAULT_TITLE_BACKGROUND_COLOR = -12232093;
    private static final int DEFAULT_TITLE_SUPPLEMENTARY_COLOR = -13220531;
    private static final int DEFAULT_TITLE_TEXT_COLOR = -1;
    private final ArrayList<NativeAppwallBanner> banners;
    private final HashMap<NativeAppwallBanner, e6> bannersMap;
    private final u0 clickHandler;
    private final Context context;
    private g6 engine;
    private boolean hideStatusBarInDialog;
    private AppwallAdListener listener;
    private k6 section;
    private String title;
    private int titleBackgroundColor;
    private int titleSupplementaryColor;
    private int titleTextColor;
    private WeakReference<AppwallAdView> viewWeakReference;

    public interface AppwallAdListener {
        void onClick(NativeAppwallBanner nativeAppwallBanner, NativeAppwallAd nativeAppwallAd);

        void onDismiss(NativeAppwallAd nativeAppwallAd);

        void onDisplay(NativeAppwallAd nativeAppwallAd);

        void onLoad(NativeAppwallAd nativeAppwallAd);

        void onNoAd(String str, NativeAppwallAd nativeAppwallAd);
    }

    public NativeAppwallAd(int i10, Context context) {
        super(i10, "appwall");
        this.clickHandler = u0.a();
        this.bannersMap = new HashMap<>();
        this.banners = new ArrayList<>();
        this.title = DEFAULT_TITLE;
        this.titleBackgroundColor = DEFAULT_TITLE_BACKGROUND_COLOR;
        this.titleSupplementaryColor = DEFAULT_TITLE_SUPPLEMENTARY_COLOR;
        this.titleTextColor = -1;
        this.hideStatusBarInDialog = false;
        this.context = context;
        this.adConfig.setCachePolicy(0);
        c9.c("Native appwall ad created. Version - 5.16.5");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(k6 k6Var, String str) {
        AppwallAdListener appwallAdListener = this.listener;
        if (appwallAdListener == null) {
            return;
        }
        if (k6Var == null) {
            if (str == null) {
                str = "no ad";
            }
            appwallAdListener.onNoAd(str, this);
            return;
        }
        this.section = k6Var;
        for (e6 e6Var : k6Var.c()) {
            NativeAppwallBanner nativeAppwallBannerNewBanner = NativeAppwallBanner.newBanner(e6Var);
            this.banners.add(nativeAppwallBannerNewBanner);
            this.bannersMap.put(nativeAppwallBannerNewBanner, e6Var);
        }
        this.listener.onLoad(this);
    }

    public static void loadImageToView(ImageData imageData, ImageView imageView) {
        d2.b(imageData, imageView);
    }

    public void destroy() {
        unregisterAppwallAdView();
        g6 g6Var = this.engine;
        if (g6Var != null) {
            g6Var.a();
            this.engine = null;
        }
        this.listener = null;
    }

    public void dismiss() {
        g6 g6Var = this.engine;
        if (g6Var != null) {
            g6Var.b();
        }
    }

    public ArrayList<NativeAppwallBanner> getBanners() {
        return this.banners;
    }

    public long getCachePeriod() {
        return this.adConfig.getCachePeriod();
    }

    public AppwallAdListener getListener() {
        return this.listener;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleBackgroundColor() {
        return this.titleBackgroundColor;
    }

    public int getTitleSupplementaryColor() {
        return this.titleSupplementaryColor;
    }

    public int getTitleTextColor() {
        return this.titleTextColor;
    }

    public void handleBannerClick(NativeAppwallBanner nativeAppwallBanner) {
        e6 e6Var = this.bannersMap.get(nativeAppwallBanner);
        if (e6Var == null) {
            c9.a("NativeAppwallAd: Unable to handle banner click - no internal banner for id " + nativeAppwallBanner.getId());
            return;
        }
        this.clickHandler.a(e6Var, this.context);
        if (this.section != null) {
            nativeAppwallBanner.setHasNotification(false);
            r6.a(this.section, this.adConfig).a(e6Var, false, this.context);
        }
        AppwallAdListener appwallAdListener = this.listener;
        if (appwallAdListener != null) {
            appwallAdListener.onClick(nativeAppwallBanner, this);
        }
    }

    public void handleBannerShow(NativeAppwallBanner nativeAppwallBanner) {
        e6 e6Var = this.bannersMap.get(nativeAppwallBanner);
        if (e6Var != null) {
            y8.a(e6Var.getStatHolder().b("playbackStarted"), this.context);
            return;
        }
        c9.a("NativeAppwallAd: Unable to handle banner show - no internal banner for id " + nativeAppwallBanner.getId());
    }

    public void handleBannersShow(List<NativeAppwallBanner> list) {
        ArrayList arrayList = new ArrayList();
        for (NativeAppwallBanner nativeAppwallBanner : list) {
            e6 e6Var = this.bannersMap.get(nativeAppwallBanner);
            if (e6Var != null) {
                c9.a("NativeAppwallAd: Ad shown, banner Id = " + nativeAppwallBanner.getId());
                arrayList.addAll(e6Var.getStatHolder().b("playbackStarted"));
            } else {
                c9.a("NativeAppwallAd: Unable to handle banner show - no internal banner for id " + nativeAppwallBanner.getId());
            }
        }
        if (arrayList.size() > 0) {
            y8.a(arrayList, this.context);
        }
    }

    public boolean hasNotifications() {
        Iterator<NativeAppwallBanner> it = this.bannersMap.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().isHasNotification()) {
                return true;
            }
        }
        return false;
    }

    public boolean isAutoLoadImages() {
        int cachePolicy = this.adConfig.getCachePolicy();
        return cachePolicy == 0 || cachePolicy == 1;
    }

    public boolean isHideStatusBarInDialog() {
        return this.hideStatusBarInDialog;
    }

    public void load() {
        if (isLoadCalled()) {
            c9.a("NativeAppwallAd: Appwall ad doesn't support multiple load");
        } else {
            h6.a(this.adConfig, this.metricFactory).a(new d(this, 11)).a(this.metricFactory.a(), this.context);
        }
    }

    public String prepareBannerClickLink(NativeAppwallBanner nativeAppwallBanner) {
        e6 e6Var = this.bannersMap.get(nativeAppwallBanner);
        if (e6Var == null) {
            c9.a("NativeAppwallAd: Unable to handle banner click - no internal banner for id " + nativeAppwallBanner.getId());
            return null;
        }
        y8.a(e6Var.getStatHolder().b("click"), this.context);
        k6 k6Var = this.section;
        if (k6Var != null) {
            r6.a(k6Var, this.adConfig).a(e6Var, false, this.context);
        }
        return e6Var.getTrackingLink();
    }

    public void registerAppwallAdView(AppwallAdView appwallAdView) {
        unregisterAppwallAdView();
        this.viewWeakReference = new WeakReference<>(appwallAdView);
        appwallAdView.setAppwallAdViewListener(new AppwallAdView.AppwallAdViewListener() { // from class: com.my.target.nativeads.NativeAppwallAd.1
            @Override // com.my.target.nativeads.views.AppwallAdView.AppwallAdViewListener
            public void onBannerClick(NativeAppwallBanner nativeAppwallBanner) {
                AppwallAdView appwallAdView2;
                NativeAppwallAd.this.handleBannerClick(nativeAppwallBanner);
                if (NativeAppwallAd.this.viewWeakReference == null || (appwallAdView2 = (AppwallAdView) NativeAppwallAd.this.viewWeakReference.get()) == null) {
                    return;
                }
                appwallAdView2.notifyDataSetChanged();
            }

            @Override // com.my.target.nativeads.views.AppwallAdView.AppwallAdViewListener
            public void onBannersShow(List<NativeAppwallBanner> list) {
                NativeAppwallAd.this.handleBannersShow(list);
            }
        });
    }

    public void setAutoLoadImages(boolean z10) {
        this.adConfig.setCachePolicy(0);
    }

    public void setCachePeriod(long j10) {
        this.adConfig.setCachePeriod(j10);
    }

    public void setHideStatusBarInDialog(boolean z10) {
        this.hideStatusBarInDialog = z10;
    }

    public void setListener(AppwallAdListener appwallAdListener) {
        this.listener = appwallAdListener;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleBackgroundColor(int i10) {
        this.titleBackgroundColor = i10;
    }

    public void setTitleSupplementaryColor(int i10) {
        this.titleSupplementaryColor = i10;
    }

    public void setTitleTextColor(int i10) {
        this.titleTextColor = i10;
    }

    public void show() {
        if (this.section == null || this.banners.size() <= 0) {
            c9.c("Native appwall ad show - no ad");
            return;
        }
        if (this.engine == null) {
            this.engine = g6.a(this);
        }
        this.engine.a(this.context);
    }

    public void unregisterAppwallAdView() {
        WeakReference<AppwallAdView> weakReference = this.viewWeakReference;
        if (weakReference != null) {
            AppwallAdView appwallAdView = weakReference.get();
            if (appwallAdView != null) {
                appwallAdView.setAppwallAdViewListener(null);
            }
            this.viewWeakReference.clear();
            this.viewWeakReference = null;
        }
    }
}
