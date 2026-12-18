package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1089Yg implements C4H {
    public static byte[] A08;
    public static String[] A09 = {"X1JWoRd1RTsi5LXg3YfkE890Z0SkAp6s", "8cHG76lMVFwKxBGRg2kgut24eHhxfbd", "G9TzZa55JFGh4eGgvGtqHGY1m3qrW6LM", "T7A4lgHZzGr7V1uQcw7LfDSO4lerGRH7", "wT7nveBXif1G6UL4LkiEJi9kfhK", "XR1Jqmc9zxsTs7lfyBsyi3NvUHLKhP3K", "pVA6ZWYUVwE4UScIoRBBosOqE3FsfWwK", "nWmw"};
    public int A00;
    public InterfaceC03092k<C03433u> A01;
    public final InterfaceC03423t A02;
    public final C4I A03;
    public final Runnable A04;
    public final ArrayList<C03433u> A05;
    public final ArrayList<C03433u> A06;
    public final boolean A07;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-100, -75, -78, -75, -74, -66, -75, 103, -68, -73, -85, -88, -69, -84, 103, -74, -73, 103, -69, -64, -73, -84, 103, -83, -74, -71, 103, -44, -45, -47, -34, -123, -41, -54, -46, -44, -37, -54, -123, -58, -45, -55, -123, -38, -43, -55, -58, -39, -54, -123, -44, -43, -40, -123, -56, -58, -45, -123, -57, -54, -123, -55, -50, -40, -43, -58, -39, -56, -51, -54, -55, -123, -50, -45, -123, -53, -50, -41, -40, -39, -123, -43, -58, -40, -40, -24, -23, -103, -20, -31, -24, -18, -27, -35, -103, -37, -34, -103, -21, -34, -26, -24, -17, -34, -103, -24, -21, -103, -18, -23, -35, -38, -19, -34, -89, 30, 19, 26, 32, 23, 15, -53, 25, 26, 31, -53, 15, 20, 30, Field.NUMWORDS, 12, 31, 14, 19, -53, 12, 15, 15, -53, 26, 29, -53, 24, 26, 33, 16, -53, 17, 26, 29, -53, Field.NUMWORDS, 29, 16, -53, 23, 12, 36, 26, 32, 31};
    }

    static {
        A03();
    }

    public C1089Yg(InterfaceC03423t interfaceC03423t) {
        this(interfaceC03423t, false);
    }

    public C1089Yg(InterfaceC03423t interfaceC03423t, boolean z10) {
        this.A01 = new C1102Yw(30);
        this.A05 = new ArrayList<>();
        this.A06 = new ArrayList<>();
        this.A00 = 0;
        this.A02 = interfaceC03423t;
        this.A07 = z10;
        this.A03 = new C4I(this);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    private int A00(int i10, int i11) {
        int i12;
        int count;
        int count2 = this.A06.size();
        for (int i13 = count2 - 1; i13 >= 0; i13--) {
            C03433u c03433u = this.A06.get(i13);
            int count3 = c03433u.A00;
            if (count3 == 8) {
                int i14 = c03433u.A02;
                int count4 = c03433u.A01;
                if (i14 < count4) {
                    i12 = c03433u.A02;
                    count = c03433u.A01;
                } else {
                    i12 = c03433u.A01;
                    count = c03433u.A02;
                }
                if (i10 >= i12 && i10 <= count) {
                    int count5 = c03433u.A02;
                    if (i12 == count5) {
                        if (i11 == 1) {
                            int count6 = c03433u.A01;
                            c03433u.A01 = count6 + 1;
                        } else if (i11 == 2) {
                            int count7 = c03433u.A01;
                            c03433u.A01 = count7 - 1;
                        }
                        i10++;
                    } else {
                        if (i11 == 1) {
                            int count8 = c03433u.A02;
                            c03433u.A02 = count8 + 1;
                        } else if (i11 == 2) {
                            int count9 = c03433u.A02;
                            c03433u.A02 = count9 - 1;
                        }
                        i10--;
                    }
                } else {
                    int count10 = c03433u.A02;
                    if (i10 < count10) {
                        if (i11 == 1) {
                            int count11 = c03433u.A02;
                            c03433u.A02 = count11 + 1;
                            int count12 = c03433u.A01;
                            c03433u.A01 = count12 + 1;
                        } else if (i11 == 2) {
                            int count13 = c03433u.A02;
                            c03433u.A02 = count13 - 1;
                            int count14 = c03433u.A01;
                            c03433u.A01 = count14 - 1;
                        }
                    }
                }
            } else {
                int count15 = c03433u.A02;
                if (count15 <= i10) {
                    int count16 = c03433u.A00;
                    if (count16 == 1) {
                        int i15 = c03433u.A01;
                        int i16 = A09[7].length();
                        if (i16 != 4) {
                            throw new RuntimeException();
                        }
                        A09[7] = "N0sU";
                        i10 -= i15;
                    } else {
                        int count17 = c03433u.A00;
                        if (count17 == 2) {
                            int count18 = c03433u.A01;
                            i10 += count18;
                        }
                    }
                } else if (i11 == 1) {
                    int count19 = c03433u.A02;
                    c03433u.A02 = count19 + 1;
                } else if (i11 == 2) {
                    int count20 = c03433u.A02;
                    c03433u.A02 = count20 - 1;
                }
            }
        }
        for (int size = this.A06.size() - 1; size >= 0; size--) {
            C03433u c03433u2 = this.A06.get(size);
            int count21 = c03433u2.A00;
            if (count21 == 8) {
                int i17 = c03433u2.A01;
                int count22 = c03433u2.A02;
                if (i17 != count22) {
                    int count23 = c03433u2.A01;
                    if (count23 < 0) {
                        this.A06.remove(size);
                        ADz(c03433u2);
                    }
                } else {
                    this.A06.remove(size);
                    ADz(c03433u2);
                }
            } else {
                int count24 = c03433u2.A01;
                if (count24 <= 0) {
                    this.A06.remove(size);
                    ADz(c03433u2);
                }
            }
        }
        return i10;
    }

    private final int A01(int i10, int i11) {
        int size = this.A06.size();
        while (i11 < size) {
            C03433u c03433u = this.A06.get(i11);
            int i12 = c03433u.A00;
            if (i12 == 8) {
                int count = c03433u.A02;
                if (count == i10) {
                    i10 = c03433u.A01;
                } else {
                    int count2 = c03433u.A02;
                    if (count2 < i10) {
                        i10--;
                    }
                    int count3 = c03433u.A01;
                    if (count3 <= i10) {
                        i10++;
                    }
                }
            } else {
                int count4 = c03433u.A02;
                if (count4 <= i10) {
                    int i13 = c03433u.A00;
                    if (i13 == 2) {
                        int i14 = c03433u.A02;
                        int count5 = c03433u.A01;
                        if (i10 < i14 + count5) {
                            return -1;
                        }
                        int count6 = c03433u.A01;
                        i10 -= count6;
                    } else {
                        int i15 = c03433u.A00;
                        String[] strArr = A09;
                        String str = strArr[6];
                        String str2 = strArr[5];
                        int i16 = str.charAt(31);
                        int count7 = str2.charAt(31);
                        if (i16 != count7) {
                            throw new RuntimeException();
                        }
                        A09[1] = "6d2Cvy1MfGwOem3AHh21iiz4RwVuOhP";
                        if (i15 == 1) {
                            int count8 = c03433u.A01;
                            i10 += count8;
                        }
                    }
                } else {
                    continue;
                }
            }
            i11++;
        }
        return i10;
    }

    private void A04(C03433u c03433u) {
        A09(c03433u);
    }

    private void A05(C03433u c03433u) {
        A09(c03433u);
    }

    private void A06(C03433u c03433u) {
        int i10 = c03433u.A02;
        int i11 = 0;
        int i12 = c03433u.A02;
        int tmpStart = c03433u.A01;
        int i13 = i12 + tmpStart;
        byte b10 = -1;
        int i14 = c03433u.A02;
        while (i14 < i13) {
            int tmpEnd = 0;
            if (this.A02.A5S(i14) != null || A0C(i14)) {
                if (b10 == 0) {
                    A08(A9z(2, i10, i11, null));
                    tmpEnd = 1;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    A09(A9z(2, i10, i11, null));
                    tmpEnd = 1;
                }
                b10 = 0;
            }
            if (tmpEnd != 0) {
                i14 -= i11;
                i13 -= i11;
                i11 = 1;
            } else {
                i11++;
            }
            i14++;
        }
        int tmpStart2 = c03433u.A01;
        if (i11 != tmpStart2) {
            ADz(c03433u);
            c03433u = A9z(2, i10, i11, null);
        }
        if (b10 == 0) {
            A08(c03433u);
        } else {
            A09(c03433u);
        }
    }

    private void A07(C03433u c03433u) {
        int i10 = c03433u.A02;
        int i11 = 0;
        int i12 = c03433u.A02;
        int tmpStart = c03433u.A01;
        int position = i12 + tmpStart;
        byte b10 = -1;
        int type = c03433u.A02;
        while (true) {
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int tmpCount = str.charAt(31);
            int tmpStart2 = str2.charAt(31);
            if (tmpCount != tmpStart2) {
                throw new RuntimeException();
            }
            A09[0] = "QVMb2fRXyzWHiAZPpRD1aZXDVthvAAWC";
            if (type < position) {
                if (this.A02.A5S(type) != null || A0C(type)) {
                    if (b10 == 0) {
                        A08(A9z(4, i10, i11, c03433u.A03));
                        i11 = 0;
                        i10 = type;
                    }
                    b10 = 1;
                } else {
                    if (b10 == 1) {
                        A09(A9z(4, i10, i11, c03433u.A03));
                        i11 = 0;
                        i10 = type;
                    }
                    b10 = 0;
                }
                i11++;
                type++;
            } else {
                int tmpStart3 = c03433u.A01;
                if (i11 != tmpStart3) {
                    Object obj = c03433u.A03;
                    ADz(c03433u);
                    c03433u = A9z(4, i10, i11, obj);
                }
                if (b10 == 0) {
                    A08(c03433u);
                    return;
                } else {
                    A09(c03433u);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    private void A08(C03433u c03433u) {
        int i10;
        int tmpCnt;
        int updatedPos;
        int tmpStart;
        if (c03433u.A00 != 1) {
            int i11 = c03433u.A00;
            if (A09[4].length() == 28) {
                throw new RuntimeException();
            }
            A09[7] = "fuh7";
            if (i11 != 8) {
                int iA00 = A00(c03433u.A02, c03433u.A00);
                int pos = 1;
                int positionMultiplier = c03433u.A02;
                int tmpStart2 = c03433u.A00;
                if (tmpStart2 == 2) {
                    i10 = 0;
                } else if (tmpStart2 == 4) {
                    i10 = 1;
                } else {
                    throw new IllegalArgumentException(A02(85, 30, 55) + c03433u);
                }
                int offsetPositionForPartial = 1;
                while (true) {
                    int i12 = c03433u.A01;
                    if (A09[1].length() != 31) {
                        if (offsetPositionForPartial >= i12) {
                            break;
                        }
                        tmpCnt = A00(c03433u.A02 + (i10 * offsetPositionForPartial), c03433u.A00);
                        updatedPos = 0;
                        tmpStart = c03433u.A00;
                        if (tmpStart != 2) {
                            updatedPos = tmpCnt == iA00 ? 1 : 0;
                        } else if (tmpStart == 4) {
                            updatedPos = tmpCnt == iA00 + 1 ? 1 : 0;
                        }
                        if (updatedPos != 0) {
                            pos++;
                        } else {
                            C03433u c03433uA9z = A9z(c03433u.A00, iA00, pos, c03433u.A03);
                            A0A(c03433uA9z, positionMultiplier);
                            ADz(c03433uA9z);
                            if (c03433u.A00 == 4) {
                                positionMultiplier += pos;
                            }
                            iA00 = tmpCnt;
                            if (A09[0].charAt(28) != 'A') {
                                pos = 1;
                            } else {
                                String[] strArr = A09;
                                strArr[3] = "EcOQEIn9Q5XvTjS6SUXoeHtz7oIrLcgt";
                                strArr[2] = "qdxRTeDYAvuRxJ3EQmMRRmoNV8wrEDZm";
                                pos = 1;
                            }
                        }
                        offsetPositionForPartial++;
                    } else {
                        A09[4] = "Sd1L0VSyo86shE8ew7ry1Omr";
                        if (offsetPositionForPartial >= i12) {
                            break;
                        }
                        tmpCnt = A00(c03433u.A02 + (i10 * offsetPositionForPartial), c03433u.A00);
                        updatedPos = 0;
                        tmpStart = c03433u.A00;
                        if (tmpStart != 2) {
                            updatedPos = tmpCnt == iA00 ? 1 : 0;
                        } else if (tmpStart == 4) {
                            updatedPos = tmpCnt == iA00 + 1 ? 1 : 0;
                        }
                        if (updatedPos != 0) {
                            pos++;
                        } else {
                            C03433u c03433uA9z2 = A9z(c03433u.A00, iA00, pos, c03433u.A03);
                            A0A(c03433uA9z2, positionMultiplier);
                            ADz(c03433uA9z2);
                            if (c03433u.A00 == 4) {
                                positionMultiplier += pos;
                            }
                            iA00 = tmpCnt;
                            if (A09[0].charAt(28) != 'A') {
                                pos = 1;
                            } else {
                                String[] strArr2 = A09;
                                strArr2[3] = "EcOQEIn9Q5XvTjS6SUXoeHtz7oIrLcgt";
                                strArr2[2] = "qdxRTeDYAvuRxJ3EQmMRRmoNV8wrEDZm";
                                pos = 1;
                            }
                        }
                        offsetPositionForPartial++;
                    }
                }
                Object payload = c03433u.A03;
                ADz(c03433u);
                if (pos > 0) {
                    C03433u c03433uA9z3 = A9z(c03433u.A00, iA00, pos, payload);
                    A0A(c03433uA9z3, positionMultiplier);
                    ADz(c03433uA9z3);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(A02(ShapeTypes.ACCENT_BORDER_CALLOUT_2, 46, 105));
    }

    private void A09(C03433u c03433u) {
        this.A06.add(c03433u);
        int i10 = c03433u.A00;
        if (i10 == 1) {
            this.A02.AA0(c03433u.A02, c03433u.A01);
            return;
        }
        if (i10 == 2) {
            this.A02.AA3(c03433u.A02, c03433u.A01);
            return;
        }
        if (i10 == 4) {
            this.A02.A9g(c03433u.A02, c03433u.A01, c03433u.A03);
        } else {
            if (i10 == 8) {
                this.A02.AA1(c03433u.A02, c03433u.A01);
                return;
            }
            throw new IllegalArgumentException(A02(0, 27, 5) + c03433u);
        }
    }

    private final void A0A(C03433u c03433u, int i10) {
        this.A02.AAi(c03433u);
        int i11 = c03433u.A00;
        if (i11 == 2) {
            this.A02.AA2(i10, c03433u.A01);
        } else {
            if (i11 == 4) {
                this.A02.A9g(i10, c03433u.A01, c03433u.A03);
                return;
            }
            throw new IllegalArgumentException(A02(27, 58, 35));
        }
    }

    private final void A0B(List<C03433u> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ADz(list.get(i10));
        }
        list.clear();
    }

    private boolean A0C(int i10) {
        int size = this.A06.size();
        for (int pos = 0; pos < size; pos++) {
            C03433u c03433u = this.A06.get(pos);
            int i11 = c03433u.A00;
            if (i11 == 8) {
                int i12 = c03433u.A01;
                int count = pos + 1;
                if (A01(i12, count) == i10) {
                    return true;
                }
            } else {
                int i13 = c03433u.A00;
                int i14 = A09[4].length();
                if (i14 == 28) {
                    throw new RuntimeException();
                }
                A09[7] = "h3FT";
                if (i13 == 1) {
                    int i15 = c03433u.A02;
                    int count2 = c03433u.A01;
                    int i16 = i15 + count2;
                    for (int i17 = c03433u.A02; i17 < i16; i17++) {
                        int count3 = pos + 1;
                        if (A01(i17, count3) == i10) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final int A0D(int i10) {
        return A01(i10, 0);
    }

    public final int A0E(int i10) {
        int size = this.A05.size();
        for (int i11 = 0; i11 < size; i11++) {
            C03433u c03433u = this.A05.get(i11);
            int i12 = c03433u.A00;
            if (i12 == 1) {
                int size2 = c03433u.A02;
                if (size2 <= i10) {
                    int size3 = c03433u.A01;
                    i10 += size3;
                }
            } else if (i12 == 2) {
                int size4 = c03433u.A02;
                if (size4 <= i10) {
                    int i13 = c03433u.A02;
                    int size5 = c03433u.A01;
                    if (i13 + size5 > i10) {
                        return -1;
                    }
                    int size6 = c03433u.A01;
                    i10 -= size6;
                } else {
                    continue;
                }
            } else if (i12 == 8) {
                int size7 = c03433u.A02;
                if (size7 == i10) {
                    i10 = c03433u.A01;
                } else {
                    int size8 = c03433u.A02;
                    if (size8 < i10) {
                        i10--;
                    }
                    int size9 = c03433u.A01;
                    if (size9 <= i10) {
                        i10++;
                    }
                }
            }
        }
        return i10;
    }

    public final void A0F() {
        int size = this.A06.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.A02.AAk(this.A06.get(i10));
        }
        A0B(this.A06);
        this.A00 = 0;
    }

    public final void A0G() {
        A0F();
        int size = this.A05.size();
        for (int i10 = 0; i10 < size; i10++) {
            C03433u c03433u = this.A05.get(i10);
            int i11 = c03433u.A00;
            if (i11 == 1) {
                this.A02.AAk(c03433u);
                InterfaceC03423t interfaceC03423t = this.A02;
                int i12 = c03433u.A02;
                int count = c03433u.A01;
                interfaceC03423t.AA0(i12, count);
            } else if (i11 == 2) {
                this.A02.AAk(c03433u);
                InterfaceC03423t interfaceC03423t2 = this.A02;
                int i13 = c03433u.A02;
                int i14 = c03433u.A01;
                if (A09[0].charAt(28) != 65) {
                    A09[0] = "CM7MK7KhSxDopOj0YrHNMoPSB3hYAvlM";
                    interfaceC03423t2.AA2(i13, i14);
                } else {
                    A09[0] = "0a4GBd0juwjU6ZOPGBL8pgIRsQZTAwEC";
                    interfaceC03423t2.AA2(i13, i14);
                }
            } else if (i11 == 4) {
                this.A02.AAk(c03433u);
                InterfaceC03423t interfaceC03423t3 = this.A02;
                int i15 = c03433u.A02;
                int i16 = c03433u.A01;
                if (A09[0].charAt(28) != 65) {
                    throw new RuntimeException();
                }
                A09[1] = "6Qpi3zwbHCTXm3nhA4JhLro11ECL3LU";
                interfaceC03423t3.A9g(i15, i16, c03433u.A03);
            } else if (i11 == 8) {
                this.A02.AAk(c03433u);
                InterfaceC03423t interfaceC03423t4 = this.A02;
                int i17 = c03433u.A02;
                int count2 = c03433u.A01;
                interfaceC03423t4.AA1(i17, count2);
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        A0B(this.A05);
        this.A00 = 0;
    }

    public final void A0H() {
        this.A03.A05(this.A05);
        int size = this.A05.size();
        for (int i10 = 0; i10 < size; i10++) {
            C03433u c03433u = this.A05.get(i10);
            int i11 = c03433u.A00;
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int i12 = str.charAt(31);
            int count = str2.charAt(31);
            if (i12 != count) {
                throw new RuntimeException();
            }
            A09[1] = "1BDdKJQJlsgxETOK14Gjs1hC7fjbuKK";
            if (i11 == 1) {
                A04(c03433u);
            } else if (i11 == 2) {
                A06(c03433u);
            } else if (i11 == 4) {
                A07(c03433u);
            } else if (i11 == 8) {
                A05(c03433u);
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.A05.clear();
    }

    public final void A0I() {
        A0B(this.A05);
        A0B(this.A06);
        this.A00 = 0;
    }

    public final boolean A0J() {
        return this.A05.size() > 0;
    }

    public final boolean A0K() {
        return (this.A06.isEmpty() || this.A05.isEmpty()) ? false : true;
    }

    public final boolean A0L(int i10) {
        return (this.A00 & i10) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.C4H
    public final C03433u A9z(int i10, int i11, int i12, Object obj) {
        C03433u op = this.A01.A2P();
        if (op == null) {
            return new C03433u(i10, i11, i12, obj);
        }
        op.A00 = i10;
        op.A02 = i11;
        op.A01 = i12;
        op.A03 = obj;
        return op;
    }

    @Override // com.facebook.ads.redexgen.X.C4H
    public final void ADz(C03433u c03433u) {
        if (!this.A07) {
            c03433u.A03 = null;
            this.A01.AE7(c03433u);
        }
    }
}
