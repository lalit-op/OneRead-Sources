package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhu implements zzbhp {
    private final Context zza;

    public zzbhu(Context context) {
        this.zza = context;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        byte b10;
        q qVar = q.B;
        if (qVar.x.zzu(this.zza)) {
            String str = (String) map.get("eventName");
            String str2 = (String) map.get("eventId");
            int iHashCode = str.hashCode();
            if (iHashCode != 94399) {
                if (iHashCode != 94401) {
                    if (iHashCode == 94407 && str.equals("_ai")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("_ac")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("_aa")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                qVar.x.zzm(this.zza, str2);
                return;
            }
            if (b10 == 1) {
                qVar.x.zzn(this.zza, str2);
            } else if (b10 != 2) {
                zzbza.zzg("logScionEvent gmsg contained unsupported eventName");
            } else {
                qVar.x.zzk(this.zza, str2);
            }
        }
    }
}
