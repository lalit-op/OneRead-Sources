package com.facebook.ads.redexgen.X;

import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2M extends E9 {
    public C2M(C1059Xc c1059Xc) {
        super(c1059Xc);
        setCarouselLayoutManager(c1059Xc);
    }

    @Nullable
    public C0907Rc getFullscreenCarouselRecyclerViewAdapter() {
        if (getAdapter() instanceof C0907Rc) {
            return (C0907Rc) getAdapter();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.E9
    public C1087Ye getLayoutManager() {
        return (C1087Ye) super.getLayoutManager();
    }

    public AbstractC03534e getOnScrollListener() {
        return new TG(this);
    }

    private void setCarouselLayoutManager(C1059Xc c1059Xc) {
        C1087Ye c1087Ye = new C1087Ye(c1059Xc, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c1087Ye.A1V(true);
        }
        super.setLayoutManager(c1087Ye);
    }

    @Override // com.facebook.ads.redexgen.X.E9
    public void setLayoutManager(C4Z c4z) {
    }
}
