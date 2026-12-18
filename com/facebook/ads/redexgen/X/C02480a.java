package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@RequiresApi(21)
public class C02480a extends C02510d {
    @Override // com.facebook.ads.redexgen.X.C3D
    public final C3V A08(View view, C3V c3v) {
        WindowInsets result = (WindowInsets) C3V.A01(c3v);
        WindowInsets unwrapped = view.dispatchApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C3V.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final C3V A09(View view, C3V c3v) {
        WindowInsets result = (WindowInsets) C3V.A01(c3v);
        WindowInsets unwrapped = view.onApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C3V.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final void A0B(View view) {
        view.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final void A0F(View view, final InterfaceC03222y interfaceC03222y) {
        if (interfaceC03222y == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.facebook.ads.redexgen.X.3C
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    C3V compatInsets = interfaceC03222y.AAC(view2, C3V.A00(windowInsets));
                    return (WindowInsets) C3V.A01(compatInsets);
                }
            });
        }
    }
}
