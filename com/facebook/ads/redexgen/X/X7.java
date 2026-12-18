package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DeflaterOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X7 implements C8M {

    @Nullable
    public static PackageInfo A03;
    public static EnumC0731Kf A04;

    @Nullable
    public static String A05;
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"rjWu3o3XUIKJimpXtRLH", "N3hUjd9gC1zTrolrzHWDwio6K0KaeF7v", "V8BOZxTrBek9nlJry76rEN1tEiA1lgnf", "2kaCuDD1e44XjFqxj97oS3bW7Y4jUXps", "VcJxC1jbHxk7XwGyeCWvHwY9E4qRcx1x", "dO6RHNbAuKw0kDbwpnJR", "8jPNINbp0cYAxxIn", "ugIdyp1aSJPFHYCiUHctz2XPYC5YD6Ud"};
    public static final C0T[] A09;
    public static final AtomicBoolean A0A;
    public static final AtomicInteger A0B;
    public final C6C A00;
    public final C7N A01;
    public final AnonymousClass82 A02;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A08[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "AJGqtkftO03LFXDJsHlFXR4ujVWNfKsn";
            strArr[7] = "0weTThgY8dzMPuXGgH30KJvXs1017h9U";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 73);
            i13++;
        }
    }

    public static void A08() {
        A07 = new byte[]{Field.DATA, 13, 21, 23, 23, 17, 7, 7, 29, 22, 29, 24, 29, 0, 13, 11, 17, 26, 21, 22, 24, 17, 16, 41, Field.DDEAUTO, 56, Field.DDE, 42, 60, Field.CONTROL, 98, 109, 98, 111, 108, 100, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.INCLUDETEXT, Field.MERGESEQ, Field.AUTOTEXTLIST, Field.ADDRESSBLOCK, Field.LISTNUM, Field.MERGESEQ, Field.FORMCHECKBOX, 80, Field.SHAPE, Field.MERGESEQ, Field.SECTIONPAGES, Field.ADDIN, Field.FORMTEXT, Field.FORMCHECKBOX, Field.ADDRESSBLOCK, Field.HTMLCONTROL, Field.LISTNUM, 78, Field.BIDIOUTLINE, Field.FORMCHECKBOX, 78, Field.BIDIOUTLINE, 44, Field.USERADDRESS, 36, 41, 86, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, Field.FILESIZE, Field.GREETINGLINE, Field.DOCPROPERTY, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.NOTEREF, Field.GREETINGLINE, Field.FORMDROPDOWN, 106, 97, 108, 108, 109, 122, 119, 124, 103, 99, 109, 102, 119, 109, 112, 124, 122, 105, 123, Field.USERADDRESS, 41, Field.GOTOBUTTON, 56, 48, Field.SYMBOL, Field.AUTOTEXT, 77, Field.BIDIOUTLINE, Field.BIDIOUTLINE, Field.TOA, Field.NOTEREF, Field.FORMDROPDOWN, Field.FILESIZE, Field.NOTEREF, Field.SHAPE, 21, 23, 4, 4, 31, 19, 4, Field.INCLUDEPICTURE, Field.FORMTEXT, Field.FORMDROPDOWN, Field.FORMTEXT, Field.HYPERLINK, Field.CONTROL, Field.DOCPROPERTY, Field.NOTEREF, Field.INCLUDETEXT, Field.SECTIONPAGES, Field.ADVANCE, Field.ADVANCE, 78, Field.TOA, 64, Field.HYPERLINK, Field.NOTEREF, Field.CONTROL, Field.FORMDROPDOWN, 78, Field.NOTEREF, Field.TOA, Field.ADVANCE, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 76, Field.AUTOTEXTLIST, Field.FORMCHECKBOX, Field.NOTEREF, 74, Field.CONTROL, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.MERGESEQ, Field.MERGESEQ, Field.ADDIN, 86, Field.SHAPE, Field.FORMCHECKBOX, Field.CONTROL, Field.NOTEREF, 76, Field.ADDIN, Field.CONTROL, 86, Field.MERGESEQ, Field.FORMCHECKBOX, Field.HTMLCONTROL, Field.CONTROL, 77, 86, 76, 74, Field.SECTION, 111, 106, 127, 106, 116, 123, 121, 100, 104, 110, 120, 120, 98, 101, 108, 116, 100, 123, 127, 98, 100, 101, 120, 116, 120, 127, 106, 127, 110, Field.NUMCHARS, 29, 22, 11, 17, 12, 1, 13, 30, 5, 5, 14, 7, 20, 8, 4, 25, 14, 20, 14, 29, 14, 5, 31, 24, 48, Field.QUOTE, 56, 56, Field.MACROBUTTON, 58, 41, 58, Field.SYMBOL, Field.EQ, Field.EQ, Field.MACROBUTTON, Field.GOTOBUTTON, 30, Field.SYMBOL, Field.EQ, Field.AUTONUMOUT, 61, 60, 120, 44, Field.IMPORT, 120, 58, Field.DDE, Field.EQ, Field.AUTONUMOUT, 60, 120, Field.DDE, 43, 61, 42, 120, 44, Field.IMPORT, Field.MACROBUTTON, 61, Field.AUTONUM, Field.SHAPE, 86, Field.INCLUDETEXT, Field.NOTEREF, 82, Field.AUTOTEXT, Field.HYPERLINK, Field.FORMCHECKBOX, Field.HTMLCONTROL, 86, 78, 82, Field.FILESIZE, Field.AUTONUMOUT, Field.SYMBOL, 59, 60, 48, 61, Field.ASK, 58, 56, 58, Field.EQ, 60, Field.ASK, Field.DDE, 42, Field.ASK, Field.AUTONUMOUT, 42, Field.PAGEREF, Field.DATA, Field.MACROBUTTON, Field.BARCODE, Field.QUOTE, Field.SYMBOL, Field.USERADDRESS, Field.GLOSSARY, 41, Field.GLOSSARY, Field.DATA, Field.AUTONUMLGL, Field.GOTOBUTTON, Field.FILLIN, 42, 42, Field.QUOTE, Field.AUTONUMOUT, Field.MERGESEQ, Field.NOTEREF, Field.INCLUDETEXT, Field.FORMTEXT, Field.MERGESEQ, Field.SECTIONPAGES, 109, 97, 107, 101, 5, 13, 12, 1, 9, Field.NUMCHARS, 1, 7, 6, 23, Field.NUMWORDS, 13, 26, 30, 1, 11, 13, Field.NOTEREF, Field.INCLUDEPICTURE, 82, Field.ADDIN, Field.TOA, Field.ADVANCE, 77, Field.AUTOTEXTLIST, 82, Field.SHAPE, 86, Field.INCLUDEPICTURE, 64, 76, Field.LISTNUM, Field.INCLUDEPICTURE, Field.LISTNUM, Field.BIDIOUTLINE, 80, Field.LISTNUM, Field.BIDIOUTLINE, 74, Field.ADDRESSBLOCK, 80, Field.FORMTEXT, Field.MERGESEQ, 15, 18, 18, 9, 24, 25, 96, 102, 116, 109, 116, 112, 109, 115, 98, 98, 109, 123, 124, 97, 102, 115, 126, 126, 119, 118, 96, 102, 116, 109, 116, 112, 109, 115, 98, 98, 109, 100, 119, 96, 97, 123, 125, 124, Field.BARCODE, Field.GLOSSARY, Field.USERADDRESS, 41, 41, 34, Field.MACROBUTTON, 36, 41, Field.PAGEREF, 43, 36, 56, 127, 111, 126, 105, 105, 98, 115, 123, 101, 104, 120, 100, Field.AUTONUMLGL, 34, Field.DDE, Field.SYMBOL, Field.PAGEREF, Field.FILLIN, Field.AUTONUM, Field.FILLIN, 36, Field.GLOSSARY, 42, Field.GLOSSARY, Field.GOTOBUTTON, Field.BARCODE, Field.NUMCHARS, 10, Field.NUMCHARS, Field.NUMCHARS, 6, 0, 1, 16, Field.NUMWORDS, 6, 2, 10, Field.FORMTEXT, Field.ADDRESSBLOCK, Field.LISTNUM, Field.FORMCHECKBOX, 74, 34, 36, Field.GOTOBUTTON, Field.PAGEREF, Field.DATA, Field.AUTONUM, 48, Field.GOTOBUTTON, Field.SYMBOL, Field.QUOTE, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.HYPERLINK, Field.INCLUDETEXT, Field.DOCPROPERTY, Field.FORMTEXT, Field.DOCPROPERTY, Field.AUTOTEXTLIST, Field.FORMCHECKBOX, 127, 125, 118, 125, 106, 113, 123, Field.AUTONUMLGL, Field.DDEAUTO, Field.IMPORT, Field.IMPORT};
    }

    /* JADX WARN: Code duplicated, block: B:12:0x01ba  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C8M
    public final Map<String, String> A6d() {
        String strA6m;
        A09(this.A01, false);
        AnonymousClass81.A0B(this.A01);
        AnonymousClass81.A08(this.A01);
        HashMap map = new HashMap();
        C8J.A02(this.A01, map);
        map.put(A03(316, 6, 78), Locale.getDefault().toString());
        float f10 = Kk.A02;
        int i10 = this.A01.getResources().getDisplayMetrics().widthPixels;
        int i11 = this.A01.getResources().getDisplayMetrics().heightPixels;
        map.put(A03(203, 7, 17), String.valueOf(f10));
        map.put(A03(426, 12, 101), String.valueOf((int) (i10 / f10)));
        map.put(A03(413, 13, 37), String.valueOf((int) (i11 / f10)));
        map.put(A03(64, 14, 94), C03985y.A03());
        map.put(A03(298, 9, 37), C03985y.A00().A02().name());
        map.put(A03(284, 14, 48), String.valueOf(C03985y.A00().A01()));
        map.put(A03(97, 6, 53), C8R.A03(this.A01, this.A02));
        map.put(A03(ShapeTypes.BORDER_CALLOUT_3, 7, 31), this.A02.A08());
        map.put(A03(322, 4, 105), this.A02.A09());
        map.put(A03(369, 6, 20), String.valueOf(A01(this.A01).A00));
        map.put(A03(307, 9, 47), this.A02.A0B());
        map.put(A03(438, 14, 47), KX.A01());
        map.put(A03(343, 12, 79), String.valueOf(LA.A00(this.A01).A00));
        map.put(A03(452, 12, 6), LC.A02(this.A01.A08().A01()));
        String str = A05;
        if (str != null) {
            String strA03 = A03(23, 3, 33);
            String[] strArr = A08;
            if (strArr[1].charAt(17) != strArr[7].charAt(17)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[1] = "AqiFfSJaVcvWeekshHh0ldvtL31lvyuj";
            strArr2[7] = "9HeqxNTbWRKyR8KfBHSSaEFZWfPVqzw4";
            map.put(strA03, str);
        }
        String strA02 = C0732Kg.A02(this.A01);
        String[] strArr3 = A08;
        if (strArr3[0].length() == strArr3[5].length()) {
            String[] strArr4 = A08;
            strArr4[1] = "BCkwQrwTZAh8DbNWYHcyNfiOEn9j0AAp";
            strArr4[7] = "Pk3Ope4wXmj489nPkHNYEkNTYlpVjL8G";
            if (strA02 != null) {
                map.put(A03(55, 5, 70), strA02);
            }
        } else if (strA02 != null) {
            map.put(A03(55, 5, 70), strA02);
        }
        map.put(A03(464, 5, 90), String.valueOf(C0735Kl.A05(this.A01)));
        String strA77 = this.A01.A04().A77();
        if (strA77 != null) {
            map.put(A03(326, 17, 1), strA77);
        }
        map.put(A03(2, 21, 29), String.valueOf(this.A02.A0C()));
        if (this.A02.A03() != -1) {
            map.put(A03(36, 19, 93), String.valueOf(this.A02.A03()));
        }
        map.put(A03(479, 9, 93), C8H.A05(this.A01));
        map.put(A03(30, 6, 106), C0740Kq.A01(AnonymousClass81.A02()));
        if (IJ.A05(this.A01) && (strA6m = this.A01.A04().A6m()) != null) {
            map.put(A03(60, 4, 36), strA6m);
        }
        String strA7C = this.A01.A04().A7C();
        if (!TextUtils.isEmpty(strA7C)) {
            map.put(A03(355, 14, 70), strA7C);
        }
        C04197b c04197bA6Q = this.A01.A06().A6Q();
        String strA04 = A03(ShapeTypes.GEAR_9, 29, 98);
        String strA05 = A03(ShapeTypes.FLOW_CHART_CONNECTOR, 31, 81);
        String strA06 = A03(ShapeTypes.CLOUD_CALLOUT, 23, 78);
        if (c04197bA6Q != null) {
            map.put(strA06, c04197bA6Q.A08());
            map.put(strA05, String.valueOf(c04197bA6Q.A05()));
            map.put(strA04, String.valueOf(c04197bA6Q.A06()));
        } else {
            String strA07 = A03(495, 4, 18);
            map.put(strA06, strA07);
            map.put(strA05, strA07);
            map.put(strA04, strA07);
        }
        map.put(A03(103, 10, 69), C02670u.A01(this.A01).A0K());
        String strA08 = this.A00.A03(this.A01);
        if (strA08 != null && !TextUtils.isEmpty(strA08)) {
            map.put(A03(78, 19, 97), strA08);
        }
        map.put(A03(267, 13, 94), String.valueOf(this.A01.A03().A8F()));
        map.put(A03(228, 13, 63), String.valueOf(C04287m.A0H(this.A01)));
        StringBuilder sb2 = new StringBuilder();
        C0T[] c0tArr = A09;
        for (int i12 = 0; i12 < c0tArr.length; i12++) {
            sb2.append(c0tArr[i12].A02() + 4000);
            if (i12 != c0tArr.length - 1) {
                sb2.append(A03(1, 1, 104));
            }
        }
        map.put(A03(210, 18, 2), sb2.toString());
        PackageInfo packageInfoA00 = A00(this.A01);
        map.put(A03(375, 20, ShapeTypes.RIBBON_2), String.valueOf(packageInfoA00 != null));
        if (packageInfoA00 != null) {
            map.put(A03(395, 18, ShapeTypes.RIBBON_2), String.valueOf(packageInfoA00.versionCode));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ed A[Catch: IOException -> 0x00f5, TryCatch #0 {IOException -> 0x00f5, blocks: (B:23:0x00e8, B:25:0x00ed, B:27:0x00f2), top: B:31:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2 A[Catch: IOException -> 0x00f5, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f5, blocks: (B:23:0x00e8, B:25:0x00ed, B:27:0x00f2), top: B:31:0x00e8 }] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C8M
    public final String A7l(C8K c8k) {
        A09(this.A01, true);
        ByteArrayOutputStream byteArrayOutputStream = null;
        Base64OutputStream base64OutputStream = null;
        DeflaterOutputStream deflaterOutputStream = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
                deflaterOutputStream = new DeflaterOutputStream(base64OutputStream);
                Map<String, String> mapA6d = A6d();
                if (TextUtils.isEmpty(C03985y.A00().A03())) {
                    C03985y.A07(this.A01);
                }
                mapA6d.put(A03(280, 4, 52), C03985y.A00().A03());
                mapA6d.put(A03(469, 10, 62), C8R.A06(this.A02, this.A01, false));
                if (IK.A1S(this.A01)) {
                    mapA6d.put(A03(103, 10, 69), C02670u.A01(this.A01).A0K());
                }
                Iterator<Map.Entry<String, String>> it = mapA6d.entrySet().iterator();
                while (it.hasNext()) {
                    if (!c8k.A2O(it.next().getKey())) {
                        it.remove();
                    }
                }
                deflaterOutputStream.write(new JSONObject(mapA6d).toString().getBytes());
                deflaterOutputStream.close();
                String strReplaceAll = byteArrayOutputStream.toString().replaceAll(A03(0, 1, 107), A03(0, 0, 37));
                try {
                    deflaterOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return strReplaceAll;
            } catch (IOException e4) {
                throw new RuntimeException(A03(241, 26, 17), e4);
            }
        } catch (Throwable th2) {
            if (deflaterOutputStream != null) {
                try {
                    deflaterOutputStream.close();
                    if (base64OutputStream != null) {
                        base64OutputStream.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                } catch (IOException unused2) {
                    throw th2;
                }
            } else {
                if (base64OutputStream != null) {
                    base64OutputStream.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
            }
            throw th2;
        }
    }

    static {
        A08();
        A0A = new AtomicBoolean();
        A0B = new AtomicInteger(0);
        A05 = null;
        A06 = false;
        A09 = new C0T[]{C0T.A11, C0T.A0f, C0T.A12, C0T.A1A, C0T.A0w, C0T.A0y, C0T.A1w, C0T.A1x, C0T.A1y};
    }

    public X7(C7N c7n, boolean z10, C6C c6c) {
        this.A01 = c7n;
        this.A02 = new AnonymousClass82(c7n);
        this.A00 = c6c;
        A09(c7n, z10);
    }

    @Nullable
    public static synchronized PackageInfo A00(C7N c7n) {
        if (!A06) {
            A03 = C0743Kt.A00(c7n);
            A06 = true;
        }
        return A03;
    }

    public static synchronized EnumC0731Kf A01(C7N c7n) {
        if (A04 == null) {
            A04 = C0732Kg.A00(c7n.A04().A8f());
        }
        return A04;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A04(C7N c7n, String str) {
        try {
            PackageManager packageManager = c7n.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return C0737Kn.A03(packageManager.getApplicationInfo(str, 0).sourceDir);
        } catch (Exception e4) {
            if (A0A.compareAndSet(false, true)) {
                c7n.A07().A9C(A03(488, 7, 81), C04347s.A1P, new C04357t(e4));
            }
            return null;
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A09(final C7N c7n, boolean z10) {
        if (!A0B.compareAndSet(0, 1)) {
            return;
        }
        A01(c7n);
        try {
            final SharedPreferences sharedPreferencesA00 = C0713Jm.A00(c7n);
            final AnonymousClass82 anonymousClass82 = new AnonymousClass82(c7n);
            final String str = A03(26, 4, 37) + anonymousClass82.A06();
            A05 = sharedPreferencesA00.getString(str, null);
            FutureTask futureTask = new FutureTask(new Callable<Boolean>() { // from class: com.facebook.ads.redexgen.X.8O
                public static byte[] A04;
                public static String[] A05 = {"XdxsWQHKmAYrPa6mv803llFsbG6xUBv1", "0ZMGl2pSIAaZIEqvxPmnMQII5PMyDfzp", "xK6bN8ERsE3qlK", "WJOztIfqKvqLg1zb8DcclROO5I1m6hYl", "NZ35AS4Ok4U2uFg9Bn0RAVLmEZFAhNaA", "i6NGDYiwjEbiTB59W8H8ewYatIcL2Rm5", "tt3j", "3tQ5yRyF2hXRO3n7qZm1zDaXW"};

                public static String A01(int i10, int i11, int i12) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
                    int i13 = 0;
                    while (true) {
                        int length = bArrCopyOfRange.length;
                        if (A05[2].length() != 14) {
                            throw new RuntimeException();
                        }
                        A05[0] = "ijq86j9eF5Bfako4vk0V9m1lrfYXSgO1";
                        if (i13 >= length) {
                            return new String(bArrCopyOfRange);
                        }
                        bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 105);
                        i13++;
                    }
                }

                public static void A02() {
                    A04 = new byte[]{124, 125, 115, 110, 125, 109, 106, 102, 100, Field.FILLIN, 104, 103, 109, 123, 102, 96, 109, Field.FILLIN, 127, 108, 103, 109, 96, 103, 110, 120, 104, 122, 107, 114, 78, Field.GREETINGLINE, Field.SECTION, 74, 78, 111, 109, 102, 109, 122, 97, 107};
                }

                static {
                    A02();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:10:0x0034  */
                /* JADX WARN: Code duplicated, block: B:6:0x0017  */
                /* JADX WARN: Code duplicated, block: B:8:0x001f  */
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
                public final Boolean call() throws Exception {
                    String strA0B;
                    String checksumApiFingerprint;
                    String strA01 = null;
                    if (Build.VERSION.SDK_INT < 31) {
                        String str2 = Build.VERSION.CODENAME;
                        String checksumApiFingerprint2 = A01(0, 1, 70);
                        if (checksumApiFingerprint2.equals(str2)) {
                            if (IK.A25(c7n)) {
                                strA0B = anonymousClass82.A0B();
                                checksumApiFingerprint = A01(6, 19, 96);
                                if (checksumApiFingerprint.equals(strA0B)) {
                                    strA01 = C0737Kn.A01(c7n);
                                }
                            }
                        }
                    } else if (IK.A25(c7n)) {
                        strA0B = anonymousClass82.A0B();
                        checksumApiFingerprint = A01(6, 19, 96);
                        if (checksumApiFingerprint.equals(strA0B)) {
                            strA01 = C0737Kn.A01(c7n);
                        }
                    }
                    if (strA01 == null) {
                        C7N c7n2 = c7n;
                        String checksumApiFingerprint3 = c7n2.getPackageName();
                        String unused = X7.A05 = X7.A04(c7n2, checksumApiFingerprint3);
                    } else {
                        if (IK.A1D(c7n)) {
                            C7N c7n3 = c7n;
                            String checksumApiFingerprint4 = c7n3.getPackageName();
                            String strA04 = X7.A04(c7n3, checksumApiFingerprint4);
                            String checksumApiFingerprint5 = A01(1, 5, ShapeTypes.WEDGE_ELLIPSE_CALLOUT);
                            C04357t c04357t = new C04357t(checksumApiFingerprint5);
                            c04357t.A03(1);
                            c04357t.A04(1);
                            c04357t.A08(false);
                            JSONObject jSONObject = new JSONObject();
                            String checksumApiFingerprint6 = A01(25, 5, ShapeTypes.ACCENT_BORDER_CALLOUT_1);
                            jSONObject.put(checksumApiFingerprint6, strA01);
                            String checksumApiFingerprint7 = A01(30, 5, 68);
                            jSONObject.put(checksumApiFingerprint7, strA04);
                            c04357t.A05(jSONObject);
                            InterfaceC04337r interfaceC04337rA07 = c7n.A07();
                            int i10 = C04347s.A1I;
                            String checksumApiFingerprint8 = A01(35, 7, 97);
                            interfaceC04337rA07.A9D(checksumApiFingerprint8, i10, c04357t);
                        }
                        String unused2 = X7.A05 = strA01;
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferencesA00.edit();
                    String str3 = str;
                    String checksumApiFingerprint9 = X7.A05;
                    editorEdit.putString(str3, checksumApiFingerprint9).apply();
                    X7.A0B.set(2);
                    return true;
                }
            });
            Executors.newSingleThreadExecutor().submit(futureTask);
            if (z10) {
                futureTask.get();
            }
        } catch (Exception unused) {
            A0B.set(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8M
    public final String A7k() {
        return A7l(C8L.A00());
    }
}
