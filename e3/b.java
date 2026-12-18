package e3;

import android.graphics.Bitmap;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.java.awt.Color;
import f3.q;
import f3.r;
import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static Bitmap a(q qVar, int i10, int i11, c cVar, int i12, r rVar) throws EOFException {
        int i13;
        int i14;
        int i15 = qVar.d;
        if (i15 == 1) {
            int unsignedByte = cVar.readUnsignedByte();
            int unsignedByte2 = cVar.readUnsignedByte();
            int unsignedByte3 = cVar.readUnsignedByte();
            cVar.readUnsignedByte();
            int rgb = new Color(unsignedByte3, unsignedByte2, unsignedByte).getRGB();
            int unsignedByte4 = cVar.readUnsignedByte();
            int unsignedByte5 = cVar.readUnsignedByte();
            int unsignedByte6 = cVar.readUnsignedByte();
            cVar.readUnsignedByte();
            int rgb2 = new Color(unsignedByte6, unsignedByte5, unsignedByte4).getRGB();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.RGB_565);
            int[] iArrH = cVar.h(i12 - 8);
            int i16 = i10 % 8;
            if (i16 != 0) {
                i16 = 8 - i16;
            }
            int[] iArr = {1, 2, 4, 8, 16, 32, 64, 128};
            int i17 = 0;
            for (int i18 = i11 - 1; i18 > -1; i18--) {
                for (int i19 = 0; i19 < i10; i19++) {
                    int i20 = iArrH[i17 / 8] & iArr[i17 % 8];
                    i17++;
                    if (i20 > 0) {
                        bitmapCreateBitmap.setPixel(i19, i18, rgb2);
                    } else {
                        bitmapCreateBitmap.setPixel(i19, i18, rgb);
                    }
                }
                i17 += i16;
            }
            return bitmapCreateBitmap;
        }
        int i21 = 2;
        int i22 = qVar.f10954i;
        int i23 = qVar.f10950e;
        if (i15 == 4 && i23 == 0) {
            int i24 = i22 * 4;
            int[] iArrH2 = cVar.h(i24);
            int i25 = i12 - i24;
            int[] iArr2 = new int[i25];
            int i26 = 0;
            while (i26 < i25 / 12) {
                int[] iArrH3 = cVar.h(10);
                cVar.h(i21);
                System.arraycopy(iArrH3, 0, iArr2, i26 * 10, 10);
                i26++;
                i21 = 2;
            }
            int[] iArr3 = new int[256];
            int i27 = 0;
            int i28 = 0;
            while (i27 < i22) {
                iArr3[i27] = new Color(iArrH2[i28 + 2], iArrH2[i28 + 1], iArrH2[i28]).getRGB();
                i27++;
                i28 = i27 * 4;
            }
            if (i22 < 256) {
                Arrays.fill(iArr3, i22, 256, 0);
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            int i29 = 0;
            for (int i30 = i11 - 1; i30 > -1; i30--) {
                for (int i31 = 0; i31 < i10 && i29 < i25; i31 += 2) {
                    bitmapCreateBitmap2.setPixel(i31, i30, iArr3[iArr2[i29] % 8]);
                    bitmapCreateBitmap2.setPixel(i31 + 1, i30, iArr3[iArr2[i29] % 8]);
                    i29++;
                }
            }
            return bitmapCreateBitmap2;
        }
        if (i15 == 8 && i23 == 0) {
            int i32 = i22 * 4;
            int[] iArrH4 = cVar.h(i32);
            int[] iArrH5 = cVar.h(i12 - i32);
            int[] iArr4 = new int[256];
            int i33 = 0;
            int i34 = 0;
            while (i33 < i22) {
                iArr4[i33] = new Color(iArrH4[i34 + 2], iArrH4[i34 + 1], iArrH4[i34]).getRGB();
                i33++;
                i34 = i33 * 4;
            }
            if (i22 < 256) {
                Arrays.fill(iArr4, i22, 256, 0);
            }
            int i35 = i10 % 4;
            if (i35 != 0) {
                i35 = 4 - i35;
            }
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i10, i11, Bitmap.Config.RGB_565);
            int i36 = 0;
            for (int i37 = i11 - 1; i37 > -1; i37--) {
                int i38 = 0;
                while (i38 < i10) {
                    bitmapCreateBitmap3.setPixel(i38, i37, iArr4[iArrH5[i36]]);
                    i38++;
                    i36++;
                }
                i36 += i35;
            }
            return bitmapCreateBitmap3;
        }
        int i39 = 16;
        if (i15 == 16 && i23 == 0) {
            int i40 = i12 / 4;
            int[] iArr5 = new int[i40];
            for (int i41 = 0; i41 < i40; i41++) {
                iArr5[i41] = (int) cVar.m();
            }
            int i42 = ((i10 % 2) + i10) / 2;
            int i43 = (i40 / i42) / 2;
            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(i42, i43, Bitmap.Config.RGB_565);
            int i44 = i43 - 1;
            int i45 = 0;
            while (i44 > -1) {
                int i46 = 0;
                while (i46 < i42) {
                    int i47 = iArr5[i45 + i42];
                    int i48 = i45 + 1;
                    int i49 = iArr5[i45];
                    bitmapCreateBitmap4.setPixel(i46, i44, new Color(((i49 & 31744) + (i47 & 31744)) / 63488.0f, ((i49 & 992) + (i47 & 992)) / 1984.0f, ((i49 & 31) + (i47 & 31)) / 62.0f).getRGB());
                    i46++;
                    i45 = i48;
                }
                i44--;
                i45 += i42;
            }
            return bitmapCreateBitmap4;
        }
        if (i15 != 32 || i23 != 0) {
            if (i15 == 32 && i23 == 3) {
                cVar.b(i12);
                return null;
            }
            cVar.b(i12);
            return null;
        }
        Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(i10, i11, Bitmap.Config.RGB_565);
        int i50 = i12 / 4;
        if (rVar != null) {
            i14 = rVar.d;
            i13 = rVar.f10962e;
        } else {
            i13 = 0;
            i14 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        int i51 = 65280;
        if (i13 != 1) {
            int i52 = i11 - 1;
            int i53 = 0;
            while (i52 > -1 && i53 < i50) {
                int i54 = 0;
                while (i54 < i10 && i53 < i50) {
                    int iM = (int) cVar.m();
                    bitmapCreateBitmap5.setPixel(i54, i52, new Color((iM & 16711680) >> 16, (iM & i51) >> 8, iM & FunctionEval.FunctionID.EXTERNAL_FUNC, i14).getRGB());
                    i54++;
                    i53++;
                    i51 = 65280;
                }
                i52--;
                i51 = 65280;
            }
        } else {
            int i55 = i11 - 1;
            int i56 = -16777216;
            if (i14 == 255) {
                int i57 = 0;
                while (i55 > -1 && i57 < i50) {
                    int i58 = 0;
                    while (i58 < i10 && i57 < i50) {
                        int iM2 = (int) cVar.m();
                        int i59 = (iM2 & (-16777216)) >> 24;
                        if (i59 == -1) {
                            i59 = FunctionEval.FunctionID.EXTERNAL_FUNC;
                        }
                        bitmapCreateBitmap5.setPixel(i58, i55, new Color((iM2 & 16711680) >> i39, (iM2 & 65280) >> 8, iM2 & FunctionEval.FunctionID.EXTERNAL_FUNC, i59).getRGB());
                        i58++;
                        i57++;
                        i39 = 16;
                    }
                    i55--;
                    i39 = 16;
                }
            } else {
                int i60 = 0;
                while (i55 > -1 && i60 < i50) {
                    int i61 = 0;
                    while (i61 < i10 && i60 < i50) {
                        int iM3 = (int) cVar.m();
                        int i62 = (iM3 & i56) >> 24;
                        if (i62 == -1) {
                            i62 = FunctionEval.FunctionID.EXTERNAL_FUNC;
                        }
                        bitmapCreateBitmap5.setPixel(i61, i55, new Color((iM3 & 16711680) >> 16, (iM3 & 65280) >> 8, iM3 & FunctionEval.FunctionID.EXTERNAL_FUNC, (i62 * i14) / FunctionEval.FunctionID.EXTERNAL_FUNC).getRGB());
                        i61++;
                        i60++;
                        i56 = -16777216;
                    }
                    i55--;
                    i56 = -16777216;
                }
            }
        }
        return bitmapCreateBitmap5;
    }
}
