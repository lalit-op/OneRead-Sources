package com.my.target.mediation;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.wps.fc.codec.a;
import com.my.target.a6;
import com.my.target.c9;
import com.my.target.common.CustomParams;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetNativeAdAdapter implements MediationNativeAdAdapter, AdChoicesClickHandler {

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private NativeAd f9469ad;
    private a6 section;

    public class AdListener implements NativeAd.NativeAdListener, NativeAd.NativeAdChoicesListener, NativeAd.NativeAdChoicesOptionListener {
        private final MediationNativeAdAdapter.MediationNativeAdListener mediationListener;

        public AdListener(MediationNativeAdAdapter.MediationNativeAdListener mediationNativeAdListener) {
            this.mediationListener = mediationNativeAdListener;
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
        public void closeIfAutomaticallyDisabled(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: the ad [" + nativeAd + "] should close manually");
            this.mediationListener.closeIfAutomaticallyDisabled(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesListener
        public void onAdChoicesIconLoad(ImageData imageData, boolean z10, NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: AdChoices icon downloading successfully");
            this.mediationListener.onAdChoicesIconLoad(imageData, z10, MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onClick(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: Ad clicked");
            this.mediationListener.onClick(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
        public void onCloseAutomatically(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: the ad [" + nativeAd + "] should close automatically");
            this.mediationListener.onCloseAutomatically(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onLoad(NativePromoBanner nativePromoBanner, NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: Ad loaded");
            this.mediationListener.onLoad(nativePromoBanner, MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onNoAd(String str, NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: No ad (" + str + ")");
            this.mediationListener.onNoAd(str, MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onShow(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: Ad shown");
            this.mediationListener.onShow(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onVideoComplete(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: Video completed");
            this.mediationListener.onVideoComplete(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onVideoPause(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: Video paused");
            this.mediationListener.onVideoPause(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onVideoPlay(NativeAd nativeAd) {
            c9.a("MyTargetNativeAdAdapter: Video playing");
            this.mediationListener.onVideoPlay(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
        public boolean shouldCloseAutomatically() {
            c9.a("MyTargetNativeAdAdapter: call 'shouldCloseAutomatically' for the ad");
            return this.mediationListener.shouldCloseAutomatically();
        }
    }

    @Override // com.my.target.mediation.MediationAdapter
    public void destroy() {
        NativeAd nativeAd = this.f9469ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
        this.f9469ad.setListener(null);
        this.f9469ad = null;
    }

    @Override // com.my.target.mediation.MediationNativeAdAdapter
    public View getMediaView(Context context) {
        return null;
    }

    @Override // com.my.target.mediation.AdChoicesClickHandler
    public void handleAdChoicesClick(Context context) {
        NativeAd nativeAd = this.f9469ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.handleAdChoicesClick(context);
    }

    @Override // com.my.target.mediation.MediationNativeAdAdapter
    public void load(MediationNativeAdConfig mediationNativeAdConfig, MediationNativeAdAdapter.MediationNativeAdListener mediationNativeAdListener, Context context) {
        String placementId = mediationNativeAdConfig.getPlacementId();
        try {
            int i10 = Integer.parseInt(placementId);
            NativeAd nativeAd = new NativeAd(i10, mediationNativeAdConfig.getMenuFactory(), context);
            this.f9469ad = nativeAd;
            nativeAd.setMediationEnabled(false);
            this.f9469ad.setCachePolicy(mediationNativeAdConfig.getCachePolicy());
            AdListener adListener = new AdListener(mediationNativeAdListener);
            this.f9469ad.setListener(adListener);
            this.f9469ad.setAdChoicesListener(adListener);
            this.f9469ad.setAdChoicesOptionListener(adListener);
            CustomParams customParams = this.f9469ad.getCustomParams();
            customParams.setAge(mediationNativeAdConfig.getAge());
            customParams.setGender(mediationNativeAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationNativeAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationNativeAdConfig.getPayload();
            if (this.section != null) {
                c9.a("MyTargetNativeAdAdapter: Got banner from mediation response");
                this.f9469ad.handleSection(this.section);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                c9.a("MyTargetNativeAdAdapter: Load id " + i10);
                this.f9469ad.load();
                return;
            }
            c9.a("MyTargetNativeAdAdapter: Load id " + i10 + " from BID " + payload);
            this.f9469ad.loadFromBid(payload);
        } catch (Throwable unused) {
            String strI = a.i("failed to request ad, unable to convert slotId ", placementId, " to int");
            c9.b("MyTargetNativeAdAdapter error: " + strI);
            mediationNativeAdListener.onNoAd(strI, this);
        }
    }

    @Override // com.my.target.mediation.MediationNativeAdAdapter
    public void registerView(View view, List<View> list, int i10) {
        NativeAd nativeAd = this.f9469ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.setAdChoicesPlacement(i10);
        this.f9469ad.registerView(view, list);
    }

    public void setSection(a6 a6Var) {
        this.section = a6Var;
    }

    @Override // com.my.target.mediation.MediationNativeAdAdapter
    public void unregisterView() {
        NativeAd nativeAd = this.f9469ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }
}
