package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import va.q;
import wa.s;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
final class zzepu implements zzepn {
    private final zzfuu zza;
    private final Context zzb;

    public zzepu(zzfuu zzfuuVar, Context context) {
        this.zza = zzfuuVar;
        this.zzb = context;
    }

    private static ResolveInfo zzd(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 38;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzept
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x013b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0145  */
    /* JADX WARN: Code duplicated, block: B:43:0x0148  */
    /* JADX WARN: Code duplicated, block: B:45:0x014c  */
    /* JADX WARN: Code duplicated, block: B:46:0x014e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x0153  */
    public final zzeps zzc() {
        ActivityInfo activityInfo;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        q qVar;
        boolean z10;
        boolean z11;
        boolean z12;
        PackageManager packageManager = this.zzb.getPackageManager();
        Locale locale = Locale.getDefault();
        ResolveInfo resolveInfoZzd = zzd(packageManager, "geo:0,0?q=donuts");
        ResolveInfo resolveInfoZzd2 = zzd(packageManager, "http://www.google.com");
        String country = locale.getCountry();
        h1 h1Var = q.B.f17160c;
        zzbyt zzbytVar = s.f17771f.f17772a;
        boolean zZzs = zzbyt.zzs();
        boolean zA = qb.f.a(this.zzb);
        boolean zD = qb.f.d(this.zzb);
        String language = locale.getLanguage();
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList localeList = LocaleList.getDefault();
            for (int i10 = 0; i10 < localeList.size(); i10++) {
                arrayList.add(localeList.get(i10).getLanguage());
            }
        }
        Context context = this.zzb;
        ResolveInfo resolveInfoZzd3 = zzd(packageManager, "market://details?id=com.google.android.gms.ads");
        if (resolveInfoZzd3 == null || (activityInfo = resolveInfoZzd3.activityInfo) == null) {
            str = null;
        } else {
            try {
                PackageInfo packageInfoB = rb.c.a(context).b(0, activityInfo.packageName);
                if (packageInfoB != null) {
                    str = packageInfoB.versionCode + "." + activityInfo.packageName;
                } else {
                    str = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        try {
            PackageInfo packageInfoB2 = rb.c.a(this.zzb).b(128, "com.android.vending");
            if (packageInfoB2 != null) {
                str2 = packageInfoB2.versionCode + "." + packageInfoB2.packageName;
            } else {
                str2 = null;
            }
        } catch (Exception unused2) {
        }
        String str4 = Build.FINGERPRINT;
        Context context2 = this.zzb;
        if (packageManager != null) {
            str3 = str2;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                int i11 = 0;
                while (true) {
                    if (i11 < listQueryIntentActivities.size()) {
                        if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i11).activityInfo.name)) {
                            zEquals = resolveInfoResolveActivity.activityInfo.packageName.equals(zzgxm.zza(context2));
                            break;
                        }
                        i11++;
                    }
                }
            }
            qVar = q.B;
            h1 h1Var2 = qVar.f17160c;
            long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjB)).booleanValue()) {
                h1 h1Var3 = qVar.f17160c;
                if (h1.H(this.zzb)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (resolveInfoZzd2 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (resolveInfoZzd != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            return new zzeps(z12, z11, country, zZzs, zA, zD, language, arrayList, str, str3, str4, zEquals, Build.MODEL, availableBytes, z10);
        }
        str3 = str2;
        zEquals = false;
        qVar = q.B;
        h1 h1Var4 = qVar.f17160c;
        long availableBytes2 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzjB)).booleanValue()) {
            h1 h1Var5 = qVar.f17160c;
            if (h1.H(this.zzb)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (resolveInfoZzd2 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (resolveInfoZzd != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        return new zzeps(z12, z11, country, zZzs, zA, zD, language, arrayList, str, str3, str4, zEquals, Build.MODEL, availableBytes2, z10);
    }
}
