package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationRewardedAdAdapter;
import com.my.target.mediation.MyTargetRewardedAdAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class w4 extends q4<MediationRewardedAdAdapter> implements x1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x1.a f9993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public x1.b f9994l;

    public class a implements MediationRewardedAdAdapter.MediationRewardedAdListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p4 f9995a;

        public a(p4 p4Var) {
            this.f9995a = p4Var;
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onClick(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            w4 w4Var = w4.this;
            if (w4Var.d != mediationRewardedAdAdapter) {
                return;
            }
            Context contextL = w4Var.l();
            if (contextL != null) {
                y8.a(this.f9995a.h().b("click"), contextL);
            }
            w4.this.f9993k.onClick();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onDismiss(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            w4 w4Var = w4.this;
            if (w4Var.d != mediationRewardedAdAdapter) {
                return;
            }
            w4Var.f9993k.onDismiss();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onDisplay(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            w4 w4Var = w4.this;
            if (w4Var.d != mediationRewardedAdAdapter) {
                return;
            }
            Context contextL = w4Var.l();
            if (contextL != null) {
                y8.a(this.f9995a.h().b("playbackStarted"), contextL);
            }
            w4.this.f9993k.onDisplay();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onLoad(MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            if (w4.this.d != mediationRewardedAdAdapter) {
                return;
            }
            c9.a("MediationRewardedAdEngine$AdapterListener: Data from " + this.f9995a.b() + " ad network loaded successfully");
            w4.this.a(this.f9995a, true);
            w4.this.f9993k.onLoad();
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onNoAd(String str, MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            if (w4.this.d != mediationRewardedAdAdapter) {
                return;
            }
            c9.a("MediationRewardedAdEngine$AdapterListener: No data from " + this.f9995a.b() + " ad network");
            w4.this.a(this.f9995a, false);
        }

        @Override // com.my.target.mediation.MediationRewardedAdAdapter.MediationRewardedAdListener
        public void onReward(Reward reward, MediationRewardedAdAdapter mediationRewardedAdAdapter) {
            w4 w4Var = w4.this;
            if (w4Var.d != mediationRewardedAdAdapter) {
                return;
            }
            Context contextL = w4Var.l();
            if (contextL != null) {
                y8.a(this.f9995a.h().b("reward"), contextL);
            }
            x1.b bVarO = w4.this.o();
            if (bVarO != null) {
                bVarO.onReward(reward);
            }
        }
    }

    public w4(o4 o4Var, j jVar, y4.a aVar, x1.a aVar2) {
        super(o4Var, jVar, aVar);
        this.f9993k = aVar2;
    }

    public static w4 a(o4 o4Var, j jVar, y4.a aVar, x1.a aVar2) {
        return new w4(o4Var, jVar, aVar, aVar2);
    }

    @Override // com.my.target.x1
    public void a(Context context) {
        T t = this.d;
        if (t == 0) {
            c9.b("MediationRewardedAdEngine: Error - can't show ad, adapter is not set");
            return;
        }
        try {
            ((MediationRewardedAdAdapter) t).show(context);
        } catch (Throwable th2) {
            c9.b("MediationRewardedAdEngine: Error - " + th2);
        }
    }

    @Override // com.my.target.q4
    public void a(MediationRewardedAdAdapter mediationRewardedAdAdapter, p4 p4Var, Context context) {
        q4.a aVarA = q4.a.a(p4Var.e(), p4Var.d(), p4Var.c(), this.f9692a.getCustomParams().getAge(), this.f9692a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), TextUtils.isEmpty(this.f9698h) ? null : this.f9692a.getAdNetworkConfig(this.f9698h));
        if (mediationRewardedAdAdapter instanceof MyTargetRewardedAdAdapter) {
            o oVarG = p4Var.g();
            if (oVarG instanceof o3) {
                ((MyTargetRewardedAdAdapter) mediationRewardedAdAdapter).setSection((o3) oVarG);
            }
        }
        try {
            mediationRewardedAdAdapter.load(aVarA, new a(p4Var), context);
        } catch (Throwable th2) {
            c9.b("MediationRewardedAdEngine: Error - " + th2);
        }
    }

    @Override // com.my.target.x1
    public void a(x1.b bVar) {
        this.f9994l = bVar;
    }

    @Override // com.my.target.q4
    public boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationRewardedAdAdapter;
    }

    @Override // com.my.target.x1
    public void destroy() {
        T t = this.d;
        if (t == 0) {
            c9.b("MediationRewardedAdEngine: Error - can't destroy ad, adapter is not set");
            return;
        }
        try {
            ((MediationRewardedAdAdapter) t).destroy();
        } catch (Throwable th2) {
            c9.b("MediationRewardedAdEngine: Error - " + th2);
        }
        this.d = null;
    }

    @Override // com.my.target.x1
    public void dismiss() {
        T t = this.d;
        if (t == 0) {
            c9.b("MediationRewardedAdEngine: Error - can't dismiss ad, adapter is not set");
            return;
        }
        try {
            ((MediationRewardedAdAdapter) t).dismiss();
        } catch (Throwable th2) {
            c9.b("MediationRewardedAdEngine: Error - " + th2);
        }
    }

    @Override // com.my.target.q4
    public void j() {
        this.f9993k.onNoAd("No data for available ad networks");
    }

    @Override // com.my.target.q4
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MediationRewardedAdAdapter k() {
        return new MyTargetRewardedAdAdapter();
    }

    public x1.b o() {
        return this.f9994l;
    }
}
