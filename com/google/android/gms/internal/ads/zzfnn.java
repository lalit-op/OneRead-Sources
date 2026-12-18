package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfnn {
    private final String zza;
    private final zzfnm zzb;
    private zzfnm zzc;

    public /* synthetic */ zzfnn(String str, zzfnl zzfnlVar) {
        zzfnm zzfnmVar = new zzfnm(null);
        this.zzb = zzfnmVar;
        this.zzc = zzfnmVar;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.zza);
        sb2.append('{');
        zzfnm zzfnmVar = this.zzb.zzb;
        String str = "";
        while (zzfnmVar != null) {
            Object obj = zzfnmVar.zza;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzfnmVar = zzfnmVar.zzb;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final zzfnn zza(@CheckForNull Object obj) {
        zzfnm zzfnmVar = new zzfnm(null);
        this.zzc.zzb = zzfnmVar;
        this.zzc = zzfnmVar;
        zzfnmVar.zza = obj;
        return this;
    }
}
