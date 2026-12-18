package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgl implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzcei zzceiVar = (zzcei) obj;
        String str = (String) map.get("action");
        if (!"tick".equals(str)) {
            if ("experiment".equals(str)) {
                String str2 = (String) map.get("value");
                if (TextUtils.isEmpty(str2)) {
                    zzbza.zzj("No value given for CSI experiment.");
                    return;
                } else {
                    zzceiVar.zzm().zza().zzd("e", str2);
                    return;
                }
            }
            if ("extra".equals(str)) {
                String str3 = (String) map.get("name");
                String str4 = (String) map.get("value");
                if (TextUtils.isEmpty(str4)) {
                    zzbza.zzj("No value given for CSI extra.");
                    return;
                } else if (TextUtils.isEmpty(str3)) {
                    zzbza.zzj("No name given for CSI extra.");
                    return;
                } else {
                    zzceiVar.zzm().zza().zzd(str3, str4);
                    return;
                }
            }
            return;
        }
        String str5 = (String) map.get("label");
        String str6 = (String) map.get("start_label");
        String str7 = (String) map.get("timestamp");
        if (TextUtils.isEmpty(str5)) {
            zzbza.zzj("No label given for CSI tick.");
            return;
        }
        if (TextUtils.isEmpty(str7)) {
            zzbza.zzj("No timestamp given for CSI tick.");
            return;
        }
        try {
            long j10 = Long.parseLong(str7);
            q qVar = q.B;
            qVar.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            qVar.f17166j.getClass();
            long jElapsedRealtime = (j10 - jCurrentTimeMillis) + SystemClock.elapsedRealtime();
            if (true == TextUtils.isEmpty(str6)) {
                str6 = "native:view_load";
            }
            zzceiVar.zzm().zzc(str5, str6, jElapsedRealtime);
        } catch (NumberFormatException e4) {
            zzbza.zzk("Malformed timestamp for CSI tick.", e4);
        }
    }
}
