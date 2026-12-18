package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HH {
    public static byte[] A00;
    public static String[] A01 = {"hLuAeVo", "xAd", "BycTw1zmUt42SK9Tl7PmiYbTXOv2h", "PsetfG6yciY5a2BvCaZ", "D9JCYa2SYwqlcDmoI8QxkPMLQh1jrwYx", "z42CWN0IsG1EBL", "CLFdSzfEbp5p3IaxEHP", "w1O1Tcjq0FMnxE"};
    public static final byte[] A02;
    public static final int[] A03;
    public static final int[] A04;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 120);
            String[] strArr = A01;
            if (strArr[6].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "Dt6";
            strArr2[2] = "OnDLvfdZPAa4wnGN2lHsysDkDPPP1";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{56, Field.ADDIN, 86, Field.HYPERLINK, Field.FORMDROPDOWN, Field.FORMDROPDOWN, 82, Field.DOCPROPERTY, Field.CONTROL, Field.NOTEREF, Field.FORMCHECKBOX, 3, Field.INCLUDETEXT, Field.HYPERLINK, Field.FORMCHECKBOX, 76, 82, 3, 82, Field.FILESIZE, 77, Field.NOTEREF, Field.FORMTEXT, Field.CONTROL, 3, Field.CONTROL, Field.BIDIOUTLINE, Field.FORMDROPDOWN, Field.NOTEREF, 29, 3, Field.AUTONUMLGL, 78, Field.FORMDROPDOWN, Field.DOCPROPERTY, 80, 80, Field.AUTOTEXT, 82, Field.ADVANCE, Field.FILESIZE, Field.INCLUDETEXT, 0, Field.FILESIZE, 80, Field.QUOTE, Field.AUTOTEXT, 78, Field.FORMTEXT, Field.TOA, Field.FORMCHECKBOX, 26, 0};
        String[] strArr = A01;
        if (strArr[0].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "c3c";
        strArr2[2] = "iYeoIjHtwrae0f23gr6EBkw9G0Kfv";
    }

    static {
        A05();
        A02 = new byte[]{0, 0, 0, 1};
        A04 = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
        A03 = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int A00(C0654Hb c0654Hb) {
        int iA04 = c0654Hb.A04(5);
        if (iA04 == 31) {
            int audioObjectType = c0654Hb.A04(6);
            return audioObjectType + 32;
        }
        return iA04;
    }

    public static int A01(C0654Hb c0654Hb) {
        int iA04 = c0654Hb.A04(4);
        if (iA04 == 15) {
            int frequencyIndex = c0654Hb.A04(24);
            return frequencyIndex;
        }
        HD.A03(iA04 < 13);
        int frequencyIndex2 = A04[iA04];
        return frequencyIndex2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x007a, please report this as an issue */
    public static Pair<Integer, Integer> A02(C0654Hb c0654Hb, boolean z10) throws C9Y {
        int iA04;
        int iA00 = A00(c0654Hb);
        int iA01 = A01(c0654Hb);
        int iA05 = c0654Hb.A04(4);
        if (iA00 == 5 || iA00 == 29) {
            iA01 = A01(c0654Hb);
            String[] strArr = A01;
            String str = strArr[0];
            String str2 = strArr[4];
            int sampleRate = str.length();
            int audioObjectType = str2.length();
            if (sampleRate == audioObjectType) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[7] = "JGW5XGvoVK0qP1";
            strArr2[5] = "AxLOy3pO6f4GWD";
            iA00 = A00(c0654Hb);
            if (iA00 == 22) {
                iA05 = c0654Hb.A04(4);
            }
        }
        boolean z11 = true;
        String[] strArr3 = A01;
        String str3 = strArr3[7];
        String str4 = strArr3[5];
        int sampleRate2 = str3.length();
        int audioObjectType2 = str4.length();
        if (sampleRate2 != audioObjectType2) {
            String[] strArr4 = A01;
            strArr4[6] = "po1WuBp85y2AufcrYrq";
            strArr4[3] = "xjVLSYi6NfCGh7who9i";
            if (z10) {
                if (iA00 != 1 && iA00 != 2 && iA00 != 3 && iA00 != 4 && iA00 != 6 && iA00 != 7 && iA00 != 17) {
                    switch (iA00) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                            break;
                        default:
                            throw new C9Y(A04(0, 31, 107) + iA00);
                    }
                }
                A06(c0654Hb, iA00, iA05);
                switch (iA00) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        iA04 = c0654Hb.A04(2);
                        if (iA04 != 2 || iA04 == 3) {
                            throw new C9Y(A04(31, 22, 104) + iA04);
                        }
                        break;
                }
            }
        } else {
            String[] strArr5 = A01;
            strArr5[6] = "Eo7BTOwTRCoezAZcwWD";
            strArr5[3] = "YFz9etLPKOUhrTNFI41";
            if (z10) {
                if (iA00 != 1) {
                    switch (iA00) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                            break;
                        default:
                            throw new C9Y(A04(0, 31, 107) + iA00);
                    }
                }
                A06(c0654Hb, iA00, iA05);
                switch (iA00) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        iA04 = c0654Hb.A04(2);
                        if (iA04 != 2) {
                        }
                        throw new C9Y(A04(31, 22, 104) + iA04);
                }
            }
        }
        int channelCount = A03[iA05];
        if (channelCount == -1) {
            z11 = false;
        }
        HD.A03(z11);
        return Pair.create(Integer.valueOf(iA01), Integer.valueOf(channelCount));
    }

    public static Pair<Integer, Integer> A03(byte[] bArr) throws C9Y {
        return A02(new C0654Hb(bArr), false);
    }

    public static void A06(C0654Hb c0654Hb, int i10, int i11) {
        c0654Hb.A08(1);
        if (c0654Hb.A0F()) {
            c0654Hb.A08(14);
        }
        boolean zA0F = c0654Hb.A0F();
        String[] strArr = A01;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "nlb";
        strArr2[2] = "S8LKkeIYdF4OoMAzerSloF9wgi0dm";
        if (i11 != 0) {
            if (i10 == 6 || i10 == 20) {
                c0654Hb.A08(3);
            }
            if (zA0F) {
                if (i10 == 22) {
                    String[] strArr3 = A01;
                    if (strArr3[0].length() != strArr3[4].length()) {
                        String[] strArr4 = A01;
                        strArr4[6] = "BiS0DBnBbJBeAmhr68B";
                        strArr4[3] = "FFiJeWYvMIC9W9Y4RTY";
                        c0654Hb.A08(16);
                    } else {
                        String[] strArr5 = A01;
                        strArr5[7] = "qOSfS5LOAo7Xl2";
                        strArr5[5] = "vocqRDobCtB3dP";
                        c0654Hb.A08(16);
                    }
                }
                if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                    c0654Hb.A08(3);
                }
                c0654Hb.A08(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static byte[] A07(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & ShapeTypes.CLOUD_CALLOUT))};
    }

    public static byte[] A08(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = A02;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, A02.length, i11);
        return bArr3;
    }
}
