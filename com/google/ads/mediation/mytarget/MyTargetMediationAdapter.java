package com.google.ads.mediation.mytarget;

import ab.a;
import ab.e;
import ab.n;
import ab.w;
import ab.x;
import ab.y;
import android.content.Context;
import android.util.Log;
import com.my.target.ads.Reward;
import com.my.target.ads.RewardedAd;
import com.my.target.common.CustomParams;
import com.my.target.common.MyTargetVersion;
import fb.b;
import java.util.List;
import oa.r;

/* JADX INFO: loaded from: classes.dex */
public class MyTargetMediationAdapter extends a implements w, RewardedAd.RewardedAdListener {
    public static final int ERROR_BANNER_SIZE_MISMATCH = 102;
    public static final String ERROR_DOMAIN = "com.google.ads.mediation.mytarget";
    public static final int ERROR_INVALID_NATIVE_AD_LOADED = 104;
    public static final int ERROR_INVALID_SERVER_PARAMETERS = 101;
    public static final int ERROR_MISSING_REQUIRED_NATIVE_ASSET = 105;
    public static final int ERROR_MY_TARGET_SDK = 100;
    public static final int ERROR_NON_UNIFIED_NATIVE_REQUEST = 103;
    public static final String MY_TARGET_SDK_ERROR_DOMAIN = "com.my.target.ads";
    static final String TAG = "MyTargetMediationAdapter";
    private e<w, x> mAdLoadCallback;
    private RewardedAd mRewardedAd;
    private x mRewardedAdCallback;

    public static class MyTargetReward implements b {
        private final String type;

        public MyTargetReward(Reward reward) {
            this.type = reward.type;
        }

        @Override // fb.b
        public int getAmount() {
            return 1;
        }

        @Override // fb.b
        public String getType() {
            return this.type;
        }
    }

    @Override // ab.a
    public r getSDKVersionInfo() {
        String[] strArrSplit = MyTargetVersion.VERSION.split("\\.");
        if (strArrSplit.length >= 3) {
            return new r(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", MyTargetVersion.VERSION));
        return new r(0, 0, 0);
    }

    @Override // ab.a
    public r getVersionInfo() {
        String[] strArrSplit = BuildConfig.ADAPTER_VERSION.split("\\.");
        if (strArrSplit.length >= 4) {
            return new r(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[3]) + (Integer.parseInt(strArrSplit[2]) * 100));
        }
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", BuildConfig.ADAPTER_VERSION));
        return new r(0, 0, 0);
    }

    @Override // ab.a
    public void initialize(Context context, ab.b bVar, List<n> list) {
        bVar.onInitializationSucceeded();
    }

    @Override // ab.a
    public void loadRewardedAd(y yVar, e<w, x> eVar) {
        Context context = yVar.d;
        int iCheckAndGetSlotId = MyTargetTools.checkAndGetSlotId(context, yVar.f257b);
        String str = TAG;
        Log.d(str, "Requesting myTarget rewarded mediation with slot ID: " + iCheckAndGetSlotId);
        if (iCheckAndGetSlotId < 0) {
            oa.a aVar = new oa.a(101, "Missing or invalid Slot ID.", "com.google.ads.mediation.mytarget", null);
            Log.e(str, "Missing or invalid Slot ID.");
            eVar.onFailure(aVar);
            return;
        }
        this.mAdLoadCallback = eVar;
        RewardedAd rewardedAd = new RewardedAd(iCheckAndGetSlotId, context);
        this.mRewardedAd = rewardedAd;
        CustomParams customParams = rewardedAd.getCustomParams();
        MyTargetTools.handleMediationExtras(str, yVar.f258c, customParams);
        customParams.setCustomParam("mediation", "1");
        this.mRewardedAd.setListener(this);
        this.mRewardedAd.load();
    }

    @Override // com.my.target.ads.RewardedAd.RewardedAdListener
    public void onClick(RewardedAd rewardedAd) {
        Log.d(TAG, "Ad clicked.");
        x xVar = this.mRewardedAdCallback;
        if (xVar != null) {
            xVar.reportAdClicked();
        }
    }

    @Override // com.my.target.ads.RewardedAd.RewardedAdListener
    public void onDismiss(RewardedAd rewardedAd) {
        Log.d(TAG, "Ad dismissed.");
        x xVar = this.mRewardedAdCallback;
        if (xVar != null) {
            xVar.onAdClosed();
        }
    }

    @Override // com.my.target.ads.RewardedAd.RewardedAdListener
    public void onDisplay(RewardedAd rewardedAd) {
        Log.d(TAG, "Ad displayed.");
        x xVar = this.mRewardedAdCallback;
        if (xVar != null) {
            xVar.onAdOpened();
            this.mRewardedAdCallback.onVideoStart();
            this.mRewardedAdCallback.reportAdImpression();
        }
    }

    @Override // com.my.target.ads.RewardedAd.RewardedAdListener
    public void onLoad(RewardedAd rewardedAd) {
        Log.d(TAG, "Ad loaded.");
        e<w, x> eVar = this.mAdLoadCallback;
        if (eVar != null) {
            this.mRewardedAdCallback = eVar.onSuccess(this);
        }
    }

    @Override // com.my.target.ads.RewardedAd.RewardedAdListener
    public void onNoAd(String str, RewardedAd rewardedAd) {
        oa.a aVar = new oa.a(100, str, MY_TARGET_SDK_ERROR_DOMAIN, null);
        Log.e(TAG, str);
        e<w, x> eVar = this.mAdLoadCallback;
        if (eVar != null) {
            eVar.onFailure(aVar);
        }
    }

    @Override // com.my.target.ads.RewardedAd.RewardedAdListener
    public void onReward(Reward reward, RewardedAd rewardedAd) {
        Log.d(TAG, "Rewarded.");
        x xVar = this.mRewardedAdCallback;
        if (xVar != null) {
            xVar.onVideoComplete();
            this.mRewardedAdCallback.onUserEarnedReward(new MyTargetReward(reward));
        }
    }

    @Override // ab.w
    public void showAd(Context context) {
        Log.d(TAG, "Showing video.");
        RewardedAd rewardedAd = this.mRewardedAd;
        if (rewardedAd != null) {
            rewardedAd.show();
            return;
        }
        x xVar = this.mRewardedAdCallback;
        if (xVar != null) {
            xVar.onAdFailedToShow("Rewarded Video is null.");
        }
    }
}
