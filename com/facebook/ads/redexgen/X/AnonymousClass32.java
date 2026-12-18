package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.32, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass32 extends BN {
    public static byte[] A05;
    public static String[] A06 = {"qvo0GMLMlCI9r2KvubgW", "xANfLU", "vfLxBByg2WxKhxozFOdEyd4oNWbI2yKZ", "M6AXkYe8VdVGq", "jqpt9kLQVEpjtzmdo0kCC28NolZOOofM", "wQfQ1ikODVE5", "8nxGlLt3aQnzE5X", "LzSrLgRmD2ZM4QoK2ANM"};
    public static final Pattern A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final boolean A04;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{7, Field.ADDIN, Field.FORMTEXT, Field.INCLUDEPICTURE, Field.ADDIN, Field.PAGEREF, 29, 82, 80, Field.INCLUDEPICTURE, 80, Field.FORMTEXT, Field.ADDIN, Field.PAGEREF, 29, 82, 80, Field.INCLUDEPICTURE, Field.ADDIN, Field.PAGEREF, 29, 82, 80, Field.ADDIN, Field.FORMTEXT, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, 5, Field.PAGEREF, Field.CONTROL, 80, Field.ADDIN, Field.PAGEREF, 29, 82, 80, Field.EQ, 108, Field.SECTION, Field.TOA, Field.INCLUDETEXT, Field.FORMCHECKBOX, Field.AUTOTEXT, Field.ADDRESSBLOCK, 77, 18, 8, Field.INCLUDEPICTURE, 106, 119, 104, 100, 113, Field.BARCODE, Field.PAGEREF, 76, 116, 118, 111, 111, 118, 113, 120, Field.BARCODE, 123, 118, 126, 115, 112, 120, 106, 122, Field.BARCODE, 115, 118, 113, 122, Field.BARCODE, 125, 122, 121, 112, 109, 122, Field.BARCODE, 124, 112, 114, 111, 115, 122, 107, 122, Field.BARCODE, 121, 112, 109, 114, 126, 107, Field.PAGEREF, Field.BARCODE, 32, 24, 26, 3, 3, 26, 29, 20, Field.FORMDROPDOWN, 23, 26, 18, 31, Field.NUMCHARS, 20, 6, 22, Field.FORMDROPDOWN, 31, 26, 29, 22, Field.FORMDROPDOWN, 4, 26, 7, Field.NUMWORDS, Field.FORMDROPDOWN, 21, 22, 4, 22, 1, Field.FORMDROPDOWN, 16, Field.NUMCHARS, 31, 6, 30, 29, 0, Field.FORMDROPDOWN, 7, Field.NUMWORDS, 18, 29, Field.FORMDROPDOWN, 21, Field.NUMCHARS, 1, 30, 18, 7, Field.TOA, Field.FORMDROPDOWN, 8, 48, Field.GOTOBUTTON, 43, 43, Field.GOTOBUTTON, Field.AUTONUMLGL, 60, 123, Field.GOTOBUTTON, Field.AUTONUMLGL, Field.DDE, 58, Field.IMPORT, Field.GOTOBUTTON, Field.BARCODE, 123, Field.GLOSSARY, Field.GOTOBUTTON, Field.AUTONUM, Field.GOTOBUTTON, Field.AUTONUMLGL, 60, 97, 123, Field.SECTION, 97, 115, 86, 119, 113, 125, 118, 119, 96, 26, 4, Field.IMPORT, 36, Field.GLOSSARY, Field.AUTONUMLGL, Field.GOTOBUTTON, Field.NUMCHARS, Field.FORMTEXT, Field.FORMTEXT, Field.ADVANCE, Field.LISTNUM, Field.LISTNUM, 104, Field.DOCPROPERTY, 114, Field.FILLIN, Field.QUOTE, Field.AUTONUM, Field.DOCPROPERTY, 116, 110, 101, 111, 102, 97, 116, 103, 97, 18, 3, 30, 18};
    }

    static {
        A03();
        A07 = Pattern.compile(A02(1, 35, 77));
    }

    public AnonymousClass32() {
        this(null);
    }

    public AnonymousClass32(@Nullable List<byte[]> list) {
        super(A02(ShapeTypes.CORNER_TABS, 10, 38));
        if (list != null && !list.isEmpty()) {
            this.A04 = true;
            String strA0Q = C0671Hs.A0Q(list.get(0));
            String formatLine = A02(47, 8, 49);
            HD.A03(strA0Q.startsWith(formatLine));
            A06(strA0Q);
            A04(new C0655Hc(list.get(1)));
            return;
        }
        this.A04 = false;
    }

    public static long A00(String str) {
        Matcher matcher = A07.matcher(str);
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.BN
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final V0 A0b(byte[] bArr, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        HS hs = new HS();
        C0655Hc c0655Hc = new C0655Hc(bArr, i10);
        if (!this.A04) {
            A04(c0655Hc);
        }
        A05(c0655Hc, arrayList, hs);
        FQ[] fqArr = new FQ[arrayList.size()];
        arrayList.toArray(fqArr);
        return new V0(fqArr, hs.A05());
    }

    private void A04(C0655Hc c0655Hc) {
        String strA0P;
        do {
            strA0P = c0655Hc.A0P();
            if (strA0P == null) {
                return;
            }
        } while (!strA0P.startsWith(A02(192, 8, ShapeTypes.WEDGE_RECT_CALLOUT)));
    }

    private void A05(C0655Hc c0655Hc, List<FQ> list, HS hs) {
        while (true) {
            String strA0P = c0655Hc.A0P();
            if (strA0P != null) {
                if (!this.A04 && strA0P.startsWith(A02(47, 8, 49))) {
                    A06(strA0P);
                } else if (strA0P.startsWith(A02(37, 10, 28))) {
                    A07(strA0P, list, hs);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004e  */
    private void A06(String str) {
        String[] strArrSplit = TextUtils.split(str.substring(A02(47, 8, 49).length()), A02(36, 1, 41));
        this.A01 = strArrSplit.length;
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        int i10 = 0;
        while (true) {
            byte b10 = 0;
            if (i10 >= this.A01) {
                break;
            }
            String strA0M = C0671Hs.A0M(strArrSplit[i10].trim());
            int iHashCode = strA0M.hashCode();
            if (iHashCode != 100571) {
                if (iHashCode != 3556653) {
                    if (iHashCode != 109757538 || !strA0M.equals(A02(216, 5, 33))) {
                        b10 = -1;
                    }
                } else if (strA0M.equals(A02(221, 4, 82))) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (strA0M.equals(A02(213, 3, 63))) {
                b10 = 1;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                this.A02 = i10;
            } else if (b10 == 1) {
                this.A00 = i10;
            } else if (b10 == 2) {
                this.A03 = i10;
            }
            i10++;
        }
        if (this.A02 == -1 || this.A00 == -1 || this.A03 == -1) {
            this.A01 = 0;
        }
    }

    private void A07(String str, List<FQ> list, HS hs) {
        int i10 = this.A01;
        String strA02 = A02(ShapeTypes.CORNER_TABS, 10, 38);
        if (i10 == 0) {
            Log.w(strA02, A02(55, 47, 43) + str);
            return;
        }
        String[] strArrSplit = str.substring(A02(37, 10, 28).length()).split(A02(36, 1, 41), this.A01);
        if (strArrSplit.length != this.A01) {
            Log.w(strA02, A02(102, 55, 71) + str);
            return;
        }
        long startTimeUs = A00(strArrSplit[this.A02]);
        String strA03 = A02(ShapeTypes.FLOW_CHART_DISPLAY, 25, 111);
        if (startTimeUs == -9223372036854775807L) {
            Log.w(strA02, strA03 + str);
            return;
        }
        long jA00 = -9223372036854775807L;
        String str2 = strArrSplit[this.A00];
        if (!str2.trim().isEmpty()) {
            jA00 = A00(str2);
            if (jA00 == -9223372036854775807L) {
                Log.w(strA02, strA03 + str);
                return;
            }
        }
        String strReplaceAll = strArrSplit[this.A03].replaceAll(A02(206, 7, 61), A02(0, 0, 97));
        String strA04 = A02(0, 1, 57);
        list.add(new FQ(strReplaceAll.replaceAll(A02(200, 3, 46), strA04).replaceAll(A02(203, 3, 50), strA04)));
        hs.A04(startTimeUs);
        if (jA00 != -9223372036854775807L) {
            list.add(null);
            String[] strArr = A06;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[3] = "QluocDWeuHRDa";
            strArr2[6] = "JZgOBObbaiMn4tK";
            hs.A04(jA00);
        }
    }
}
