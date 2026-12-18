package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import va.q;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbgz implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        int i10;
        String str;
        zzcei zzceiVar = (zzcei) obj;
        if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
            str = "Missing App Id, cannot show LMD Overlay without it";
        } else {
            zzfly zzflyVarZzj = zzflz.zzj();
            zzflyVarZzj.zzb((String) map.get("appId"));
            zzflyVarZzj.zzh(zzceiVar.getWidth());
            zzflyVarZzj.zzg(zzceiVar.zzF().getWindowToken());
            if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
                i10 = Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY"));
            } else {
                i10 = 81;
            }
            zzflyVarZzj.zzd(i10);
            zzflyVarZzj.zze(map.containsKey("verticalMargin") ? Float.parseFloat((String) map.get("verticalMargin")) : 0.02f);
            if (map.containsKey("enifd")) {
                zzflyVarZzj.zza((String) map.get("enifd"));
            }
            try {
                q.B.f17173q.c(zzceiVar, zzflyVarZzj.zzi());
                return;
            } catch (NullPointerException e4) {
                q.B.f17163g.zzu(e4, "DefaultGmsgHandlers.ShowLMDOverlay");
                str = "Missing parameters for LMD Overlay show request";
            }
        }
        x0.a(str);
    }
}
