package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1P {
    public static int A06;
    public static byte[] A07;
    public static String[] A08 = {"Du56ltgKKs1OVAX5", "GkTmjkH3MPiTFcKSZdtZeP", "KEGdoxZZnAdDUnYCV96i9ePmYlw0nVcs", "eeVVi2jaa6aVR", "fQADRcl3z4I9sbyUvoxt9O6e4jXdGtkI", "3SSpimwT8orOGywmbz8JxKLw4xXAqR", "PizR3LI8tsUKIk44MqfkEczppTSirtIQ", "PpMlGdJ0WRh5qmood9xHloOk"};
    public int A00;
    public int A01;
    public long A03;
    public String A04;
    public int A02 = 0;
    public LinkedList<Integer> A05 = new LinkedList<>();

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{Field.FORMTEXT, Field.NUMWORDS, 12, 109, 60, 8, 31, 11, 15, 31, 20, 25, 3, Field.LISTNUM, Field.SYMBOL, Field.NUMWORDS, 10, 10, 19, 20, 29, Field.LISTNUM, Field.USERADDRESS, Field.NUMWORDS, 14, Field.NUMWORDS, 64, Field.LISTNUM, 20, 21, 20, 31, Field.LISTNUM, Field.MACROBUTTON, 20, 14, 31, 29, 31, 8, Field.LISTNUM, 21, 25, 25, 15, 8, 8, 31, 20, 25, 31, 1, 11, 9, 24, Field.AUTONUMLGL, Field.USERADDRESS, Field.MACROBUTTON, 34, 41, 32, 36, Field.AUTONUMLGL, Field.AUTONUMOUT, 15, Field.SYMBOL, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.SYMBOL, 32, 7, 59, Field.SYMBOL, Field.DATA, Field.DATA, 61, 60, 7, Field.SYMBOL, 42, 42, Field.SYMBOL, 33, 7, Field.AUTONUMOUT, 61, Field.AUTONUM, Field.BARCODE, 44, 48, 104, 100, 100, 114, 117, 117, 98, 105, 100, 98, 116, Field.EQ, 36, Field.MACROBUTTON, Field.DATA, Field.DDEAUTO, Field.PAGEREF, 102, 113, 107, 106, Field.SECTION, 113, 125, 125, 107, 108, 108, 123, 112, 125, 123, Field.SECTION, 109, 123, 125, 109, 33, Field.AUTONUM, 44, Field.DDE, 6, 41, 60, 43, 48, Field.AUTONUM, 61, 29, 5};
    }

    static {
        A03();
        A06 = 50;
    }

    public C1P(String str) {
        this.A04 = str;
    }

    public static int A00() {
        return A06;
    }

    private void A02() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        while (!this.A05.isEmpty() && this.A05.peekFirst() != null) {
            long currentTime = this.A05.peekFirst().intValue();
            if (jCurrentTimeMillis - currentTime >= this.A00) {
                this.A05.removeFirst();
            } else {
                return;
            }
        }
    }

    public final void A04(int i10) {
        this.A02 = i10;
    }

    public final void A05(int i10, int i11, long j10, int i12) {
        this.A00 = i10;
        this.A01 = i11;
        this.A03 = j10;
        A06 = i12;
    }

    public final void A06(JSONArray jSONArray) throws JSONException {
        for (int i10 = 0; i10 < idx; i10++) {
            if (jSONArray.get(i10) instanceof Integer) {
                this.A05.addLast((Integer) jSONArray.get(i10));
            } else {
                throw new JSONException(A01(4, 47, 16));
            }
        }
    }

    public final void A07(boolean z10) {
        if (z10) {
            this.A05.addLast(Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
        }
        A02();
    }

    public final boolean A08() {
        return ((long) this.A05.size()) >= this.A03;
    }

    public final boolean A09() {
        return (System.currentTimeMillis() / 1000) - ((long) this.A02) <= ((long) this.A01);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A01(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 1, 12));
        sb2.append(A01(55, 12, 58));
        String strA01 = A01(1, 1, 75);
        sb2.append(strA01);
        sb2.append(this.A04);
        String strA02 = A01(0, 1, 0);
        sb2.append(strA02);
        sb2.append(A01(101, 6, 43));
        sb2.append(strA01);
        sb2.append(this.A00);
        sb2.append(strA02);
        sb2.append(A01(ShapeTypes.VERTICAL_SCROLL, 11, 51));
        sb2.append(strA01);
        sb2.append(this.A01);
        sb2.append(strA02);
        sb2.append(A01(52, 3, 2));
        sb2.append(strA01);
        sb2.append(this.A03);
        sb2.append(strA02);
        sb2.append(A01(107, 20, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        sb2.append(strA01);
        sb2.append(this.A02);
        sb2.append(strA02);
        sb2.append(A01(67, 23, 50));
        sb2.append(strA01);
        sb2.append(A06);
        sb2.append(strA02);
        sb2.append(A01(90, 11, 109));
        sb2.append(A01(2, 2, 92));
        Iterator<Integer> it = this.A05.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A08[1].length() != 22) {
                throw new RuntimeException();
            }
            A08[7] = "ktnl640oaPGPfDqOI7";
            if (zHasNext) {
                sb2.append(it.next());
                if (it.hasNext()) {
                    sb2.append(strA02);
                }
            } else {
                sb2.append(A01(51, 1, 54));
                sb2.append(A01(ShapeTypes.FLOW_CHART_TERMINATOR, 1, 18));
                return sb2.toString();
            }
        }
    }
}
