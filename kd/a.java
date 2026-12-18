package kd;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzix;
import com.google.android.gms.internal.measurement.zzja;
import com.google.android.gms.internal.measurement.zzjb;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zzjb f13469a = zzjb.zzi("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zzja f13470b = zzja.zzj("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zzja f13471c = zzja.zzi("auto", "app", "am");
    public static final zzja d = zzja.zzh("_r", "_dbg");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzja f13472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zzja f13473f;

    static {
        zzix zzixVar = new zzix();
        zzixVar.zza(rb.a.f15828b0);
        zzixVar.zza(rb.a.c0);
        f13472e = zzixVar.zzb();
        f13473f = zzja.zzh("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    public static boolean a(Bundle bundle, String str, String str2) {
        byte b10;
        String str3;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!(!f13471c.contains(str)) || bundle == null) {
            return false;
        }
        zzja zzjaVar = d;
        int size = zzjaVar.size();
        int i10 = 0;
        while (i10 < size) {
            boolean zContainsKey = bundle.containsKey((String) zzjaVar.get(i10));
            i10++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("fdl")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str.equals("fcm")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            str3 = "fcm_integration";
        } else if (b10 == 1) {
            str3 = "fdl_integration";
        } else {
            if (b10 != 2) {
                return false;
            }
            str3 = "fiam_integration";
        }
        bundle.putString("_cis", str3);
        return true;
    }

    public static boolean b(Bundle bundle, String str) {
        if (f13470b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        zzja zzjaVar = d;
        int size = zzjaVar.size();
        int i10 = 0;
        while (i10 < size) {
            boolean zContainsKey = bundle.containsKey((String) zzjaVar.get(i10));
            i10++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }
}
