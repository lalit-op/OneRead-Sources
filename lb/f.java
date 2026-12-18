package lb;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.google.android.gms.common.internal.f1;
import com.google.android.gms.common.internal.o0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f13923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f13924b;

    static {
        AtomicBoolean atomicBoolean = h.f13926a;
        f13923a = 12451000;
        f13924b = new f();
    }

    public static int a(Context context) {
        AtomicBoolean atomicBoolean = h.f13926a;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    public Intent b(int i10, String str, Context context) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            int i11 = f1.f7302a;
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && qb.f.c(context)) {
            int i12 = f1.f7302a;
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder("gcore_");
        sb2.append(f13923a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                sb2.append(rb.c.a(context).b(0, context.getPackageName()).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        int i13 = f1.f7302a;
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter(FacebookMediationAdapter.KEY_ID, "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    /* JADX WARN: Code duplicated, block: B:103:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x012b  */
    /* JADX WARN: Code duplicated, block: B:80:0x012d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x015b  */
    /* JADX WARN: Code duplicated, block: B:94:0x017b  */
    /* JADX WARN: Code duplicated, block: B:95:0x017d  */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0136, please report this as an issue */
    public int c(Context context, int i10) {
        boolean z10;
        String str;
        String strValueOf;
        String str2;
        PackageInfo packageInfo;
        int i11;
        int i12;
        int i13;
        ApplicationInfo applicationInfo;
        AtomicBoolean atomicBoolean = h.f13926a;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        boolean zB = true;
        if (!"com.google.android.gms".equals(context.getPackageName()) && !h.d.get()) {
            synchronized (o0.f7335a) {
                if (!o0.f7336b) {
                    o0.f7336b = true;
                    try {
                        Bundle bundle = rb.c.a(context).a(128, context.getPackageName()).metaData;
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            o0.f7337c = bundle.getInt("com.google.android.gms.version");
                        }
                    } catch (PackageManager.NameNotFoundException e4) {
                        Log.wtf("MetadataValueReader", "This should never happen.", e4);
                    }
                }
            }
            int i14 = o0.f7337c;
            if (i14 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i14 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException(i14);
            }
        }
        if (qb.f.c(context)) {
            z10 = false;
        } else {
            if (qb.f.d == null) {
                qb.f.d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (qb.f.d.booleanValue()) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        com.google.android.gms.common.internal.l.b(i10 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z10) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                str = "GooglePlayServicesUtil";
                strValueOf = String.valueOf(packageName);
                str2 = " requires the Google Play Store, but it is missing.";
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            i.a(context);
            if (i.d(packageInfo2, true)) {
                if (z10) {
                    com.google.android.gms.common.internal.l.h(packageInfo);
                    if (!i.d(packageInfo, true)) {
                        str = "GooglePlayServicesUtil";
                        strValueOf = String.valueOf(packageName);
                        str2 = " requires Google Play Store, but its signature is invalid.";
                    } else if (z10 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        i12 = packageInfo2.versionCode;
                        if (i12 == -1) {
                            i13 = -1;
                        } else {
                            i13 = i12 / 1000;
                        }
                        if (i13 < (i10 != -1 ? i10 / 1000 : -1)) {
                            Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i10 + " but found " + i12);
                            i11 = 2;
                        } else {
                            applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e10) {
                                    Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e10);
                                    i11 = 1;
                                }
                            }
                            if (applicationInfo.enabled) {
                                i11 = 0;
                            } else {
                                i11 = 3;
                            }
                        }
                    } else {
                        str = "GooglePlayServicesUtil";
                        strValueOf = String.valueOf(packageName);
                        str2 = " requires Google Play Store, but its signature doesn't match that of Google Play services.";
                    }
                } else {
                    if (z10) {
                    }
                    i12 = packageInfo2.versionCode;
                    if (i12 == -1) {
                        i13 = -1;
                    } else {
                        i13 = i12 / 1000;
                    }
                    if (i13 < (i10 != -1 ? i10 / 1000 : -1)) {
                        Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i10 + " but found " + i12);
                        i11 = 2;
                    } else {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                        }
                        if (applicationInfo.enabled) {
                            i11 = 3;
                        } else {
                            i11 = 0;
                        }
                    }
                }
                if (i11 != 18) {
                    if (i11 == 1) {
                        zB = h.b(context);
                    } else {
                        zB = false;
                    }
                }
                if (zB) {
                    return 18;
                }
                return i11;
            }
            str = "GooglePlayServicesUtil";
            strValueOf = String.valueOf(packageName);
            str2 = " requires Google Play services, but their signature is invalid.";
            Log.w(str, strValueOf.concat(str2));
            i11 = 9;
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
        }
        if (i11 != 18) {
            if (i11 == 1) {
                zB = h.b(context);
            } else {
                zB = false;
            }
        }
        if (zB) {
            return 18;
        }
        return i11;
    }
}
