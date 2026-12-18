package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationInterstitialAdAdapter;
import com.my.target.mediation.MyTargetInterstitialAdAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class r4 extends q4<MediationInterstitialAdAdapter> implements x1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x1.a f9747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public x1.b f9748l;

    public class a implements MediationInterstitialAdAdapter.MediationInterstitialAdListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p4 f9749a;

        public a(p4 p4Var) {
            this.f9749a = p4Var;
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onClick(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            r4 r4Var = r4.this;
            if (r4Var.d != mediationInterstitialAdAdapter) {
                return;
            }
            Context contextL = r4Var.l();
            if (contextL != null) {
                y8.a(this.f9749a.h().b("click"), contextL);
            }
            r4.this.f9747k.onClick();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onDismiss(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            r4 r4Var = r4.this;
            if (r4Var.d != mediationInterstitialAdAdapter) {
                return;
            }
            r4Var.f9747k.onDismiss();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onDisplay(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            r4 r4Var = r4.this;
            if (r4Var.d != mediationInterstitialAdAdapter) {
                return;
            }
            Context contextL = r4Var.l();
            if (contextL != null) {
                y8.a(this.f9749a.h().b("playbackStarted"), contextL);
            }
            r4.this.f9747k.onDisplay();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onLoad(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (r4.this.d != mediationInterstitialAdAdapter) {
                return;
            }
            c9.a("MediationInterstitialAdEngine$AdapterListener: Data from " + this.f9749a.b() + " ad network loaded successfully");
            r4.this.a(this.f9749a, true);
            r4.this.f9747k.onLoad();
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onNoAd(String str, MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            if (r4.this.d != mediationInterstitialAdAdapter) {
                return;
            }
            c9.a("MediationInterstitialAdEngine$AdapterListener: No data from " + this.f9749a.b() + " ad network");
            r4.this.a(this.f9749a, false);
        }

        @Override // com.my.target.mediation.MediationInterstitialAdAdapter.MediationInterstitialAdListener
        public void onVideoCompleted(MediationInterstitialAdAdapter mediationInterstitialAdAdapter) {
            r4 r4Var = r4.this;
            if (r4Var.d != mediationInterstitialAdAdapter) {
                return;
            }
            r4Var.f9747k.onVideoCompleted();
            Context contextL = r4.this.l();
            if (contextL != null) {
                y8.a(this.f9749a.h().b("reward"), contextL);
            }
            x1.b bVarO = r4.this.o();
            if (bVarO != null) {
                bVarO.onReward(Reward.getDefault());
            }
        }
    }

    public r4(o4 o4Var, j jVar, y4.a aVar, x1.a aVar2) {
        super(o4Var, jVar, aVar);
        this.f9747k = aVar2;
    }

    public static r4 a(o4 o4Var, j jVar, y4.a aVar, x1.a aVar2) {
        return new r4(o4Var, jVar, aVar, aVar2);
    }

    @Override // com.my.target.x1
    public void a(Context context) {
        T t = this.d;
        if (t == 0) {
            c9.b("MediationInterstitialAdEngine: Error - can't show ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) t).show(context);
        } catch (Throwable th2) {
            c9.b("MediationInterstitialAdEngine: Error - " + th2.toString());
        }
    }

    @Override // com.my.target.q4
    public void a(MediationInterstitialAdAdapter mediationInterstitialAdAdapter, p4 p4Var, Context context) {
        q4.a aVarA = q4.a.a(p4Var.e(), p4Var.d(), p4Var.c(), this.f9692a.getCustomParams().getAge(), this.f9692a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), TextUtils.isEmpty(this.f9698h) ? null : this.f9692a.getAdNetworkConfig(this.f9698h));
        if (mediationInterstitialAdAdapter instanceof MyTargetInterstitialAdAdapter) {
            o oVarG = p4Var.g();
            if (oVarG instanceof o3) {
                ((MyTargetInterstitialAdAdapter) mediationInterstitialAdAdapter).setSection((o3) oVarG);
            }
        }
        try {
            mediationInterstitialAdAdapter.load(aVarA, new a(p4Var), context);
        } catch (Throwable th2) {
            c9.b("MediationInterstitialAdEngine: Error - " + th2.toString());
        }
    }

    @Override // com.my.target.x1
    public void a(x1.b bVar) {
        this.f9748l = bVar;
    }

    @Override // com.my.target.q4
    public boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationInterstitialAdAdapter;
    }

    @Override // com.my.target.x1
    public void destroy() {
        T t = this.d;
        if (t == 0) {
            c9.b("MediationInterstitialAdEngine: Error - can't destroy ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) t).destroy();
        } catch (Throwable th2) {
            c9.b("MediationInterstitialAdEngine: Error - " + th2.toString());
        }
        this.d = null;
    }

    @Override // com.my.target.x1
    public void dismiss() {
        T t = this.d;
        if (t == 0) {
            c9.b("MediationInterstitialAdEngine: Error - can't dismiss ad, adapter is not set");
            return;
        }
        try {
            ((MediationInterstitialAdAdapter) t).dismiss();
        } catch (Throwable th2) {
            c9.b("MediationInterstitialAdEngine: Error - " + th2.toString());
        }
    }

    @Override // com.my.target.q4
    public void j() {
        this.f9747k.onNoAd("No data for available ad networks");
    }

    @Override // com.my.target.q4
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MediationInterstitialAdAdapter k() {
        return new MyTargetInterstitialAdAdapter();
    }

    public x1.b o() {
        return this.f9748l;
    }
}
