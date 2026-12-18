package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0619Fq {
    public static byte[] A00;
    public static String[] A01 = {"xVcH0cVTcM5dU0QEBrIHPQrgB87ckwr3", "Yf7aft0T7tBGFrMB58RtpYM4TkcmUw5V", "ISkGeuFN5Zur6LMrf", "n8NQXDKEWUvjAMPXZcFJTvL046WVMJJd", "llz3D7", "D2JaB4yw3jvtMDgGovIRxLPj", "1AmkBf3sygWt0Ydi8ksa8eUE1O", "BOb6KOWWr15AuA974NLt7KdVjpKhFTgP"};

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        if (A01[4].length() == 29) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[5] = "VQDAG0Hjx9dAkblLnkOv7N5A";
        strArr[6] = "N4JdvVtxtXseuXAHK8DjAghucx";
        A00 = new byte[]{-26, -56, -59, -78, -68, -58, -90, -68, -58, -5, -64, -87, -4, 24, -48, -30, -84, -83, -3, -53};
    }

    static {
        A03();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (r4 == 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        return r6.A0E(r8.get(r7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if (r4 == 1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.ads.redexgen.X.C0623Fu A00(com.facebook.ads.redexgen.X.C0623Fu r6, java.lang.String[] r7, java.util.Map<java.lang.String, com.facebook.ads.redexgen.X.C0623Fu> r8) {
        /*
            if (r6 != 0) goto L20
            if (r7 != 0) goto L20
            r3 = 0
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C0619Fq.A01
            r0 = 2
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 17
            if (r1 == r0) goto L18
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L18:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0619Fq.A01
            java.lang.String r1 = "hdj5xkr89sMqDNtQe3zjMhPrx8WAgiZJ"
            r0 = 3
            r2[r0] = r1
            return r3
        L20:
            r3 = 0
            r5 = 1
            if (r6 != 0) goto L30
            int r0 = r7.length
            if (r0 != r5) goto L30
            r0 = r7[r3]
            java.lang.Object r0 = r8.get(r0)
            com.facebook.ads.redexgen.X.Fu r0 = (com.facebook.ads.redexgen.X.C0623Fu) r0
            return r0
        L30:
            if (r6 != 0) goto L4c
            int r0 = r7.length
            if (r0 <= r5) goto L4c
            com.facebook.ads.redexgen.X.Fu r2 = new com.facebook.ads.redexgen.X.Fu
            r2.<init>()
            int r1 = r7.length
        L3b:
            if (r3 >= r1) goto L4b
            r0 = r7[r3]
            java.lang.Object r0 = r8.get(r0)
            com.facebook.ads.redexgen.X.Fu r0 = (com.facebook.ads.redexgen.X.C0623Fu) r0
            r2.A0E(r0)
            int r3 = r3 + 1
            goto L3b
        L4b:
            return r2
        L4c:
            if (r6 == 0) goto L79
            if (r7 == 0) goto L79
            int r4 = r7.length
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C0619Fq.A01
            r0 = 3
            r1 = r1[r0]
            r0 = 24
            char r1 = r1.charAt(r0)
            r0 = 54
            if (r1 == r0) goto L76
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0619Fq.A01
            java.lang.String r1 = "zDaVAZ4"
            r0 = 4
            r2[r0] = r1
            if (r4 != r5) goto L79
        L69:
            r0 = r7[r3]
            java.lang.Object r0 = r8.get(r0)
            com.facebook.ads.redexgen.X.Fu r0 = (com.facebook.ads.redexgen.X.C0623Fu) r0
            com.facebook.ads.redexgen.X.Fu r0 = r6.A0E(r0)
            return r0
        L76:
            if (r4 != r5) goto L79
            goto L69
        L79:
            if (r6 == 0) goto L92
            if (r7 == 0) goto L92
            int r0 = r7.length
            if (r0 <= r5) goto L92
            int r1 = r7.length
        L81:
            if (r3 >= r1) goto L91
            r0 = r7[r3]
            java.lang.Object r0 = r8.get(r0)
            com.facebook.ads.redexgen.X.Fu r0 = (com.facebook.ads.redexgen.X.C0623Fu) r0
            r6.A0E(r0)
            int r3 = r3 + 1
            goto L81
        L91:
            return r6
        L92:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0619Fq.A00(com.facebook.ads.redexgen.X.Fu, java.lang.String[], java.util.Map):com.facebook.ads.redexgen.X.Fu");
    }

    public static String A02(String str) {
        String strA01 = A01(0, 1, ShapeTypes.RIBBON_2);
        String strReplaceAll = str.replaceAll(A01(1, 2, 90), strA01).replaceAll(A01(4, 5, 59), strA01);
        String strA02 = A01(3, 1, 49);
        String strReplaceAll2 = strReplaceAll.replaceAll(strA01, strA02);
        String out = A01(9, 11, 63);
        return strReplaceAll2.replaceAll(out, strA02);
    }

    public static void A04(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    public static void A05(SpannableStringBuilder spannableStringBuilder, int i10, int i11, C0623Fu c0623Fu) {
        if (c0623Fu.A07() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(c0623Fu.A07()), i10, i11, 33);
        }
        if (c0623Fu.A0P()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (c0623Fu.A0Q()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (c0623Fu.A0O()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(c0623Fu.A05()), i10, i11, 33);
        }
        if (c0623Fu.A0N()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(c0623Fu.A04()), i10, i11, 33);
        }
        if (c0623Fu.A0L() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(c0623Fu.A0L()), i10, i11, 33);
        }
        if (c0623Fu.A08() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(c0623Fu.A08()), i10, i11, 33);
        }
        int iA06 = c0623Fu.A06();
        if (iA06 == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) c0623Fu.A03(), true), i10, i11, 33);
        } else if (iA06 == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(c0623Fu.A03()), i10, i11, 33);
        } else {
            if (iA06 != 3) {
                return;
            }
            spannableStringBuilder.setSpan(new RelativeSizeSpan(c0623Fu.A03() / 100.0f), i10, i11, 33);
        }
    }
}
