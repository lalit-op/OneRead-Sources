package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Base64;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0996Uo implements GX {
    public static byte[] A03;
    public static String[] A04 = {"Qh9bmuunZVNjCxMfQqp1TPZ6eQf7WY7l", "EJ3Pv4RmuS56E2GEtVJWqE7", "JL6QL60SCyNREhkJiPjX9lCI5sSEdh3E", "fY9V1T4K", "nskea9", "zswUenOt1n5zUjvxlDGbljbldmkP", "RjSf", "SzU1Hp8PCROGflUtYYCmDG"};
    public int A00;
    public C0630Gb A01;
    public byte[] A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A04;
            if (strArr[5].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[0] = "HPeuzqUxaD1vBlGbyXeTZfZGNJglEGHQ";
            strArr2[2] = "qkhW3lOqTV0ckWqWQ8OcwzSw2chzxPMS";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 53);
            i13++;
        }
    }

    public static void A01() {
        A03 = new byte[]{127, 114, 43, Field.DATA, 58, 44, 127, 125, 24, Field.GLOSSARY, Field.GLOSSARY, Field.GOTOBUTTON, Field.GLOSSARY, 125, 42, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.EQ, 56, 125, Field.DDE, 60, Field.GLOSSARY, Field.DDEAUTO, Field.AUTONUMOUT, Field.MACROBUTTON, 58, 125, 31, 60, Field.DDEAUTO, 56, 107, 105, 125, 56, Field.MACROBUTTON, Field.USERADDRESS, Field.GOTOBUTTON, Field.SYMBOL, 56, Field.SYMBOL, 125, Field.DDEAUTO, 41, Field.GLOSSARY, Field.AUTONUMOUT, Field.MACROBUTTON, 58, 103, 125, 110, 104, 22, 122, 104, 120, 114, 114, Field.SHAPE, 100, 111, 114, 122, 111, 105, 126, 111, 110, 42, Field.SHAPE, Field.HYPERLINK, Field.INCLUDEPICTURE, 42, 108, 101, 120, 103, 107, 126, 48, 42, Field.IMPORT, 12, 17, 23, 18, 18, 13, 16, 22, 7, 6, Field.SECTIONPAGES, 17, 1, 10, 7, 15, 7, Field.HYPERLINK, Field.SECTIONPAGES, 1, 4, 17, 4};
    }

    static {
        A01();
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        C0630Gb c0630Gb = this.A01;
        if (c0630Gb != null) {
            return c0630Gb.A04;
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws IOException {
        this.A01 = c0630Gb;
        Uri uri = c0630Gb.A04;
        String scheme = uri.getScheme();
        if (A00(102, 4, 80).equals(scheme)) {
            String[] uriParts = C0671Hs.A0l(uri.getSchemeSpecificPart(), A00(0, 1, 102));
            if (uriParts.length == 2) {
                String str = uriParts[1];
                String dataString = uriParts[0];
                if (dataString.contains(A00(1, 7, ShapeTypes.ELLIPSE_RIBBON))) {
                    try {
                        this.A02 = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e4) {
                        String scheme2 = A00(8, 43, 104) + str;
                        throw new C9Y(scheme2, e4);
                    }
                } else {
                    this.A02 = URLDecoder.decode(str, A00(51, 8, 14)).getBytes();
                }
                return this.A02.length;
            }
            String scheme3 = A00(59, 23, 63) + uri;
            throw new C9Y(scheme3);
        }
        String scheme4 = A00(82, 20, 87) + scheme;
        throw new C9Y(scheme4);
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
        this.A01 = null;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int length = this.A02.length - this.A00;
        if (length == 0) {
            return -1;
        }
        int iMin = Math.min(i11, length);
        byte[] bArr2 = this.A02;
        int remainingBytes = this.A00;
        System.arraycopy(bArr2, remainingBytes, bArr, i10, iMin);
        int remainingBytes2 = this.A00;
        this.A00 = remainingBytes2 + iMin;
        return iMin;
    }
}
