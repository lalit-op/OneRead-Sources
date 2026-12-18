package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0613Fk {
    public static byte[] A07;
    public static String[] A08 = {"qcU5l5rVDanZ0IBZnB67EILhI18GgdFe", "32XpuNghlFeF4zyqPL948gmCUNCGk", "bftD5DkqR73p2Uf2yBhEF5T9UOvyv9s", "0", "qryxRa4yOsFNWhLtu25s3YxhDLRy", "", "tLr9RBWs5E21", "UeFN6nMF8sjHvHxScJIKm37Ehl9oCVg2"};
    public static final byte[] A09;
    public static final byte[] A0A;
    public static final byte[] A0B;
    public Bitmap A00;
    public final Canvas A01;
    public final Paint A02 = new Paint();
    public final Paint A03;
    public final C0605Fc A04;
    public final C0606Fd A05;
    public final C0612Fj A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0605Fc A04(C0654Hb c0654Hb, int i10) {
        int[] iArr;
        int iA04;
        int iA05;
        int iA06;
        int iA07;
        int i11 = 8;
        int iA08 = c0654Hb.A04(8);
        c0654Hb.A08(8);
        int i12 = i10 - 2;
        int[] iArrA0F = A0F();
        int[] iArrA0G = A0G();
        int[] iArrA0H = A0H();
        while (i12 > 0) {
            int iA09 = c0654Hb.A04(i11);
            int iA010 = c0654Hb.A04(i11);
            int i13 = i12 - 2;
            if ((iA010 & 128) != 0) {
                iArr = iArrA0F;
            } else {
                iArr = (iA010 & 64) != 0 ? iArrA0G : iArrA0H;
            }
            if ((iA010 & 1) != 0) {
                iA04 = c0654Hb.A04(i11);
                iA05 = c0654Hb.A04(i11);
                iA06 = c0654Hb.A04(i11);
                iA07 = c0654Hb.A04(i11);
                i12 = i13 - 4;
            } else {
                iA04 = c0654Hb.A04(6) << 2;
                iA05 = c0654Hb.A04(4) << 4;
                iA06 = c0654Hb.A04(4) << 4;
                iA07 = c0654Hb.A04(2) << 6;
                i12 = i13 - 2;
            }
            if (iA04 == 0) {
                iA05 = 0;
                iA06 = 0;
                iA07 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            }
            iArr[iA09] = A00((byte) (255 - (iA07 & FunctionEval.FunctionID.EXTERNAL_FUNC)), C0671Hs.A06((int) (((double) iA04) + (((double) (iA05 - 128)) * 1.402d)), 0, FunctionEval.FunctionID.EXTERNAL_FUNC), C0671Hs.A06((int) ((((double) iA04) - (((double) (iA06 - 128)) * 0.34414d)) - (((double) (iA05 - 128)) * 0.71414d)), 0, FunctionEval.FunctionID.EXTERNAL_FUNC), C0671Hs.A06((int) (((double) iA04) + (((double) (iA06 - 128)) * 1.772d)), 0, FunctionEval.FunctionID.EXTERNAL_FUNC));
            i11 = 8;
        }
        return new C0605Fc(iA08, iArrA0F, iArrA0G, iArrA0H);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0606Fd A05(C0654Hb c0654Hb) {
        int iA04;
        int iA05;
        int iA06;
        int iA07;
        c0654Hb.A08(4);
        boolean zA0F = c0654Hb.A0F();
        c0654Hb.A08(3);
        int iA08 = c0654Hb.A04(16);
        int iA09 = c0654Hb.A04(16);
        if (zA0F) {
            iA04 = c0654Hb.A04(16);
            iA06 = c0654Hb.A04(16);
            iA05 = c0654Hb.A04(16);
            iA07 = c0654Hb.A04(16);
        } else {
            iA04 = 0;
            iA05 = 0;
            iA06 = iA08;
            iA07 = iA09;
        }
        return new C0606Fd(iA08, iA09, iA04, iA06, iA05, iA07);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0610Fh A08(C0654Hb c0654Hb, int i10) {
        int i11 = 8;
        int iA04 = c0654Hb.A04(8);
        c0654Hb.A08(4);
        boolean zA0F = c0654Hb.A0F();
        c0654Hb.A08(3);
        int iA05 = c0654Hb.A04(16);
        int iA06 = c0654Hb.A04(16);
        int iA07 = c0654Hb.A04(3);
        int iA08 = c0654Hb.A04(3);
        c0654Hb.A08(2);
        int iA09 = c0654Hb.A04(8);
        int iA010 = c0654Hb.A04(8);
        int iA011 = c0654Hb.A04(4);
        int iA012 = c0654Hb.A04(2);
        c0654Hb.A08(2);
        int i12 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i12 > 0) {
            int iA013 = c0654Hb.A04(16);
            int iA014 = c0654Hb.A04(2);
            int iA015 = c0654Hb.A04(2);
            int iA016 = c0654Hb.A04(12);
            c0654Hb.A08(4);
            int iA017 = c0654Hb.A04(12);
            i12 -= 6;
            int iA018 = 0;
            int iA019 = 0;
            if (iA014 == 1 || iA014 == 2) {
                iA018 = c0654Hb.A04(i11);
                iA019 = c0654Hb.A04(i11);
                i12 -= 2;
            }
            sparseArray.put(iA013, new C0611Fi(iA014, iA015, iA016, iA017, iA018, iA019));
            i11 = 8;
        }
        return new C0610Fh(iA04, zA0F, iA05, iA06, iA07, iA08, iA09, iA010, iA011, iA012, sparseArray);
    }

    public static String A09(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{18, Field.IMPORT, 34, Field.IMPORT, 118, 48, Field.BARCODE, Field.MACROBUTTON, 58, Field.GOTOBUTTON, 118, 58, Field.MACROBUTTON, 56, Field.EQ, 34, Field.USERADDRESS, 118, Field.MACROBUTTON, Field.DDEAUTO, Field.AUTONUMLGL, Field.MACROBUTTON, Field.MACROBUTTON, Field.GOTOBUTTON, Field.PAGEREF, 118, 58, Field.BARCODE, 59, Field.BARCODE, 34, 106, Field.HYPERLINK, 76, 126, Field.AUTOTEXT, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, Field.MERGESEQ, Field.BIDIOUTLINE};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final List<FQ> A0I(byte[] bArr, int i10) {
        C0654Hb c0654Hb = new C0654Hb(bArr, i10);
        while (c0654Hb.A01() >= 48 && c0654Hb.A04(8) == 15) {
            A0C(c0654Hb, this.A06);
        }
        if (this.A06.A01 == null) {
            return Collections.emptyList();
        }
        C0606Fd c0606Fd = this.A06.A00 != null ? this.A06.A00 : this.A05;
        if (this.A00 == null || c0606Fd.A05 + 1 != this.A00.getWidth() || c0606Fd.A00 + 1 != this.A00.getHeight()) {
            this.A00 = Bitmap.createBitmap(c0606Fd.A05 + 1, c0606Fd.A00 + 1, Bitmap.Config.ARGB_8888);
            this.A01.setBitmap(this.A00);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C0609Fg> sparseArray = this.A06.A01.A03;
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            C0609Fg c0609FgValueAt = sparseArray.valueAt(i11);
            C0610Fh c0610Fh = this.A06.A08.get(sparseArray.keyAt(i11));
            int i12 = c0609FgValueAt.A00 + c0606Fd.A02;
            int i13 = c0609FgValueAt.A01 + c0606Fd.A04;
            this.A01.clipRect(i12, i13, Math.min(c0610Fh.A08 + i12, c0606Fd.A01), Math.min(c0610Fh.A02 + i13, c0606Fd.A03), Region.Op.REPLACE);
            C0605Fc c0605Fc = this.A06.A06.get(c0610Fh.A00);
            if (c0605Fc == null && (c0605Fc = this.A06.A04.get(c0610Fh.A00)) == null) {
                c0605Fc = this.A04;
            }
            SparseArray<C0611Fi> sparseArray2 = c0610Fh.A09;
            for (int i14 = 0; i14 < sparseArray2.size(); i14++) {
                int iKeyAt = sparseArray2.keyAt(i14);
                C0611Fi c0611FiValueAt = sparseArray2.valueAt(i14);
                C0607Fe c0607Fe = this.A06.A07.get(iKeyAt);
                String[] strArr = A08;
                if (strArr[0].charAt(24) == strArr[7].charAt(24)) {
                    throw new RuntimeException();
                }
                A08[1] = "0wDldquZfVkccfOmGfzJ1HL0d6oT0";
                if (c0607Fe == null) {
                    c0607Fe = this.A06.A05.get(iKeyAt);
                }
                if (c0607Fe != null) {
                    A0B(c0607Fe, c0605Fc, c0610Fh.A01, i12 + c0611FiValueAt.A02, i13 + c0611FiValueAt.A05, c0607Fe.A01 ? null : this.A02, this.A01);
                }
            }
            if (c0610Fh.A0A) {
                this.A03.setColor(c0610Fh.A01 == 3 ? c0605Fc.A03[c0610Fh.A07] : c0610Fh.A01 == 2 ? c0605Fc.A02[c0610Fh.A06] : c0605Fc.A01[c0610Fh.A05]);
                this.A01.drawRect(i12, i13, c0610Fh.A08 + i12, c0610Fh.A02 + i13, this.A03);
            }
            arrayList.add(new FQ(Bitmap.createBitmap(this.A00, i12, i13, c0610Fh.A08, c0610Fh.A02), i12 / c0606Fd.A05, 0, i13 / c0606Fd.A00, 0, c0610Fh.A08 / c0606Fd.A05, c0610Fh.A02 / c0606Fd.A00));
            this.A01.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    static {
        A0A();
        A09 = new byte[]{0, 7, 8, 15};
        A0A = new byte[]{0, 119, -120, -1};
        A0B = new byte[]{0, 17, 34, Field.MACROBUTTON, Field.INCLUDETEXT, Field.DOCPROPERTY, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public C0613Fk(int i10, int i11) {
        this.A02.setStyle(Paint.Style.FILL_AND_STROKE);
        this.A02.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.A02.setPathEffect(null);
        this.A03 = new Paint();
        this.A03.setStyle(Paint.Style.FILL);
        this.A03.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.A03.setPathEffect(null);
        this.A01 = new Canvas();
        this.A05 = new C0606Fd(719, 575, 0, 719, 0, 575);
        this.A04 = new C0605Fc(0, A0F(), A0G(), A0H());
        this.A06 = new C0612Fj(i10, i11);
    }

    public static int A00(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    public static int A01(C0654Hb c0654Hb, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12 = i10;
        boolean z10 = false;
        do {
            int clutIndex = 0;
            int iA04 = c0654Hb.A04(2);
            if (iA04 != 0) {
                clutIndex = 1;
                if (A08[1].length() != 29) {
                    throw new RuntimeException();
                }
                A08[6] = "cKDkKJCaTP5Z";
            } else if (c0654Hb.A0F()) {
                clutIndex = c0654Hb.A04(3) + 3;
                iA04 = c0654Hb.A04(2);
                if (A08[1].length() == 29) {
                    A08[1] = "Xe5wyvwrL1rxQiCfD8ENREY9AaRUH";
                }
            } else if (c0654Hb.A0F()) {
                clutIndex = 1;
                iA04 = 0;
            } else {
                int iA05 = c0654Hb.A04(2);
                if (iA05 == 0) {
                    z10 = true;
                    iA04 = 0;
                } else if (iA05 != 1) {
                    if (iA05 == 2) {
                        clutIndex = c0654Hb.A04(4) + 12;
                        iA04 = c0654Hb.A04(2);
                    } else if (iA05 != 3) {
                        iA04 = 0;
                    } else {
                        clutIndex = c0654Hb.A04(8) + 29;
                        iA04 = c0654Hb.A04(2);
                    }
                } else {
                    clutIndex = 2;
                    iA04 = 0;
                }
            }
            if (clutIndex != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                paint.setColor(iArr[iA04]);
                canvas.drawRect(i12, i11, i12 + clutIndex, i11 + 1, paint);
            }
            i12 += clutIndex;
        } while (!z10);
        return i12;
    }

    public static int A02(C0654Hb c0654Hb, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12 = i10;
        boolean z10 = false;
        do {
            int peek = 0;
            int iA04 = c0654Hb.A04(4);
            if (iA04 != 0) {
                peek = 1;
            } else if (!c0654Hb.A0F()) {
                int iA05 = c0654Hb.A04(3);
                if (iA05 != 0) {
                    peek = iA05 + 2;
                    iA04 = 0;
                } else {
                    z10 = true;
                    iA04 = 0;
                }
            } else if (!c0654Hb.A0F()) {
                peek = c0654Hb.A04(2) + 4;
                iA04 = c0654Hb.A04(4);
            } else {
                int iA06 = c0654Hb.A04(2);
                if (iA06 == 0) {
                    peek = 1;
                    iA04 = 0;
                } else if (iA06 == 1) {
                    peek = 2;
                    iA04 = 0;
                } else if (iA06 == 2) {
                    peek = c0654Hb.A04(4) + 9;
                    iA04 = c0654Hb.A04(4);
                } else if (iA06 != 3) {
                    iA04 = 0;
                } else {
                    peek = c0654Hb.A04(8) + 25;
                    iA04 = c0654Hb.A04(4);
                }
            }
            if (peek != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                paint.setColor(iArr[iA04]);
                float f10 = i12;
                float f11 = i11;
                if (A08[6].length() != 12) {
                    throw new RuntimeException();
                }
                A08[1] = "PxagUxU0Gd3Wd2jZQY5J7se2mW8fT";
                canvas.drawRect(f10, f11, i12 + peek, i11 + 1, paint);
            }
            i12 += peek;
        } while (!z10);
        return i12;
    }

    public static int A03(C0654Hb c0654Hb, int[] iArr, @Nullable byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int clutIndex;
        int i12 = i10;
        boolean z10 = false;
        do {
            int iA04 = c0654Hb.A04(8);
            if (iA04 != 0) {
                clutIndex = 1;
            } else if (!c0654Hb.A0F()) {
                clutIndex = c0654Hb.A04(7);
                if (A08[6].length() != 12) {
                    throw new RuntimeException();
                }
                A08[1] = "SuejjuLnG0h9t9VMaryqiTg33Oi2Z";
                if (clutIndex != 0) {
                    iA04 = 0;
                } else {
                    z10 = true;
                    clutIndex = 0;
                    iA04 = 0;
                }
            } else {
                clutIndex = c0654Hb.A04(7);
                iA04 = c0654Hb.A04(8);
            }
            if (clutIndex != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                paint.setColor(iArr[iA04]);
                canvas.drawRect(i12, i11, i12 + clutIndex, i11 + 1, paint);
            }
            i12 += clutIndex;
        } while (!z10);
        return i12;
    }

    public static C0607Fe A06(C0654Hb c0654Hb) {
        int iA04 = c0654Hb.A04(16);
        c0654Hb.A08(4);
        int objectId = c0654Hb.A04(2);
        boolean zA0F = c0654Hb.A0F();
        c0654Hb.A08(1);
        byte[] bArr = null;
        byte[] bArr2 = null;
        if (objectId == 1) {
            int numberOfCodes = c0654Hb.A04(8);
            c0654Hb.A08(numberOfCodes * 16);
        } else if (objectId == 0) {
            int objectCodingMethod = c0654Hb.A04(16);
            int objectId2 = c0654Hb.A04(16);
            if (objectCodingMethod > 0) {
                bArr = new byte[objectCodingMethod];
                c0654Hb.A0E(bArr, 0, objectCodingMethod);
            }
            if (objectId2 > 0) {
                bArr2 = new byte[objectId2];
                c0654Hb.A0E(bArr2, 0, objectId2);
            } else {
                bArr2 = bArr;
            }
        }
        return new C0607Fe(iA04, zA0F, bArr, bArr2);
    }

    public static C0608Ff A07(C0654Hb c0654Hb, int i10) {
        int iA04 = c0654Hb.A04(8);
        int iA05 = c0654Hb.A04(4);
        int iA06 = c0654Hb.A04(2);
        c0654Hb.A08(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int remainingLength = c0654Hb.A04(8);
            c0654Hb.A08(8);
            int version = c0654Hb.A04(16);
            int timeoutSecs = c0654Hb.A04(16);
            i11 -= 6;
            sparseArray.put(remainingLength, new C0609Fg(version, timeoutSecs));
        }
        return new C0608Ff(iA04, iA05, iA06, sparseArray);
    }

    public static void A0B(C0607Fe c0607Fe, C0605Fc c0605Fc, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = c0605Fc.A03;
        } else {
            if (A08[2].length() == 20) {
                throw new RuntimeException();
            }
            A08[1] = "74G7JuTvJBV0INH1XI3DUfK6d2EWZ";
            if (i10 == 2) {
                iArr = c0605Fc.A02;
            } else {
                iArr = c0605Fc.A01;
            }
        }
        A0D(c0607Fe.A03, iArr, i10, i11, i12, paint, canvas);
        A0D(c0607Fe.A02, iArr, i10, i11, i12 + 1, paint, canvas);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    public static void A0C(C0654Hb c0654Hb, C0612Fj c0612Fj) {
        int dataFieldLength;
        int segmentType;
        int iA04 = c0654Hb.A04(8);
        int iA05 = c0654Hb.A04(16);
        int pageId = c0654Hb.A04(16);
        int dataFieldLimit = c0654Hb.A02() + pageId;
        int dataFieldLength2 = pageId * 8;
        int segmentType2 = c0654Hb.A01();
        if (dataFieldLength2 > segmentType2) {
            Log.w(A09(31, 9, 63), A09(0, 31, 71));
            int segmentType3 = c0654Hb.A01();
            c0654Hb.A08(segmentType3);
            return;
        }
        switch (iA04) {
            case 16:
                int segmentType4 = c0612Fj.A03;
                if (iA05 == segmentType4) {
                    C0608Ff pageComposition = c0612Fj.A01;
                    C0608Ff current = A07(c0654Hb, pageId);
                    int dataFieldLength3 = A08[2].length();
                    if (dataFieldLength3 != 20) {
                        String[] strArr = A08;
                        strArr[0] = "SOWWurFjCTsQ5JKY9OnGZdezCI3KtXYI";
                        strArr[7] = "V4dNvY88haURe4qy074bHXOdfnJc7iQY";
                        int segmentType5 = current.A00;
                        if (segmentType5 != 0) {
                            c0612Fj.A01 = current;
                            c0612Fj.A08.clear();
                            c0612Fj.A06.clear();
                            c0612Fj.A07.clear();
                        } else if (pageComposition != null) {
                            dataFieldLength = pageComposition.A02;
                            segmentType = current.A02;
                            if (dataFieldLength != segmentType) {
                                c0612Fj.A01 = current;
                            }
                        }
                    } else {
                        A08[5] = "eHaCLq5ayPLh";
                        int segmentType6 = current.A00;
                        if (segmentType6 != 0) {
                            c0612Fj.A01 = current;
                            c0612Fj.A08.clear();
                            c0612Fj.A06.clear();
                            c0612Fj.A07.clear();
                        } else if (pageComposition != null) {
                            dataFieldLength = pageComposition.A02;
                            segmentType = current.A02;
                            if (dataFieldLength != segmentType) {
                                c0612Fj.A01 = current;
                            }
                        }
                    }
                }
                break;
            case 17:
                C0608Ff c0608Ff = c0612Fj.A01;
                int segmentType7 = c0612Fj.A03;
                if (iA05 == segmentType7 && c0608Ff != null) {
                    C0610Fh regionComposition = A08(c0654Hb, pageId);
                    int segmentType8 = c0608Ff.A00;
                    if (segmentType8 == 0) {
                        SparseArray<C0610Fh> sparseArray = c0612Fj.A08;
                        int segmentType9 = regionComposition.A03;
                        regionComposition.A00(sparseArray.get(segmentType9));
                    }
                    SparseArray<C0610Fh> sparseArray2 = c0612Fj.A08;
                    String[] strArr2 = A08;
                    String str = strArr2[3];
                    String str2 = strArr2[4];
                    int dataFieldLength4 = str.length();
                    int segmentType10 = str2.length();
                    if (dataFieldLength4 == segmentType10) {
                        throw new RuntimeException();
                    }
                    A08[6] = "mahKYWCII7kQ";
                    int segmentType11 = regionComposition.A03;
                    sparseArray2.put(segmentType11, regionComposition);
                }
                break;
            case 18:
                int segmentType12 = c0612Fj.A03;
                if (iA05 == segmentType12) {
                    C0605Fc c0605FcA04 = A04(c0654Hb, pageId);
                    SparseArray<C0605Fc> sparseArray3 = c0612Fj.A06;
                    int segmentType13 = c0605FcA04.A00;
                    sparseArray3.put(segmentType13, c0605FcA04);
                } else {
                    int segmentType14 = c0612Fj.A02;
                    if (iA05 == segmentType14) {
                        C0605Fc c0605FcA05 = A04(c0654Hb, pageId);
                        SparseArray<C0605Fc> sparseArray4 = c0612Fj.A04;
                        int segmentType15 = c0605FcA05.A00;
                        sparseArray4.put(segmentType15, c0605FcA05);
                    }
                }
                break;
            case 19:
                int segmentType16 = c0612Fj.A03;
                if (iA05 == segmentType16) {
                    C0607Fe c0607FeA06 = A06(c0654Hb);
                    SparseArray<C0607Fe> sparseArray5 = c0612Fj.A07;
                    int segmentType17 = c0607FeA06.A00;
                    sparseArray5.put(segmentType17, c0607FeA06);
                } else {
                    int segmentType18 = c0612Fj.A02;
                    if (iA05 == segmentType18) {
                        C0607Fe c0607FeA07 = A06(c0654Hb);
                        SparseArray<C0607Fe> sparseArray6 = c0612Fj.A05;
                        int segmentType19 = c0607FeA07.A00;
                        sparseArray6.put(segmentType19, c0607FeA07);
                    }
                }
                break;
            case 20:
                int segmentType20 = c0612Fj.A03;
                if (iA05 == segmentType20) {
                    c0612Fj.A00 = A05(c0654Hb);
                }
                break;
        }
        int segmentType21 = c0654Hb.A02();
        c0654Hb.A09(dataFieldLimit - segmentType21);
    }

    public static void A0D(byte[] bArr, int[] iArr, int line, int dataType, int i10, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i11 = i10;
        C0654Hb c0654Hb = new C0654Hb(bArr);
        byte[] clutMapTable2To4 = null;
        byte[] bArrA0E = null;
        int iA03 = dataType;
        while (c0654Hb.A01() != 0) {
            int iA04 = c0654Hb.A04(8);
            if (iA04 != 240) {
                switch (iA04) {
                    case 16:
                        if (line == 3) {
                            bArr3 = bArrA0E == null ? A0A : bArrA0E;
                        } else if (line == 2) {
                            bArr3 = clutMapTable2To4 == null ? A09 : clutMapTable2To4;
                        } else {
                            bArr3 = null;
                        }
                        if (A08[1].length() != 29) {
                            throw new RuntimeException();
                        }
                        A08[1] = "xwfPuAvCy0meNXm9qprXKFgJpDmZE";
                        iA03 = A01(c0654Hb, iArr, bArr3, iA03, i11, paint, canvas);
                        c0654Hb.A05();
                        break;
                    case 17:
                        if (line == 3) {
                            bArr2 = 0 == 0 ? A0B : null;
                        } else {
                            bArr2 = null;
                        }
                        iA03 = A02(c0654Hb, iArr, bArr2, iA03, i11, paint, canvas);
                        c0654Hb.A05();
                        break;
                    case 18:
                        iA03 = A03(c0654Hb, iArr, null, iA03, i11, paint, canvas);
                        break;
                    default:
                        switch (iA04) {
                            case 32:
                                clutMapTable2To4 = A0E(4, 4, c0654Hb);
                                break;
                            case 33:
                                bArrA0E = A0E(4, 8, c0654Hb);
                                break;
                            case 34:
                                bArrA0E = A0E(16, 8, c0654Hb);
                                break;
                        }
                        break;
                }
            } else {
                iA03 = dataType;
                String[] strArr = A08;
                if (strArr[0].charAt(24) != strArr[7].charAt(24)) {
                    String[] strArr2 = A08;
                    strArr2[3] = "Q";
                    strArr2[4] = "dDxqS2bkmSWw219FL9FrVELNlGxj";
                    i11 += 2;
                } else {
                    i11 += 2;
                }
            }
        }
    }

    public static byte[] A0E(int i10, int i11, C0654Hb c0654Hb) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) c0654Hb.A04(i11);
        }
        return bArr;
    }

    public static int[] A0F() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] A0G() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < iArr.length; i10++) {
            if (i10 < 8) {
                int i11 = i10 & 1;
                if (A08[1].length() != 29) {
                    throw new RuntimeException();
                }
                A08[6] = "OBOqbcJ5TVgi";
                int i12 = i11 != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
                iArr[i10] = A00(FunctionEval.FunctionID.EXTERNAL_FUNC, i12, (i10 & 2) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0, (i10 & 4) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0);
            } else {
                int i13 = i10 & 1;
                int i14 = ShapeTypes.VERTICAL_SCROLL;
                int i15 = i13 != 0 ? ShapeTypes.VERTICAL_SCROLL : 0;
                int i16 = (i10 & 2) != 0 ? ShapeTypes.VERTICAL_SCROLL : 0;
                if ((i10 & 4) == 0) {
                    i14 = 0;
                }
                iArr[i10] = A00(FunctionEval.FunctionID.EXTERNAL_FUNC, i15, i16, i14);
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0172  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    public static int[] A0H() {
        int i10;
        int i11;
        int i12;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            if (A08[5].length() == 5) {
                throw new RuntimeException();
            }
            A08[5] = "yMmopDV0PROTT6iUygdI9MoWuRB";
            if (i13 < 8) {
                int i15 = (i13 & 1) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
                int i16 = (i13 & 2) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
                if ((i13 & 4) == 0) {
                    i14 = 0;
                }
                iArr[i13] = A00(63, i15, i16, i14);
            } else {
                int i17 = i13 & ShapeTypes.FLOW_CHART_INTERNAL_STORAGE;
                int i18 = ShapeTypes.ACTION_BUTTON_DOCUMENT;
                if (i17 != 0) {
                    if (i17 != 8) {
                        int i19 = 43;
                        if (i17 == 128) {
                            int i20 = ((i13 & 1) != 0 ? 43 : 0) + ShapeTypes.VERTICAL_SCROLL;
                            int i21 = i13 & 16;
                            String[] strArr = A08;
                            if (strArr[3].length() == strArr[4].length()) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A08;
                            strArr2[3] = "B";
                            strArr2[4] = "qhusYeSDH3rkmMFjx13RVeSrZB6J";
                            int i22 = i20 + (i21 != 0 ? 85 : 0);
                            int i23 = ((i13 & 2) != 0 ? 43 : 0) + ShapeTypes.VERTICAL_SCROLL;
                            if (A08[6].length() == 12) {
                                A08[2] = "aMCLMX5";
                                if ((i13 & 32) != 0) {
                                    i12 = 85;
                                } else {
                                    i12 = 0;
                                }
                            } else if ((i13 & 32) != 0) {
                                i12 = 85;
                            } else {
                                i12 = 0;
                            }
                            iArr[i13] = A00(FunctionEval.FunctionID.EXTERNAL_FUNC, i22, i23 + i12, ((i13 & 4) == 0 ? 0 : 43) + ShapeTypes.VERTICAL_SCROLL + ((i13 & 64) == 0 ? 0 : 85));
                        } else if (i17 == 136) {
                            int i24 = ((i13 & 1) != 0 ? 43 : 0) + ((i13 & 16) != 0 ? 85 : 0);
                            int i25 = ((i13 & 2) != 0 ? 43 : 0) + ((i13 & 32) != 0 ? 85 : 0);
                            String[] strArr3 = A08;
                            if (strArr3[3].length() != strArr3[4].length()) {
                                A08[6] = "UXJnsqi5hk1W";
                                if ((i13 & 4) == 0) {
                                    i19 = 0;
                                }
                            } else if ((i13 & 4) == 0) {
                                i19 = 0;
                            }
                            iArr[i13] = A00(FunctionEval.FunctionID.EXTERNAL_FUNC, i24, i25, i19 + ((i13 & 64) == 0 ? 0 : 85));
                        }
                    } else {
                        int i26 = i13 & 1;
                        String[] strArr4 = A08;
                        if (strArr4[3].length() != strArr4[4].length()) {
                            A08[6] = "krKRrFgj4kBQ";
                            if (i26 != 0) {
                                i11 = 85;
                            } else {
                                i11 = 0;
                            }
                        } else if (i26 != 0) {
                            i11 = 85;
                        } else {
                            i11 = 0;
                        }
                        int i27 = i11 + ((i13 & 16) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                        int i28 = ((i13 & 2) != 0 ? 85 : 0) + ((i13 & 32) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                        i10 = (i13 & 4) == 0 ? 0 : 85;
                        if ((i13 & 64) == 0) {
                            i18 = 0;
                        }
                        iArr[i13] = A00(ShapeTypes.VERTICAL_SCROLL, i27, i28, i10 + i18);
                    }
                } else {
                    int i29 = (i13 & 1) != 0 ? 85 : 0;
                    int i30 = i29 + ((i13 & 16) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                    int i31 = ((i13 & 2) != 0 ? 85 : 0) + ((i13 & 32) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                    i10 = (i13 & 4) == 0 ? 0 : 85;
                    if ((i13 & 64) == 0) {
                        i18 = 0;
                    }
                    iArr[i13] = A00(FunctionEval.FunctionID.EXTERNAL_FUNC, i30, i31, i10 + i18);
                }
            }
        }
        return iArr;
    }

    public final void A0J() {
        this.A06.A00();
    }
}
