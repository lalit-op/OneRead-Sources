package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0793Mr {
    public static byte[] A02;
    public static String[] A03 = {"LmKV0vies2yKzOatCTvdNkioufxejCG9", "NFLVmCZa277818VmZZ44o4VnddjY0G", "VEYTkYrZyGJHkQMFJ6r271ULcITBjkmP", "QAYXVPOyB3q0GFKcmaeo", "Gi5tRpcY", "pjHEhG2Dj870L2LSHBRlpkG", "H2ZPqTwArbqxA8DeWP2m9Ve", "WDxae7s2p2mOylBC2o4p"};
    public boolean A00 = true;
    public final C0947Sq A01;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[2].charAt(3) == 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[7] = "6YNWQQidVDsdqlc2Mjd0";
            strArr[3] = "jinJQ2QcXnMSMR7RoRBd";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 5);
            i13++;
        }
    }

    public static void A02() {
        A02 = new byte[]{106, 101, 101, 74, Field.ADDRESSBLOCK, 111, Field.INCLUDETEXT, Field.FORMTEXT, 104, Field.INCLUDETEXT, Field.FILESIZE, Field.SHAPE, 78, Field.FILESIZE, Field.SHAPE, 103, Field.INCLUDETEXT, 74, Field.AUTOTEXT, 78, Field.AUTOTEXT, 17, 42, Field.PAGEREF, Field.PAGEREF, 10, 29, Field.FILLIN, 4, 10, 15, Field.DDEAUTO, 29, 14, 5, 31, Field.DDEAUTO, 5, 15, Field.ADDIN, Field.DOCPROPERTY, Field.LISTNUM, Field.LISTNUM, 117, 98, Field.FORMTEXT, 113, 103, 100, 123, 122, 103, 113, Field.ADDIN, 122, 112, Field.DDEAUTO, 36, 61, 59, Field.AUTONUM, 122, 122, Field.AUTONUMOUT, Field.FILLIN, 60, Field.EQ, Field.ASK, 59, 61, 60, 122, 123, 114, 41, Field.ASK, 32, 43, 114, 41, 114, 114, 59, Field.AUTONUMOUT, 114, 122, 115, Field.PAGEREF, 59, 60, Field.AUTONUM, 61, Field.PAGEREF, 124, 34, Field.IMPORT, 32, Field.AUTONUMOUT, 61, 32, Field.BARCODE, Field.MACROBUTTON, 60, Field.EQ, Field.IMPORT, 114, Field.DDEAUTO, Field.DDEAUTO, 114, 115, Field.PAGEREF, 59, 60, Field.AUTONUM, 61, Field.PAGEREF, 124, 34, Field.IMPORT, 32, Field.AUTONUMOUT, 61, 32, Field.BARCODE, Field.MACROBUTTON, 60, Field.EQ, Field.IMPORT, 124, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 114, Field.DDEAUTO, Field.DDEAUTO, 114, 115, Field.AUTONUM, 61, Field.EQ, Field.FILLIN, Field.BARCODE, Field.IMPORT, 60, Field.ASK, 114, 114, 114, 114, 114, 114, 114, Field.DDEAUTO, Field.DDEAUTO, 114, 115, Field.AUTONUM, 61, Field.EQ, Field.FILLIN, Field.BARCODE, Field.IMPORT, 60, Field.ASK, 124, 48, 61, Field.AUTONUM, 43, 114, Field.DDEAUTO, Field.DDEAUTO, 114, 115, Field.AUTONUM, 61, Field.EQ, Field.FILLIN, Field.BARCODE, Field.IMPORT, 60, Field.ASK, 124, 48, 61, Field.AUTONUM, 43, 124, Field.EQ, 58, 59, Field.USERADDRESS, Field.AUTONUM, 32, Field.IMPORT, 60, 114, 114, 114, 114, 114, 114, 114, Field.DDEAUTO, Field.DDEAUTO, 114, Field.AUTONUM, 61, Field.EQ, Field.FILLIN, Field.BARCODE, Field.IMPORT, 60, Field.ASK, 124, 48, 61, Field.AUTONUM, 43, 124, Field.EQ, 58, 59, Field.USERADDRESS, Field.AUTONUM, 32, Field.IMPORT, 60, 124, Field.USERADDRESS, Field.IMPORT, 60, Field.AUTONUMLGL, Field.ASK, 58, 114, 110, 114, 99, 123, 114, 41, 114, 114, 114, 114, 32, Field.IMPORT, Field.ASK, Field.FILLIN, 32, 60, 105, 114, 114, Field.GLOSSARY, 114, 114, 36, Field.MACROBUTTON, 32, 114, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 114, 111, 114, Field.PAGEREF, 59, 60, Field.AUTONUM, 61, Field.PAGEREF, 124, 34, Field.IMPORT, 32, Field.AUTONUMOUT, 61, 32, Field.BARCODE, Field.MACROBUTTON, 60, Field.EQ, Field.IMPORT, 124, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 105, 114, 114, 59, Field.AUTONUMOUT, 114, 122, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 124, 32, Field.IMPORT, 33, 34, 61, 60, 33, Field.IMPORT, 23, 60, Field.AUTONUM, 114, 108, 114, 98, 123, 114, 41, 114, 114, 114, 114, Field.EQ, 61, 60, 33, 61, Field.USERADDRESS, Field.IMPORT, 124, Field.USERADDRESS, 61, Field.AUTONUMLGL, 122, 117, 19, Field.NUMCHARS, Field.NUMCHARS, Field.MACROBUTTON, 36, 0, Field.IMPORT, 33, 34, 61, 60, 33, Field.IMPORT, 23, 60, Field.AUTONUM, 104, 117, 114, 121, 114, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 124, 32, Field.IMPORT, 33, 34, 61, 60, 33, Field.IMPORT, 23, 60, Field.AUTONUM, 123, 105, 114, 114, Field.GLOSSARY, 114, 114, 59, Field.AUTONUMOUT, 114, 122, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 124, Field.AUTONUM, 61, Field.BARCODE, 17, 61, 60, Field.ASK, Field.IMPORT, 60, Field.ASK, 30, 61, Field.MACROBUTTON, Field.AUTONUM, Field.IMPORT, Field.AUTONUM, 23, 36, Field.IMPORT, 60, Field.ASK, 1, Field.ASK, Field.MACROBUTTON, 32, Field.ASK, 114, 108, 114, 98, 123, 114, 41, 114, 114, 114, 114, Field.EQ, 61, 60, 33, 61, Field.USERADDRESS, Field.IMPORT, 124, Field.USERADDRESS, 61, Field.AUTONUMLGL, 122, 117, 19, Field.NUMCHARS, Field.NUMCHARS, Field.MACROBUTTON, 36, 22, 61, Field.BARCODE, 17, 61, 60, Field.ASK, Field.IMPORT, 60, Field.ASK, 30, 61, Field.MACROBUTTON, Field.AUTONUM, Field.IMPORT, Field.AUTONUM, 104, 117, 114, 121, 114, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 124, Field.AUTONUM, 61, Field.BARCODE, 17, 61, 60, Field.ASK, Field.IMPORT, 60, Field.ASK, 30, 61, Field.MACROBUTTON, Field.AUTONUM, Field.IMPORT, Field.AUTONUM, 23, 36, Field.IMPORT, 60, Field.ASK, 1, Field.ASK, Field.MACROBUTTON, 32, Field.ASK, 123, 105, 114, 114, Field.GLOSSARY, 114, 114, 59, Field.AUTONUMOUT, 114, 122, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 124, Field.USERADDRESS, 61, Field.MACROBUTTON, Field.AUTONUM, 23, 36, Field.IMPORT, 60, Field.ASK, 23, 60, Field.AUTONUM, 114, 108, 114, 98, 123, 114, 41, 114, 114, 114, 114, Field.EQ, 61, 60, 33, 61, Field.USERADDRESS, Field.IMPORT, 124, Field.USERADDRESS, 61, Field.AUTONUMLGL, 122, 117, 19, Field.NUMCHARS, Field.NUMCHARS, Field.MACROBUTTON, 36, 30, 61, Field.MACROBUTTON, Field.AUTONUM, 23, 36, Field.IMPORT, 60, Field.ASK, 23, 60, Field.AUTONUM, 104, 117, 114, 121, 114, 60, 36, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, 13, Field.MACROBUTTON, 60, 13, Field.ASK, 124, Field.USERADDRESS, 61, Field.MACROBUTTON, Field.AUTONUM, 23, 36, Field.IMPORT, 60, Field.ASK, 23, 60, Field.AUTONUM, 123, 105, 114, 114, Field.GLOSSARY, Field.GLOSSARY, 114, Field.EQ, Field.MACROBUTTON, Field.ASK, Field.EQ, 58, 122, Field.IMPORT, 32, 32, 123, 114, 41, 114, 114, Field.EQ, 61, 60, 33, 61, Field.USERADDRESS, Field.IMPORT, 124, Field.USERADDRESS, 61, Field.AUTONUMLGL, 122, 117, Field.MACROBUTTON, 60, 13, 60, Field.MACROBUTTON, 36, 59, Field.AUTONUMLGL, Field.MACROBUTTON, Field.ASK, 59, 61, 60, 13, Field.ASK, 59, Field.BARCODE, 59, 60, Field.AUTONUMLGL, 13, Field.IMPORT, 32, 32, 61, 32, 104, 117, 114, 121, 114, Field.IMPORT, 32, 32, 124, Field.BARCODE, Field.IMPORT, 33, 33, Field.MACROBUTTON, Field.AUTONUMLGL, Field.IMPORT, 123, 105, Field.GLOSSARY, Field.GLOSSARY, 123, 122, 123, 123, 105};
    }

    static {
        A02();
    }

    public C0793Mr(C0947Sq c0947Sq) {
        this.A01 = c0947Sq;
    }

    public static long A00(String str, String str2) {
        String strSubstring = str.substring(str2.length());
        if (TextUtils.isEmpty(strSubstring)) {
            return -1L;
        }
        try {
            long j10 = Long.parseLong(strSubstring);
            if (j10 < 0) {
                return -1L;
            }
            return j10;
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public final void A03() {
        if (!this.A00) {
            return;
        }
        if (this.A01.canGoBack() || this.A01.canGoForward()) {
            this.A00 = false;
        } else {
            this.A01.A05(A01(57, 693, 87));
        }
    }

    public final void A04(String str) {
        if (this.A00) {
            String[] strArr = A03;
            if (strArr[7].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[4] = "lMaXHRAU";
            strArr2[1] = "QM70xrbmIGMjqTbaypH7CHN9HGfK3S";
            String strA01 = A01(40, 17, 17);
            if (str.startsWith(strA01)) {
                this.A01.A0H(A00(str, strA01));
                return;
            }
            String strA02 = A01(0, 22, 46);
            if (str.startsWith(strA02)) {
                this.A01.A0F(A00(str, strA02));
                return;
            }
            String strA03 = A01(22, 18, 110);
            if (!str.startsWith(strA03)) {
                return;
            }
            this.A01.A0G(A00(str, strA03));
        }
    }

    public final void A05(boolean z10) {
        this.A00 = z10;
    }
}
