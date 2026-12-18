package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzcez implements zzbhp {
    final /* synthetic */ zzcfb zza;

    public zzcez(zzcfb zzcfbVar) {
        this.zza = zzcfbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int i10 = Integer.parseInt(str);
                synchronized (this.zza) {
                    zzcfb zzcfbVar = this.zza;
                    if (zzcfbVar.zzG != i10) {
                        zzcfbVar.zzG = i10;
                        this.zza.requestLayout();
                    }
                }
            } catch (Exception e4) {
                zzbza.zzk("Exception occurred while getting webview content height", e4);
            }
        }
    }
}
