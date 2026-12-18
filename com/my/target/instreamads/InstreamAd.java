package com.my.target.instreamads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.my.target.b1;
import com.my.target.c9;
import com.my.target.common.BaseAd;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.ShoppableAdsItem;
import com.my.target.common.models.VideoData;
import com.my.target.f2;
import com.my.target.f8;
import com.my.target.g2;
import com.my.target.j2;
import com.my.target.k4;
import com.my.target.m2;
import com.my.target.m4;
import com.my.target.n4;
import com.my.target.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s6.b;

/* JADX INFO: loaded from: classes2.dex */
public final class InstreamAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;
    private final MenuFactory adChoicesMenuFactory;
    private final Context context;
    private f2 engine;
    private boolean isFullscreen;
    private InstreamAdListener listener;
    private int loadingTimeoutSeconds;
    private float[] midpoints;
    private InstreamAdPlayer player;
    private j2 section;
    private float[] userMidpoints;
    private float videoDuration;
    private float volume;

    public static final class InstreamAdBanner {
        public final ImageData adChoicesIcon;
        public final String advertisingLabel;
        public final boolean allowClose;
        public final float allowCloseDelay;
        public final boolean allowPause;
        public final List<InstreamAdCompanionBanner> companionBanners;
        public final String ctaText;
        public final float duration;
        public final boolean hasAdChoices;
        public final boolean hasShoppable;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final String f9279id;
        public final List<ShoppableAdsItem> shoppableAdsItems;
        public final int videoHeight;
        public final int videoWidth;

        private InstreamAdBanner(String str, boolean z10, float f10, float f11, int i10, int i11, String str2, boolean z11, boolean z12, List<InstreamAdCompanionBanner> list, boolean z13, String str3, ImageData imageData, List<ShoppableAdsItem> list2) {
            this.f9279id = str;
            this.allowClose = z10;
            this.allowCloseDelay = f10;
            this.duration = f11;
            this.videoHeight = i11;
            this.videoWidth = i10;
            this.ctaText = str2;
            this.allowPause = z11;
            this.hasShoppable = z12;
            this.companionBanners = list;
            this.hasAdChoices = z13;
            this.advertisingLabel = str3;
            this.adChoicesIcon = imageData;
            this.shoppableAdsItems = list2;
        }

        public static InstreamAdBanner newBanner(k4 k4Var) {
            ImageData imageDataC;
            boolean z10;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < k4Var.getCompanionBanners().size(); i10++) {
                arrayList.add(InstreamAdCompanionBanner.newBanner(k4Var.getCompanionBanners().get(i10)));
            }
            if (k4Var.getAdChoices() != null) {
                imageDataC = k4Var.getAdChoices().c();
                z10 = true;
            } else {
                imageDataC = null;
                z10 = false;
            }
            f8 shoppableAdsData = k4Var.getShoppableAdsData();
            return new InstreamAdBanner(k4Var.getId(), k4Var.isAllowClose(), k4Var.getAllowCloseDelay(), k4Var.getDuration(), k4Var.getWidth(), k4Var.getHeight(), k4Var.getCtaText(), k4Var.isAllowPause(), k4Var.getShoppableBanner() != null, arrayList, z10, k4Var.getAdvertisingLabel(), imageDataC, shoppableAdsData == null ? null : shoppableAdsData.a());
        }
    }

    public static final class InstreamAdCompanionBanner {
        public final String adSlotID;
        public final String apiFramework;
        public final int assetHeight;
        public final int assetWidth;
        public final int expandedHeight;
        public final int expandedWidth;
        public final int height;
        public final String htmlResource;
        public final String iframeResource;
        public final boolean isClickable;
        public final String required;
        public final String staticResource;
        public final int width;

        private InstreamAdCompanionBanner(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str, String str2, String str3, String str4, String str5, String str6) {
            this.width = i10;
            this.height = i11;
            this.assetWidth = i12;
            this.assetHeight = i13;
            this.expandedWidth = i14;
            this.expandedHeight = i15;
            this.isClickable = z10;
            this.staticResource = str;
            this.iframeResource = str2;
            this.htmlResource = str3;
            this.apiFramework = str4;
            this.adSlotID = str5;
            this.required = str6;
        }

        public static InstreamAdCompanionBanner newBanner(z0 z0Var) {
            return new InstreamAdCompanionBanner(z0Var.getWidth(), z0Var.getHeight(), z0Var.getAssetWidth(), z0Var.getAssetHeight(), z0Var.getExpandedWidth(), z0Var.getExpandedHeight(), !TextUtils.isEmpty(z0Var.getTrackingLink()), z0Var.getStaticResource(), z0Var.getIframeResource(), z0Var.getHtmlResource(), z0Var.getApiFramework(), z0Var.getAdSlotID(), z0Var.getRequired());
        }
    }

    public interface InstreamAdListener {
        void onBannerComplete(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerPause(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerResume(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerShouldClose();

        void onBannerStart(InstreamAd instreamAd, InstreamAdBanner instreamAdBanner);

        void onBannerTimeLeftChange(float f10, float f11, InstreamAd instreamAd);

        void onComplete(String str, InstreamAd instreamAd);

        void onError(String str, InstreamAd instreamAd);

        void onLoad(InstreamAd instreamAd);

        void onNoAd(String str, InstreamAd instreamAd);
    }

    public InstreamAd(int i10, Context context) {
        super(i10, "instreamads");
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        this.adChoicesMenuFactory = new b1();
        c9.c("Instream ad created. Version - 5.16.5");
    }

    public InstreamAd(int i10, MenuFactory menuFactory, Context context) {
        super(i10, "instreamads");
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        this.adChoicesMenuFactory = menuFactory;
        c9.c("Instream ad created. Version - 5.16.5");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(j2 j2Var, String str) {
        if (this.listener == null) {
            return;
        }
        if (j2Var == null || !j2Var.d()) {
            InstreamAdListener instreamAdListener = this.listener;
            if (str == null) {
                str = "no ad";
            }
            instreamAdListener.onNoAd(str, this);
            return;
        }
        this.section = j2Var;
        f2 f2VarA = f2.a(this, j2Var, this.adConfig, this.metricFactory, this.adChoicesMenuFactory);
        this.engine = f2VarA;
        f2VarA.a(this.loadingTimeoutSeconds);
        this.engine.a(this.volume);
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            this.engine.a(instreamAdPlayer);
        }
        configureMidpoints(this.videoDuration, this.userMidpoints);
        this.listener.onLoad(this);
    }

    private void start(String str) {
        f2 f2Var = this.engine;
        if (f2Var == null) {
            c9.a("InstreamAd: Unable to start ad - not loaded yet");
        } else if (f2Var.c() == null) {
            c9.a("InstreamAd: Unable to start ad - player has not set");
        } else {
            this.engine.c(str);
        }
    }

    public void configureMidpoints(float f10) {
        configureMidpoints(f10, null);
    }

    public void configureMidpoints(float f10, float[] fArr) {
        m4<VideoData> m4VarA;
        String str;
        if (f10 <= 0.0f) {
            str = "InstreamAd: Midpoints are not configured, duration is not set or <= zero";
        } else {
            if (this.midpoints == null) {
                this.userMidpoints = fArr;
                this.videoDuration = f10;
                j2 j2Var = this.section;
                if (j2Var == null || (m4VarA = j2Var.a("midroll")) == null) {
                    return;
                }
                float[] fArrA = n4.a(m4VarA, this.userMidpoints, f10);
                this.midpoints = fArrA;
                f2 f2Var = this.engine;
                if (f2Var != null) {
                    f2Var.a(fArrA);
                    return;
                }
                return;
            }
            str = "InstreamAd: Midpoints already configured";
        }
        c9.a(str);
    }

    public void configureMidpointsPercents(float f10, float[] fArr) {
        if (fArr == null) {
            configureMidpoints(f10);
        } else {
            configureMidpoints(f10, n4.a(f10, fArr));
        }
    }

    public void destroy() {
        this.listener = null;
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a();
        }
    }

    public InstreamAdListener getListener() {
        return this.listener;
    }

    public int getLoadingTimeout() {
        return this.loadingTimeoutSeconds;
    }

    public float[] getMidPoints() {
        float[] fArr = this.midpoints;
        return fArr == null ? new float[0] : (float[]) fArr.clone();
    }

    public InstreamAdPlayer getPlayer() {
        return this.player;
    }

    public View getShoppableView(Context context) {
        f2 f2Var = this.engine;
        if (f2Var == null) {
            return null;
        }
        return f2Var.a(context);
    }

    public int getVideoQuality() {
        return this.adConfig.getVideoQuality();
    }

    public List<String> getVideoSectionNames() {
        if (this.section == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<m4<VideoData>> arrayListC = this.section.c();
        if (arrayListC.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        for (m4<VideoData> m4Var : arrayListC) {
            if (m4Var.a() > 0 || m4Var.i()) {
                arrayList.add(m4Var.h());
            }
        }
        return arrayList;
    }

    public float getVolume() {
        f2 f2Var = this.engine;
        return f2Var != null ? f2Var.d() : this.volume;
    }

    public void handleAdChoicesClick(Context context) {
        f2 f2Var = this.engine;
        if (f2Var == null) {
            return;
        }
        f2Var.b(context);
    }

    public void handleClick() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.e();
        }
    }

    public void handleCompanionClick(InstreamAdCompanionBanner instreamAdCompanionBanner) {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.b(instreamAdCompanionBanner);
        }
    }

    public void handleCompanionClick(InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a(instreamAdCompanionBanner, context);
        }
    }

    public void handleCompanionShow(InstreamAdCompanionBanner instreamAdCompanionBanner) {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.c(instreamAdCompanionBanner);
        }
    }

    public boolean isFullscreen() {
        return this.isFullscreen;
    }

    public boolean isShoppablePresented() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            return f2Var.f();
        }
        return false;
    }

    public void load() {
        if (isLoadCalled()) {
            c9.a("InstreamAd: Doesn't support multiple load");
        } else {
            g2.a(this.adConfig, this.metricFactory, this.loadingTimeoutSeconds).a(new b(this, 17)).a(this.metricFactory.a(), this.context);
        }
    }

    public void pause() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.g();
        }
    }

    public void resume() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.i();
        }
    }

    public void setFullscreen(boolean z10) {
        this.isFullscreen = z10;
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a(z10);
        }
    }

    public void setListener(InstreamAdListener instreamAdListener) {
        this.listener = instreamAdListener;
    }

    public void setLoadingTimeout(int i10) {
        if (i10 < 5) {
            c9.a("InstreamAd: Unable to set ad loading timeout < 5, set to 5 seconds");
            this.loadingTimeoutSeconds = 5;
        } else {
            c9.a("InstreamAd: Ad loading timeout set to " + i10 + " seconds");
            this.loadingTimeoutSeconds = i10;
        }
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a(this.loadingTimeoutSeconds);
        }
    }

    public void setPlayer(InstreamAdPlayer instreamAdPlayer) {
        this.player = instreamAdPlayer;
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a(instreamAdPlayer);
        }
    }

    public void setShoppablePresented(boolean z10) {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.b(z10);
        }
    }

    public void setVideoQuality(int i10) {
        this.adConfig.setVideoQuality(i10);
    }

    public void setVolume(float f10) {
        if (Float.compare(f10, 0.0f) < 0 || Float.compare(f10, 1.0f) > 0) {
            c9.a("InstreamAd: Unable to set volume" + f10 + ", volume must be in range [0..1]");
            return;
        }
        this.volume = f10;
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a(f10);
        }
    }

    public void shoppableAdsItemClick(String str) {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.a(str);
        }
    }

    public void shoppableAdsItemShow(String str) {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.b(str);
        }
    }

    public void skip() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.j();
        }
    }

    public void skipBanner() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.k();
        }
    }

    public void startMidroll(float f10) {
        f2 f2Var = this.engine;
        if (f2Var == null) {
            c9.a("InstreamAd: Unable to start ad: not loaded yet");
        } else if (f2Var.c() == null) {
            c9.a("InstreamAd: Unable to start ad: player has not set");
        } else {
            this.engine.b(f10);
        }
    }

    public void startPauseroll() {
        start("pauseroll");
    }

    public void startPostroll() {
        start("postroll");
    }

    public void startPreroll() {
        start("preroll");
    }

    public void stop() {
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.l();
        }
    }

    public void swapPlayer(InstreamAdPlayer instreamAdPlayer) {
        this.player = instreamAdPlayer;
        f2 f2Var = this.engine;
        if (f2Var != null) {
            f2Var.b(instreamAdPlayer);
        }
    }

    public void useDefaultPlayer() {
        useDefaultPlayer(true);
    }

    public void useDefaultPlayer(boolean z10) {
        m2 m2Var = new m2(this.context);
        m2Var.setUseExoPlayer(z10);
        setPlayer(m2Var);
    }
}
