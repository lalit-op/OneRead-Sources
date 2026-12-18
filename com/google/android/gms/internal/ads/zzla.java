package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: classes2.dex */
final class zzla {
    private final WifiManager zza;

    public zzla(Context context) {
        this.zza = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }
}
