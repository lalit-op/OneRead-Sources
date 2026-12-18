package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcly implements zzcls {
    private final zzdsf zza;

    public zzcly(zzdsf zzdsfVar) {
        this.zza = zzdsfVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // com.google.android.gms.internal.ads.zzcls
    public final void zza(Map map) {
        byte b10;
        zzdsf zzdsfVar;
        zzdsb zzdsbVar;
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals("shake")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
        } else if (str.equals("flick")) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            zzdsfVar = this.zza;
            zzdsbVar = zzdsb.SHAKE;
        } else if (b10 != 1) {
            zzdsfVar = this.zza;
            zzdsbVar = zzdsb.NONE;
        } else {
            zzdsfVar = this.zza;
            zzdsbVar = zzdsb.FLICK;
        }
        zzdsfVar.zzk(zzdsbVar);
    }
}
