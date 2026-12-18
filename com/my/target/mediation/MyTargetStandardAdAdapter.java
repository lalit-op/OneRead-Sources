package com.my.target.mediation;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.codec.a;
import com.my.target.ads.MyTargetView;
import com.my.target.c9;
import com.my.target.common.CustomParams;
import com.my.target.s8;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetStandardAdAdapter implements MediationStandardAdAdapter {
    private MyTargetView myTargetView;
    private s8 section;

    public class AdListener implements MyTargetView.MyTargetViewListener {
        private final MediationStandardAdAdapter.MediationStandardAdListener mediationListener;

        public AdListener(MediationStandardAdAdapter.MediationStandardAdListener mediationStandardAdListener) {
            this.mediationListener = mediationStandardAdListener;
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onClick(MyTargetView myTargetView) {
            c9.a("MyTargetStandardAdAdapter: Ad clicked");
            this.mediationListener.onClick(MyTargetStandardAdAdapter.this);
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onLoad(MyTargetView myTargetView) {
            c9.a("MyTargetStandardAdAdapter: Ad loaded");
            this.mediationListener.onLoad(myTargetView, MyTargetStandardAdAdapter.this);
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onNoAd(String str, MyTargetView myTargetView) {
            c9.a("MyTargetStandardAdAdapter: No ad (" + str + ")");
            this.mediationListener.onNoAd(str, MyTargetStandardAdAdapter.this);
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onShow(MyTargetView myTargetView) {
            c9.a("MyTargetStandardAdAdapter: Ad shown");
            this.mediationListener.onShow(MyTargetStandardAdAdapter.this);
        }
    }

    @Override // com.my.target.mediation.MediationAdapter
    public void destroy() {
        MyTargetView myTargetView = this.myTargetView;
        if (myTargetView == null) {
            return;
        }
        myTargetView.setListener(null);
        this.myTargetView.destroy();
        this.myTargetView = null;
    }

    @Override // com.my.target.mediation.MediationStandardAdAdapter
    public void load(MediationAdConfig mediationAdConfig, MyTargetView.AdSize adSize, MediationStandardAdAdapter.MediationStandardAdListener mediationStandardAdListener, Context context) {
        String placementId = mediationAdConfig.getPlacementId();
        try {
            int i10 = Integer.parseInt(placementId);
            MyTargetView myTargetView = new MyTargetView(context);
            this.myTargetView = myTargetView;
            myTargetView.setSlotId(i10);
            this.myTargetView.setAdSize(adSize);
            this.myTargetView.setRefreshAd(false);
            this.myTargetView.setMediationEnabled(false);
            this.myTargetView.setListener(new AdListener(mediationStandardAdListener));
            CustomParams customParams = this.myTargetView.getCustomParams();
            customParams.setAge(mediationAdConfig.getAge());
            customParams.setGender(mediationAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationAdConfig.getPayload();
            if (this.section != null) {
                c9.a("MyTargetStandardAdAdapter: Got banner from mediation response");
                this.myTargetView.handleSection(this.section, adSize);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                c9.a("MyTargetStandardAdAdapter: Load id " + i10);
                this.myTargetView.load();
                return;
            }
            c9.a("MyTargetStandardAdAdapter: Load id " + i10 + " from BID " + payload);
            this.myTargetView.loadFromBid(payload);
        } catch (Throwable unused) {
            String strI = a.i("failed to request ad, unable to convert slotId ", placementId, " to int");
            c9.b("MyTargetStandardAdAdapter: Error - " + strI);
            mediationStandardAdListener.onNoAd(strI, this);
        }
    }

    public void setSection(s8 s8Var) {
        this.section = s8Var;
    }
}
