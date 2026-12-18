package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeji implements zzepm {
    final zzeyx zza;
    private final long zzb;

    public zzeji(zzeyx zzeyxVar, long j10) {
        if (zzeyxVar == null) {
            throw new NullPointerException("the targeting must not be null");
        }
        this.zza = zzeyxVar;
        this.zzb = j10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    /* JADX WARN: Code duplicated, block: B:14:0x0057  */
    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x012f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        long j10;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        boolean z14;
        Location location;
        boolean z15;
        String str;
        Bundle bundle = (Bundle) obj;
        z3 z3Var = this.zza.zzd;
        bundle.putInt("http_timeout_millis", z3Var.f17844w);
        bundle.putString("slotname", this.zza.zzf);
        int i13 = this.zza.zzo.zza;
        int i14 = i13 - 1;
        if (i13 == 0) {
            throw null;
        }
        if (i14 != 1) {
            str = i14 == 2 ? "is_rewarded_interstitial" : "is_new_rewarded";
            bundle.putLong("start_signals_timestamp", this.zzb);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
            j10 = z3Var.f17825b;
            String str2 = simpleDateFormat.format(new Date(j10));
            if (j10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzezi.zzf(bundle, "cust_age", str2, z10);
            zzezi.zzb(bundle, "extras", z3Var.f17826c);
            i10 = z3Var.d;
            if (i10 != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            zzezi.zze(bundle, "cust_gender", i10, z11);
            zzezi.zzd(bundle, "kw", z3Var.f17827e);
            i11 = z3Var.f17829g;
            if (i11 != -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            zzezi.zze(bundle, "tag_for_child_directed_treatment", i11, z12);
            if (z3Var.f17828f) {
                bundle.putBoolean("test_request", true);
            }
            i12 = z3Var.f17824a;
            if (i12 >= 2 || !z3Var.f17830h) {
                z13 = false;
            } else {
                z13 = true;
            }
            zzezi.zze(bundle, "d_imp_hdr", 1, z13);
            String str3 = z3Var.f17831i;
            if (i12 >= 2 || TextUtils.isEmpty(str3)) {
                z14 = false;
            } else {
                z14 = true;
            }
            zzezi.zzf(bundle, "ppid", str3, z14);
            location = z3Var.f17833k;
            if (location != null) {
                float accuracy = location.getAccuracy() * 1000.0f;
                long time = location.getTime() * 1000;
                double latitude = location.getLatitude() * 1.0E7d;
                double longitude = 1.0E7d * location.getLongitude();
                Bundle bundle2 = new Bundle();
                bundle2.putFloat("radius", accuracy);
                bundle2.putLong("lat", (long) latitude);
                bundle2.putLong("long", (long) longitude);
                bundle2.putLong("time", time);
                bundle.putBundle("uule", bundle2);
            }
            zzezi.zzc(bundle, "url", z3Var.f17834l);
            zzezi.zzd(bundle, "neighboring_content_urls", z3Var.f17843v);
            zzezi.zzb(bundle, "custom_targeting", z3Var.f17836n);
            zzezi.zzd(bundle, "category_exclusions", z3Var.f17837o);
            zzezi.zzc(bundle, "request_agent", z3Var.f17838p);
            zzezi.zzc(bundle, "request_pkg", z3Var.f17839q);
            if (i12 >= 7) {
                z15 = true;
            } else {
                z15 = false;
            }
            zzezi.zzg(bundle, "is_designed_for_families", z3Var.f17840r, z15);
            if (i12 >= 8) {
                int i15 = z3Var.t;
                zzezi.zze(bundle, "tag_for_under_age_of_consent", i15, i15 != -1);
                zzezi.zzc(bundle, "max_ad_content_rating", z3Var.f17842u);
            }
        }
        bundle.putBoolean(str, true);
        bundle.putLong("start_signals_timestamp", this.zzb);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd", Locale.US);
        j10 = z3Var.f17825b;
        String str4 = simpleDateFormat2.format(new Date(j10));
        if (j10 != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzezi.zzf(bundle, "cust_age", str4, z10);
        zzezi.zzb(bundle, "extras", z3Var.f17826c);
        i10 = z3Var.d;
        if (i10 != -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzezi.zze(bundle, "cust_gender", i10, z11);
        zzezi.zzd(bundle, "kw", z3Var.f17827e);
        i11 = z3Var.f17829g;
        if (i11 != -1) {
            z12 = true;
        } else {
            z12 = false;
        }
        zzezi.zze(bundle, "tag_for_child_directed_treatment", i11, z12);
        if (z3Var.f17828f) {
            bundle.putBoolean("test_request", true);
        }
        i12 = z3Var.f17824a;
        if (i12 >= 2) {
            z13 = false;
        } else {
            z13 = false;
        }
        zzezi.zze(bundle, "d_imp_hdr", 1, z13);
        String str5 = z3Var.f17831i;
        if (i12 >= 2) {
            z14 = false;
        } else {
            z14 = false;
        }
        zzezi.zzf(bundle, "ppid", str5, z14);
        location = z3Var.f17833k;
        if (location != null) {
            float accuracy2 = location.getAccuracy() * 1000.0f;
            long time2 = location.getTime() * 1000;
            double latitude2 = location.getLatitude() * 1.0E7d;
            double longitude2 = 1.0E7d * location.getLongitude();
            Bundle bundle3 = new Bundle();
            bundle3.putFloat("radius", accuracy2);
            bundle3.putLong("lat", (long) latitude2);
            bundle3.putLong("long", (long) longitude2);
            bundle3.putLong("time", time2);
            bundle.putBundle("uule", bundle3);
        }
        zzezi.zzc(bundle, "url", z3Var.f17834l);
        zzezi.zzd(bundle, "neighboring_content_urls", z3Var.f17843v);
        zzezi.zzb(bundle, "custom_targeting", z3Var.f17836n);
        zzezi.zzd(bundle, "category_exclusions", z3Var.f17837o);
        zzezi.zzc(bundle, "request_agent", z3Var.f17838p);
        zzezi.zzc(bundle, "request_pkg", z3Var.f17839q);
        if (i12 >= 7) {
            z15 = true;
        } else {
            z15 = false;
        }
        zzezi.zzg(bundle, "is_designed_for_families", z3Var.f17840r, z15);
        if (i12 >= 8) {
            int i16 = z3Var.t;
            zzezi.zze(bundle, "tag_for_under_age_of_consent", i16, i16 != -1);
            zzezi.zzc(bundle, "max_ad_content_rating", z3Var.f17842u);
        }
    }
}
