package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KS {
    public static byte[] A00;
    public static String[] A01 = {"HfGv3264Bq2TQ34NqRtE4P30TXR", "AZVpgJ8fi5FDz5AiC", "FCmmf0GU", "NGZF99o8OEHjBvmOxlLxN", "MEp80XUn5zKurDhCJ73", "hVp2plT6ulDLwck", "CErebgOhZelO8plRL7vU3", "v0a34uu5Y8rm3tpqkSr554RtUBdvL4ru"};

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-47, -17, -4, -75, 2, -82, 1, 2, -17, 0, 2, -82, -49, 3, -14, -9, -13, -4, -15, -13, -36, -13, 2, 5, -3, 0, -7, -49, -15, 2, -9, 4, -9, 2, 7, -68, -82, -37, -17, -7, -13, -82, 1, 3, 0, -13, -82, 2, -10, -17, 2, -82, -9, 2, -75, 1, -82, -9, -4, -82, 7, -3, 3, 0, -82, -49, -4, -14, 0, -3, -9, -14, -37, -17, -4, -9, -12, -13, 1, 2, -68, 6, -5, -6, -82, -12, -9, -6, -13, -68, -15, -19, -20, 32, 15, 20, 16, 25, 14, 16, -7, 16, 31, 34, 26, 29, 22, -26, -13, -28, -26, -24, -7, -18, -5, -18, -7, -2, 24, Field.PAGEREF, Field.NUMWORDS, 41, Field.ASK, 32, Field.NUMWORDS, -27, 32, Field.PAGEREF, 43, Field.NUMCHARS, Field.PAGEREF, 43, -27, 24, 26, 43, 32, Field.ASK, Field.PAGEREF, -27, 13, 0, -4, 14, -60, -47, -57, -43, -46, -52, -57, -111, -52, -47, -41, -56, -47, -41, -111, -58, -60, -41, -56, -54, -46, -43, -36, -111, -91, -75, -78, -70, -74, -92, -91, -81, -88, -32, -16, -19, -11, -15, -29, -16, -45, -48, -54, -23, -25, -14, -14, -21, -8, -49, -22, -82, -73, -76, -80, -71, -65, -97, -70, -74, -80, -71, -56, -44, -46, -109, -58, -45, -55, -41, -44, -50, -55, -109, -57, -41, -44, -36, -40, -54, -41, -109, -58, -43, -43, -47, -50, -56, -58, -39, -50, -44, -45, -60, -50, -55, -47, -35, -37, -100, -49, -36, -46, -32, -35, -41, -46, -100, -28, -45, -36, -46, -41, -36, -43, -30, -18, -20, -83, -27, -32, -30, -28, -31, -18, -18, -22, -83, -22, -32, -13, -32, -19, -32, -89, -74, -87, -91, -72, -87, -93, -78, -87, -69, -93, -72, -91, -90, -13, -17, -70, -77, -64, -74, -66, -73, -60, -90, -69, -65, -73, -73, -61, -61, -65, -34, -22, -22, -26, -80, -91, -91, -26, -30, -41, -17, -92, -35, -27, -27, -35, -30, -37, -92, -39, -27, -29, -91, -23, -22, -27, -24, -37, -91, -41, -26, -26, -23, -91, -67, -55, -55, -59, -56, -67, -79, -62, -69, -75, -60, -54, -47, -64, -51, -57, -68, -44, Field.PAGEREF, 33, 22, Field.DDEAUTO, -29, Field.NUMCHARS, 36, 36, Field.NUMCHARS, 33, 26, -29, 24, 36, 34, 12, -1, -5, 13, -22, 15, 6, -5};
    }

    static {
        A04();
    }

    public static Intent A00(Uri uri) {
        Intent intent = new Intent(A03(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 26, ShapeTypes.RIBBON_2), uri);
        intent.setComponent(null);
        if (Build.VERSION.SDK_INT >= 15) {
            intent.setSelector(null);
        }
        return intent;
    }

    @VisibleForTesting
    public static Intent A01(C1059Xc c1059Xc, Uri uri) {
        Intent intentA00 = A00(uri);
        intentA00.addCategory(A03(144, 33, 39));
        intentA00.addFlags(268435456);
        intentA00.putExtra(A03(206, 34, 41), c1059Xc.getPackageName());
        intentA00.putExtra(A03(278, 14, 8), false);
        if (IK.A1U(c1059Xc)) {
            if (A03(292, 2, 81).equals(uri.getScheme())) {
                intentA00.setPackage(A03(259, 19, 67));
            }
        }
        return intentA00;
    }

    public static Intent A02(C1059Xc c1059Xc, Uri uri) {
        Intent intentA00 = A00(uri);
        intentA00.setPackage(A03(240, 19, 50));
        intentA00.putExtra(A03(ShapeTypes.CHART_PLUS, 8, 74), c1059Xc.getPackageName());
        intentA00.putExtra(A03(354, 7, 31), true);
        return intentA00;
    }

    private void A05(C1059Xc c1059Xc, Uri uri) throws KE {
        KG.A0B(c1059Xc, A01(c1059Xc, uri));
    }

    private final void A06(C1059Xc c1059Xc, Uri uri) throws KQ, KE {
        if (A0C(c1059Xc)) {
            if (IK.A1n(c1059Xc)) {
                Intent intent = A02(c1059Xc, uri);
                if (KG.A0C(c1059Xc, intent)) {
                    return;
                }
            }
            Intent intentA01 = A01(c1059Xc, uri);
            intentA01.setPackage(A03(240, 19, 50));
            KG.A0B(c1059Xc, intentA01);
            return;
        }
        throw new KQ();
    }

    private void A07(C1059Xc c1059Xc, Uri uri, String str) {
        AdActivityIntent adActivityIntentA04 = KG.A04(c1059Xc);
        adActivityIntentA04.addFlags(268435456);
        adActivityIntentA04.putExtra(A03(376, 8, 90), EnumC0711Jj.A02);
        adActivityIntentA04.putExtra(A03(ShapeTypes.MATH_MINUS, 10, 66), uri.toString());
        adActivityIntentA04.putExtra(A03(195, 11, 15), str);
        adActivityIntentA04.putExtra(A03(294, 11, 22), System.currentTimeMillis());
        try {
            KG.A09(c1059Xc, adActivityIntentA04);
        } catch (KE e4) {
            Throwable cause = e4.getCause();
            KE cause2 = e4;
            if (cause != null) {
                cause2 = e4.getCause();
            }
            c1059Xc.A07().A9C(A03(107, 11, 73), C04347s.A0D, new C04357t(cause2));
            Log.e(A03(90, 17, 111), A03(0, 90, 82), cause2);
        }
    }

    private final void A08(C1059Xc c1059Xc, Uri uri, String str) throws KE {
        boolean zA05 = IL.A05(c1059Xc);
        boolean isInAppBrowserEnabled = A0B(uri);
        if (isInAppBrowserEnabled && zA05) {
            A07(c1059Xc, uri, str);
        } else {
            c1059Xc.A0E().A8M(zA05);
            A05(c1059Xc, uri);
        }
    }

    public static void A09(KS ks, C1059Xc c1059Xc, Uri uri, String str) {
        ks.A0D(c1059Xc, uri, str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    public static void A0A(KS ks, C1059Xc c1059Xc, Uri uri, String str) throws KE {
        boolean z10;
        if (A0B(uri)) {
            if (A03(361, 15, ShapeTypes.CLOUD).equals(uri.getHost())) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        boolean isGooglePlayWebLink = A03(348, 6, 20).equals(uri.getScheme());
        if (isGooglePlayWebLink || z10) {
            try {
                ks.A06(c1059Xc, uri);
                return;
            } catch (KQ unused) {
                ks.A08(c1059Xc, uri, str);
                return;
            }
        }
        ks.A08(c1059Xc, uri, str);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    public static boolean A0B(Uri uri) {
        boolean isHttpPermitted;
        boolean isHttpPermitted2;
        if (Build.VERSION.SDK_INT >= 24) {
            boolean zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            String[] strArr = A01;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            A01[7] = "9DaYNTGnU6m41BFJKxw5hEDOoLHVmNBK";
            if (zIsCleartextTrafficPermitted || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(uri.getHost())) {
                isHttpPermitted = true;
            } else {
                isHttpPermitted = false;
            }
        } else {
            isHttpPermitted = true;
        }
        String scheme = uri.getScheme();
        if (isHttpPermitted) {
            boolean isHttpPermitted3 = A03(305, 4, 19).equalsIgnoreCase(scheme);
            if (!isHttpPermitted3) {
                isHttpPermitted2 = A03(343, 5, 25).equalsIgnoreCase(scheme);
                if (isHttpPermitted2) {
                    return false;
                }
            }
        } else {
            isHttpPermitted2 = A03(343, 5, 25).equalsIgnoreCase(scheme);
            if (isHttpPermitted2) {
                return false;
            }
        }
        return true;
    }

    private boolean A0C(C1059Xc c1059Xc) {
        Intent playStoreIntent = new Intent(A03(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 26, ShapeTypes.RIBBON_2), KT.A00(A03(309, 34, 58)));
        Iterator<ResolveInfo> it = c1059Xc.getPackageManager().queryIntentActivities(playStoreIntent, 0).iterator();
        while (it.hasNext()) {
            if (it.next().activityInfo.applicationInfo.packageName.equals(A03(240, 19, 50))) {
                return true;
            }
        }
        return false;
    }

    private final boolean A0D(C1059Xc c1059Xc, Uri uri, String str) {
        return KG.A0E(c1059Xc, uri, str);
    }

    public static boolean A0E(KS ks, C1059Xc c1059Xc, Uri uri, String str) {
        try {
            A0A(ks, c1059Xc, uri, str);
            return true;
        } catch (KE e4) {
            Throwable cause = e4.getCause();
            KE cause2 = e4;
            if (cause != null) {
                cause2 = e4.getCause();
            }
            c1059Xc.A07().A9C(A03(107, 11, 73), C04347s.A05, new C04357t(cause2));
            return false;
        }
    }
}
