package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxh {
    public static Uri zza(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i10 = iIndexOf + 1;
        return Uri.parse(str.substring(0, i10) + str2 + "=" + str3 + "&" + str.substring(i10));
    }

    public static String zzb(Uri uri, Context context) {
        q qVar = q.B;
        if (!qVar.x.zzu(context)) {
            return uri.toString();
        }
        String strZza = qVar.x.zza(context);
        if (strZza == null) {
            return uri.toString();
        }
        zzbaj zzbajVar = zzbar.zzac;
        u uVar = u.d;
        String str = (String) uVar.f17802c.zzb(zzbajVar);
        String string = uri.toString();
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzab)).booleanValue() && string.contains(str)) {
            qVar.x.zzm(context, strZza);
            return zzd(string, context).replace(str, strZza);
        }
        if (!TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
            return string;
        }
        String string2 = zza(zzd(string, context), "fbs_aeid", strZza).toString();
        qVar.x.zzm(context, strZza);
        return string2;
    }

    public static String zzc(String str, Context context, boolean z10) {
        zzbxf zzbxfVar;
        String strZza;
        zzbaj zzbajVar = zzbar.zzaj;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && !z10) {
            return str;
        }
        q qVar = q.B;
        if (!qVar.x.zzu(context) || TextUtils.isEmpty(str) || (strZza = (zzbxfVar = qVar.x).zza(context)) == null) {
            return str;
        }
        zzbaj zzbajVar2 = zzbar.zzac;
        zzbap zzbapVar = uVar.f17802c;
        String str2 = (String) zzbapVar.zzb(zzbajVar2);
        boolean zBooleanValue = ((Boolean) zzbapVar.zzb(zzbar.zzab)).booleanValue();
        h1 h1Var = qVar.f17160c;
        if (zBooleanValue && str.contains(str2)) {
            if (h1.r(str, h1Var.f19161a, (String) uVar.f17802c.zzb(zzbar.zzZ))) {
                zzbxfVar.zzm(context, strZza);
                return zzd(str, context).replace(str2, strZza);
            }
            if (!h1.r(str, h1Var.f19162b, (String) uVar.f17802c.zzb(zzbar.zzaa))) {
                return str;
            }
            zzbxfVar.zzn(context, strZza);
            return zzd(str, context).replace(str2, strZza);
        }
        if (str.contains("fbs_aeid")) {
            return str;
        }
        if (h1.r(str, h1Var.f19161a, (String) uVar.f17802c.zzb(zzbar.zzZ))) {
            zzbxfVar.zzm(context, strZza);
            return zza(zzd(str, context), "fbs_aeid", strZza).toString();
        }
        if (!h1.r(str, h1Var.f19162b, (String) uVar.f17802c.zzb(zzbar.zzaa))) {
            return str;
        }
        zzbxfVar.zzn(context, strZza);
        return zza(zzd(str, context), "fbs_aeid", strZza).toString();
    }

    private static String zzd(String str, Context context) {
        q qVar = q.B;
        String strZze = qVar.x.zze(context);
        String strZzc = qVar.x.zzc(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strZze)) {
            str = zza(str, "gmp_app_id", strZze).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strZzc)) ? str : zza(str, "fbs_aiid", strZzc).toString();
    }
}
