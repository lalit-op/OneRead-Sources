package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0656Hd {
    public static String[] A04 = {"BtHKr", "GAfuq", "1TcIbYyYGpE6Ekv4glvvfZz9bC", "q9fmd3d0ImW5Daxca", "ooOXUvpeMSptobOLnq6qd7gNdq", "VwsWXVZM3brBJlmy9", "pSziVAe", "zUHU2CyO73eexnRwL2LOOWJW4Jr0bcWv"};
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public C0656Hd(byte[] bArr, int i10, int i11) {
        A08(bArr, i10, i11);
    }

    private int A00() {
        int i10 = 0;
        while (!A0A()) {
            i10++;
        }
        int i11 = (1 << i10) - 1;
        int leadingZeros = i10 > 0 ? A05(i10) : 0;
        return i11 + leadingZeros;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    private void A01() {
        boolean z10;
        int i10 = this.A02;
        if (i10 >= 0) {
            int i11 = this.A01;
            if (A04[1].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "f06qvbC";
            strArr[0] = "HuIz9";
            if (i10 < i11 || (i10 == i11 && this.A00 == 0)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        HD.A04(z10);
    }

    private boolean A02(int i10) {
        if (2 <= i10 && i10 < this.A01) {
            byte[] bArr = this.A03;
            byte b10 = bArr[i10];
            String[] strArr = A04;
            if (strArr[6].length() != strArr[0].length()) {
                String[] strArr2 = A04;
                strArr2[5] = "Jod3dkhqFQ8qWj2s5";
                strArr2[3] = "0zxF2BZpdiUX5xaGz";
                if (b10 == 3 && bArr[i10 - 2] == 0) {
                    byte b11 = bArr[i10 - 1];
                    String[] strArr3 = A04;
                    if (strArr3[6].length() != strArr3[0].length()) {
                        String[] strArr4 = A04;
                        strArr4[6] = "lQKXp2Z";
                        strArr4[0] = "Kosug";
                        if (b11 == 0) {
                            return true;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return false;
    }

    public final int A03() {
        int iA00 = A00();
        int codeNum = iA00 % 2;
        int i10 = codeNum == 0 ? -1 : 1;
        int codeNum2 = iA00 + 1;
        return i10 * (codeNum2 / 2);
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int i10) {
        int i11;
        int i12 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + i10;
        while (true) {
            i11 = this.A00;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int returnValue2 = i11 - 8;
            this.A00 = returnValue2;
            byte[] bArr = this.A03;
            int i14 = this.A02;
            int returnValue3 = bArr[i14];
            int i15 = returnValue3 & FunctionEval.FunctionID.EXTERNAL_FUNC;
            int returnValue4 = this.A00;
            i12 |= i15 << returnValue4;
            int returnValue5 = i14 + 1;
            if (!A02(returnValue5)) {
                i13 = 1;
            }
            this.A02 = i14 + i13;
        }
        byte[] bArr2 = this.A03;
        int i16 = this.A02;
        int returnValue6 = bArr2[i16];
        int i17 = returnValue6 & FunctionEval.FunctionID.EXTERNAL_FUNC;
        String[] strArr = A04;
        String str = strArr[5];
        String str2 = strArr[3];
        int length = str.length();
        int returnValue7 = str2.length();
        if (length != returnValue7) {
            throw new RuntimeException();
        }
        A04[7] = "CI85ryy9UuGcWp4q0bXmx78DrLL4QG6i";
        int returnValue8 = 8 - i11;
        int i18 = i12 | (i17 >> returnValue8);
        int returnValue9 = 32 - i10;
        int i19 = i18 & ((-1) >>> returnValue9);
        if (i11 == 8) {
            this.A00 = 0;
            int returnValue10 = i16 + 1;
            this.A02 = i16 + (A02(returnValue10) ? 2 : 1);
        }
        A01();
        return i19;
    }

    public final void A06() {
        int i10 = this.A00 + 1;
        this.A00 = i10;
        if (i10 == 8) {
            this.A00 = 0;
            int i11 = this.A02;
            this.A02 = i11 + (A02(i11 + 1) ? 2 : 1);
        }
        A01();
    }

    public final void A07(int i10) {
        int i11 = this.A02;
        int i12 = i10 / 8;
        int oldByteOffset = this.A02;
        this.A02 = oldByteOffset + i12;
        int numBytes = this.A00;
        int oldByteOffset2 = i12 * 8;
        this.A00 = numBytes + (i10 - oldByteOffset2);
        int i13 = this.A00;
        if (i13 > 7) {
            int oldByteOffset3 = this.A02;
            int i14 = oldByteOffset3 + 1;
            String[] strArr = A04;
            String str = strArr[2];
            String str2 = strArr[4];
            int numBytes2 = str.length();
            int oldByteOffset4 = str2.length();
            if (numBytes2 != oldByteOffset4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[2] = "WKnUhbHg5PXpVOXLjQbslPOixC";
            strArr2[4] = "5elOCNAU3UTje1WUqtoqjArHkZ";
            this.A02 = i14;
            int oldByteOffset5 = i13 - 8;
            this.A00 = oldByteOffset5;
        }
        int numBytes3 = i11 + 1;
        while (numBytes3 <= oldByteOffset) {
            if (A02(numBytes3)) {
                int oldByteOffset6 = this.A02;
                this.A02 = oldByteOffset6 + 1;
                numBytes3 += 2;
            }
            numBytes3++;
        }
        A01();
    }

    public final void A08(byte[] bArr, int i10, int i11) {
        this.A03 = bArr;
        this.A02 = i10;
        this.A01 = i11;
        this.A00 = 0;
        A01();
    }

    public final boolean A09() {
        int i10 = this.A02;
        int i11 = this.A00;
        int i12 = 0;
        while (initialBitOffset < initialByteOffset && !A0A()) {
            i12++;
        }
        int i13 = this.A02;
        int initialByteOffset = this.A01;
        int initialByteOffset2 = i13 == initialByteOffset ? 1 : 0;
        this.A02 = i10;
        this.A00 = i11;
        if (initialByteOffset2 != 0) {
            return false;
        }
        int initialByteOffset3 = i12 * 2;
        return A0B(initialByteOffset3 + 1);
    }

    public final boolean A0A() {
        boolean returnValue = (this.A03[this.A02] & (128 >> this.A00)) != 0;
        A06();
        return returnValue;
    }

    public final boolean A0B(int i10) {
        int numBytes = this.A02;
        int oldByteOffset = i10 / 8;
        int i11 = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + i10) - (oldByteOffset * 8);
        if (newBitOffset > 7) {
            i11++;
            newBitOffset -= 8;
        }
        int newByteOffset = numBytes + 1;
        while (newByteOffset <= i11 && i11 < this.A01) {
            if (A02(newByteOffset)) {
                i11++;
                newByteOffset += 2;
            }
            newByteOffset++;
        }
        int oldByteOffset2 = this.A01;
        if (i11 >= oldByteOffset2) {
            return i11 == oldByteOffset2 && newBitOffset == 0;
        }
        return true;
    }
}
