package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.CFRuleRecord;
import com.facebook.ads.internal.util.image.thirdparty.JavaBlurProcess;
import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TN implements LR {
    public static String[] A00 = {"hdmHMjdsCvnnIiAm68nbzST5FT4P5mLb", "EH3LUmZxwOvThvXMHcswnn58jDASieiK", "ljU4lnctUqCxo644HWpRzVkau739AG18", "cf0wMMVzQ5eDMzw1G9WbfLTL5VaSUv", "l50byEuqIAJWTFcEqiPP3cq5SFvrKOhf", "BkuhnFfUhQO532vAuKLRONmm63PuLWNO", "lueSUxwI7577CW", "p49ZYnIXKwO4jtZLxoBrhqW2OVcn4ZYc"};
    public static final short[] A02 = {512, 512, EscherProperties.LINESTYLE__FILLWIDTH, 512, EscherProperties.GEOMETRY__ADJUST2VALUE, EscherProperties.LINESTYLE__FILLWIDTH, EscherProperties.GEOMETRY__ADJUST9VALUE, 512, EscherProperties.FILL__DZTYPE, EscherProperties.GEOMETRY__ADJUST2VALUE, EscherProperties.BLIP__PRINTBLIP, EscherProperties.LINESTYLE__FILLWIDTH, EscherProperties.FILL__BACKOPACITY, EscherProperties.GEOMETRY__ADJUST9VALUE, 292, 512, EscherProperties.LINESTYLE__FILLBLIPNAME, EscherProperties.FILL__DZTYPE, 364, EscherProperties.GEOMETRY__ADJUST2VALUE, 298, EscherProperties.BLIP__PRINTBLIP, 496, EscherProperties.LINESTYLE__FILLWIDTH, 420, EscherProperties.FILL__BACKOPACITY, 360, EscherProperties.GEOMETRY__ADJUST9VALUE, 312, 292, EscherProperties.BLIP__PRINTFLAGS, 512, 482, EscherProperties.LINESTYLE__FILLBLIPNAME, 428, EscherProperties.FILL__DZTYPE, EscherProperties.GEOMETRY__FILLOK, 364, 345, EscherProperties.GEOMETRY__ADJUST2VALUE, 312, 298, 284, EscherProperties.BLIP__PRINTBLIP, EscherProperties.BLIP__CROPFROMRIGHT, 496, 475, EscherProperties.LINESTYLE__FILLWIDTH, 437, 420, EscherProperties.FILL__RECTBOTTOM, EscherProperties.FILL__BACKOPACITY, 374, 360, 347, EscherProperties.GEOMETRY__ADJUST9VALUE, EscherProperties.GEOMETRY__BOTTOM, 312, 302, 292, 282, EscherProperties.BLIP__PRINTFLAGS, EscherProperties.BLIP__BRIGHTNESSSETTING, 512, 497, 482, EscherProperties.LINESTYLE__LINEENDARROWWIDTH, EscherProperties.LINESTYLE__FILLBLIPNAME, 441, 428, 417, EscherProperties.FILL__DZTYPE, EscherProperties.FILL__HEIGHT, EscherProperties.GEOMETRY__FILLOK, 373, 364, 354, 345, 337, EscherProperties.GEOMETRY__ADJUST2VALUE, EscherProperties.GEOMETRY__LEFT, 312, 305, 298, 291, 284, 278, EscherProperties.BLIP__PRINTBLIP, EscherProperties.BLIP__BRIGHTNESSSETTING, EscherProperties.BLIP__CROPFROMRIGHT, EscherProperties.LINESTYLE__ARROWHEADSOK, 496, 485, 475, EscherProperties.LINESTYLE__LINEENDARROWHEAD, EscherProperties.LINESTYLE__FILLWIDTH, 446, 437, 428, 420, EscherProperties.FILL__SHADETYPE, EscherProperties.FILL__RECTBOTTOM, EscherProperties.FILL__FOCUS, EscherProperties.FILL__BACKOPACITY, EscherProperties.GEOMETRY__GEOTEXTOK, 374, 367, 360, 354, 347, 341, EscherProperties.GEOMETRY__ADJUST9VALUE, EscherProperties.GEOMETRY__ADJUST3VALUE, EscherProperties.GEOMETRY__BOTTOM, EscherProperties.BLIP__PICTUREBILEVEL, 312, 307, 302, 297, 292, 287, 282, 278, EscherProperties.BLIP__PRINTFLAGS, EscherProperties.BLIP__PICTUREFILLMOD, EscherProperties.BLIP__BRIGHTNESSSETTING, EscherProperties.BLIP__BLIPFILENAME, 512, 505, 497, 489, 482, 475, EscherProperties.LINESTYLE__LINEENDARROWWIDTH, EscherProperties.LINESTYLE__LINESTYLE, EscherProperties.LINESTYLE__FILLBLIPNAME, EscherProperties.FILL__NOFILLHITTEST, 441, 435, 428, 422, 417, EscherProperties.FILL__SHAPEORIGINY, EscherProperties.FILL__DZTYPE, EscherProperties.FILL__TORIGHT, EscherProperties.FILL__HEIGHT, EscherProperties.FILL__CRMOD, EscherProperties.GEOMETRY__FILLOK, EscherProperties.GEOMETRY__SHADOWok, 373, 368, 364, 359, 354, 350, 345, 341, 337, EscherProperties.GEOMETRY__ADJUST6VALUE, EscherProperties.GEOMETRY__ADJUST2VALUE, EscherProperties.GEOMETRY__SHAPEPATH, EscherProperties.GEOMETRY__LEFT, EscherProperties.BLIP__NOHITTESTPICTURE, 312, 309, 305, 301, 298, 294, 291, 287, 284, 281, 278, 274, EscherProperties.BLIP__PRINTBLIP, EscherProperties.BLIP__DOUBLEMOD, EscherProperties.BLIP__BRIGHTNESSSETTING, EscherProperties.BLIP__BLIPFLAGS, EscherProperties.BLIP__CROPFROMRIGHT, EscherProperties.BLIP__CROPFROMBOTTOM, EscherProperties.LINESTYLE__ARROWHEADSOK, 501, 496, 491, 485, 480, 475, EscherProperties.LINESTYLE__LINEJOINSTYLE, EscherProperties.LINESTYLE__LINEENDARROWHEAD, EscherProperties.LINESTYLE__LINEMITERLIMIT, EscherProperties.LINESTYLE__FILLWIDTH, EscherProperties.LINESTYLE__CRMOD, 446, 442, 437, CFRuleRecord.sid, 428, 424, 420, 416, EscherProperties.FILL__SHADETYPE, EscherProperties.FILL__ORIGINX, EscherProperties.FILL__RECTBOTTOM, 400, EscherProperties.FILL__FOCUS, EscherProperties.FILL__BLIPFLAGS, EscherProperties.FILL__BACKOPACITY, EscherProperties.FILL__FILLCOLOR, EscherProperties.GEOMETRY__GEOTEXTOK, 377, 374, 370, 367, 363, 360, 357, 354, 350, 347, 344, 341, 338, EscherProperties.GEOMETRY__ADJUST9VALUE, EscherProperties.GEOMETRY__ADJUST6VALUE, EscherProperties.GEOMETRY__ADJUST3VALUE, EscherProperties.GEOMETRY__SEGMENTINFO, EscherProperties.GEOMETRY__BOTTOM, EscherProperties.GEOMETRY__LEFT, EscherProperties.BLIP__PICTUREBILEVEL, 315, 312, 310, 307, 304, 302, 299, 297, 294, 292, 289, 287, 285, 282, 280, 278, 275, EscherProperties.BLIP__PRINTFLAGS, EscherProperties.BLIP__PRINTBLIP, EscherProperties.BLIP__PICTUREFILLMOD, EscherProperties.BLIP__PICTUREID, EscherProperties.BLIP__BRIGHTNESSSETTING, EscherProperties.BLIP__TRANSPARENTCOLOR, EscherProperties.BLIP__BLIPFILENAME, EscherProperties.BLIP__CROPFROMRIGHT};
    public static final byte[] A01 = {9, 11, 12, 13, 13, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24};

    public static void A00(int[] iArr, int minY, int i10, int minX, int i11, int i12, int i13) {
        int stack_start = minY - 1;
        int maxY = i10 - 1;
        int stack_start2 = (minX * 2) + 1;
        short s10 = A02[minX];
        byte b10 = A01[minX];
        int[] iArr2 = new int[stack_start2];
        long j10 = 0;
        if (i13 == 1) {
            int i14 = (i12 * i10) / i11;
            int i15 = ((i12 + 1) * i10) / i11;
            while (i14 < i15) {
                long j11 = j10;
                long j12 = j10;
                long j13 = j10;
                long j14 = j10;
                long j15 = j10;
                long j16 = j10;
                long j17 = j10;
                long j18 = j10;
                int wm = minY * i14;
                for (int i16 = 0; i16 <= minX; i16++) {
                    iArr2[i16] = iArr[wm];
                    j18 += (long) (((iArr[wm] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) * (i16 + 1));
                    j17 += (long) (((iArr[wm] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) * (i16 + 1));
                    j16 += (long) ((iArr[wm] & FunctionEval.FunctionID.EXTERNAL_FUNC) * (i16 + 1));
                    j12 += (long) ((iArr[wm] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j11 += (long) ((iArr[wm] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j10 += (long) (iArr[wm] & FunctionEval.FunctionID.EXTERNAL_FUNC);
                }
                for (int i17 = 1; i17 <= minX; i17++) {
                    if (i17 <= stack_start) {
                        wm++;
                    }
                    iArr2[i17 + minX] = iArr[wm];
                    j18 += (long) (((iArr[wm] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) * ((minX + 1) - i17));
                    j17 += (long) (((iArr[wm] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) * ((minX + 1) - i17));
                    j16 += (long) ((iArr[wm] & FunctionEval.FunctionID.EXTERNAL_FUNC) * ((minX + 1) - i17));
                    j15 += (long) ((iArr[wm] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j14 += (long) ((iArr[wm] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j13 += (long) (iArr[wm] & FunctionEval.FunctionID.EXTERNAL_FUNC);
                }
                int hm = minX;
                int i18 = minX;
                if (i18 > stack_start) {
                    i18 = stack_start;
                }
                int i19 = (i14 * minY) + i18;
                int i20 = i14 * minY;
                for (int i21 = 0; i21 < minY; i21++) {
                    iArr[i20] = (int) (((long) (iArr[i20] & (-16777216))) | ((((((long) s10) * j18) >>> b10) & 255) << 16) | ((((((long) s10) * j17) >>> b10) & 255) << 8) | (((((long) s10) * j16) >>> b10) & 255));
                    i20++;
                    long j19 = j18 - j12;
                    long j20 = j17 - j11;
                    long j21 = j16 - j10;
                    int i22 = (hm + stack_start2) - minX;
                    if (i22 >= stack_start2) {
                        i22 -= stack_start2;
                    }
                    long j22 = j12 - ((long) ((iArr2[i22] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j23 = j11 - ((long) ((iArr2[i22] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j24 = j10 - ((long) (iArr2[i22] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    int stack_i = i18;
                    if (stack_i < stack_start) {
                        i19++;
                        i18++;
                    }
                    iArr2[i22] = iArr[i19];
                    long j25 = j15 + ((long) ((iArr[i19] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j26 = j14 + ((long) ((iArr[i19] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j27 = j13 + ((long) (iArr[i19] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j18 = j19 + j25;
                    j17 = j20 + j26;
                    j16 = j21 + j27;
                    hm++;
                    if (hm >= stack_start2) {
                        hm = 0;
                    }
                    j12 = j22 + ((long) ((iArr2[hm] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j11 = j23 + ((long) ((iArr2[hm] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j10 = j24 + ((long) (iArr2[hm] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j15 = j25 - ((long) ((iArr2[hm] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j14 = j26 - ((long) ((iArr2[hm] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j13 = j27 - ((long) (iArr2[hm] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                i14++;
                j10 = 0;
            }
            return;
        }
        if (i13 == 2) {
            int i23 = ((i12 + 1) * minY) / i11;
            for (int maxX = (i12 * minY) / i11; maxX < i23; maxX++) {
                long j28 = 0;
                long j29 = 0;
                long j30 = 0;
                long j31 = 0;
                long j32 = 0;
                long j33 = 0;
                long j34 = 0;
                long j35 = 0;
                long j36 = 0;
                int wm2 = maxX;
                for (int i24 = 0; i24 <= minX; i24++) {
                    iArr2[i24] = iArr[wm2];
                    int maxX2 = i24 + 1;
                    j36 += (long) (((iArr[wm2] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) * maxX2);
                    int maxX3 = i24 + 1;
                    j35 += (long) (((iArr[wm2] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) * maxX3);
                    int maxX4 = i24 + 1;
                    j34 += (long) ((iArr[wm2] & FunctionEval.FunctionID.EXTERNAL_FUNC) * maxX4);
                    j30 += (long) ((iArr[wm2] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j29 += (long) ((iArr[wm2] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j28 += (long) (iArr[wm2] & FunctionEval.FunctionID.EXTERNAL_FUNC);
                }
                for (int i25 = 1; i25 <= minX; i25++) {
                    if (i25 <= maxY) {
                        wm2 += minY;
                    }
                    int maxX5 = i25 + minX;
                    iArr2[maxX5] = iArr[wm2];
                    int maxX6 = minX + 1;
                    j36 += (long) (((iArr[wm2] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) * (maxX6 - i25));
                    int maxX7 = minX + 1;
                    j35 += (long) (((iArr[wm2] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) * (maxX7 - i25));
                    int maxX8 = minX + 1;
                    j34 += (long) ((iArr[wm2] & FunctionEval.FunctionID.EXTERNAL_FUNC) * (maxX8 - i25));
                    j33 += (long) ((iArr[wm2] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j32 += (long) ((iArr[wm2] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                    j31 += (long) (iArr[wm2] & FunctionEval.FunctionID.EXTERNAL_FUNC);
                }
                int hm2 = minX;
                int maxX9 = minX;
                if (maxX9 > maxY) {
                    maxX9 = maxY;
                }
                int i26 = (maxX9 * minY) + maxX;
                int i27 = 0;
                int i28 = maxX;
                while (maxX < i10) {
                    iArr[i28] = (int) (((long) (iArr[i28] & (-16777216))) | ((((((long) s10) * j36) >>> b10) & 255) << 16) | ((((((long) s10) * j35) >>> b10) & 255) << 8) | (((((long) s10) * j34) >>> b10) & 255));
                    i28 += minY;
                    long j37 = j36 - j30;
                    long j38 = j35 - j29;
                    long j39 = j34 - j28;
                    int i29 = (hm2 + stack_start2) - minX;
                    if (i29 >= stack_start2) {
                        i29 -= stack_start2;
                    }
                    long j40 = j30 - ((long) ((iArr2[i29] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    int i30 = iArr2[i29] >>> 8;
                    int stack_i2 = A00[6].length();
                    if (stack_i2 == 32) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A00;
                    strArr[4] = "HCa5035dRrOf81uK3m7JlCVGCAp7HBN4";
                    strArr[0] = "Ud450kDERfsWS88AUosonNdTbqfcWCTD";
                    long j41 = j29 - ((long) (i30 & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j42 = j28 - ((long) (iArr2[i29] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    int stack_i3 = maxX9;
                    if (stack_i3 < maxY) {
                        i26 += minY;
                        maxX9++;
                    }
                    iArr2[i29] = iArr[i26];
                    long j43 = j33 + ((long) ((iArr[i26] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j44 = j32 + ((long) ((iArr[i26] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    long j45 = j31 + ((long) (iArr[i26] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j36 = j37 + j43;
                    j35 = j38 + j44;
                    j34 = j39 + j45;
                    hm2++;
                    if (hm2 >= stack_start2) {
                        hm2 = 0;
                    }
                    j30 = j40 + ((long) ((iArr2[hm2] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j29 = j41 + ((long) ((iArr2[hm2] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j28 = j42 + ((long) (iArr2[hm2] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j33 = j43 - ((long) ((iArr2[hm2] >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j32 = j44 - ((long) ((iArr2[hm2] >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    j31 = j45 - ((long) (iArr2[hm2] & FunctionEval.FunctionID.EXTERNAL_FUNC));
                    i27++;
                }
            }
        }
    }

    public final Bitmap A02(Bitmap bitmap, float f10) {
        int w10 = bitmap.getWidth();
        int h10 = bitmap.getHeight();
        try {
            int[] iArr = new int[w10 * h10];
            bitmap.getPixels(iArr, 0, w10, 0, 0, w10, h10);
            int i10 = LW.A00;
            ArrayList arrayList = new ArrayList(i10);
            ArrayList<JavaBlurProcess.BlurTask> vertical = new ArrayList<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                int h11 = h10;
                int cores = i11;
                arrayList.add(new LV(iArr, w10, h11, (int) f10, i10, cores, 1));
                h10 = h11;
                int cores2 = i11;
                vertical.add(new LV(iArr, w10, h10, (int) f10, i10, cores2, 2));
            }
            try {
                LW.A01.invokeAll(arrayList);
                try {
                    LW.A01.invokeAll(vertical);
                    try {
                        return Bitmap.createBitmap(iArr, w10, h10, Bitmap.Config.ARGB_8888);
                    } catch (OutOfMemoryError unused) {
                        return null;
                    }
                } catch (InterruptedException unused2) {
                    return null;
                }
            } catch (InterruptedException unused3) {
                return null;
            }
        } catch (OutOfMemoryError unused4) {
            return null;
        }
    }
}
