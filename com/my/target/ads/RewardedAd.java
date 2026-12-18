package com.my.target.ads;

import android.content.Context;
import com.my.target.c3;
import com.my.target.c9;
import com.my.target.o3;
import com.my.target.o4;
import com.my.target.w4;
import com.my.target.x1;
import com.my.target.z2;

/* JADX INFO: loaded from: classes2.dex */
public final class RewardedAd extends BaseInterstitialAd {
    public RewardedAdListener listener;

    public class EngineListener implements x1.a {
        private EngineListener() {
        }

        @Override // com.my.target.x1.a
        public void onClick() {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onClick(rewardedAd);
            }
        }

        @Override // com.my.target.x1.a
        public void onDismiss() {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onDismiss(rewardedAd);
            }
        }

        @Override // com.my.target.x1.a
        public void onDisplay() {
            RewardedAd.this.finishRenderMetrics();
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onDisplay(rewardedAd);
            }
        }

        @Override // com.my.target.x1.a
        public void onLoad() {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onLoad(rewardedAd);
            }
        }

        @Override // com.my.target.x1.a
        public void onNoAd(String str) {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onNoAd(str, rewardedAd);
            }
        }

        @Override // com.my.target.x1.a
        public void onStartDisplaying() {
            RewardedAd.this.startRenderMetrics();
        }

        @Override // com.my.target.x1.a
        public void onVideoCompleted() {
        }
    }

    public interface RewardedAdListener {
        void onClick(RewardedAd rewardedAd);

        void onDismiss(RewardedAd rewardedAd);

        void onDisplay(RewardedAd rewardedAd);

        void onLoad(RewardedAd rewardedAd);

        void onNoAd(String str, RewardedAd rewardedAd);

        void onReward(Reward reward, RewardedAd rewardedAd);
    }

    public class RewardedListener implements x1.b {
        private RewardedListener() {
        }

        @Override // com.my.target.x1.b
        public void onReward(Reward reward) {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onReward(reward, rewardedAd);
            }
        }
    }

    public RewardedAd(int i10, Context context) {
        super(i10, "rewarded", context);
        c9.c("Rewarded ad created. Version - 5.16.5");
    }

    @Override // com.my.target.ads.BaseInterstitialAd
    public void destroy() {
        super.destroy();
        this.listener = null;
    }

    public RewardedAdListener getListener() {
        return this.listener;
    }

    @Override // com.my.target.ads.BaseInterstitialAd
    public void handleResult(o3 o3Var, String str) {
        z2 z2VarC;
        o4 o4VarB;
        if (this.listener == null) {
            return;
        }
        if (o3Var != null) {
            z2VarC = o3Var.c();
            o4VarB = o3Var.b();
        } else {
            z2VarC = null;
            o4VarB = null;
        }
        if (z2VarC != null) {
            c3 c3VarA = c3.a(z2VarC, o3Var, this.useExoPlayer, new EngineListener());
            this.engine = c3VarA;
            if (c3VarA == null) {
                this.listener.onNoAd("no ad", this);
                return;
            } else {
                c3VarA.a(new RewardedListener());
                this.listener.onLoad(this);
                return;
            }
        }
        if (o4VarB != null) {
            w4 w4VarA = w4.a(o4VarB, this.adConfig, this.metricFactory, new EngineListener());
            w4VarA.a(new RewardedListener());
            this.engine = w4VarA;
            w4VarA.b(this.context);
            return;
        }
        RewardedAdListener rewardedAdListener = this.listener;
        if (str == null) {
            str = "no ad";
        }
        rewardedAdListener.onNoAd(str, this);
    }

    public void setListener(RewardedAdListener rewardedAdListener) {
        this.listener = rewardedAdListener;
    }
}
