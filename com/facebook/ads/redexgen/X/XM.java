package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XM implements InterfaceC0718Jr {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0718Jr
    public final void AEI(Throwable th2, Object obj) {
        if (obj instanceof C7L) {
            C1059Xc adContext = ((C7L) obj).A5d();
            if (adContext != null) {
                adContext.A0I(th2);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof C1059Xc)) {
            return;
        }
        ((C1059Xc) context).A0I(th2);
    }
}
