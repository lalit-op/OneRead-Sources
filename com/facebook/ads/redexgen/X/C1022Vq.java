package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1022Vq implements InterfaceC0546Co {
    public static byte[] A02;
    public static String[] A03 = {"W3zpeZwD9Fi1kBaR", "uMdULlbYt84VxY86rM0TiEJbhaqKcXZ1", "Usin4k2UYlEJmIUoIPMyl4MixoDpG9ii", "hBZpg4XSGRsBFeFqV0aqL6EoVOREEldE", "UimonN4w5kzXtUMO8SJw69s6gFNeuD2Z", "uuKAqm4Yer5CcRyJ", "zRTcmdaM3Tn4RRVoPrSr5tVrwuK6PMWw", "taTU185R1PVUiY2ntZzDAqagtcVNoAEE"};
    public final int A00;
    public final List<Format> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C0543Ck A00(C0545Cn c0545Cn) {
        String strA01;
        int i10;
        if (A03(32)) {
            return new C0543Ck(this.A01);
        }
        C0655Hc c0655Hc = new C0655Hc(c0545Cn.A03);
        List<Format> arrayList = this.A01;
        while (c0655Hc.A04() > 0) {
            int iA0E = c0655Hc.A0E();
            int iA06 = c0655Hc.A06() + c0655Hc.A0E();
            if (iA0E == 134) {
                arrayList = new ArrayList<>();
                int iA0E2 = c0655Hc.A0E() & 31;
                for (int i11 = 0; i11 < iA0E2; i11++) {
                    String strA0S = c0655Hc.A0S(3);
                    int iA0E3 = c0655Hc.A0E();
                    if ((iA0E3 & 128) != 0) {
                        strA01 = A01(19, 19, 101);
                        i10 = iA0E3 & 63;
                    } else {
                        strA01 = A01(0, 19, 66);
                        i10 = 1;
                    }
                    arrayList.add(Format.A08(null, strA01, null, -1, 0, strA0S, i10, null));
                    c0655Hc.A0Z(2);
                }
            }
            c0655Hc.A0Y(iA06);
        }
        return new C0543Ck(arrayList);
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, Field.GREETINGLINE, 18, 20, 16, Field.BIDIOUTLINE, Field.FORMCHECKBOX, Field.SECTION, Field.TOA, Field.IMPORT, Field.ASK, Field.ASK, 58, Field.BARCODE, Field.AUTONUMLGL, Field.IMPORT, 34, Field.BARCODE, Field.SYMBOL, 56, 121, Field.AUTONUMLGL, Field.MACROBUTTON, Field.IMPORT, 123, 97, 102, 110};
    }

    static {
        A02();
    }

    public C1022Vq() {
        this(0);
    }

    public C1022Vq(int i10) {
        this(i10, Collections.emptyList());
    }

    public C1022Vq(int i10, List<Format> list) {
        this.A00 = i10;
        if (!A03(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.A00(null, A01(0, 19, 66), 0, null));
        }
        this.A01 = list;
    }

    private boolean A03(int i10) {
        return (this.A00 & i10) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0546Co
    public final SparseArray<InterfaceC0548Cq> A4N() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0546Co
    public final InterfaceC0548Cq A4S(int i10, C0545Cn c0545Cn) {
        if (i10 == 2) {
            return new C1015Vh(new Vn());
        }
        if (i10 == 3 || i10 == 4) {
            return new C1015Vh(new C1016Vi(c0545Cn.A01));
        }
        String[] strArr = A03;
        if (strArr[2].charAt(15) != strArr[6].charAt(15)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[5] = "TL6v0qMnHqmUaQQZ";
        strArr2[0] = "IE89AbLzdx0BMakH";
        if (i10 == 15) {
            if (A03(2)) {
                return null;
            }
            return new C1015Vh(new Vr(false, c0545Cn.A01));
        }
        if (i10 == 17) {
            boolean zA03 = A03(2);
            String[] strArr3 = A03;
            if (strArr3[2].charAt(15) != strArr3[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A03;
            strArr4[4] = "tl06ExzVOLl6J3Z38u8ReTh5ugUipxJi";
            strArr4[3] = "IvBaWal7DLbI52VVdF6IQtL5C2liERzj";
            if (zA03) {
                return null;
            }
            return new C1015Vh(new C1017Vj(c0545Cn.A01));
        }
        if (i10 == 21) {
            return new C1015Vh(new C1018Vk());
        }
        if (i10 == 27) {
            boolean zA04 = A03(4);
            String[] strArr5 = A03;
            if (strArr5[2].charAt(15) == strArr5[6].charAt(15)) {
                String[] strArr6 = A03;
                strArr6[4] = "sJk0cAFVF7ae3oKLvDzM4nnwAUecmkeL";
                strArr6[3] = "UpVExoenxBXELPfMIXM6arARQ5XbDmde";
                if (zA04) {
                    return null;
                }
            } else if (zA04) {
                return null;
            }
            return new C1015Vh(new Vm(A00(c0545Cn), A03(1), A03(8)));
        }
        if (i10 == 36) {
            return new C1015Vh(new C1019Vl(A00(c0545Cn)));
        }
        if (i10 != 89) {
            if (i10 != 138) {
                if (i10 != 129) {
                    if (i10 != 130) {
                        if (i10 == 134) {
                            boolean zA05 = A03(16);
                            String[] strArr7 = A03;
                            if (strArr7[4].charAt(2) != strArr7[3].charAt(2)) {
                                String[] strArr8 = A03;
                                strArr8[7] = "gZ9W35a8if0wBYwl14wyCBdNL5YYRzZs";
                                strArr8[1] = "c3HcoanD4hgKlYwrimr1mcCeCJ4aqmfb";
                                if (zA05) {
                                    return null;
                                }
                            } else if (zA05) {
                                return null;
                            }
                            return new C1012Ve(new C1011Vd());
                        }
                        if (i10 != 135) {
                            return null;
                        }
                    }
                }
                return new C1015Vh(new C1025Vu(c0545Cn.A01));
            }
            return new C1015Vh(new C1021Vp(c0545Cn.A01));
        }
        return new C1015Vh(new C1020Vo(c0545Cn.A02));
    }
}
