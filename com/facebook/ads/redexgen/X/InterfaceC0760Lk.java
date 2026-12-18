package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC0760Lk {
    void A92(Intent intent, @Nullable Bundle bundle, C5F c5f);

    void ABw(boolean z10);

    void ACM(boolean z10);

    void AEZ(Bundle bundle);

    String getCurrentClientToken();

    boolean onActivityResult(int i10, int i11, Intent intent);

    void onDestroy();
}
