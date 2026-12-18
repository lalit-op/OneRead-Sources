package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.nonagon.signalgeneration.c0;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.ads.zzatt;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbyp;
import com.google.android.gms.internal.ads.zzbza;
import oa.b;
import oa.e;
import oa.f;
import oa.n;
import oa.q;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import pa.d;
import wa.a;
import wa.e2;
import wa.n0;
import wa.n3;
import wa.q2;
import wa.s2;
import wa.t;
import wa.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAdView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotOnlyInitialized
    public final s2 f7019a;

    public BaseAdView(Context context) {
        super(context);
        this.f7019a = new s2(this, null, false, null);
    }

    public final void a(e eVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbar.zzc(getContext());
        if (((Boolean) zzbci.zzf.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                zzbyp.zzb.execute(new c0(1, this, eVar));
                return;
            }
        }
        this.f7019a.c(eVar.f15034a);
    }

    public b getAdListener() {
        return this.f7019a.f17782f;
    }

    public f getAdSize() {
        return this.f7019a.b();
    }

    public String getAdUnitId() {
        n0 n0Var;
        s2 s2Var = this.f7019a;
        if (s2Var.f17787k == null && (n0Var = s2Var.f17785i) != null) {
            try {
                s2Var.f17787k = n0Var.zzr();
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
        return s2Var.f17787k;
    }

    public n getOnPaidEventListener() {
        return this.f7019a.f17791o;
    }

    public q getResponseInfo() {
        e2 e2VarZzk;
        s2 s2Var = this.f7019a;
        s2Var.getClass();
        try {
            n0 n0Var = s2Var.f17785i;
            e2VarZzk = n0Var != null ? n0Var.zzk() : null;
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        if (e2VarZzk != null) {
            return new q(e2VarZzk);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i14 = ((i12 - i10) - measuredWidth) / 2;
        int i15 = ((i13 - i11) - measuredHeight) / 2;
        childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        f adSize;
        int iA;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e4) {
                zzbza.zzh("Unable to retrieve ad size.", e4);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int iB = adSize.b(context);
                iA = adSize.a(context);
                measuredWidth = iB;
            } else {
                iA = 0;
            }
        } else {
            measureChild(childAt, i10, i11);
            measuredWidth = childAt.getMeasuredWidth();
            iA = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i10), View.resolveSize(Math.max(iA, getSuggestedMinimumHeight()), i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(b bVar) {
        s2 s2Var = this.f7019a;
        s2Var.f17782f = bVar;
        q2 q2Var = s2Var.d;
        synchronized (q2Var.f17762a) {
            q2Var.f17763b = bVar;
        }
        if (bVar == 0) {
            try {
                s2Var.f17781e = null;
                n0 n0Var = s2Var.f17785i;
                if (n0Var != null) {
                    n0Var.zzC(null);
                    return;
                }
                return;
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
                return;
            }
        }
        if (bVar instanceof a) {
            a aVar = (a) bVar;
            try {
                s2Var.f17781e = aVar;
                n0 n0Var2 = s2Var.f17785i;
                if (n0Var2 != null) {
                    n0Var2.zzC(new t(aVar));
                }
            } catch (RemoteException e10) {
                zzbza.zzl("#007 Could not call remote method.", e10);
            }
        }
        if (bVar instanceof d) {
            d dVar = (d) bVar;
            try {
                s2Var.f17784h = dVar;
                n0 n0Var3 = s2Var.f17785i;
                if (n0Var3 != null) {
                    n0Var3.zzG(new zzatt(dVar));
                }
            } catch (RemoteException e11) {
                zzbza.zzl("#007 Could not call remote method.", e11);
            }
        }
    }

    public void setAdSize(f fVar) {
        f[] fVarArr = {fVar};
        s2 s2Var = this.f7019a;
        if (s2Var.f17783g != null) {
            throw new IllegalStateException("The ad size can only be set once on AdView.");
        }
        s2Var.d(fVarArr);
    }

    public void setAdUnitId(String str) {
        s2 s2Var = this.f7019a;
        if (s2Var.f17787k != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
        }
        s2Var.f17787k = str;
    }

    public void setOnPaidEventListener(n nVar) {
        s2 s2Var = this.f7019a;
        s2Var.getClass();
        try {
            s2Var.f17791o = nVar;
            n0 n0Var = s2Var.f17785i;
            if (n0Var != null) {
                n0Var.zzP(new n3(nVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public BaseAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7019a = new s2(this, attributeSet, false, null);
    }

    public BaseAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        this.f7019a = new s2(this, attributeSet, true, null);
    }

    public BaseAdView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f7019a = new s2(this, attributeSet, false, null);
    }

    public BaseAdView(Context context, AttributeSet attributeSet, int i10, Object obj) {
        super(context, attributeSet, i10);
        this.f7019a = new s2(this, attributeSet, true, null);
    }
}
