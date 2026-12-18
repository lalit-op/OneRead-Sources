package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.my.target.ads.MyTargetView;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationStandardAdAdapter;
import com.my.target.mediation.MyTargetStandardAdAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class x4 extends q4<MediationStandardAdAdapter> implements a2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MyTargetView f10013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a2.a f10014l;

    public class a implements MediationStandardAdAdapter.MediationStandardAdListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p4 f10015a;

        public a(p4 p4Var) {
            this.f10015a = p4Var;
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onClick(MediationStandardAdAdapter mediationStandardAdAdapter) {
            x4 x4Var = x4.this;
            if (x4Var.d != mediationStandardAdAdapter) {
                return;
            }
            Context contextL = x4Var.l();
            if (contextL != null) {
                y8.a(this.f10015a.h().b("click"), contextL);
            }
            a2.a aVar = x4.this.f10014l;
            if (aVar != null) {
                aVar.onClick();
            }
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onLoad(View view, MediationStandardAdAdapter mediationStandardAdAdapter) {
            if (x4.this.d != mediationStandardAdAdapter) {
                return;
            }
            c9.a("MediationStandardAdEngine: Data from " + this.f10015a.b() + " ad network loaded successfully");
            x4.this.a(this.f10015a, true);
            x4.this.a(view);
            a2.a aVar = x4.this.f10014l;
            if (aVar != null) {
                aVar.onLoad();
            }
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onNoAd(String str, MediationStandardAdAdapter mediationStandardAdAdapter) {
            if (x4.this.d != mediationStandardAdAdapter) {
                return;
            }
            c9.a("MediationStandardAdEngine: No data from " + this.f10015a.b() + " ad network");
            x4.this.a(this.f10015a, false);
        }

        @Override // com.my.target.mediation.MediationStandardAdAdapter.MediationStandardAdListener
        public void onShow(MediationStandardAdAdapter mediationStandardAdAdapter) {
            x4 x4Var = x4.this;
            if (x4Var.d != mediationStandardAdAdapter) {
                return;
            }
            Context contextL = x4Var.l();
            if (contextL != null) {
                y8.a(this.f10015a.h().b("playbackStarted"), contextL);
            }
            a2.a aVar = x4.this.f10014l;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    public x4(MyTargetView myTargetView, o4 o4Var, j jVar, y4.a aVar) {
        super(o4Var, jVar, aVar);
        this.f10013k = myTargetView;
    }

    public static x4 a(MyTargetView myTargetView, o4 o4Var, j jVar, y4.a aVar) {
        return new x4(myTargetView, o4Var, jVar, aVar);
    }

    @Override // com.my.target.a2
    public void a() {
    }

    public void a(View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        view.setLayoutParams(layoutParams);
        this.f10013k.removeAllViews();
        this.f10013k.addView(view);
    }

    @Override // com.my.target.a2
    public void a(a2.a aVar) {
        this.f10014l = aVar;
    }

    @Override // com.my.target.a2
    public void a(MyTargetView.AdSize adSize) {
    }

    @Override // com.my.target.q4
    public void a(MediationStandardAdAdapter mediationStandardAdAdapter, p4 p4Var, Context context) {
        q4.a aVarA = q4.a.a(p4Var.e(), p4Var.d(), p4Var.c(), this.f9692a.getCustomParams().getAge(), this.f9692a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), TextUtils.isEmpty(this.f9698h) ? null : this.f9692a.getAdNetworkConfig(this.f9698h));
        if (mediationStandardAdAdapter instanceof MyTargetStandardAdAdapter) {
            o oVarG = p4Var.g();
            if (oVarG instanceof s8) {
                ((MyTargetStandardAdAdapter) mediationStandardAdAdapter).setSection((s8) oVarG);
            }
        }
        try {
            mediationStandardAdAdapter.load(aVarA, this.f10013k.getSize(), new a(p4Var), context);
        } catch (Throwable th2) {
            c9.b("MediationStandardAdEngine: Error - " + th2.toString());
        }
    }

    @Override // com.my.target.q4
    public boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationStandardAdAdapter;
    }

    @Override // com.my.target.a2
    public void b() {
    }

    @Override // com.my.target.a2
    public void destroy() {
        if (this.d == 0) {
            c9.b("MediationStandardAdEngine: Error - can't destroy ad, adapter is not set");
            return;
        }
        this.f10013k.removeAllViews();
        try {
            ((MediationStandardAdAdapter) this.d).destroy();
        } catch (Throwable th2) {
            c9.b("MediationStandardAdEngine: Error - " + th2.toString());
        }
        this.d = null;
    }

    @Override // com.my.target.a2
    public void e() {
    }

    @Override // com.my.target.a2
    public void f() {
    }

    @Override // com.my.target.a2
    public void i() {
        super.b(this.f10013k.getContext());
    }

    @Override // com.my.target.q4
    public void j() {
        a2.a aVar = this.f10014l;
        if (aVar != null) {
            aVar.onNoAd("No data for available ad networks");
        }
    }

    @Override // com.my.target.q4
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MediationStandardAdAdapter k() {
        return new MyTargetStandardAdAdapter();
    }
}
