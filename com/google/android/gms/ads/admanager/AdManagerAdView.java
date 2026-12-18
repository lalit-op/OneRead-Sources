package com.google.android.gms.ads.admanager;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.internal.ads.zzatt;
import com.google.android.gms.internal.ads.zzbza;
import oa.f;
import oa.s;
import oa.t;
import pa.d;
import wa.n0;
import wa.s2;
import wa.t3;

/* JADX INFO: loaded from: classes.dex */
public final class AdManagerAdView extends BaseAdView {
    public AdManagerAdView(Context context) {
        super(context);
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
    }

    public f[] getAdSizes() {
        return this.f7019a.f17783g;
    }

    public d getAppEventListener() {
        return this.f7019a.f17784h;
    }

    public s getVideoController() {
        return this.f7019a.f17780c;
    }

    public t getVideoOptions() {
        return this.f7019a.f17786j;
    }

    public void setAdSizes(f... fVarArr) {
        if (fVarArr == null || fVarArr.length <= 0) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.f7019a.d(fVarArr);
    }

    public void setAppEventListener(d dVar) {
        s2 s2Var = this.f7019a;
        s2Var.getClass();
        try {
            s2Var.f17784h = dVar;
            n0 n0Var = s2Var.f17785i;
            if (n0Var != null) {
                n0Var.zzG(dVar != null ? new zzatt(dVar) : null);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public void setManualImpressionsEnabled(boolean z10) {
        s2 s2Var = this.f7019a;
        s2Var.f17790n = z10;
        try {
            n0 n0Var = s2Var.f17785i;
            if (n0Var != null) {
                n0Var.zzN(z10);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public void setVideoOptions(t tVar) {
        s2 s2Var = this.f7019a;
        s2Var.f17786j = tVar;
        try {
            n0 n0Var = s2Var.f17785i;
            if (n0Var != null) {
                n0Var.zzU(tVar == null ? null : new t3(tVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public AdManagerAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
    }

    public AdManagerAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, (Object) null);
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
    }
}
