package com.my.target.mediation;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.codec.a;
import com.my.target.ads.Reward;
import com.my.target.ads.RewardedAd;
import com.my.target.c9;
import com.my.target.common.CustomParams;
import com.my.target.o3;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetRewardedAdAdapter implements MediationRewardedAdAdapter {

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private RewardedAd f9471ad;
    private o3 section;

    public class AdListener implements RewardedAd.RewardedAdListener {
        private final MediationRewardedAdAdapter.MediationRewardedAdListener mediationListener;

        public AdListener(MediationRewardedAdAdapter.MediationRewardedAdListener mediationRewardedAdListener) {
            this.mediationListener = mediationRewardedAdListener;
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onClick(RewardedAd rewardedAd) {
            c9.a("MyTargetRewardedAdAdapter$AdListener: Ad clicked");
            this.mediationListener.onClick(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onDismiss(RewardedAd rewardedAd) {
            c9.a("MyTargetRewardedAdAdapter$AdListener: Ad dismissed");
            this.mediationListener.onDismiss(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onDisplay(RewardedAd rewardedAd) {
            c9.a("MyTargetRewardedAdAdapter$AdListener: Ad displayed");
            this.mediationListener.onDisplay(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onLoad(RewardedAd rewardedAd) {
            c9.a("MyTargetRewardedAdAdapter$AdListener: Ad loaded");
            this.mediationListener.onLoad(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onNoAd(String str, RewardedAd rewardedAd) {
            c9.a("MyTargetRewardedAdAdapter$AdListener: No ad (" + str + ")");
            this.mediationListener.onNoAd(str, MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onReward(Reward reward, RewardedAd rewardedAd) {
            c9.a("MyTargetRewardedAdAdapter$AdListener: onReward - " + reward.type);
            this.mediationListener.onReward(reward, MyTargetRewardedAdAdapter.this);
        }
    }

    @Override // com.my.target.mediation.MediationAdapter
    public void destroy() {
        RewardedAd rewardedAd = this.f9471ad;
        if (rewardedAd == null) {
            return;
        }
        rewardedAd.setListener(null);
        this.f9471ad.destroy();
        this.f9471ad = null;
    }

    @Override // com.my.target.mediation.MediationRewardedAdAdapter
    public void dismiss() {
        RewardedAd rewardedAd = this.f9471ad;
        if (rewardedAd == null) {
            return;
        }
        rewardedAd.dismiss();
    }

    @Override // com.my.target.mediation.MediationRewardedAdAdapter
    public void load(MediationAdConfig mediationAdConfig, MediationRewardedAdAdapter.MediationRewardedAdListener mediationRewardedAdListener, Context context) {
        String placementId = mediationAdConfig.getPlacementId();
        try {
            int i10 = Integer.parseInt(placementId);
            RewardedAd rewardedAd = new RewardedAd(i10, context);
            this.f9471ad = rewardedAd;
            rewardedAd.setMediationEnabled(false);
            this.f9471ad.setListener(new AdListener(mediationRewardedAdListener));
            CustomParams customParams = this.f9471ad.getCustomParams();
            customParams.setAge(mediationAdConfig.getAge());
            customParams.setGender(mediationAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationAdConfig.getPayload();
            if (this.section != null) {
                c9.a("MyTargetRewardedAdAdapter: Got banner from mediation response");
                this.f9471ad.handleSection(this.section);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                c9.a("MyTargetRewardedAdAdapter: Load id " + i10);
                this.f9471ad.load();
                return;
            }
            c9.a("MyTargetRewardedAdAdapter: Load id " + i10 + " from BID " + payload);
            this.f9471ad.loadFromBid(payload);
        } catch (Throwable unused) {
            String strI = a.i("failed to request ad, unable to convert slotId ", placementId, " to int");
            c9.b("MyTargetRewardedAdAdapter: Error - " + strI);
            mediationRewardedAdListener.onNoAd(strI, this);
        }
    }

    public void setSection(o3 o3Var) {
        this.section = o3Var;
    }

    @Override // com.my.target.mediation.MediationRewardedAdAdapter
    public void show(Context context) {
        RewardedAd rewardedAd = this.f9471ad;
        if (rewardedAd == null) {
            return;
        }
        rewardedAd.show();
    }
}
