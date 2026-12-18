package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzca {
    public static zzby zza(Context context, String str) {
        String strConcat;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(PackagingURIHelper.FORWARD_SLASH_STRING, -1);
        int length = strArrSplit.length;
        if (length != 1) {
            if (length == 2) {
                strConcat = strArrSplit[0];
                str2 = strArrSplit[1];
            }
            return null;
        }
        strConcat = String.valueOf(context.getPackageName()).concat("_preferences");
        str2 = strArrSplit[0];
        if (!TextUtils.isEmpty(strConcat) && !TextUtils.isEmpty(str2)) {
            return new zzby(strConcat, str2);
        }
        return null;
    }

    public static void zzb(Context context, Set<String> set) {
        zzbz zzbzVar = new zzbz(context);
        for (String str : set) {
            zzby zzbyVarZza = zza(context, str);
            if (zzbyVarZza == null) {
                String strValueOf = String.valueOf(str);
                Log.d("UserMessagingPlatform", strValueOf.length() != 0 ? "clearKeys: unable to process key: ".concat(strValueOf) : new String("clearKeys: unable to process key: "));
            } else {
                zzbzVar.zzd(zzbyVarZza.zza).remove(zzbyVarZza.zzb);
            }
        }
        zzbzVar.zzb();
    }
}
