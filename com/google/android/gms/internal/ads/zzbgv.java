package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
final class zzbgv implements zzbhp {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzcei zzceiVar = (zzcei) obj;
        WindowManager windowManager = (WindowManager) zzceiVar.getContext().getSystemService("window");
        h1 h1Var = q.B.f17160c;
        DisplayMetrics displayMetricsD = h1.D(windowManager);
        int i10 = displayMetricsD.widthPixels;
        int i11 = displayMetricsD.heightPixels;
        int[] iArr = new int[2];
        HashMap map2 = new HashMap();
        ((View) zzceiVar).getLocationInWindow(iArr);
        map2.put("xInPixels", Integer.valueOf(iArr[0]));
        map2.put("yInPixels", Integer.valueOf(iArr[1]));
        map2.put("windowWidthInPixels", Integer.valueOf(i10));
        map2.put("windowHeightInPixels", Integer.valueOf(i11));
        zzceiVar.zzd("locationReady", map2);
        zzbza.zzj("GET LOCATION COMPILED");
    }
}
