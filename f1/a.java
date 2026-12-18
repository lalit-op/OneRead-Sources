package f1;

import a.i;
import a.m;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m {
    public static final RectF J = new RectF();
    public static final Path K = new Path();

    public static Path W0(e eVar, Rect rect) {
        int iRound;
        float fHeight;
        float fWidth;
        Float[] fArr = eVar.f17412l;
        float fHeight2 = 0.125f;
        float fWidth2 = 0.7f;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth2 = rect.width();
                fWidth = fArr[0].floatValue();
            } else {
                fWidth = rect.width();
            }
            iRound = Math.round(fWidth * fWidth2);
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight2 = rect.height();
                fHeight = fArr[1].floatValue();
            }
            int iRound2 = Math.round(fHeight * fHeight2);
            float fHeight3 = rect.height() * 0.57f;
            Path path = K;
            path.moveTo(rect.left, rect.bottom);
            path.lineTo(rect.left, rect.top + fHeight3);
            RectF rectF = J;
            int i10 = rect.left;
            rectF.set(i10, rect.top + iRound2, (rect.width() * 1.04f) + i10, (fHeight3 - iRound2) + rect.top + fHeight3);
            path.arcTo(rectF, 180.0f, 90.0f);
            path.lineTo(rect.left + iRound, rect.top + iRound2);
            path.lineTo(rect.left + iRound, rect.top);
            float f10 = fHeight3 / 2.0f;
            path.lineTo(rect.right, rect.top + f10);
            path.lineTo(rect.left + iRound, rect.top + fHeight3);
            float f11 = fHeight3 - (iRound2 * 2);
            float f12 = f11 / 2.0f;
            path.lineTo(rect.left + iRound, rect.top + f10 + f12);
            float fHeight4 = f11 / rect.height();
            rectF.set((rect.width() * fHeight4) + rect.left, rect.top + f10 + f12, i.b(1.14f, fHeight4, rect.width(), rect.left), ((rect.top + fHeight3) + fHeight3) - (f10 + f12));
            path.arcTo(rectF, 270.0f, -90.0f);
            path.lineTo((rect.width() * fHeight4) + rect.left, rect.bottom);
            path.close();
            return path;
        }
        iRound = Math.round(rect.width() * 0.7f);
        fHeight = rect.height();
        int iRound3 = Math.round(fHeight * fHeight2);
        float fHeight5 = rect.height() * 0.57f;
        Path path2 = K;
        path2.moveTo(rect.left, rect.bottom);
        path2.lineTo(rect.left, rect.top + fHeight5);
        RectF rectF2 = J;
        int i11 = rect.left;
        rectF2.set(i11, rect.top + iRound3, (rect.width() * 1.04f) + i11, (fHeight5 - iRound3) + rect.top + fHeight5);
        path2.arcTo(rectF2, 180.0f, 90.0f);
        path2.lineTo(rect.left + iRound, rect.top + iRound3);
        path2.lineTo(rect.left + iRound, rect.top);
        float f13 = fHeight5 / 2.0f;
        path2.lineTo(rect.right, rect.top + f13);
        path2.lineTo(rect.left + iRound, rect.top + fHeight5);
        float f14 = fHeight5 - (iRound3 * 2);
        float f15 = f14 / 2.0f;
        path2.lineTo(rect.left + iRound, rect.top + f13 + f15);
        float fHeight6 = f14 / rect.height();
        rectF2.set((rect.width() * fHeight6) + rect.left, rect.top + f13 + f15, i.b(1.14f, fHeight6, rect.width(), rect.left), ((rect.top + fHeight5) + fHeight5) - (f13 + f15));
        path2.arcTo(rectF2, 270.0f, -90.0f);
        path2.lineTo((rect.width() * fHeight6) + rect.left, rect.bottom);
        path2.close();
        return path2;
    }

    public static Path X0(e eVar, Rect rect) {
        float fRound;
        float fRound2;
        float fRound3;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fRound = fArr[0].floatValue() * rect.width();
            } else {
                fRound = Math.round(rect.width() * 0.43f);
            }
            if (fArr.length < 2 || fArr[1] == null) {
                fRound2 = Math.round(rect.width() * 0.86f);
            } else {
                fRound2 = fArr[1].floatValue() * rect.width();
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fRound3 = fArr[2].floatValue() * rect.height();
            }
            float fWidth = rect.width() - fRound;
            float fWidth2 = fWidth - ((rect.width() - fRound2) * 2.0f);
            Path path = K;
            path.moveTo((rect.left + fRound2) - fWidth2, rect.top + fRound3);
            path.lineTo(rect.left + fRound, rect.top + fRound3);
            path.lineTo(rect.right - (fWidth / 2.0f), rect.top);
            path.lineTo(rect.right, rect.top + fRound3);
            path.lineTo(rect.left + fRound2, rect.top + fRound3);
            path.lineTo(rect.left + fRound2, rect.bottom);
            path.lineTo(rect.left, rect.bottom);
            float fHeight = (rect.height() * fWidth2) / rect.width();
            path.lineTo(rect.left, rect.bottom - fHeight);
            path.lineTo((rect.left + fRound2) - (fWidth - ((rect.width() - fRound2) * 2.0f)), rect.bottom - fHeight);
            path.close();
            return path;
        }
        fRound = Math.round(rect.width() * 0.43f);
        fRound2 = Math.round(rect.width() * 0.86f);
        fRound3 = Math.round(rect.height() * 0.28f);
        float fWidth3 = rect.width() - fRound;
        float fWidth4 = fWidth3 - ((rect.width() - fRound2) * 2.0f);
        Path path2 = K;
        path2.moveTo((rect.left + fRound2) - fWidth4, rect.top + fRound3);
        path2.lineTo(rect.left + fRound, rect.top + fRound3);
        path2.lineTo(rect.right - (fWidth3 / 2.0f), rect.top);
        path2.lineTo(rect.right, rect.top + fRound3);
        path2.lineTo(rect.left + fRound2, rect.top + fRound3);
        path2.lineTo(rect.left + fRound2, rect.bottom);
        path2.lineTo(rect.left, rect.bottom);
        float fHeight2 = (rect.height() * fWidth4) / rect.width();
        path2.lineTo(rect.left, rect.bottom - fHeight2);
        path2.lineTo((rect.left + fRound2) - (fWidth3 - ((rect.width() - fRound2) * 2.0f)), rect.bottom - fHeight2);
        path2.close();
        return path2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048 A[PHI: r2 r3
  0x0048: PHI (r2v1 float) = (r2v0 float), (r2v0 float), (r2v6 float), (r2v6 float) binds: [B:3:0x000d, B:5:0x0011, B:20:0x003c, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0048: PHI (r3v1 float) = (r3v0 float), (r3v0 float), (r3v6 float), (r3v6 float) binds: [B:3:0x000d, B:5:0x0011, B:20:0x003c, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    public static Path Y0(e eVar, Rect rect) {
        float fFloatValue;
        Float f10;
        Float f11;
        Float[] fArr = eVar.f17412l;
        float f12 = 0.25f;
        float fFloatValue2 = 180.0f;
        float f13 = 0.0f;
        if (fArr == null || fArr.length < 1) {
            fFloatValue = 100;
        } else {
            Float f14 = fArr[0];
            if (f14 != null) {
                fFloatValue2 = f14.floatValue() * 0.3295496f;
                if (fFloatValue2 < 0.0f) {
                    fFloatValue2 += 360.0f;
                }
            }
            if (fArr.length >= 2 && (f11 = fArr[1]) != null) {
                float fFloatValue3 = f11.floatValue() * 0.3295496f;
                if (fFloatValue3 < 0.0f) {
                    fFloatValue3 += 360.0f;
                }
                f13 = fFloatValue3;
            }
            if (fArr.length < 3 || (f10 = fArr[2]) == null) {
                fFloatValue = 100;
            } else {
                fFloatValue = f10.floatValue();
                f12 = 100;
            }
        }
        float f15 = fFloatValue * f12;
        float f16 = 50;
        Path path = K;
        double d = f16;
        double d10 = (((double) fFloatValue2) * 3.141592653589793d) / 180.0d;
        path.moveTo((float) (Math.cos(d10) * d), (float) (Math.sin(d10) * d));
        RectF rectF = J;
        float f17 = -f16;
        rectF.set(f17, f17, f16, f16);
        float f18 = (f13 - fFloatValue2) + 360.0f;
        path.arcTo(rectF, fFloatValue2, f18 % 360.0f);
        float f19 = 100 * 0.125f;
        double d11 = f16 + f19;
        double d12 = (((double) f13) * 3.141592653589793d) / 180.0d;
        path.lineTo((float) (Math.cos(d12) * d11), (float) (d11 * Math.sin(d12)));
        double d13 = (f16 + f15) * 0.5f;
        double d14 = (((double) (30.0f + f13)) * 3.141592653589793d) / 180.0d;
        path.lineTo((float) (Math.cos(d14) * d13), (float) (Math.sin(d14) * d13));
        double d15 = f15 - f19;
        path.lineTo((float) (Math.cos(d12) * d15), (float) (Math.sin(d12) * d15));
        float f20 = -f15;
        rectF.set(f20, f20, f15, f15);
        path.arcTo(rectF, f13, (-f18) % 360.0f);
        path.close();
        Matrix matrix = new Matrix();
        matrix.postScale(rect.width() / 100.0f, rect.height() / 100.0f);
        path.transform(matrix);
        path.offset(rect.centerX(), rect.centerY());
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    public static ArrayList Z0(e eVar, Rect rect) {
        float fRound;
        float fRound2;
        float fHeight;
        float f10;
        float fRound3;
        float f11;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fRound = fArr[0].floatValue() * rect.width();
            } else {
                fRound = Math.round(rect.width() * 0.6f);
            }
            if (fArr.length < 2 || fArr[1] == null) {
                fRound2 = Math.round(rect.width() * 0.9f);
            } else {
                fRound2 = fArr[1].floatValue() * rect.width();
            }
            if (fArr.length < 3 || fArr[2] == null) {
                fHeight = rect.height();
                f10 = 0.66667f;
            } else {
                fRound3 = fArr[2].floatValue() * rect.height();
            }
            float fWidth = rect.width() * 0.4f;
            float fWidth2 = rect.width() - fRound;
            f11 = fWidth - ((fWidth - (fRound2 - fRound)) * 2.0f);
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            float fHeight2 = rect.height() - fRound3;
            float f12 = fWidth2 / 2.0f;
            float f13 = f11 / 2.0f;
            float fWidth3 = ((rect.width() - f12) - f13) / 2.0f;
            float fHeight3 = rect.height();
            path.moveTo(rect.left, rect.bottom);
            RectF rectF = J;
            float f14 = rect.left;
            float f15 = rect.top;
            float f16 = fWidth3 * 2.0f;
            float f17 = 2.0f * fHeight3;
            rectF.set(f14, f15, f14 + f16, f15 + f17);
            path.arcTo(rectF, 180.0f, 90.0f);
            path.lineTo(rect.left + fWidth3 + f11, rect.top);
            float f18 = rect.left;
            float f19 = rect.top;
            rectF.set(f18 + f11, f19, f18 + f16 + f11, f19 + f17);
            path.arcTo(rectF, 270.0f, -90.0f);
            path.close();
            arrayList.add(path);
            Path path2 = new Path();
            path2.moveTo(rect.left + fWidth3, rect.top);
            double d = fHeight3;
            double d10 = fHeight2;
            double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(fWidth3, 2.0d)) / Math.pow(d, 2.0d));
            int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
            float f20 = rect.left;
            float f21 = rect.top;
            rectF.set(f20, f21, f20 + f16, f21 + f17);
            path2.arcTo(rectF, 270.0f, iAtan);
            float f22 = (float) dSqrt;
            path2.setLastPoint(rect.left + fWidth3 + f22, rect.bottom - fHeight2);
            path2.lineTo((((rect.left + fWidth3) + f22) + f13) - f12, rect.bottom - fHeight2);
            path2.lineTo(rect.right - f12, rect.bottom);
            path2.lineTo(rect.left + fWidth3 + f22 + f13 + f12, rect.bottom - fHeight2);
            path2.lineTo(rect.left + fWidth3 + f22 + f11, rect.bottom - fHeight2);
            float f23 = rect.left;
            float f24 = rect.top;
            rectF.set(f23 + f11, f24, f23 + f16 + f11, f17 + f24);
            path2.arcTo(rectF, iAtan + 270, -iAtan);
            path2.close();
            arrayList.add(path2);
            return arrayList;
        }
        fRound = Math.round(rect.width() * 0.6f);
        fRound2 = Math.round(rect.width() * 0.9f);
        fHeight = rect.height();
        f10 = 0.666667f;
        fRound3 = Math.round(fHeight * f10);
        float fWidth4 = rect.width() * 0.4f;
        float fWidth5 = rect.width() - fRound;
        f11 = fWidth4 - ((fWidth4 - (fRound2 - fRound)) * 2.0f);
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        float fHeight4 = rect.height() - fRound3;
        float f110 = fWidth5 / 2.0f;
        float f111 = f11 / 2.0f;
        float fWidth6 = ((rect.width() - f110) - f111) / 2.0f;
        float fHeight5 = rect.height();
        path.moveTo(rect.left, rect.bottom);
        RectF rectF2 = J;
        float f112 = rect.left;
        float f113 = rect.top;
        float f114 = fWidth6 * 2.0f;
        float f115 = 2.0f * fHeight5;
        rectF2.set(f112, f113, f112 + f114, f113 + f115);
        path.arcTo(rectF2, 180.0f, 90.0f);
        path.lineTo(rect.left + fWidth6 + f11, rect.top);
        float f116 = rect.left;
        float f117 = rect.top;
        rectF2.set(f116 + f11, f117, f116 + f114 + f11, f117 + f115);
        path.arcTo(rectF2, 270.0f, -90.0f);
        path.close();
        arrayList.add(path);
        Path path3 = new Path();
        path3.moveTo(rect.left + fWidth6, rect.top);
        double d11 = fHeight5;
        double d12 = fHeight4;
        double dSqrt2 = Math.sqrt(((Math.pow(d11, 2.0d) - Math.pow(d12, 2.0d)) * Math.pow(fWidth6, 2.0d)) / Math.pow(d11, 2.0d));
        int iAtan2 = (int) ((Math.atan(dSqrt2 / d12) * 180.0d) / 3.141592653589793d);
        float f25 = rect.left;
        float f26 = rect.top;
        rectF2.set(f25, f26, f25 + f114, f26 + f115);
        path3.arcTo(rectF2, 270.0f, iAtan2);
        float f27 = (float) dSqrt2;
        path3.setLastPoint(rect.left + fWidth6 + f27, rect.bottom - fHeight4);
        path3.lineTo((((rect.left + fWidth6) + f27) + f111) - f110, rect.bottom - fHeight4);
        path3.lineTo(rect.right - f110, rect.bottom);
        path3.lineTo(rect.left + fWidth6 + f27 + f111 + f110, rect.bottom - fHeight4);
        path3.lineTo(rect.left + fWidth6 + f27 + f11, rect.bottom - fHeight4);
        float f28 = rect.left;
        float f29 = rect.top;
        rectF2.set(f28 + f11, f29, f28 + f114 + f11, f115 + f29);
        path3.arcTo(rectF2, iAtan2 + 270, -iAtan2);
        path3.close();
        arrayList.add(path3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b7  */
    public static ArrayList a1(e eVar, Rect rect) {
        float fRound;
        float fRound2;
        float fRound3;
        float f10;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fRound = fArr[0].floatValue() * rect.height();
            } else {
                fRound = Math.round(rect.height() * 0.6f);
            }
            if (fArr.length < 2 || fArr[1] == null) {
                fRound2 = Math.round(rect.height() * 0.9f);
            } else {
                fRound2 = fArr[1].floatValue() * rect.height();
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fRound3 = fArr[2].floatValue() * rect.width();
            }
            float fHeight = rect.height() * 0.4f;
            float fHeight2 = rect.height() - fRound;
            f10 = fHeight - ((fHeight - (fRound2 - fRound)) * 2.0f);
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            float fWidth = rect.width() * 2;
            float f11 = fHeight2 / 2.0f;
            float f12 = f10 / 2.0f;
            float f13 = (rect.bottom - f11) - f12;
            float f14 = rect.top;
            float f15 = f13 - f14;
            float f16 = f15 / 2.0f;
            path.moveTo(rect.right, f14 + f16);
            double d = fWidth / 2.0f;
            float f17 = f10;
            double d10 = fRound3;
            double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(f16, 2.0d)) / Math.pow(d, 2.0d));
            int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
            RectF rectF = J;
            float f18 = rect.right;
            float f19 = rect.top;
            rectF.set(f18 - fWidth, f19, f18, f19 + f15);
            float f20 = iAtan;
            path.arcTo(rectF, 0.0f, f20);
            float f21 = (int) dSqrt;
            path.setLastPoint(rect.left + fRound3, rect.top + f16 + f21);
            path.lineTo(rect.left + fRound3, (((rect.top + f16) + f21) + f12) - f11);
            path.lineTo(rect.left, rect.bottom - f11);
            path.lineTo(rect.left + fRound3, rect.top + f16 + f21 + f12 + f11);
            path.lineTo(rect.left + fRound3, rect.top + f16 + f21 + f17);
            float f22 = rect.right;
            float f23 = rect.top;
            rectF.set(f22 - fWidth, f23 + f17, f22, f23 + f15 + f17);
            path.arcTo(rectF, f20, -iAtan);
            path.close();
            arrayList.add(path);
            Path path2 = new Path();
            path2.moveTo(rect.left, rect.top);
            float f24 = rect.right;
            float f25 = rect.top;
            rectF.set(f24 - fWidth, f25, f24, f25 + f15);
            path2.arcTo(rectF, 270.0f, 90.0f);
            path2.lineTo(rect.right, rect.top + f16 + f17);
            float f26 = rect.right;
            float f27 = rect.top;
            rectF.set(f26 - fWidth, f27 + f17, f26, f27 + f15 + f17);
            path2.arcTo(rectF, 0.0f, -90.0f);
            path2.close();
            arrayList.add(path2);
            return arrayList;
        }
        fRound = Math.round(rect.height() * 0.6f);
        fRound2 = Math.round(rect.height() * 0.9f);
        fRound3 = Math.round(rect.width() * 0.66667f);
        float fHeight3 = rect.height() * 0.4f;
        float fHeight4 = rect.height() - fRound;
        f10 = fHeight3 - ((fHeight3 - (fRound2 - fRound)) * 2.0f);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        float fWidth2 = rect.width() * 2;
        float f110 = fHeight4 / 2.0f;
        float f111 = f10 / 2.0f;
        float f112 = (rect.bottom - f110) - f111;
        float f113 = rect.top;
        float f114 = f112 - f113;
        float f115 = f114 / 2.0f;
        path.moveTo(rect.right, f113 + f115);
        double d11 = fWidth2 / 2.0f;
        float f116 = f10;
        double d12 = fRound3;
        double dSqrt2 = Math.sqrt(((Math.pow(d11, 2.0d) - Math.pow(d12, 2.0d)) * Math.pow(f115, 2.0d)) / Math.pow(d11, 2.0d));
        int iAtan2 = (int) ((Math.atan(dSqrt2 / d12) * 180.0d) / 3.141592653589793d);
        RectF rectF2 = J;
        float f117 = rect.right;
        float f118 = rect.top;
        rectF2.set(f117 - fWidth2, f118, f117, f118 + f114);
        float f28 = iAtan2;
        path.arcTo(rectF2, 0.0f, f28);
        float f29 = (int) dSqrt2;
        path.setLastPoint(rect.left + fRound3, rect.top + f115 + f29);
        path.lineTo(rect.left + fRound3, (((rect.top + f115) + f29) + f111) - f110);
        path.lineTo(rect.left, rect.bottom - f110);
        path.lineTo(rect.left + fRound3, rect.top + f115 + f29 + f111 + f110);
        path.lineTo(rect.left + fRound3, rect.top + f115 + f29 + f116);
        float f210 = rect.right;
        float f211 = rect.top;
        rectF2.set(f210 - fWidth2, f211 + f116, f210, f211 + f114 + f116);
        path.arcTo(rectF2, f28, -iAtan2);
        path.close();
        arrayList.add(path);
        Path path3 = new Path();
        path3.moveTo(rect.left, rect.top);
        float f212 = rect.right;
        float f213 = rect.top;
        rectF2.set(f212 - fWidth2, f213, f212, f213 + f114);
        path3.arcTo(rectF2, 270.0f, 90.0f);
        path3.lineTo(rect.right, rect.top + f115 + f116);
        float f214 = rect.right;
        float f215 = rect.top;
        rectF2.set(f214 - fWidth2, f215 + f116, f214, f215 + f114 + f116);
        path3.arcTo(rectF2, 0.0f, -90.0f);
        path3.close();
        arrayList.add(path3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b7  */
    public static ArrayList b1(e eVar, Rect rect) {
        float fRound;
        float fRound2;
        float fRound3;
        float f10;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fRound = fArr[0].floatValue() * rect.height();
            } else {
                fRound = Math.round(rect.height() * 0.6f);
            }
            if (fArr.length < 2 || fArr[1] == null) {
                fRound2 = Math.round(rect.height() * 0.9f);
            } else {
                fRound2 = fArr[1].floatValue() * rect.height();
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fRound3 = fArr[2].floatValue() * rect.width();
            }
            float fHeight = rect.height() * 0.4f;
            float fHeight2 = rect.height() - fRound;
            f10 = fHeight - ((fHeight - (fRound2 - fRound)) * 2.0f);
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            float fWidth = rect.width() - fRound3;
            float fWidth2 = rect.width() * 2;
            float f11 = fHeight2 / 2.0f;
            float f12 = f10 / 2.0f;
            float f13 = (rect.bottom - f11) - f12;
            float f14 = rect.top;
            float f15 = f13 - f14;
            path.moveTo(rect.right, f14);
            RectF rectF = J;
            float f16 = rect.left;
            float f17 = rect.top;
            rectF.set(f16, f17, f16 + fWidth2, f17 + f15);
            path.arcTo(rectF, 270.0f, -90.0f);
            float f18 = f15 / 2.0f;
            path.lineTo(rect.left, rect.top + f18 + f10);
            float f19 = rect.left;
            float f20 = rect.top;
            rectF.set(f19, f20 + f10, f19 + fWidth2, f20 + f15 + f10);
            path.arcTo(rectF, 180.0f, 90.0f);
            path.close();
            arrayList.add(path);
            Path path2 = new Path();
            path2.moveTo(rect.left, rect.top + f18);
            double d = fWidth2 / 2.0f;
            float f21 = f10;
            double d10 = fWidth;
            double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(f18, 2.0d)) / Math.pow(d, 2.0d));
            int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
            float f22 = rect.left;
            float f23 = rect.top;
            rectF.set(f22, f23, f22 + fWidth2, f23 + f15);
            path2.arcTo(rectF, 180.0f, -iAtan);
            float f24 = (int) dSqrt;
            path2.setLastPoint(rect.right - fWidth, rect.top + f18 + f24);
            path2.lineTo(rect.right - fWidth, (((rect.top + f18) + f24) + f12) - f11);
            path2.lineTo(rect.right, rect.bottom - f11);
            path2.lineTo(rect.right - fWidth, rect.top + f18 + f24 + f12 + f11);
            path2.lineTo(rect.right - fWidth, rect.top + f18 + f24 + f21);
            float f25 = rect.left;
            float f26 = rect.top;
            rectF.set(f25, f26 + f21, fWidth2 + f25, f26 + f15 + f21);
            path2.arcTo(rectF, 180 - iAtan, iAtan);
            path2.close();
            arrayList.add(path2);
            return arrayList;
        }
        fRound = Math.round(rect.height() * 0.6f);
        fRound2 = Math.round(rect.height() * 0.9f);
        fRound3 = Math.round(rect.width() * 0.66667f);
        float fHeight3 = rect.height() * 0.4f;
        float fHeight4 = rect.height() - fRound;
        f10 = fHeight3 - ((fHeight3 - (fRound2 - fRound)) * 2.0f);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        float fWidth3 = rect.width() - fRound3;
        float fWidth4 = rect.width() * 2;
        float f110 = fHeight4 / 2.0f;
        float f111 = f10 / 2.0f;
        float f112 = (rect.bottom - f110) - f111;
        float f113 = rect.top;
        float f114 = f112 - f113;
        path.moveTo(rect.right, f113);
        RectF rectF2 = J;
        float f115 = rect.left;
        float f116 = rect.top;
        rectF2.set(f115, f116, f115 + fWidth4, f116 + f114);
        path.arcTo(rectF2, 270.0f, -90.0f);
        float f117 = f114 / 2.0f;
        path.lineTo(rect.left, rect.top + f117 + f10);
        float f118 = rect.left;
        float f27 = rect.top;
        rectF2.set(f118, f27 + f10, f118 + fWidth4, f27 + f114 + f10);
        path.arcTo(rectF2, 180.0f, 90.0f);
        path.close();
        arrayList.add(path);
        Path path3 = new Path();
        path3.moveTo(rect.left, rect.top + f117);
        double d11 = fWidth4 / 2.0f;
        float f28 = f10;
        double d12 = fWidth3;
        double dSqrt2 = Math.sqrt(((Math.pow(d11, 2.0d) - Math.pow(d12, 2.0d)) * Math.pow(f117, 2.0d)) / Math.pow(d11, 2.0d));
        int iAtan2 = (int) ((Math.atan(dSqrt2 / d12) * 180.0d) / 3.141592653589793d);
        float f29 = rect.left;
        float f210 = rect.top;
        rectF2.set(f29, f210, f29 + fWidth4, f210 + f114);
        path3.arcTo(rectF2, 180.0f, -iAtan2);
        float f211 = (int) dSqrt2;
        path3.setLastPoint(rect.right - fWidth3, rect.top + f117 + f211);
        path3.lineTo(rect.right - fWidth3, (((rect.top + f117) + f211) + f111) - f110);
        path3.lineTo(rect.right, rect.bottom - f110);
        path3.lineTo(rect.right - fWidth3, rect.top + f117 + f211 + f111 + f110);
        path3.lineTo(rect.right - fWidth3, rect.top + f117 + f211 + f28);
        float f212 = rect.left;
        float f213 = rect.top;
        rectF2.set(f212, f213 + f28, fWidth4 + f212, f213 + f114 + f28);
        path3.arcTo(rectF2, 180 - iAtan2, iAtan2);
        path3.close();
        arrayList.add(path3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    public static ArrayList c1(e eVar, Rect rect) {
        float fRound;
        float fRound2;
        float fHeight;
        float f10;
        float fRound3;
        float f11;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fRound = fArr[0].floatValue() * rect.width();
            } else {
                fRound = Math.round(rect.width() * 0.6f);
            }
            if (fArr.length < 2 || fArr[1] == null) {
                fRound2 = Math.round(rect.width() * 0.9f);
            } else {
                fRound2 = fArr[1].floatValue() * rect.width();
            }
            if (fArr.length < 3 || fArr[2] == null) {
                fHeight = rect.height();
                f10 = 0.66667f;
            } else {
                fRound3 = fArr[2].floatValue() * rect.height();
            }
            float fWidth = rect.width() * 0.4f;
            float fWidth2 = rect.width() - fRound;
            f11 = fWidth - ((fWidth - (fRound2 - fRound)) * 2.0f);
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            float f12 = fWidth2 / 2.0f;
            float f13 = f11 / 2.0f;
            float fWidth3 = ((rect.width() - f12) - f13) / 2.0f;
            float fHeight2 = rect.height();
            path.moveTo(rect.left + fWidth3, rect.bottom);
            double d = fHeight2;
            double d10 = fRound3;
            double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(fWidth3, 2.0d)) / Math.pow(d, 2.0d));
            int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
            RectF rectF = J;
            float f14 = rect.left;
            float f15 = rect.top;
            float f16 = 2.0f * fWidth3;
            rectF.set(f14, f15 - fHeight2, f14 + f16, f15 + fHeight2);
            path.arcTo(rectF, 90.0f, -iAtan);
            float f17 = (float) dSqrt;
            path.setLastPoint(rect.left + fWidth3 + f17, rect.top + fRound3);
            path.lineTo((((rect.left + fWidth3) + f17) + f13) - f12, rect.top + fRound3);
            path.lineTo(rect.right - f12, rect.top);
            path.lineTo(rect.left + fWidth3 + f17 + f13 + f12, rect.top + fRound3);
            path.lineTo(rect.left + fWidth3 + f17 + f11, rect.top + fRound3);
            float f18 = rect.left;
            float f19 = rect.top;
            rectF.set(f18 + f11, f19 - fHeight2, f18 + f16 + f11, f19 + fHeight2);
            path.arcTo(rectF, 90 - iAtan, iAtan);
            path.close();
            arrayList.add(path);
            Path path2 = new Path();
            path2.moveTo(rect.left, rect.top);
            float f20 = rect.left;
            float f21 = rect.top;
            rectF.set(f20, f21 - fHeight2, f20 + f16, f21 + fHeight2);
            path2.arcTo(rectF, 180.0f, -90.0f);
            path2.lineTo(rect.left + fWidth3 + f11, rect.bottom);
            float f22 = rect.left;
            float f23 = rect.top;
            rectF.set(f22 + f11, f23 - fHeight2, f22 + f16 + f11, f23 + fHeight2);
            path2.arcTo(rectF, 90.0f, 90.0f);
            path2.close();
            arrayList.add(path2);
            return arrayList;
        }
        fRound = Math.round(rect.width() * 0.6f);
        fRound2 = Math.round(rect.width() * 0.9f);
        fHeight = rect.height();
        f10 = 0.33333f;
        fRound3 = Math.round(fHeight * f10);
        float fWidth4 = rect.width() * 0.4f;
        float fWidth5 = rect.width() - fRound;
        f11 = fWidth4 - ((fWidth4 - (fRound2 - fRound)) * 2.0f);
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        float f110 = fWidth5 / 2.0f;
        float f111 = f11 / 2.0f;
        float fWidth6 = ((rect.width() - f110) - f111) / 2.0f;
        float fHeight3 = rect.height();
        path.moveTo(rect.left + fWidth6, rect.bottom);
        double d11 = fHeight3;
        double d12 = fRound3;
        double dSqrt2 = Math.sqrt(((Math.pow(d11, 2.0d) - Math.pow(d12, 2.0d)) * Math.pow(fWidth6, 2.0d)) / Math.pow(d11, 2.0d));
        int iAtan2 = (int) ((Math.atan(dSqrt2 / d12) * 180.0d) / 3.141592653589793d);
        RectF rectF2 = J;
        float f112 = rect.left;
        float f113 = rect.top;
        float f114 = 2.0f * fWidth6;
        rectF2.set(f112, f113 - fHeight3, f112 + f114, f113 + fHeight3);
        path.arcTo(rectF2, 90.0f, -iAtan2);
        float f115 = (float) dSqrt2;
        path.setLastPoint(rect.left + fWidth6 + f115, rect.top + fRound3);
        path.lineTo((((rect.left + fWidth6) + f115) + f111) - f110, rect.top + fRound3);
        path.lineTo(rect.right - f110, rect.top);
        path.lineTo(rect.left + fWidth6 + f115 + f111 + f110, rect.top + fRound3);
        path.lineTo(rect.left + fWidth6 + f115 + f11, rect.top + fRound3);
        float f116 = rect.left;
        float f117 = rect.top;
        rectF2.set(f116 + f11, f117 - fHeight3, f116 + f114 + f11, f117 + fHeight3);
        path.arcTo(rectF2, 90 - iAtan2, iAtan2);
        path.close();
        arrayList.add(path);
        Path path3 = new Path();
        path3.moveTo(rect.left, rect.top);
        float f24 = rect.left;
        float f25 = rect.top;
        rectF2.set(f24, f25 - fHeight3, f24 + f114, f25 + fHeight3);
        path3.arcTo(rectF2, 180.0f, -90.0f);
        path3.lineTo(rect.left + fWidth6 + f11, rect.bottom);
        float f26 = rect.left;
        float f27 = rect.top;
        rectF2.set(f26 + f11, f27 - fHeight3, f26 + f114 + f11, f27 + fHeight3);
        path3.arcTo(rectF2, 90.0f, 90.0f);
        path3.close();
        arrayList.add(path3);
        return arrayList;
    }

    public static Path d1(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        float fWidth;
        float fHeight;
        float fWidth2;
        float fHeight2;
        Float[] fArr = eVar.f17412l;
        float fWidth3 = 0.375f;
        float fHeight3 = 0.83f;
        float fWidth4 = 0.25f;
        float fHeight4 = 0.67f;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fHeight4 = rect.height();
                fHeight = fArr[0].floatValue();
            } else {
                fHeight = rect.height();
            }
            iRound = Math.round(fHeight * fHeight4);
            if (fArr.length < 2 || fArr[1] == null) {
                fWidth2 = rect.width();
            } else {
                fWidth4 = rect.width();
                fWidth2 = fArr[1].floatValue();
            }
            iRound2 = Math.round(fWidth2 * fWidth4);
            if (fArr.length < 3 || fArr[2] == null) {
                fHeight2 = rect.height();
            } else {
                fHeight3 = rect.height();
                fHeight2 = fArr[2].floatValue();
            }
            iRound3 = Math.round(fHeight2 * fHeight3);
            if (fArr.length >= 4 && fArr[3] != null) {
                fWidth3 = rect.width();
                fWidth = fArr[3].floatValue();
            }
            int iRound4 = Math.round(fWidth * fWidth3);
            Path path = K;
            path.moveTo(rect.left, rect.top + iRound);
            path.lineTo(rect.left, rect.top);
            path.lineTo(rect.right, rect.top);
            path.lineTo(rect.right, rect.top + iRound);
            path.lineTo(rect.right - iRound4, rect.top + iRound);
            path.lineTo(rect.right - iRound4, rect.top + iRound3);
            path.lineTo(rect.right - iRound2, rect.top + iRound3);
            path.lineTo(rect.centerX(), rect.bottom);
            path.lineTo(rect.left + iRound2, rect.top + iRound3);
            path.lineTo(rect.left + iRound4, rect.top + iRound3);
            path.lineTo(rect.left + iRound4, rect.top + iRound);
            path.close();
            return path;
        }
        iRound = Math.round(rect.height() * 0.67f);
        iRound2 = Math.round(rect.width() * 0.25f);
        iRound3 = Math.round(rect.height() * 0.83f);
        fWidth = rect.width();
        int iRound5 = Math.round(fWidth * fWidth3);
        Path path2 = K;
        path2.moveTo(rect.left, rect.top + iRound);
        path2.lineTo(rect.left, rect.top);
        path2.lineTo(rect.right, rect.top);
        path2.lineTo(rect.right, rect.top + iRound);
        path2.lineTo(rect.right - iRound5, rect.top + iRound);
        path2.lineTo(rect.right - iRound5, rect.top + iRound3);
        path2.lineTo(rect.right - iRound2, rect.top + iRound3);
        path2.lineTo(rect.centerX(), rect.bottom);
        path2.lineTo(rect.left + iRound2, rect.top + iRound3);
        path2.lineTo(rect.left + iRound5, rect.top + iRound3);
        path2.lineTo(rect.left + iRound5, rect.top + iRound);
        path2.close();
        return path2;
    }

    public static Path e1(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        float fHeight;
        float fWidth;
        float fHeight2;
        float fWidth2;
        Float[] fArr = eVar.f17412l;
        float fHeight3 = 0.375f;
        float fWidth3 = 0.13f;
        float fHeight4 = 0.25f;
        float fWidth4 = 0.35f;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth4 = rect.width();
                fWidth = fArr[0].floatValue();
            } else {
                fWidth = rect.width();
            }
            iRound = Math.round(fWidth * fWidth4);
            if (fArr.length < 2 || fArr[1] == null) {
                fHeight2 = rect.height();
            } else {
                fHeight4 = rect.height();
                fHeight2 = fArr[1].floatValue();
            }
            iRound2 = Math.round(fHeight2 * fHeight4);
            if (fArr.length < 3 || fArr[2] == null) {
                fWidth2 = rect.width();
            } else {
                fWidth3 = rect.width();
                fWidth2 = fArr[2].floatValue();
            }
            iRound3 = Math.round(fWidth2 * fWidth3);
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight3 = rect.height();
                fHeight = fArr[3].floatValue();
            }
            int iRound4 = Math.round(fHeight * fHeight3);
            Path path = K;
            path.moveTo(rect.left + iRound, rect.bottom - iRound4);
            path.lineTo(rect.left + iRound3, rect.bottom - iRound4);
            path.lineTo(rect.left + iRound3, rect.bottom - iRound2);
            path.lineTo(rect.left, rect.centerY());
            path.lineTo(rect.left + iRound3, rect.top + iRound2);
            path.lineTo(rect.left + iRound3, rect.top + iRound4);
            path.lineTo(rect.left + iRound, rect.top + iRound4);
            path.lineTo(rect.left + iRound, rect.top);
            path.lineTo(rect.right - iRound, rect.top);
            path.lineTo(rect.right - iRound, rect.top + iRound4);
            path.lineTo(rect.right - iRound3, rect.top + iRound4);
            path.lineTo(rect.right - iRound3, rect.top + iRound2);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.right - iRound3, rect.bottom - iRound2);
            path.lineTo(rect.right - iRound3, rect.bottom - iRound4);
            path.lineTo(rect.right - iRound, rect.bottom - iRound4);
            path.lineTo(rect.right - iRound, rect.bottom);
            path.lineTo(rect.left + iRound, rect.bottom);
            path.close();
            return path;
        }
        iRound = Math.round(rect.width() * 0.35f);
        iRound2 = Math.round(rect.height() * 0.25f);
        iRound3 = Math.round(rect.width() * 0.13f);
        fHeight = rect.height();
        int iRound5 = Math.round(fHeight * fHeight3);
        Path path2 = K;
        path2.moveTo(rect.left + iRound, rect.bottom - iRound5);
        path2.lineTo(rect.left + iRound3, rect.bottom - iRound5);
        path2.lineTo(rect.left + iRound3, rect.bottom - iRound2);
        path2.lineTo(rect.left, rect.centerY());
        path2.lineTo(rect.left + iRound3, rect.top + iRound2);
        path2.lineTo(rect.left + iRound3, rect.top + iRound5);
        path2.lineTo(rect.left + iRound, rect.top + iRound5);
        path2.lineTo(rect.left + iRound, rect.top);
        path2.lineTo(rect.right - iRound, rect.top);
        path2.lineTo(rect.right - iRound, rect.top + iRound5);
        path2.lineTo(rect.right - iRound3, rect.top + iRound5);
        path2.lineTo(rect.right - iRound3, rect.top + iRound2);
        path2.lineTo(rect.right, rect.centerY());
        path2.lineTo(rect.right - iRound3, rect.bottom - iRound2);
        path2.lineTo(rect.right - iRound3, rect.bottom - iRound5);
        path2.lineTo(rect.right - iRound, rect.bottom - iRound5);
        path2.lineTo(rect.right - iRound, rect.bottom);
        path2.lineTo(rect.left + iRound, rect.bottom);
        path2.close();
        return path2;
    }

    public static Path f1(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        int iRound5;
        int iRound6;
        float fHeight;
        Float[] fArr = eVar.f17412l;
        float fHeight2 = 0.2f;
        if (fArr == null || fArr.length < 1) {
            int iRound7 = Math.round(((rect.height() * 0.2f) * 10.0f) / 7.0f);
            int iRound8 = Math.round(((rect.height() * 0.1f) * 10.0f) / 7.0f);
            iRound = Math.round(rect.width() * 0.3f * 0.7f);
            iRound2 = Math.round(rect.width() * 0.3f);
            int iRound9 = Math.round(rect.width() * 0.4f);
            iRound3 = iRound7;
            iRound4 = Math.round(rect.height() * 0.2f);
            iRound5 = iRound9;
            iRound6 = iRound8;
        } else {
            if (fArr[0] != null) {
                iRound3 = Math.round((((0.5f - fArr[0].floatValue()) * rect.height()) * 10.0f) / 7.0f);
                iRound2 = i.e(fArr[0], rect.width());
            } else {
                int iRound10 = Math.round(((rect.height() * 0.2f) * 10.0f) / 7.0f);
                iRound2 = Math.round(rect.width() * 0.3f);
                iRound3 = iRound10;
            }
            if (fArr.length < 2 || fArr[1] == null) {
                int iRound11 = Math.round(((rect.height() * 0.1f) * 10.0f) / 7.0f);
                iRound5 = Math.round(rect.width() * 0.4f);
                iRound6 = iRound11;
            } else {
                iRound6 = Math.round((((0.5f - fArr[1].floatValue()) * rect.height()) * 10.0f) / 7.0f);
                iRound5 = i.e(fArr[1], rect.width());
            }
            if (fArr.length < 3 || fArr[2] == null) {
                iRound = Math.round(rect.width() * 0.2f * 0.7f);
                fHeight = rect.height();
            } else {
                iRound = Math.round(fArr[2].floatValue() * rect.width() * 0.7f);
                fHeight2 = rect.height();
                fHeight = fArr[2].floatValue();
            }
            iRound4 = Math.round(fHeight * fHeight2);
        }
        Path path = K;
        path.moveTo(rect.left + iRound, (rect.bottom - iRound3) + iRound6);
        path.lineTo(rect.left + iRound, rect.bottom);
        path.lineTo(rect.left, rect.bottom - iRound3);
        int i10 = iRound3 * 2;
        path.lineTo(rect.left + iRound, rect.bottom - i10);
        path.lineTo(rect.left + iRound, (rect.bottom - iRound3) - iRound6);
        path.lineTo(rect.left + iRound5, (rect.bottom - iRound3) - iRound6);
        path.lineTo(rect.left + iRound5, rect.top + iRound4);
        path.lineTo(rect.left + iRound2, rect.top + iRound4);
        path.lineTo(rect.centerX(), rect.top);
        path.lineTo(rect.right - iRound2, rect.top + iRound4);
        path.lineTo(rect.right - iRound5, rect.top + iRound4);
        path.lineTo(rect.right - iRound5, (rect.bottom - iRound3) - iRound6);
        path.lineTo(rect.right - iRound, (rect.bottom - iRound3) - iRound6);
        path.lineTo(rect.right - iRound, rect.bottom - i10);
        path.lineTo(rect.right, rect.bottom - iRound3);
        path.lineTo(rect.right - iRound, rect.bottom);
        path.lineTo(rect.right - iRound, (rect.bottom - iRound3) + iRound6);
        path.close();
        return path;
    }

    public static Path g1(e eVar, Rect rect) {
        float fRound;
        float fHeight;
        float fRound2;
        float f10;
        float fRound3;
        float fWidth;
        float fHeight2;
        float fHeight3;
        float fWidth2;
        Float[] fArr = eVar.f17412l;
        float fWidth3 = 0.28f;
        float fHeight4 = 0.86f;
        float fHeight5 = 0.43f;
        if (fArr == null || fArr.length < 1) {
            fRound = Math.round(rect.width() * 0.43f);
            float fRound4 = Math.round(rect.width() * 0.86f);
            float fRound5 = Math.round(rect.height() * 0.28f);
            float fHeight6 = 0.43f * rect.height();
            fHeight = rect.height() * 0.86f;
            fRound2 = fRound5;
            f10 = fHeight6;
            fRound3 = fRound4;
            fWidth = 0.28f * rect.width();
        } else {
            if (fArr[0] != null) {
                fRound = fArr[0].floatValue() * rect.width();
                fHeight5 = rect.height();
                fHeight2 = fArr[0].floatValue();
            } else {
                fRound = Math.round(rect.width() * 0.43f);
                fHeight2 = rect.height();
            }
            f10 = fHeight2 * fHeight5;
            if (fArr.length < 2 || fArr[1] == null) {
                fRound3 = Math.round(rect.width() * 0.86f);
                fHeight3 = rect.height();
            } else {
                fRound3 = fArr[1].floatValue() * rect.width();
                fHeight4 = rect.height();
                fHeight3 = fArr[1].floatValue();
            }
            fHeight = fHeight3 * fHeight4;
            if (fArr.length < 3 || fArr[2] == null) {
                fRound2 = Math.round(rect.height() * 0.28f);
                fWidth2 = rect.width();
            } else {
                fRound2 = fArr[2].floatValue() * rect.height();
                fWidth3 = rect.width();
                fWidth2 = fArr[2].floatValue();
            }
            fWidth = fWidth2 * fWidth3;
        }
        float fHeight7 = rect.height() - f10;
        float fHeight8 = fHeight7 - ((rect.height() - fHeight) * 2.0f);
        Path path = K;
        path.moveTo(rect.left + fWidth, rect.top + fHeight);
        path.lineTo(rect.left + fWidth, rect.bottom);
        path.lineTo(rect.left, rect.bottom - (fHeight7 / 2.0f));
        path.lineTo(rect.left + fWidth, rect.top + f10);
        path.lineTo(rect.left + fWidth, (rect.top + fHeight) - fHeight8);
        float fWidth4 = rect.width() - fRound;
        path.lineTo((rect.left + fRound3) - (fWidth4 - ((rect.width() - fRound3) * 2.0f)), (rect.top + fHeight) - fHeight8);
        path.lineTo((rect.left + fRound3) - (fWidth4 - ((rect.width() - fRound3) * 2.0f)), rect.top + fRound2);
        path.lineTo(rect.left + fRound, rect.top + fRound2);
        path.lineTo(rect.right - (fWidth4 / 2.0f), rect.top);
        path.lineTo(rect.right, rect.top + fRound2);
        path.lineTo(rect.left + fRound3, rect.top + fRound2);
        path.lineTo(rect.left + fRound3, rect.top + fHeight);
        path.close();
        return path;
    }

    public static Path h1(e eVar, Rect rect) {
        int iRound;
        float fHeight;
        float fWidth;
        Float[] fArr = eVar.f17412l;
        float fHeight2 = 0.25f;
        float fWidth2 = 0.75f;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth2 = rect.width();
                fWidth = fArr[0].floatValue();
            } else {
                fWidth = rect.width();
            }
            iRound = Math.round(fWidth * fWidth2);
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight2 = rect.height();
                fHeight = fArr[1].floatValue();
            }
            int iRound2 = Math.round(fHeight * fHeight2);
            Path path = K;
            path.moveTo(rect.left, rect.bottom - iRound2);
            path.lineTo((((rect.width() - iRound) * (rect.height() - (iRound2 * 2))) / rect.height()) + rect.left, rect.centerY());
            path.lineTo(rect.left, rect.top + iRound2);
            path.lineTo(rect.left + iRound, rect.top + iRound2);
            path.lineTo(rect.left + iRound, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.left + iRound, rect.bottom);
            path.lineTo(rect.left + iRound, rect.bottom - iRound2);
            path.close();
            return path;
        }
        iRound = Math.round(rect.width() * 0.75f);
        fHeight = rect.height();
        int iRound3 = Math.round(fHeight * fHeight2);
        Path path2 = K;
        path2.moveTo(rect.left, rect.bottom - iRound3);
        path2.lineTo((((rect.width() - iRound) * (rect.height() - (iRound3 * 2))) / rect.height()) + rect.left, rect.centerY());
        path2.lineTo(rect.left, rect.top + iRound3);
        path2.lineTo(rect.left + iRound, rect.top + iRound3);
        path2.lineTo(rect.left + iRound, rect.top);
        path2.lineTo(rect.right, rect.centerY());
        path2.lineTo(rect.left + iRound, rect.bottom);
        path2.lineTo(rect.left + iRound, rect.bottom - iRound3);
        path2.close();
        return path2;
    }

    public static Path i1(e eVar, Rect rect) {
        int iE;
        int iRound;
        int iRound2;
        int iRound3;
        int iE2;
        int iRound4;
        int iE3;
        int iRound5;
        Float[] fArr = eVar.f17412l;
        if (fArr == null || fArr.length < 1) {
            int iRound6 = Math.round(rect.width() * 0.25f);
            int iRound7 = Math.round(rect.height() * 0.375f);
            int iRound8 = Math.round(rect.width() * 0.125f);
            int iRound9 = Math.round(rect.height() * 0.45f);
            int iRound10 = Math.round(rect.height() * 0.25f);
            int iRound11 = Math.round(rect.width() * 0.375f);
            int iRound12 = Math.round(rect.height() * 0.125f);
            iE = iRound6;
            iRound = Math.round(rect.width() * 0.45f);
            iRound2 = iRound9;
            iRound3 = iRound12;
            iE2 = iRound8;
            iRound4 = iRound11;
            iE3 = iRound7;
            iRound5 = iRound10;
        } else {
            if (fArr[0] != null) {
                iE = i.e(fArr[0], rect.width());
                iRound5 = i.e(fArr[0], rect.height());
            } else {
                int iRound13 = Math.round(rect.width() * 0.25f);
                iRound5 = Math.round(rect.height() * 0.25f);
                iE = iRound13;
            }
            if (fArr.length < 2 || fArr[1] == null) {
                int iRound14 = Math.round(rect.height() * 0.375f);
                iRound4 = Math.round(rect.width() * 0.375f);
                iE3 = iRound14;
            } else {
                iE3 = i.e(fArr[1], rect.height());
                iRound4 = i.e(fArr[1], rect.width());
            }
            if (fArr.length < 3 || fArr[2] == null) {
                int iRound15 = Math.round(rect.width() * 0.125f);
                iRound3 = Math.round(rect.height() * 0.125f);
                iE2 = iRound15;
            } else {
                iE2 = i.e(fArr[2], rect.width());
                iRound3 = i.e(fArr[2], rect.height());
            }
            if (fArr.length < 4 || fArr[3] == null) {
                iRound2 = Math.round(rect.height() * 0.45f);
                iRound = Math.round(rect.width() * 0.45f);
            } else {
                iRound2 = i.e(fArr[3], rect.height());
                iRound = i.e(fArr[3], rect.width());
            }
        }
        Path path = K;
        path.moveTo(rect.left + iE, rect.bottom - iRound2);
        path.lineTo(rect.left + iE2, rect.bottom - iRound2);
        path.lineTo(rect.left + iE2, rect.bottom - iE3);
        path.lineTo(rect.left, rect.centerY());
        path.lineTo(rect.left + iE2, rect.top + iE3);
        path.lineTo(rect.left + iE2, rect.top + iRound2);
        path.lineTo(rect.left + iE, rect.top + iRound2);
        path.lineTo(rect.left + iE, rect.top + iRound5);
        path.lineTo(rect.left + iRound, rect.top + iRound5);
        path.lineTo(rect.left + iRound, rect.top + iRound3);
        path.lineTo(rect.left + iRound4, rect.top + iRound3);
        path.lineTo(rect.centerX(), rect.top);
        path.lineTo(rect.right - iRound4, rect.top + iRound3);
        path.lineTo(rect.right - iRound, rect.top + iRound3);
        path.lineTo(rect.right - iRound, rect.top + iRound5);
        path.lineTo(rect.right - iE, rect.top + iRound5);
        path.lineTo(rect.right - iE, rect.top + iRound2);
        path.lineTo(rect.right - iE2, rect.top + iRound2);
        path.lineTo(rect.right - iE2, rect.top + iE3);
        path.lineTo(rect.right, rect.centerY());
        path.lineTo(rect.right - iE2, rect.bottom - iE3);
        path.lineTo(rect.right - iE2, rect.bottom - iRound2);
        path.lineTo(rect.right - iE, rect.bottom - iRound2);
        path.lineTo(rect.right - iE, rect.bottom - iRound5);
        path.lineTo(rect.right - iRound, rect.bottom - iRound5);
        path.lineTo(rect.right - iRound, rect.bottom - iRound3);
        path.lineTo(rect.right - iRound4, rect.bottom - iRound3);
        path.lineTo(rect.centerX(), rect.bottom);
        path.lineTo(rect.left + iRound4, rect.bottom - iRound3);
        path.lineTo(rect.left + iRound, rect.bottom - iRound3);
        path.lineTo(rect.left + iRound, rect.bottom - iRound5);
        path.lineTo(rect.left + iE, rect.bottom - iRound5);
        path.close();
        return path;
    }

    public static Path j1(e eVar, Rect rect) {
        int iRound;
        float fHeight;
        float fWidth;
        Float[] fArr = eVar.f17412l;
        float fHeight2 = 0.25f;
        float fWidth2 = 0.75f;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth2 = rect.width();
                fWidth = fArr[0].floatValue();
            } else {
                fWidth = rect.width();
            }
            iRound = Math.round(fWidth * fWidth2);
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight2 = rect.height();
                fHeight = fArr[1].floatValue();
            }
            int iRound2 = Math.round(fHeight * fHeight2);
            float fWidth3 = rect.width() * 0.03f;
            Path path = K;
            int i10 = rect.left;
            path.addRect(i10, rect.top + iRound2, i10 + fWidth3, rect.bottom - iRound2, Path.Direction.CW);
            int i11 = rect.left;
            path.addRect(i11 + (2.0f * fWidth3), rect.top + iRound2, (4.0f * fWidth3) + i11, rect.bottom - iRound2, Path.Direction.CW);
            float f10 = fWidth3 * 5.0f;
            path.moveTo(rect.left + f10, rect.top + iRound2);
            path.lineTo(rect.left + iRound, rect.top + iRound2);
            path.lineTo(rect.left + iRound, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.left + iRound, rect.bottom);
            path.lineTo(rect.left + iRound, rect.bottom - iRound2);
            path.lineTo(rect.left + f10, rect.bottom - iRound2);
            path.close();
            return path;
        }
        iRound = Math.round(rect.width() * 0.75f);
        fHeight = rect.height();
        int iRound3 = Math.round(fHeight * fHeight2);
        float fWidth4 = rect.width() * 0.03f;
        Path path2 = K;
        int i12 = rect.left;
        path2.addRect(i12, rect.top + iRound3, i12 + fWidth4, rect.bottom - iRound3, Path.Direction.CW);
        int i13 = rect.left;
        path2.addRect(i13 + (2.0f * fWidth4), rect.top + iRound3, (4.0f * fWidth4) + i13, rect.bottom - iRound3, Path.Direction.CW);
        float f11 = fWidth4 * 5.0f;
        path2.moveTo(rect.left + f11, rect.top + iRound3);
        path2.lineTo(rect.left + iRound, rect.top + iRound3);
        path2.lineTo(rect.left + iRound, rect.top);
        path2.lineTo(rect.right, rect.centerY());
        path2.lineTo(rect.left + iRound, rect.bottom);
        path2.lineTo(rect.left + iRound, rect.bottom - iRound3);
        path2.lineTo(rect.left + f11, rect.bottom - iRound3);
        path2.close();
        return path2;
    }

    public static Path k1(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        float fWidth;
        float fHeight;
        float fWidth2;
        float fHeight2;
        Float[] fArr = eVar.f17412l;
        float fWidth3 = 0.375f;
        float fHeight3 = 0.125f;
        float fWidth4 = 0.25f;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fHeight = fArr[0].floatValue() * rect.height();
            } else {
                fHeight = rect.height() * 0.25f;
            }
            iRound = Math.round(fHeight);
            if (fArr.length < 2 || fArr[1] == null) {
                fWidth2 = rect.width();
            } else {
                fWidth4 = rect.width();
                fWidth2 = fArr[1].floatValue();
            }
            iRound2 = Math.round(fWidth2 * fWidth4);
            if (fArr.length < 3 || fArr[2] == null) {
                fHeight2 = rect.height();
            } else {
                fHeight3 = rect.height();
                fHeight2 = fArr[2].floatValue();
            }
            iRound3 = Math.round(fHeight2 * fHeight3);
            if (fArr.length >= 4 && fArr[3] != null) {
                fWidth3 = rect.width();
                fWidth = fArr[3].floatValue();
            }
            int iRound4 = Math.round(fWidth * fWidth3);
            Path path = K;
            path.moveTo(rect.left, rect.top + iRound);
            path.lineTo(rect.left + iRound4, rect.top + iRound);
            path.lineTo(rect.left + iRound4, rect.top + iRound3);
            path.lineTo(rect.left + iRound2, rect.top + iRound3);
            path.lineTo(rect.centerX(), rect.top);
            path.lineTo(rect.right - iRound2, rect.top + iRound3);
            path.lineTo(rect.right - iRound4, rect.top + iRound3);
            path.lineTo(rect.right - iRound4, rect.top + iRound);
            path.lineTo(rect.right, rect.top + iRound);
            path.lineTo(rect.right, rect.bottom - iRound);
            path.lineTo(rect.right - iRound4, rect.bottom - iRound);
            path.lineTo(rect.right - iRound4, rect.bottom - iRound3);
            path.lineTo(rect.right - iRound2, rect.bottom - iRound3);
            path.lineTo(rect.centerX(), rect.bottom);
            path.lineTo(rect.left + iRound2, rect.bottom - iRound3);
            path.lineTo(rect.left + iRound4, rect.bottom - iRound3);
            path.lineTo(rect.left + iRound4, rect.bottom - iRound);
            path.lineTo(rect.left, rect.bottom - iRound);
            path.close();
            return path;
        }
        iRound = Math.round(rect.height() * 0.25f);
        iRound2 = Math.round(rect.width() * 0.25f);
        iRound3 = Math.round(rect.height() * 0.125f);
        fWidth = rect.width();
        int iRound5 = Math.round(fWidth * fWidth3);
        Path path2 = K;
        path2.moveTo(rect.left, rect.top + iRound);
        path2.lineTo(rect.left + iRound5, rect.top + iRound);
        path2.lineTo(rect.left + iRound5, rect.top + iRound3);
        path2.lineTo(rect.left + iRound2, rect.top + iRound3);
        path2.lineTo(rect.centerX(), rect.top);
        path2.lineTo(rect.right - iRound2, rect.top + iRound3);
        path2.lineTo(rect.right - iRound5, rect.top + iRound3);
        path2.lineTo(rect.right - iRound5, rect.top + iRound);
        path2.lineTo(rect.right, rect.top + iRound);
        path2.lineTo(rect.right, rect.bottom - iRound);
        path2.lineTo(rect.right - iRound5, rect.bottom - iRound);
        path2.lineTo(rect.right - iRound5, rect.bottom - iRound3);
        path2.lineTo(rect.right - iRound2, rect.bottom - iRound3);
        path2.lineTo(rect.centerX(), rect.bottom);
        path2.lineTo(rect.left + iRound2, rect.bottom - iRound3);
        path2.lineTo(rect.left + iRound5, rect.bottom - iRound3);
        path2.lineTo(rect.left + iRound5, rect.bottom - iRound);
        path2.lineTo(rect.left, rect.bottom - iRound);
        path2.close();
        return path2;
    }

    public static Path l1(Rect rect) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        Path path = K;
        path.moveTo(rect.left, rect.bottom);
        float f10 = iHeight;
        float f11 = 0.38f * f10;
        path.lineTo(rect.left, rect.top + f11);
        RectF rectF = J;
        float f12 = rect.left;
        float f13 = rect.top;
        float f14 = iWidth;
        rectF.set(f12, f13, rect.right - (0.14f * f14), (0.76f * f10) + f13);
        path.arcTo(rectF, 180.0f, 180.0f);
        path.lineTo(rect.right, rect.top + f11);
        float f15 = f14 * 0.28f;
        path.lineTo(rect.right - f15, (0.66f * f10) + rect.top);
        path.lineTo(rect.right - (0.56f * f14), rect.top + f11);
        float f16 = f14 * 0.42000002f;
        path.lineTo(rect.right - f16, rect.top + f11);
        float f17 = rect.left + f15;
        float f18 = rect.top;
        rectF.set(f17, (0.28f * f10) + f18, rect.right - f16, (f10 * 0.48f) + f18);
        path.arcTo(rectF, 0.0f, -180.0f);
        path.lineTo(rect.left + f15, rect.bottom);
        path.close();
        return path;
    }
}
