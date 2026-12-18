package com.google.android.gms.ads.search;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.zzbza;
import oa.b;
import oa.f;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import wa.n0;
import wa.q2;
import wa.s2;

/* JADX INFO: loaded from: classes.dex */
public final class SearchAdView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotOnlyInitialized
    public final s2 f7203a;

    public SearchAdView(Context context) {
        super(context);
        this.f7203a = new s2(this, null, false, null);
    }

    public SearchAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7203a = new s2(this, attributeSet, false);
    }

    public SearchAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7203a = new s2(this, attributeSet, false);
    }

    public b getAdListener() {
        return this.f7203a.f17782f;
    }

    public f getAdSize() {
        return this.f7203a.b();
    }

    public String getAdUnitId() {
        n0 n0Var;
        s2 s2Var = this.f7203a;
        if (s2Var.f17787k == null && (n0Var = s2Var.f17785i) != null) {
            try {
                s2Var.f17787k = n0Var.zzr();
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
        return s2Var.f17787k;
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

    public void setAdListener(b bVar) {
        s2 s2Var = this.f7203a;
        s2Var.f17782f = bVar;
        q2 q2Var = s2Var.d;
        synchronized (q2Var.f17762a) {
            q2Var.f17763b = bVar;
        }
    }

    public void setAdSize(f fVar) {
        f[] fVarArr = {fVar};
        s2 s2Var = this.f7203a;
        if (s2Var.f17783g != null) {
            throw new IllegalStateException("The ad size can only be set once on AdView.");
        }
        s2Var.d(fVarArr);
    }

    public void setAdUnitId(String str) {
        s2 s2Var = this.f7203a;
        if (s2Var.f17787k != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
        }
        s2Var.f17787k = str;
    }
}
