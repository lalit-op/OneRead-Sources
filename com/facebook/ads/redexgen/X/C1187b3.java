package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1187b3 {

    @Nullable
    public InterfaceC1190b6 A00;

    @Nullable
    public InterfaceC1188b4 A01;
    public C1175ar A02;
    public final InterfaceC1197bD A04;

    @Nullable
    public final InterfaceC1189b5 A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();

    @VisibleForTesting
    public final InterfaceC1188b4 A03 = new C0622Ft(this);

    public C1187b3(InterfaceC1197bD interfaceC1197bD, @Nullable InterfaceC1189b5 interfaceC1189b5) {
        this.A04 = interfaceC1197bD;
        this.A05 = interfaceC1189b5;
    }

    public static C1187b3 A01() {
        return new C1187b3(new C0626Fx(), null);
    }

    private void A03(AbstractC1191b7 abstractC1191b7, InterfaceC1195bB interfaceC1195bB, InterfaceC0621Fs interfaceC0621Fs) {
        this.A02 = C1175ar.A00(abstractC1191b7, interfaceC1195bB, interfaceC0621Fs);
        InterfaceC1190b6 interfaceC1190b6 = this.A00;
        if (interfaceC1190b6 != null) {
            this.A02.A03(interfaceC1190b6);
        }
        this.A02.A04(this.A03);
    }

    public final void A04(View view) {
        this.A02.A01(view);
    }

    public final void A05(View view, C1193b9 c1193b9) {
        this.A02.A02(view, c1193b9);
    }

    public final void A06(AbstractC1191b7 abstractC1191b7, View view) {
        C0625Fw c0625Fw = new C0625Fw(view, this.A04);
        final InterfaceC1189b5 interfaceC1189b5 = this.A05;
        A03(abstractC1191b7, c0625Fw, new InterfaceC0621Fs(interfaceC1189b5) { // from class: com.facebook.ads.redexgen.X.3m
            public static byte[] A09;
            public static String[] A0A = {"okBgSYhQGmV0QyU32992deBLR6XrdaZQ", "E", "ZDdZ5rthnspWTI3gzSJHBR7aYCyAxUsq", "EsXM2pc2I6J3hYC1V9OQRTCtALa8wmqB", "DKA0ex9266tXplnV6PUb8C0vdYHWYjG4", "tBgdKBpc94v7LWesC8aTGIaQqZdJYwjy", "iZindrm9v6DBRttH7DMzAa7", "d9237vu9oQoOcpvZwewcjFUDz74P7MIA"};
            public static final String A0B;
            public long A00;

            @Nullable
            public InterfaceC1190b6 A01;

            @Nullable
            public final InterfaceC1189b5 A02;
            public final Map<String, C1179av> A06 = new HashMap();
            public final C1180aw A04 = new C1180aw();
            public final C1180aw A03 = new C1180aw();
            public final List<Rect> A05 = new ArrayList(1);
            public final boolean A08 = false;
            public final boolean A07 = false;

            public static String A02(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 91);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A03() {
                A09 = new byte[]{41, 21, 20, 14, Field.ADDRESSBLOCK, 11, 20, 24, 10, 13, 18, 20, 19, 9, Field.ADDRESSBLOCK, 21, Field.NUMCHARS, 14, Field.ADDRESSBLOCK, 19, 18, 9, Field.ADDRESSBLOCK, 31, 24, 24, 19, Field.ADDRESSBLOCK, 16, 24, Field.NUMCHARS, 14, 8, 15, 24, 25, Field.ADDRESSBLOCK, 18, 15, Field.ADDRESSBLOCK, 20, 14, Field.ADDRESSBLOCK, Field.NUMCHARS, Field.ADDRESSBLOCK, 26, 15, 18, 8, 13, Field.ADDRESSBLOCK, 10, 21, 20, 30, 21, Field.ADDRESSBLOCK, 10, 20, 17, 17, Field.ADDRESSBLOCK, 19, 24, 11, 24, 15, Field.ADDRESSBLOCK, 15, 24, 9, 8, 15, 19, Field.ADDRESSBLOCK, Field.NUMCHARS, Field.ADDRESSBLOCK, 16, 24, Field.NUMCHARS, 14, 8, 15, 24, 16, 24, 19, 9, Field.ADDRESSBLOCK, 14, 20, 19, 30, 24, Field.ADDRESSBLOCK, 20, 9, Field.LISTNUM, 14, Field.ADDRESSBLOCK, 16, Field.NUMCHARS, 25, 24, Field.ADDRESSBLOCK, 8, 13, Field.ADDRESSBLOCK, 18, Field.NUMWORDS, Field.ADDRESSBLOCK, 14, 8, 31, 11, 20, 24, 10, 14, Field.ADDRESSBLOCK, 9, 21, Field.NUMCHARS, 9, Field.ADDRESSBLOCK, 30, 18, 8, 17, 25, Field.ADDRESSBLOCK, 31, 24, Field.ADDRESSBLOCK, 18, Field.NUMWORDS, Field.NUMWORDS, 14, 30, 15, 24, 24, 19, 118, 125, 111, Field.MERGESEQ, 123, 121, 118, Field.BARCODE, 36, 61, 61, 113, Field.FILLIN, 56, Field.AUTONUMOUT, Field.ASK, 113, 33, Field.QUOTE, Field.USERADDRESS, 33, Field.AUTONUMOUT, Field.QUOTE, Field.PAGEREF, Field.DATA, 113, Field.IMPORT, Field.USERADDRESS, Field.QUOTE, 113, Field.QUOTE, Field.AUTONUMOUT, 60, Field.USERADDRESS, Field.FILLIN, Field.AUTONUMOUT, Field.AUTONUMLGL, 113, 56, Field.PAGEREF, Field.AUTONUMOUT, 60, 113, 125, 97, 104, 122, Field.BIDIOUTLINE, 107, 126, 97, 124, 122};
            }

            static {
                A03();
                A0B = C03353m.class.getSimpleName();
            }

            {
                this.A02 = interfaceC1189b5;
            }

            public static Rect A00(@Nullable C1179av c1179av) {
                if (c1179av != null && c1179av.A02.top != Integer.MIN_VALUE && c1179av.A02.left != Integer.MIN_VALUE) {
                    Rect rect = c1179av.A02;
                    String[] strArr = A0A;
                    if (strArr[1].length() == strArr[6].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0A;
                    strArr2[1] = "p";
                    strArr2[6] = "Kr6mbDoiLKwWSgNyXDF2oJW";
                    if (rect.right != Integer.MIN_VALUE && c1179av.A02.bottom != Integer.MIN_VALUE) {
                        return c1179av.A02;
                    }
                }
                throw new IllegalStateException(A02(0, ShapeTypes.FLOW_CHART_CONNECTOR, 38));
            }

            private C1179av A01(C1193b9 c1193b9, Rect rect, Rect rect2) {
                C1179av c1179avA03 = this.A06.get(c1193b9.A04);
                if (this.A04.A06(c1193b9)) {
                    if (c1179avA03 != null) {
                        c1179avA03.A01 = EnumC1183az.A04;
                    } else {
                        c1179avA03 = C1179av.A03(this.A00);
                        this.A06.put(c1193b9.A04, c1179avA03);
                    }
                }
                c1179avA03.A02.set(rect2);
                c1179avA03.A03.add(new Rect(rect));
                return c1179avA03;
            }

            private void A04(C1180aw c1180aw) {
                for (C1193b9 c1193b9 : c1180aw.A01()) {
                    C1179av c1179av = this.A06.get(c1193b9.A04);
                    if (c1179av == null) {
                        if (this.A02 != null) {
                            String str = A02(ShapeTypes.FLOW_CHART_EXTRACT, 36, 10) + c1193b9.A04;
                            throw new NullPointerException(A02(ShapeTypes.CHART_STAR, 10, 85));
                        }
                    } else {
                        c1179av.A01 = EnumC1183az.A03;
                        c1179av.A03.clear();
                        c1193b9.A03(this);
                        if (this.A08) {
                            Map<String, C1179av> map = this.A06;
                            String[] strArr = A0A;
                            if (strArr[0].charAt(8) == strArr[2].charAt(8)) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A0A;
                            strArr2[0] = "dCpYPRypiVOHB4OlkAqBqk8EySqTLE1k";
                            strArr2[2] = "r3sjB169HJX8vOmMpko73ANLsggTEmi2";
                            map.remove(c1179av);
                        } else {
                            continue;
                        }
                    }
                }
            }

            private void A05(C1180aw c1180aw) {
                Iterator it = c1180aw.A00().iterator();
                while (it.hasNext()) {
                    ((C1193b9) it.next()).A03(this);
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0621Fs
            public final void A3K(C1193b9 c1193b9, Rect rect, Rect rect2) {
                A01(c1193b9, rect, rect2);
                C1193b9 c1193b10 = c1193b9.A01;
                C1193b9 parentViewpointData = C1193b9.A08;
                if (c1193b10 == parentViewpointData) {
                    return;
                }
                boolean zA06 = this.A03.A06(c1193b10);
                C1179av parentViewProperties = this.A06.get(c1193b10.A04);
                if (zA06) {
                    if (parentViewProperties == null) {
                        parentViewProperties = C1179av.A03(this.A00);
                        parentViewProperties.A02.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                        this.A06.put(c1193b10.A04, parentViewProperties);
                    } else {
                        parentViewProperties.A03.clear();
                        if (!this.A07 || c1193b10.A04()) {
                            parentViewProperties.A01 = EnumC1183az.A04;
                        }
                    }
                }
                parentViewProperties.A03.add(new Rect(rect));
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0621Fs
            public final void A3r(long j10, List<Rect> viewportRects) {
                this.A00 = j10;
                this.A05.clear();
                Iterator<Rect> it = viewportRects.iterator();
                while (it.hasNext()) {
                    this.A05.add(new Rect(it.next()));
                }
                Iterator it2 = this.A04.A01().iterator();
                while (it2.hasNext()) {
                    this.A06.remove(((C1193b9) it2.next()).A04);
                }
                Iterator it3 = this.A03.A01().iterator();
                while (it3.hasNext()) {
                    this.A06.remove(((C1193b9) it3.next()).A04);
                }
                Iterator<C1179av> it4 = this.A06.values().iterator();
                while (it4.hasNext()) {
                    it4.next().A03.clear();
                }
                this.A04.A04();
                this.A03.A04();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0621Fs
            public final void A5H() {
                A05(this.A04);
                A04(this.A04);
                A05(this.A03);
                A04(this.A03);
                if (this.A01 != null) {
                    new C1178au(toString(), this, this.A05, this.A04.A00(), this.A03.A00());
                    throw new NullPointerException(A02(ShapeTypes.FLOW_CHART_CONNECTOR, 7, 67));
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1182ay
            public final void A6q(C1193b9 c1193b9, Rect rect) {
                rect.setEmpty();
                Iterator it = this.A06.get(c1193b9.A04).A03.iterator();
                while (it.hasNext()) {
                    rect.union((Rect) it.next());
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1182ay
            public final EnumC1183az A81(C1193b9 c1193b9) {
                return this.A06.get(c1193b9.A04).A01;
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1182ay
            public final void A83(Rect rect) {
                rect.setEmpty();
                Iterator<Rect> it = this.A05.iterator();
                while (it.hasNext()) {
                    rect.union(it.next());
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1182ay
            public final float A84(C1193b9 c1193b9) {
                C1179av c1179av = this.A06.get(c1193b9.A04);
                if (c1179av != null) {
                    Rect rectA00 = A00(c1179av);
                    int iHeight = rectA00.height() * rectA00.width();
                    int totalVisibleArea = 0;
                    for (Rect rect : c1179av.A03) {
                        totalVisibleArea += rect.height() * rect.width();
                    }
                    return totalVisibleArea / iHeight;
                }
                return 0.0f;
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0621Fs
            public final void AFB(@Nullable InterfaceC1190b6 interfaceC1190b6) {
                this.A01 = interfaceC1190b6;
            }
        });
    }
}
