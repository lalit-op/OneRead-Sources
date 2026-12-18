package com.drojian.pdfscanner.baselib.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f5678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f5679b;

    static {
        f5678a = Build.VERSION.SDK_INT >= 30 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        f5679b = new String[]{"android.permission.CAMERA"};
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044 A[PHI: r0 r4 r7
  0x0044: PHI (r0v10 java.lang.String) = (r0v8 java.lang.String), (r0v11 java.lang.String) binds: [B:23:0x005d, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x0044: PHI (r4v1 long) = (r4v0 long), (r4v2 long) binds: [B:23:0x005d, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x0044: PHI (r7v3 com.drojian.pdfscanner.baselib.utils.d) = (r7v1 com.drojian.pdfscanner.baselib.utils.d), (r7v4 com.drojian.pdfscanner.baselib.utils.d) binds: [B:23:0x005d, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean a(Context context, String[] permissions, int[] grantResults) {
        d dVarA;
        long jCurrentTimeMillis;
        long j10;
        String str;
        f.f(context, "context");
        f.f(permissions, "permissions");
        f.f(grantResults, "grantResults");
        boolean z10 = true;
        if (grantResults.length == 0) {
            return false;
        }
        int length = grantResults.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = grantResults[i10];
            i10++;
            if (i11 != 0) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            boolean zC = c(permissions, f5679b);
            d.a aVar = d.f5680b;
            if (zC) {
                dVarA = aVar.a(context);
                jCurrentTimeMillis = System.currentTimeMillis();
                j10 = rb.a.f15849z;
                str = "pl_prf_ct";
                if (jCurrentTimeMillis <= j10) {
                    jCurrentTimeMillis = j10 + 1;
                }
                rb.a.f15849z = jCurrentTimeMillis;
                d.g(dVarA, str, jCurrentTimeMillis);
            } else if (c(permissions, f5678a)) {
                dVarA = aVar.a(context);
                jCurrentTimeMillis = System.currentTimeMillis();
                j10 = rb.a.f15849z;
                str = "pl_prf_rst";
                if (jCurrentTimeMillis <= j10) {
                    jCurrentTimeMillis = j10 + 1;
                }
                rb.a.f15849z = jCurrentTimeMillis;
                d.g(dVarA, str, jCurrentTimeMillis);
            }
        }
        return z10;
    }

    public static boolean b(Context context) {
        f.f(context, "context");
        String[] strArr = f5678a;
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            i10++;
            if (androidx.core.content.a.a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String[] strArr, String[] strArr2) {
        boolean z10;
        String str;
        if (strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        int i10 = 0;
        do {
            z10 = true;
            if (i10 >= length) {
                return true;
            }
            String str2 = strArr[i10];
            i10++;
            int length2 = strArr2.length;
            int i11 = 0;
            do {
                if (i11 >= length2) {
                    z10 = false;
                    break;
                }
                str = strArr2[i11];
                i11++;
            } while (!f.a(str2, str));
        } while (z10);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e A[RETURN, SYNTHETIC] */
    public static int d(Activity activity, int i10, boolean z10) {
        f.f(activity, "activity");
        String[] strArr = f5678a;
        if (!z10) {
            d4.c.d(i10, activity, strArr);
        }
        boolean z11 = true;
        if (d.f5680b.a(activity).c(0L, "pl_prf_rst") <= 0) {
            d4.c.d(i10, activity, strArr);
            return 1;
        }
        int length = strArr.length;
        int i11 = 0;
        while (i11 < length) {
            String str = strArr[i11];
            i11++;
            int i12 = d4.c.f10169b;
            if (Build.VERSION.SDK_INT >= 23 ? activity.shouldShowRequestPermissionRationale(str) : false) {
                if (z11) {
                    return 2;
                }
                return 3;
            }
        }
        z11 = false;
        if (z11) {
            return 2;
        }
        return 3;
    }

    public static void e(f8.a activity) {
        f.f(activity, "activity");
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
            activity.startActivity(intent);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
