package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C03985y {
    public static byte[] A00;
    public static String[] A01 = {"zJ7sRo3sU3MwvYkxVq5sKXU", "uwqdBBQkb", "sk1pAaPClwmr1DZFuM4XEVJDjMgj4luU", "2DEAuAVf", "LM1sVeBw6DNfIdZzIYsj5hqYQDPEhJFy", "hYSBjzGCwuKpFZFqojmwIwdxMJLMCyYz", "BWOi5Qn34m6VEGTMmYfzcDYeX0GTjOOy", "rscTiGR64sMWr7IEiXLU0M2EjoTwZlLg"};
    public static final AtomicReference<C03965w> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{-98, -90, -95, -100, -84, -77, -94, -81, -81, -90, -95, -94, -95, -97, -88, -97, -84, -93, -99, -20, -25, -23, -28, -30, -14, -7, -24, -11, -11, -20, -25, -24};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 68));
    }

    public static C03965w A00() {
        C03965w c03965w = A02.get();
        if (A01[6].charAt(15) == 'M') {
            String[] strArr = A01;
            strArr[3] = "GQnQs3ZS";
            strArr[1] = "yTwJu7KeR";
            C03965w c03965w2 = c03965w;
            if (c03965w2 == null) {
                C03965w c03965wA00 = C03965w.A00();
                String[] strArr2 = A01;
                if (strArr2[3].length() != strArr2[1].length()) {
                    A01[0] = "yvynwBtI7EoQ7kGRkYf58OE";
                    return c03965wA00;
                }
            } else {
                return c03965w2;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.A03()) != false) goto L5;
     */
    @androidx.annotation.Nullable
    @android.annotation.SuppressLint({"CatchGeneralException"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.ads.redexgen.X.C03965w A01(com.facebook.ads.redexgen.X.C7N r5, com.facebook.ads.redexgen.X.C03965w r6) {
        /*
            if (r6 == 0) goto Lc
            java.lang.String r0 = r6.A03()     // Catch: java.lang.Throwable -> L11
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L28
        Lc:
            com.facebook.ads.redexgen.X.5w r0 = com.facebook.ads.redexgen.X.AnonymousClass64.A00(r5)     // Catch: java.lang.Throwable -> L11
            return r0
        L11:
            r0 = move-exception
            com.facebook.ads.redexgen.X.7r r5 = r5.A07()
            int r4 = com.facebook.ads.redexgen.X.C04347s.A1Q
            com.facebook.ads.redexgen.X.7t r3 = new com.facebook.ads.redexgen.X.7t
            r3.<init>(r0)
            r2 = 12
            r1 = 7
            r0 = 6
            java.lang.String r0 = A04(r2, r1, r0)
            r5.A9C(r0, r4, r3)
        L28:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C03985y.A01(com.facebook.ads.redexgen.X.7N, com.facebook.ads.redexgen.X.5w):com.facebook.ads.redexgen.X.5w");
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static C03965w A02(C7N c7n, C03965w c03965w, C03975x c03975x) {
        C03995z c03995zA00 = null;
        try {
            if (IJ.A06(c7n) && (c03965w == null || TextUtils.isEmpty(c03965w.A03()))) {
                c03995zA00 = AnonymousClass60.A00(c7n.getContentResolver());
            }
        } catch (Throwable th2) {
            c7n.A07().A9C(A04(12, 7, 6), C04347s.A1S, new C04357t(th2));
        }
        if (c03995zA00 != null && c03995zA00.A01 != null) {
            A03.set(c03995zA00.A01);
            c03975x.A05(c03995zA00.A01);
        }
        if (c03965w == null && c03995zA00 != null && !TextUtils.isEmpty(c03995zA00.A00)) {
            return new C03965w(c03995zA00.A00, c03995zA00.A02, EnumC03955v.A05);
        }
        return c03965w;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 68);
        }
        return attributionId;
    }

    public static void A06(C03975x c03975x) {
        A02.set(c03975x.A02());
        A03.set(c03975x.A03());
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A07(C7N c7n) {
        long jA01;
        C03965w advertisingIdInfo;
        try {
            C03975x c03975x = new C03975x(c7n);
            A06(c03975x);
            if (A08()) {
                return;
            }
            C03965w advertisingIdInfo2 = A02.get();
            if (advertisingIdInfo2 != null && !TextUtils.isEmpty(advertisingIdInfo2.A03())) {
                jA01 = advertisingIdInfo2.A01();
            } else {
                jA01 = -1;
            }
            if (jA01 > 0 && System.currentTimeMillis() - jA01 < IJ.A00(c7n)) {
                return;
            }
            if (IJ.A07(c7n)) {
                advertisingIdInfo = A01(c7n, A02(c7n, null, c03975x));
            } else {
                advertisingIdInfo = A02(c7n, A01(c7n, null), c03975x);
            }
            if (advertisingIdInfo != null && !TextUtils.isEmpty(advertisingIdInfo.A03())) {
                A02.set(advertisingIdInfo);
                c03975x.A04(advertisingIdInfo);
            }
        } catch (Throwable t) {
            c7n.A07().A9C(A04(12, 7, 6), C04347s.A1R, new C04357t(t));
        }
    }

    public static boolean A08() {
        boolean z10 = false;
        boolean updated = KV.A04();
        if (updated) {
            if (A01[0].length() != 23) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "OqjdKmMb";
            strArr[1] = "Sbvi0a9C0";
            String strA04 = A04(0, 12, 9);
            boolean updated2 = KV.A05(strA04);
            if (updated2) {
                A03.set(KV.A01(strA04));
                z10 = true;
            }
        }
        boolean zA04 = KV.A04();
        String[] strArr2 = A01;
        if (strArr2[5].charAt(29) != strArr2[4].charAt(29)) {
            A01[6] = "1QSggKSi3jrfAw1MbHCsavUz8mNGSj1M";
            if (!zA04) {
                return z10;
            }
        } else {
            A01[6] = "SqTb5lTJEle7YRZML8ItyxwGEN07wws1";
            if (!zA04) {
                return z10;
            }
        }
        String strA05 = A04(19, 13, 79);
        boolean updated3 = KV.A05(strA05);
        if (updated3) {
            String strA01 = KV.A01(strA05);
            AtomicReference<C03965w> atomicReference = A02;
            if (strA01 == null) {
                strA01 = A04(0, 0, 68);
            }
            atomicReference.set(new C03965w(strA01, false, EnumC03955v.A04));
            return true;
        }
        return z10;
    }
}
