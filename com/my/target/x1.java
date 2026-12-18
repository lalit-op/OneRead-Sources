package com.my.target;

import android.content.Context;
import com.my.target.ads.Reward;

/* JADX INFO: loaded from: classes2.dex */
public interface x1 {

    public interface a {
        void onClick();

        void onDismiss();

        void onDisplay();

        void onLoad();

        void onNoAd(String str);

        void onStartDisplaying();

        void onVideoCompleted();
    }

    public interface b {
        void onReward(Reward reward);
    }

    void a(Context context);

    void a(b bVar);

    String c();

    float d();

    void destroy();

    void dismiss();
}
