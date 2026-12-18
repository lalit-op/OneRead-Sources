package com.facebook.ads.redexgen.X;

import android.view.Display;
import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@RequiresApi(17)
public class C03263c extends EI {
    @Override // com.facebook.ads.redexgen.X.C3D
    public final int A04(View view) {
        return view.getLayoutDirection();
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final Display A07(View view) {
        return view.getDisplay();
    }
}
