package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.nonagon.signalgeneration.v;
import java.util.regex.Pattern;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfem {
    public static void zza(zzfut zzfutVar, zzfen zzfenVar, zzfec zzfecVar) {
        zzg(zzfutVar, zzfenVar, zzfecVar, false);
    }

    public static void zzb(zzfut zzfutVar, zzfen zzfenVar, zzfec zzfecVar) {
        zzg(zzfutVar, zzfenVar, zzfecVar, true);
    }

    public static void zzc(zzfut zzfutVar, zzfen zzfenVar, zzfec zzfecVar) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            zzfuj.zzq(zzfua.zzv(zzfutVar), new zzfel(zzfenVar, zzfecVar), zzbzn.zzf);
        }
    }

    public static void zzd(zzfut zzfutVar, zzfec zzfecVar) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            zzfuj.zzq(zzfua.zzv(zzfutVar), new zzfej(zzfecVar), zzbzn.zzf);
        }
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) u.d.f17802c.zzb(zzbar.zzia), str);
    }

    public static int zzf(zzeyx zzeyxVar) {
        int iD = v.d(zzeyxVar) - 1;
        return (iD == 0 || iD == 1) ? 7 : 23;
    }

    private static void zzg(zzfut zzfutVar, zzfen zzfenVar, zzfec zzfecVar, boolean z10) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            zzfuj.zzq(zzfua.zzv(zzfutVar), new zzfek(zzfenVar, zzfecVar, z10), zzbzn.zzf);
        }
    }
}
