package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzdpd;
import com.google.android.gms.internal.ads.zzdpn;
import com.google.android.gms.internal.ads.zzeyx;
import wa.s0;
import wa.z3;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str) {
            case "requester_type_0":
                return "0";
            case "requester_type_1":
                return "1";
            case "requester_type_2":
                return "2";
            case "requester_type_3":
                return "3";
            case "requester_type_4":
                return "4";
            case "requester_type_5":
                return "5";
            case "requester_type_6":
                return "6";
            case "requester_type_7":
                return "7";
            case "requester_type_8":
                return "8";
            default:
                return str;
        }
    }

    public static String b(z3 z3Var) {
        Bundle bundle = z3Var.f17826c;
        return bundle == null ? "unspecified" : bundle.getString("query_info_type");
    }

    public static void c(zzdpn zzdpnVar, zzdpd zzdpdVar, String str, Pair... pairArr) {
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzgC)).booleanValue()) {
            zzbzn.zza.execute(new u(zzdpnVar, zzdpdVar, str, pairArr));
        }
    }

    public static int d(zzeyx zzeyxVar) {
        if (zzeyxVar.zzq) {
            return 2;
        }
        z3 z3Var = zzeyxVar.zzd;
        s0 s0Var = z3Var.f17841s;
        String str = z3Var.x;
        if (s0Var == null && str == null) {
            return 1;
        }
        if (s0Var == null || str == null) {
            return s0Var != null ? 3 : 4;
        }
        return 5;
    }
}
