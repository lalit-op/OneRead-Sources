package f1;

import a.i;
import a.j;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f10834a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f10835b = new Path();

    public static double a(double d, double d10) {
        double dAcos = (Math.acos(d / Math.sqrt((d10 * d10) + (d * d))) * 180.0d) / 3.141592653589793d;
        return d10 < 0.0d ? 360.0d - dAcos : dAcos;
    }

    public static Object b(e eVar, Rect rect) {
        int iRound;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        int iRound2;
        float fFloatValue4;
        int iRound3;
        float fFloatValue5;
        int iRound4;
        float fFloatValue6;
        int iRound5;
        int iRound6;
        int iRound7;
        int iRound8;
        int iRound9;
        int iE;
        int iRound10;
        int iRound11;
        int iRound12;
        int iRound13;
        int iRound14;
        int iRound15;
        int iRound16;
        int iRound17;
        int iRound18;
        int iRound19;
        int iRound20;
        int iRound21;
        int iRound22;
        int iRound23;
        int iRound24;
        int iRound25;
        int iRound26;
        Path path = f10835b;
        path.reset();
        int i10 = eVar.f17411k;
        float f10 = 0.5f;
        if (i10 == 13) {
            Float[] fArr = eVar.f17412l;
            int iHeight = rect.height() / 2;
            int iMin = Math.min(rect.width(), rect.height());
            if (fArr == null || fArr.length != 2) {
                iRound = Math.round(iHeight * 0.5f);
                fFloatValue = iMin * 0.5f;
            } else {
                iRound = i.e(fArr[0], iHeight);
                fFloatValue = fArr[1].floatValue() * iMin;
            }
            int iRound27 = Math.round(fFloatValue);
            path.moveTo(rect.left, rect.centerY() - iRound);
            path.lineTo(rect.right - iRound27, rect.centerY() - iRound);
            path.lineTo(rect.right - iRound27, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.right - iRound27, rect.bottom);
            path.lineTo(rect.right - iRound27, rect.centerY() + iRound);
            path.lineTo(rect.left, rect.centerY() + iRound);
            path.close();
            return path;
        }
        if (i10 == 15) {
            Float[] fArr2 = eVar.f17412l;
            int iMin2 = Math.min(rect.width(), rect.height());
            if (fArr2 == null || fArr2.length != 1) {
                fFloatValue2 = iMin2;
            } else {
                f10 = iMin2;
                fFloatValue2 = fArr2[0].floatValue();
            }
            int iRound28 = Math.round(fFloatValue2 * f10);
            path.moveTo(rect.left, rect.top);
            path.lineTo(rect.right - iRound28, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.right - iRound28, rect.bottom);
            path.lineTo(rect.left, rect.bottom);
            path.close();
            return path;
        }
        if (i10 == 55) {
            Float[] fArr3 = eVar.f17412l;
            int iMin3 = Math.min(rect.width(), rect.height());
            if (fArr3 == null || fArr3.length != 1) {
                fFloatValue3 = iMin3;
            } else {
                f10 = iMin3;
                fFloatValue3 = fArr3[0].floatValue();
            }
            int iRound29 = Math.round(fFloatValue3 * f10);
            path.moveTo(rect.left, rect.top);
            path.lineTo(rect.right - iRound29, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.right - iRound29, rect.bottom);
            path.lineTo(rect.left, rect.bottom);
            path.lineTo(rect.left + iRound29, rect.centerY());
            path.close();
            return path;
        }
        if (i10 == 83) {
            return n(eVar, rect);
        }
        if (i10 == 99) {
            return e(eVar, rect);
        }
        if (i10 == 182) {
            return k(eVar, rect);
        }
        if (i10 == 93) {
            return o(eVar, rect);
        }
        if (i10 == 94) {
            return m(eVar, rect);
        }
        switch (i10) {
            case 66:
                Float[] fArr4 = eVar.f17412l;
                int iHeight2 = rect.height() / 2;
                int iMin4 = Math.min(rect.width(), rect.height());
                if (fArr4 == null || fArr4.length != 2) {
                    iRound2 = Math.round(iHeight2 * 0.5f);
                    fFloatValue4 = iMin4 * 0.5f;
                } else {
                    iRound2 = i.e(fArr4[0], iHeight2);
                    fFloatValue4 = fArr4[1].floatValue() * iMin4;
                }
                int iRound30 = Math.round(fFloatValue4);
                path.moveTo(rect.left, rect.centerY());
                path.lineTo(rect.left + iRound30, rect.top);
                path.lineTo(rect.left + iRound30, rect.centerY() - iRound2);
                path.lineTo(rect.right, rect.centerY() - iRound2);
                path.lineTo(rect.right, rect.centerY() + iRound2);
                path.lineTo(rect.left + iRound30, rect.centerY() + iRound2);
                path.lineTo(rect.left + iRound30, rect.bottom);
                path.close();
                return path;
            case 67:
                Float[] fArr5 = eVar.f17412l;
                int iWidth = rect.width() / 2;
                int iMin5 = Math.min(rect.width(), rect.height());
                if (fArr5 == null || fArr5.length != 2) {
                    iRound3 = Math.round(iWidth * 0.5f);
                    fFloatValue5 = iMin5 * 0.5f;
                } else {
                    iRound3 = i.e(fArr5[0], iWidth);
                    fFloatValue5 = fArr5[1].floatValue() * iMin5;
                }
                int iRound31 = Math.round(fFloatValue5);
                path.moveTo(rect.centerX() - iRound3, rect.top);
                path.lineTo(i.d(path, rect.centerX() + iRound3, rect.top, rect, iRound3), rect.bottom - iRound31);
                path.lineTo(rect.right, rect.bottom - iRound31);
                path.lineTo(rect.centerX(), rect.bottom);
                path.lineTo(j.e(path, rect.left, rect.bottom - iRound31, rect, iRound3), rect.bottom - iRound31);
                path.close();
                return path;
            case 68:
                Float[] fArr6 = eVar.f17412l;
                int iWidth2 = rect.width() / 2;
                int iMin6 = Math.min(rect.width(), rect.height());
                if (fArr6 == null || fArr6.length != 2) {
                    iRound4 = Math.round(iWidth2 * 0.5f);
                    fFloatValue6 = iMin6 * 0.5f;
                } else {
                    iRound4 = i.e(fArr6[0], iWidth2);
                    fFloatValue6 = fArr6[1].floatValue() * iMin6;
                }
                int iRound32 = Math.round(fFloatValue6);
                path.moveTo(rect.centerX(), rect.top);
                path.lineTo(j.e(path, j.e(path, i.d(path, i.d(path, rect.right, rect.top + iRound32, rect, iRound4), rect.top + iRound32, rect, iRound4), rect.bottom, rect, iRound4), rect.bottom, rect, iRound4), rect.top + iRound32);
                path.lineTo(rect.left, rect.top + iRound32);
                path.close();
                return path;
            case 69:
                Float[] fArr7 = eVar.f17412l;
                int iHeight3 = rect.height() / 2;
                int iMin7 = Math.min(rect.width(), rect.height());
                if (fArr7 == null || fArr7.length != 2) {
                    iRound5 = Math.round(iHeight3 * 0.5f);
                    iRound6 = Math.round(iMin7 * 0.5f);
                } else {
                    iRound5 = i.e(fArr7[0], iHeight3);
                    iRound6 = i.e(fArr7[1], iMin7);
                    if (iRound6 * 2 > rect.width()) {
                        iRound6 = iMin7 * 2;
                    }
                }
                path.moveTo(rect.left, rect.centerY());
                path.lineTo(rect.left + iRound6, rect.top);
                path.lineTo(rect.left + iRound6, rect.centerY() - iRound5);
                path.lineTo(rect.right - iRound6, rect.centerY() - iRound5);
                path.lineTo(rect.right - iRound6, rect.top);
                path.lineTo(rect.right, rect.centerY());
                path.lineTo(rect.right - iRound6, rect.bottom);
                path.lineTo(rect.right - iRound6, rect.centerY() + iRound5);
                path.lineTo(rect.left + iRound6, rect.centerY() + iRound5);
                path.lineTo(rect.left + iRound6, rect.bottom);
                path.close();
                return path;
            case 70:
                Float[] fArr8 = eVar.f17412l;
                int iWidth3 = rect.width() / 2;
                int iMin8 = Math.min(rect.width(), rect.height());
                if (fArr8 == null || fArr8.length != 2) {
                    iRound7 = Math.round(iWidth3 * 0.5f);
                    iRound8 = Math.round(iMin8 * 0.5f);
                } else {
                    iRound7 = i.e(fArr8[0], iWidth3);
                    iRound8 = i.e(fArr8[1], iMin8);
                    if (iRound8 * 2 > rect.height()) {
                        iRound8 = iMin8 * 2;
                    }
                }
                path.moveTo(rect.centerX(), rect.top);
                path.lineTo(i.d(path, i.d(path, rect.right, rect.top + iRound8, rect, iRound7), rect.top + iRound8, rect, iRound7), rect.bottom - iRound8);
                path.lineTo(rect.right, rect.bottom - iRound8);
                path.lineTo(rect.exactCenterX(), rect.bottom);
                path.lineTo(j.e(path, j.e(path, rect.left, rect.bottom - iRound8, rect, iRound7), rect.bottom - iRound8, rect, iRound7), rect.top + iRound8);
                path.lineTo(rect.left, rect.top + iRound8);
                path.close();
                return path;
            default:
                switch (i10) {
                    case 76:
                        Float[] fArr9 = eVar.f17412l;
                        int iMin9 = Math.min(rect.width(), rect.height()) / 2;
                        int iMin10 = Math.min(rect.width(), rect.height());
                        if (fArr9 == null || fArr9.length != 3) {
                            int iRound33 = Math.round(iMin9 * 0.225f);
                            float f11 = iMin10 * 0.225f;
                            iRound9 = Math.round(f11);
                            iE = iRound33;
                            iRound10 = Math.round(f11);
                        } else {
                            iE = i.e(fArr9[0], iMin9);
                            float f12 = iMin10;
                            iRound9 = i.e(fArr9[1], f12);
                            iRound10 = i.e(fArr9[2], f12);
                            if (iE > iRound9) {
                                iE = iRound9;
                            }
                            int i11 = iMin10 / 2;
                            if (iRound9 + iRound10 > i11) {
                                iRound10 = i11 - iRound9;
                            }
                        }
                        path.moveTo(rect.left, rect.centerY());
                        path.lineTo(rect.left + iRound10, rect.centerY() - iRound9);
                        path.lineTo(j.e(path, j.e(path, j.e(path, rect.left + iRound10, rect.centerY() - iE, rect, iE), rect.centerY() - iE, rect, iE), rect.top + iRound10, rect, iRound9), rect.top + iRound10);
                        path.lineTo(i.d(path, i.d(path, i.d(path, rect.centerX(), rect.top, rect, iRound9), rect.top + iRound10, rect, iE), rect.top + iRound10, rect, iE), rect.centerY() - iE);
                        path.lineTo(rect.right - iRound10, rect.centerY() - iE);
                        path.lineTo(rect.right - iRound10, rect.centerY() - iRound9);
                        path.lineTo(rect.right, rect.centerY());
                        path.lineTo(rect.right - iRound10, rect.centerY() + iRound9);
                        path.lineTo(i.d(path, i.d(path, i.d(path, rect.right - iRound10, rect.centerY() + iE, rect, iE), rect.centerY() + iE, rect, iE), rect.bottom - iRound10, rect, iRound9), rect.bottom - iRound10);
                        path.lineTo(j.e(path, j.e(path, j.e(path, rect.centerX(), rect.bottom, rect, iRound9), rect.bottom - iRound10, rect, iE), rect.bottom - iRound10, rect, iE), rect.centerY() + iE);
                        path.lineTo(rect.left + iRound10, rect.centerY() + iE);
                        path.lineTo(rect.left + iRound10, rect.centerY() + iRound9);
                        path.close();
                        return path;
                    case 77:
                        Float[] fArr10 = eVar.f17412l;
                        int iMin11 = Math.min(rect.width(), rect.height());
                        if (fArr10 == null || fArr10.length != 4) {
                            float f13 = iMin11 * 0.25f;
                            iRound11 = Math.round(f13);
                            iRound12 = Math.round(f13);
                            iRound13 = Math.round(f13);
                            iRound14 = Math.round(rect.width() * 0.65f);
                        } else {
                            for (int i12 = 0; i12 < 4; i12++) {
                                if (fArr10[i12].floatValue() > 1.0f && i12 != 2) {
                                    fArr10[i12] = Float.valueOf(1.0f);
                                }
                            }
                            float f14 = iMin11;
                            iRound11 = i.e(fArr10[0], f14);
                            iRound12 = i.e(fArr10[1], f14);
                            iRound13 = i.e(fArr10[2], f14);
                            iRound14 = i.e(fArr10[3], rect.width());
                            int i13 = iRound12 * 2;
                            if (iRound11 > i13) {
                                iRound11 = i13;
                            }
                            if (iRound13 > rect.width()) {
                                iRound13 = rect.width();
                            }
                            if (iRound14 + iRound13 > rect.width()) {
                                iRound14 = rect.width() - iRound13;
                            }
                        }
                        path.moveTo(rect.left, rect.centerY());
                        path.lineTo(rect.left + iRound13, rect.centerY() - iRound12);
                        int i14 = iRound11 / 2;
                        path.lineTo(rect.left + iRound13, rect.centerY() - i14);
                        path.lineTo(rect.right - iRound14, rect.centerY() - i14);
                        path.lineTo(rect.right - iRound14, rect.top);
                        path.lineTo(rect.right, rect.top);
                        path.lineTo(rect.right, rect.bottom);
                        path.lineTo(rect.right - iRound14, rect.bottom);
                        path.lineTo(rect.right - iRound14, rect.centerY() + i14);
                        path.lineTo(rect.left + iRound13, rect.centerY() + i14);
                        path.lineTo(rect.left + iRound13, rect.centerY() + iRound12);
                        path.close();
                        return path;
                    case 78:
                        Float[] fArr11 = eVar.f17412l;
                        int iMin12 = Math.min(rect.width(), rect.height());
                        if (fArr11 == null || fArr11.length != 4) {
                            float f15 = iMin12 * 0.25f;
                            iRound15 = Math.round(f15);
                            iRound16 = Math.round(f15);
                            iRound17 = Math.round(f15);
                            iRound18 = Math.round(rect.width() * 0.65f);
                        } else {
                            for (int i15 = 0; i15 < 4; i15++) {
                                if (fArr11[i15].floatValue() > 1.0f && i15 != 2) {
                                    fArr11[i15] = Float.valueOf(1.0f);
                                }
                            }
                            float f16 = iMin12;
                            iRound15 = i.e(fArr11[0], f16);
                            iRound16 = i.e(fArr11[1], f16);
                            iRound17 = i.e(fArr11[2], f16);
                            iRound18 = i.e(fArr11[3], rect.width());
                            int i16 = iRound16 * 2;
                            if (iRound15 > i16) {
                                iRound15 = i16;
                            }
                            if (iRound17 > rect.width()) {
                                iRound17 = rect.width();
                            }
                            if (iRound18 + iRound17 > rect.width()) {
                                iRound18 = rect.width() - iRound17;
                            }
                        }
                        path.moveTo(rect.left, rect.top);
                        path.lineTo(rect.left + iRound18, rect.top);
                        int i17 = iRound15 / 2;
                        path.lineTo(rect.left + iRound18, rect.centerY() - i17);
                        path.lineTo(rect.right - iRound17, rect.centerY() - i17);
                        path.lineTo(rect.right - iRound17, rect.centerY() - iRound16);
                        path.lineTo(rect.right, rect.centerY());
                        path.lineTo(rect.right - iRound17, rect.centerY() + iRound16);
                        path.lineTo(rect.right - iRound17, rect.centerY() + i17);
                        path.lineTo(rect.left + iRound18, rect.centerY() + i17);
                        path.lineTo(rect.left + iRound18, rect.bottom);
                        path.lineTo(rect.left, rect.bottom);
                        path.close();
                        return path;
                    case 79:
                        Float[] fArr12 = eVar.f17412l;
                        int iMin13 = Math.min(rect.width(), rect.height());
                        if (fArr12 == null || fArr12.length != 4) {
                            float f17 = iMin13 * 0.25f;
                            iRound19 = Math.round(f17);
                            iRound20 = Math.round(f17);
                            iRound21 = Math.round(f17);
                            iRound22 = Math.round(rect.height() * 0.65f);
                        } else {
                            for (int i18 = 0; i18 < 4; i18++) {
                                if (fArr12[i18].floatValue() > 1.0f && i18 != 2) {
                                    fArr12[i18] = Float.valueOf(1.0f);
                                }
                            }
                            float f18 = iMin13;
                            iRound19 = i.e(fArr12[0], f18);
                            iRound20 = i.e(fArr12[1], f18);
                            iRound21 = i.e(fArr12[2], f18);
                            iRound22 = i.e(fArr12[3], rect.height());
                            int i19 = iRound20 * 2;
                            if (iRound19 > i19) {
                                iRound19 = i19;
                            }
                            if (iRound21 > rect.height()) {
                                iRound21 = rect.width();
                            }
                            if (iRound22 + iRound21 > rect.height()) {
                                iRound22 = rect.height() - iRound21;
                            }
                        }
                        path.moveTo(rect.centerX(), rect.top);
                        path.lineTo(rect.centerX() + iRound20, rect.top + iRound21);
                        int i20 = iRound19 / 2;
                        path.lineTo(i.d(path, rect.centerX() + i20, rect.top + iRound21, rect, i20), rect.bottom - iRound22);
                        path.lineTo(rect.right, rect.bottom - iRound22);
                        path.lineTo(rect.right, rect.bottom);
                        path.lineTo(rect.left, rect.bottom);
                        path.lineTo(j.e(path, j.e(path, j.e(path, rect.left, rect.bottom - iRound22, rect, i20), rect.bottom - iRound22, rect, i20), rect.top + iRound21, rect, iRound20), rect.top + iRound21);
                        path.close();
                        return path;
                    case 80:
                        Float[] fArr13 = eVar.f17412l;
                        int iMin14 = Math.min(rect.width(), rect.height());
                        if (fArr13 == null || fArr13.length != 4) {
                            float f19 = iMin14 * 0.25f;
                            iRound23 = Math.round(f19);
                            iRound24 = Math.round(f19);
                            iRound25 = Math.round(f19);
                            iRound26 = Math.round(rect.height() * 0.65f);
                        } else {
                            for (int i21 = 0; i21 < 4; i21++) {
                                if (fArr13[i21].floatValue() > 1.0f && i21 != 2) {
                                    fArr13[i21] = Float.valueOf(1.0f);
                                }
                            }
                            float f20 = iMin14;
                            iRound23 = i.e(fArr13[0], f20);
                            iRound24 = i.e(fArr13[1], f20);
                            iRound25 = i.e(fArr13[2], f20);
                            iRound26 = i.e(fArr13[3], rect.height());
                            int i22 = iRound24 * 2;
                            if (iRound23 > i22) {
                                iRound23 = i22;
                            }
                            if (iRound25 > rect.height()) {
                                iRound25 = rect.width();
                            }
                            if (iRound26 + iRound25 > rect.height()) {
                                iRound26 = rect.height() - iRound25;
                            }
                        }
                        path.moveTo(rect.centerX(), rect.bottom);
                        path.lineTo(rect.centerX() - iRound24, rect.bottom - iRound25);
                        int i23 = iRound23 / 2;
                        path.lineTo(j.e(path, rect.centerX() - i23, rect.bottom - iRound25, rect, i23), rect.top + iRound26);
                        path.lineTo(rect.left, rect.top + iRound26);
                        path.lineTo(rect.left, rect.top);
                        path.lineTo(rect.right, rect.top);
                        path.lineTo(i.d(path, i.d(path, i.d(path, rect.right, rect.top + iRound26, rect, i23), rect.top + iRound26, rect, i23), rect.bottom - iRound25, rect, iRound24), rect.bottom - iRound25);
                        path.close();
                        return path;
                    case 81:
                        return j(eVar, rect);
                    default:
                        switch (i10) {
                            case 89:
                                return l(eVar, rect);
                            case 90:
                                return d(eVar, rect);
                            case 91:
                                return c(eVar, rect);
                            default:
                                switch (i10) {
                                    case 101:
                                        return p(eVar, rect);
                                    case 102:
                                        return h(eVar, rect);
                                    case 103:
                                        return g(eVar, rect);
                                    case 104:
                                        return i(eVar, rect);
                                    case 105:
                                        return f(eVar, rect);
                                    default:
                                        return new Path();
                                }
                        }
                }
        }
    }

    public static Path c(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 4) {
            float f10 = iMin;
            float f11 = 0.25f * f10;
            iRound = Math.round(f11);
            iRound2 = Math.round(f11);
            iRound3 = Math.round(f11);
            iRound4 = Math.round(f10 * 0.4375f);
        } else {
            float f12 = iMin;
            iRound = i.e(fArr[0], f12);
            iRound2 = i.e(fArr[1], f12);
            iRound3 = i.e(fArr[2], f12);
            iRound4 = i.e(fArr[3], f12);
            int i10 = iRound2 * 2;
            if (iRound > i10) {
                iRound = i10;
            }
            if (iRound3 + iRound4 > rect.width()) {
                iRound4 = rect.width() - iRound3;
            }
            if (iRound4 > rect.height()) {
                iRound4 = rect.height();
            }
        }
        Path path = f10835b;
        path.moveTo(rect.left, rect.bottom);
        int i11 = iRound / 2;
        path.lineTo(rect.left, ((rect.top + iRound2) - i11) + iRound4);
        RectF rectF = f10834a;
        int i12 = rect.left;
        int i13 = rect.top;
        int i14 = iRound4 * 2;
        rectF.set(i12, (i13 + iRound2) - i11, i12 + i14, ((i13 + iRound2) - i11) + i14);
        path.arcTo(rectF, 180.0f, 90.0f);
        path.lineTo(rect.right - iRound3, (rect.top + iRound2) - i11);
        path.lineTo(rect.right - iRound3, rect.top);
        path.lineTo(rect.right, rect.top + iRound2);
        path.lineTo(rect.right - iRound3, (iRound2 * 2) + rect.top);
        path.lineTo(rect.right - iRound3, rect.top + iRound2 + i11);
        if (iRound4 >= iRound) {
            path.lineTo(rect.left + iRound4, rect.top + iRound2 + i11);
            int i15 = rect.left;
            int i16 = rect.top;
            int i17 = (iRound4 - iRound) * 2;
            rectF.set(i15 + iRound, i16 + iRound2 + i11, i15 + i17, i16 + iRound2 + i11 + i17);
            path.arcTo(rectF, 270.0f, -90.0f);
            path.lineTo(rect.left + iRound, ((rect.top + iRound2) - i11) + iRound4);
        } else {
            path.lineTo(rect.left + iRound, rect.top + iRound2 + i11);
        }
        path.lineTo(rect.left + iRound, rect.bottom);
        path.close();
        return path;
    }

    public static Path d(e eVar, Rect rect) {
        float fFloatValue;
        int iRound;
        int iRound2;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            fFloatValue = iMin * 0.25f;
            iRound = Math.round(fFloatValue);
            iRound2 = Math.round(fFloatValue);
        } else {
            float f10 = iMin;
            iRound = i.e(fArr[0], f10);
            iRound2 = i.e(fArr[1], f10);
            fFloatValue = fArr[2].floatValue() * f10;
        }
        int iRound3 = Math.round(fFloatValue);
        Path path = f10835b;
        path.moveTo(rect.left, rect.bottom);
        path.lineTo(rect.left, rect.bottom - iRound);
        int i10 = iRound / 2;
        path.lineTo((rect.right - iRound2) - i10, rect.bottom - iRound);
        path.lineTo((rect.right - iRound2) - i10, rect.top + iRound3);
        path.lineTo(rect.right - (iRound2 * 2), rect.top + iRound3);
        path.lineTo(rect.right - iRound2, rect.top);
        path.lineTo(rect.right, rect.top + iRound3);
        path.lineTo((rect.right - iRound2) + i10, rect.top + iRound3);
        path.lineTo((rect.right - iRound2) + i10, rect.bottom);
        path.close();
        return path;
    }

    public static Path e(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iE;
        int iE2;
        int iE3;
        Float[] fArr = eVar.f17412l;
        if (fArr == null || fArr.length != 5) {
            float f10 = 100 * 0.125f;
            iRound = Math.round(f10);
            iRound2 = Math.round(f10);
            iE = 20;
            iE2 = 340;
            iE3 = ShapeTypes.MATH_EQUAL;
        } else {
            float f11 = 100;
            iRound = i.e(fArr[0], f11);
            iE = i.e(fArr[1], 1.6666666f);
            iE2 = i.e(fArr[2], 1.6666666f);
            iE3 = i.e(fArr[3], 1.6666666f);
            iRound2 = i.e(fArr[4], f11);
        }
        int i10 = 50 - iRound2;
        double d = i10;
        double d10 = (((double) iE2) * 3.141592653589793d) / 180.0d;
        double dSin = Math.sin(d10) * d;
        double dCos = Math.cos(d10) * d;
        double d11 = (((double) (iE + iE2)) * 3.141592653589793d) / 180.0d;
        double dTan = Math.tan(d11);
        double d12 = dSin - (dTan * dCos);
        double dSqrt = Math.sqrt(Math.pow(iRound2, 2.0d) / (Math.pow(dTan, 2.0d) + 1.0d));
        int i11 = iRound / 2;
        int i12 = iE3;
        double dSqrt2 = Math.sqrt(Math.pow(i11, 2.0d) / (Math.pow(dTan, 2.0d) + 1.0d));
        if (iE2 > 90 && iE2 < 270) {
            dSqrt = -dSqrt;
            dSqrt2 = -dSqrt2;
        }
        double d13 = dCos + dSqrt2;
        double d14 = dSqrt;
        double dA = a(d13, (dTan * d13) + d12);
        double d15 = dCos - dSqrt2;
        double dA2 = a(d15, (dTan * d15) + d12);
        RectF rectF = f10834a;
        float f12 = (iRound2 - i11) - 50;
        float f13 = i10 + i11;
        rectF.set(f12, f12, f13, f13);
        Path path = f10835b;
        double d16 = i12;
        path.arcTo(rectF, i12, ((float) ((dA - d16) + 360.0d)) % 360.0f);
        double d17 = dCos + d14;
        path.lineTo((float) d17, (float) ((d17 * dTan) + d12));
        path.lineTo((float) (Math.cos(d11) * d), (float) (Math.sin(d11) * d));
        double d18 = dCos - d14;
        path.lineTo((float) d18, (float) ((dTan * d18) + d12));
        float f14 = (iRound2 + i11) - 50;
        float f15 = i10 - i11;
        rectF.set(f14, f14, f15, f15);
        path.arcTo(rectF, (float) dA2, ((float) ((d16 - dA2) - 360.0d)) % 360.0f);
        path.close();
        Matrix matrix = new Matrix();
        matrix.postScale(rect.width() / 100.0f, rect.height() / 100.0f);
        path.transform(matrix);
        path.offset(rect.centerX(), rect.centerY());
        return path;
    }

    public static ArrayList f(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            float f10 = iMin;
            float f11 = 0.25f * f10;
            iRound = Math.round(f11);
            iRound2 = Math.round(f10 * 0.5f);
            iRound3 = Math.round(f11);
        } else {
            float f12 = iMin;
            iRound = i.e(fArr[0], f12);
            iRound2 = i.e(fArr[1], f12);
            iRound3 = i.e(fArr[2], f12);
        }
        int i10 = iRound2 / 2;
        int i11 = iRound / 2;
        int iWidth = ((rect.width() - i10) - i11) / 2;
        int iHeight = rect.height();
        path.moveTo(rect.left, rect.bottom);
        RectF rectF = f10834a;
        int i12 = rect.left;
        int i13 = rect.top;
        int i14 = iWidth * 2;
        int i15 = iHeight * 2;
        rectF.set(i12, i13, i12 + i14, i13 + i15);
        path.arcTo(rectF, 180.0f, 90.0f);
        path.lineTo(rect.left + iWidth + iRound, rect.top);
        int i16 = rect.left;
        int i17 = rect.top;
        rectF.set(i16 + iRound, i17, i16 + i14 + iRound, i17 + i15);
        path.arcTo(rectF, 270.0f, -90.0f);
        path.close();
        arrayList.add(path);
        Path path2 = new Path();
        path2.moveTo(rect.left + iWidth, rect.top);
        double d = iHeight;
        int i18 = iRound;
        double d10 = iRound3;
        double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(iWidth, 2.0d)) / Math.pow(d, 2.0d));
        int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
        int i19 = rect.left;
        int i20 = rect.top;
        rectF.set(i19, i20, i19 + i14, i20 + i15);
        path2.arcTo(rectF, 270.0f, iAtan);
        float f13 = (float) dSqrt;
        path2.setLastPoint(rect.left + iWidth + f13, rect.bottom - iRound3);
        float f14 = i11;
        float f15 = i10;
        path2.lineTo((((rect.left + iWidth) + f13) + f14) - f15, rect.bottom - iRound3);
        path2.lineTo(rect.right - i10, rect.bottom);
        path2.lineTo(rect.left + iWidth + f13 + f14 + f15, rect.bottom - iRound3);
        path2.lineTo(rect.left + iWidth + f13 + i18, rect.bottom - iRound3);
        int i21 = rect.left;
        int i22 = rect.top;
        rectF.set(i21 + i18, i22, i21 + i14 + i18, i22 + i15);
        path2.arcTo(rectF, iAtan + 270, -iAtan);
        path2.close();
        arrayList.add(path2);
        return arrayList;
    }

    public static ArrayList g(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            float f10 = iMin;
            float f11 = 0.25f * f10;
            iRound = Math.round(f11);
            iRound2 = Math.round(f10 * 0.5f);
            iRound3 = Math.round(f11);
        } else {
            float f12 = iMin;
            iRound = i.e(fArr[0], f12);
            iRound2 = i.e(fArr[1], f12);
            iRound3 = i.e(fArr[2], f12);
        }
        int iWidth = rect.width() * 2;
        int i10 = iRound2 / 2;
        int i11 = iRound / 2;
        int i12 = (rect.bottom - i10) - i11;
        int i13 = rect.top;
        int i14 = i12 - i13;
        int i15 = i14 / 2;
        path.moveTo(rect.right, i13 + i15);
        double d = iWidth / 2;
        int i16 = iRound;
        double d10 = iRound3;
        double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(i15, 2.0d)) / Math.pow(d, 2.0d));
        int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
        RectF rectF = f10834a;
        int i17 = rect.right;
        int i18 = rect.top;
        rectF.set(i17 - iWidth, i18, i17, i18 + i14);
        float f13 = iAtan;
        path.arcTo(rectF, 0.0f, f13);
        int i19 = (int) dSqrt;
        path.setLastPoint(rect.left + iRound3, rect.top + i15 + i19);
        path.lineTo(rect.left + iRound3, (((rect.top + i15) + i19) + i11) - i10);
        path.lineTo(rect.left, rect.bottom - i10);
        path.lineTo(rect.left + iRound3, rect.top + i15 + i19 + i11 + i10);
        path.lineTo(rect.left + iRound3, rect.top + i15 + i19 + i16);
        int i20 = rect.right;
        int i21 = rect.top;
        rectF.set(i20 - iWidth, i21 + i16, i20, i21 + i14 + i16);
        path.arcTo(rectF, f13, -iAtan);
        path.close();
        arrayList.add(path);
        Path path2 = new Path();
        path2.moveTo(rect.left, rect.top);
        int i22 = rect.right;
        int i23 = rect.top;
        rectF.set(i22 - iWidth, i23, i22, i23 + i14);
        path2.arcTo(rectF, 270.0f, 90.0f);
        path2.lineTo(rect.right, rect.top + i15 + i16);
        int i24 = rect.right;
        int i25 = rect.top;
        rectF.set(i24 - iWidth, i25 + i16, i24, i25 + i14 + i16);
        path2.arcTo(rectF, 0.0f, -90.0f);
        path2.close();
        arrayList.add(path2);
        return arrayList;
    }

    public static ArrayList h(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            float f10 = iMin;
            float f11 = 0.25f * f10;
            iRound = Math.round(f11);
            iRound2 = Math.round(f10 * 0.5f);
            iRound3 = Math.round(f11);
        } else {
            float f12 = iMin;
            iRound = i.e(fArr[0], f12);
            iRound2 = i.e(fArr[1], f12);
            iRound3 = i.e(fArr[2], f12);
        }
        int iWidth = rect.width() * 2;
        int i10 = iRound2 / 2;
        int i11 = iRound / 2;
        int i12 = (rect.bottom - i10) - i11;
        int i13 = rect.top;
        int i14 = i12 - i13;
        path.moveTo(rect.right, i13);
        RectF rectF = f10834a;
        int i15 = rect.left;
        int i16 = rect.top;
        rectF.set(i15, i16, i15 + iWidth, i16 + i14);
        path.arcTo(rectF, 270.0f, -90.0f);
        int i17 = i14 / 2;
        path.lineTo(rect.left, rect.top + i17 + iRound);
        int i18 = rect.left;
        int i19 = rect.top;
        rectF.set(i18, i19 + iRound, i18 + iWidth, i19 + i14 + iRound);
        path.arcTo(rectF, 180.0f, 90.0f);
        path.close();
        arrayList.add(path);
        Path path2 = new Path();
        path2.moveTo(rect.left, rect.top + i17);
        int i20 = iRound;
        double d = iWidth / 2;
        double d10 = iRound3;
        double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(i17, 2.0d)) / Math.pow(d, 2.0d));
        int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
        int i21 = rect.left;
        int i22 = rect.top;
        rectF.set(i21, i22, i21 + iWidth, i22 + i14);
        path2.arcTo(rectF, 180.0f, -iAtan);
        int i23 = (int) dSqrt;
        path2.setLastPoint(rect.right - iRound3, rect.top + i17 + i23);
        path2.lineTo(rect.right - iRound3, (((rect.top + i17) + i23) + i11) - i10);
        path2.lineTo(rect.right, rect.bottom - i10);
        path2.lineTo(rect.right - iRound3, rect.top + i17 + i23 + i11 + i10);
        path2.lineTo(rect.right - iRound3, rect.top + i17 + i23 + i20);
        int i24 = rect.left;
        int i25 = rect.top;
        rectF.set(i24, i25 + i20, i24 + iWidth, i25 + i14 + i20);
        path2.arcTo(rectF, 180 - iAtan, iAtan);
        path2.close();
        arrayList.add(path2);
        return arrayList;
    }

    public static ArrayList i(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        ArrayList arrayList = new ArrayList(2);
        Float[] fArr = eVar.f17412l;
        Path path = new Path();
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            float f10 = iMin;
            float f11 = 0.25f * f10;
            iRound = Math.round(f11);
            iRound2 = Math.round(f10 * 0.5f);
            iRound3 = Math.round(f11);
        } else {
            float f12 = iMin;
            iRound = i.e(fArr[0], f12);
            iRound2 = i.e(fArr[1], f12);
            iRound3 = i.e(fArr[2], f12);
        }
        int i10 = iRound2 / 2;
        int i11 = iRound / 2;
        int iWidth = ((rect.width() - i10) - i11) / 2;
        int iHeight = rect.height();
        path.moveTo(rect.left + iWidth, rect.bottom);
        double d = iHeight;
        int i12 = iRound;
        double d10 = iRound3;
        double dSqrt = Math.sqrt(((Math.pow(d, 2.0d) - Math.pow(d10, 2.0d)) * Math.pow(iWidth, 2.0d)) / Math.pow(d, 2.0d));
        int iAtan = (int) ((Math.atan(dSqrt / d10) * 180.0d) / 3.141592653589793d);
        RectF rectF = f10834a;
        int i13 = rect.left;
        int i14 = rect.top;
        int i15 = iWidth * 2;
        rectF.set(i13, i14 - iHeight, i13 + i15, i14 + iHeight);
        path.arcTo(rectF, 90.0f, -iAtan);
        float f13 = (float) dSqrt;
        path.setLastPoint(rect.left + iWidth + f13, rect.top + iRound3);
        float f14 = i11;
        float f15 = i10;
        path.lineTo((((rect.left + iWidth) + f13) + f14) - f15, rect.top + iRound3);
        path.lineTo(rect.right - i10, rect.top);
        path.lineTo(rect.left + iWidth + f13 + f14 + f15, rect.top + iRound3);
        path.lineTo(rect.left + iWidth + f13 + i12, rect.top + iRound3);
        int i16 = rect.left;
        int i17 = rect.top;
        rectF.set(i16 + i12, i17 - iHeight, i16 + i15 + i12, i17 + iHeight);
        path.arcTo(rectF, 90 - iAtan, iAtan);
        path.close();
        arrayList.add(path);
        Path path2 = new Path();
        path2.moveTo(rect.left, rect.top);
        int i18 = rect.left;
        int i19 = rect.top;
        rectF.set(i18, i19 - iHeight, i18 + i15, i19 + iHeight);
        path2.arcTo(rectF, 180.0f, -90.0f);
        path2.lineTo(rect.left + iWidth + i12, rect.bottom);
        int i20 = rect.left;
        int i21 = rect.top;
        rectF.set(i20 + i12, i21 - iHeight, i20 + i15 + i12, i21 + iHeight);
        path2.arcTo(rectF, 90.0f, 90.0f);
        path2.close();
        arrayList.add(path2);
        return arrayList;
    }

    public static Path j(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 4) {
            float f10 = iMin * 0.25f;
            iRound = Math.round(f10);
            iRound2 = Math.round(f10);
            iRound3 = Math.round(f10);
            iRound4 = Math.round(rect.width() * 0.5f);
        } else {
            for (int i10 = 0; i10 < 4; i10++) {
                if (fArr[i10].floatValue() > 1.0f && i10 != 2) {
                    fArr[i10] = Float.valueOf(1.0f);
                }
            }
            float f11 = iMin;
            iRound = i.e(fArr[0], f11);
            iRound2 = i.e(fArr[1], f11);
            iRound3 = i.e(fArr[2], f11);
            iRound4 = i.e(fArr[3], rect.width());
            if (iRound3 * 2 >= rect.width()) {
                iRound3 = rect.width() / 2;
            }
            int i11 = iRound3 * 2;
            if (i11 + iRound4 >= rect.width()) {
                iRound4 = rect.width() - i11;
            }
        }
        Path path = f10835b;
        path.moveTo(rect.left, rect.centerY());
        path.lineTo(rect.left + iRound3, rect.centerY() - iRound2);
        int i12 = iRound / 2;
        path.lineTo(rect.left + iRound3, rect.centerY() - i12);
        int i13 = iRound4 / 2;
        path.lineTo(i.d(path, i.d(path, j.e(path, rect.centerX() - i13, rect.centerY() - i12, rect, i13), rect.top, rect, i13), rect.top, rect, i13), rect.centerY() - i12);
        path.lineTo(rect.right - iRound3, rect.centerY() - i12);
        path.lineTo(rect.right - iRound3, rect.centerY() - iRound2);
        path.lineTo(rect.right, rect.centerY());
        path.lineTo(rect.right - iRound3, rect.centerY() + iRound2);
        path.lineTo(j.e(path, j.e(path, i.d(path, i.d(path, rect.right - iRound3, rect.centerY() + i12, rect, i13), rect.centerY() + i12, rect, i13), rect.bottom, rect, i13), rect.bottom, rect, i13), rect.centerY() + i12);
        path.lineTo(rect.left + iRound3, rect.centerY() + i12);
        path.lineTo(rect.left + iRound3, rect.centerY() + iRound2);
        path.close();
        return path;
    }

    public static Path k(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            float f10 = iMin * 0.225f;
            iRound = Math.round(f10 / 2.0f);
            iRound2 = Math.round(f10);
            iRound3 = Math.round(f10);
        } else {
            float f11 = iMin;
            iRound = Math.round((fArr[0].floatValue() * f11) / 2.0f);
            iRound2 = i.e(fArr[1], f11);
            iRound3 = i.e(fArr[2], f11);
            if (iRound > iRound2) {
                iRound = iRound2;
            }
            if (iRound2 + iRound3 > rect.width()) {
                iRound3 = (iMin / 2) - iRound2;
            }
            int i10 = iRound2 * 2;
            if (i10 + iRound3 > rect.height()) {
                iRound3 = rect.height() - i10;
            }
        }
        Path path = f10835b;
        path.moveTo(rect.left + iRound3, (rect.bottom - iRound2) + iRound);
        path.lineTo(rect.left + iRound3, rect.bottom);
        path.lineTo(rect.left, rect.bottom - iRound2);
        int i11 = iRound2 * 2;
        path.lineTo(rect.left + iRound3, rect.bottom - i11);
        path.lineTo(j.e(path, j.e(path, j.e(path, rect.left + iRound3, (rect.bottom - iRound2) - iRound, rect, iRound), (rect.bottom - iRound2) - iRound, rect, iRound), rect.top + iRound3, rect, iRound2), rect.top + iRound3);
        path.lineTo(i.d(path, i.d(path, i.d(path, rect.centerX(), rect.top, rect, iRound2), rect.top + iRound3, rect, iRound), rect.top + iRound3, rect, iRound), (rect.bottom - iRound2) - iRound);
        path.lineTo(rect.right - iRound3, (rect.bottom - iRound2) - iRound);
        path.lineTo(rect.right - iRound3, rect.bottom - i11);
        path.lineTo(rect.right, rect.bottom - iRound2);
        path.lineTo(rect.right - iRound3, rect.bottom);
        path.lineTo(rect.right - iRound3, (rect.bottom - iRound2) + iRound);
        path.close();
        return path;
    }

    public static Path l(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 3) {
            float f10 = iMin * 0.25f;
            iRound = Math.round(f10);
            iRound2 = Math.round(f10);
            iRound3 = Math.round(f10);
        } else {
            float f11 = iMin;
            iRound = i.e(fArr[0], f11);
            iRound2 = i.e(fArr[1], f11);
            iRound3 = i.e(fArr[2], f11);
            int i10 = iRound2 * 2;
            if (iRound > i10) {
                iRound = i10;
            }
            if (i10 + iRound3 > iMin) {
                iRound3 = iMin - i10;
            }
        }
        Path path = f10835b;
        int i11 = iRound / 2;
        path.moveTo(rect.left + iRound3, (rect.bottom - iRound2) + i11);
        path.lineTo(rect.left + iRound3, rect.bottom);
        path.lineTo(rect.left, rect.bottom - iRound2);
        int i12 = iRound2 * 2;
        path.lineTo(rect.left + iRound3, rect.bottom - i12);
        path.lineTo(rect.left + iRound3, (rect.bottom - iRound2) - i11);
        path.lineTo((rect.right - iRound2) - i11, (rect.bottom - iRound2) - i11);
        path.lineTo((rect.right - iRound2) - i11, rect.top + iRound3);
        path.lineTo(rect.right - i12, rect.top + iRound3);
        path.lineTo(rect.right - iRound2, rect.top);
        path.lineTo(rect.right, rect.top + iRound3);
        path.lineTo((rect.right - iRound2) + i11, rect.top + iRound3);
        path.lineTo((rect.right - iRound2) + i11, (rect.bottom - iRound2) + i11);
        path.close();
        return path;
    }

    public static Path m(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        Float[] fArr = eVar.f17412l;
        int iHeight = rect.height() / 2;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 2) {
            iRound = Math.round(iHeight * 0.5f);
            iRound2 = Math.round(iMin * 0.5f);
        } else {
            iRound = i.e(fArr[0], iHeight);
            iRound2 = i.e(fArr[1], iMin);
        }
        int iHeight2 = ((iRound * 2) * iRound2) / rect.height();
        Path path = f10835b;
        path.moveTo(rect.left, rect.centerY() - iRound);
        path.lineTo(rect.right - iRound2, rect.centerY() - iRound);
        path.lineTo(rect.right - iRound2, rect.top);
        path.lineTo(rect.right, rect.centerY());
        path.lineTo(rect.right - iRound2, rect.bottom);
        path.lineTo(rect.right - iRound2, rect.centerY() + iRound);
        path.lineTo(rect.left, rect.centerY() + iRound);
        path.lineTo(rect.left + iHeight2, rect.centerY());
        path.close();
        return path;
    }

    public static Path n(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 4) {
            float f10 = iMin;
            float f11 = 0.18515f * f10;
            iRound = Math.round(f11);
            iRound2 = Math.round(f11);
            iRound3 = Math.round(f11);
            iRound4 = Math.round(f10 * 0.48f);
        } else {
            iRound3 = 0;
            for (int i10 = 0; i10 < 4; i10++) {
                if (fArr[i10].floatValue() > 1.0f && i10 != 2) {
                    fArr[i10] = Float.valueOf(1.0f);
                }
            }
            float f12 = iMin;
            iRound = i.e(fArr[0], f12);
            iRound2 = i.e(fArr[1], f12);
            int iE = i.e(fArr[2], f12);
            iRound4 = i.e(fArr[3], f12);
            int i11 = iRound2 * 2;
            if (iRound > i11) {
                iRound = i11;
            }
            if (iRound4 > i11) {
                iRound4 = i11;
            }
            if (i11 >= iMin) {
                iRound2 = iMin / 2;
            } else {
                iRound3 = iE;
            }
            if (iRound3 * 2 >= iMin) {
                iRound3 = iMin / 2;
            }
            int i12 = iMin / 2;
            if (iRound2 + iRound3 > i12) {
                iRound3 = i12 - iRound2;
            }
        }
        Path path = f10835b;
        path.moveTo(rect.left, rect.centerY());
        path.lineTo(rect.left + iRound3, rect.centerY() - iRound2);
        int i13 = iRound / 2;
        path.lineTo(rect.left + iRound3, rect.centerY() - i13);
        int i14 = iRound4 / 2;
        path.lineTo(j.e(path, j.e(path, j.e(path, j.e(path, rect.centerX() - i14, rect.centerY() - i13, rect, i14), rect.centerY() - i14, rect, i13), rect.centerY() - i14, rect, i13), rect.top + iRound3, rect, iRound2), rect.top + iRound3);
        path.lineTo(i.d(path, i.d(path, i.d(path, i.d(path, i.d(path, rect.centerX(), rect.top, rect, iRound2), rect.top + iRound3, rect, i13), rect.top + iRound3, rect, i13), rect.centerY() - i14, rect, i14), rect.centerY() - i14, rect, i14), rect.centerY() - i13);
        path.lineTo(rect.right - iRound3, rect.centerY() - i13);
        path.lineTo(rect.right - iRound3, rect.centerY() - iRound2);
        path.lineTo(rect.right, rect.centerY());
        path.lineTo(rect.right - iRound3, rect.centerY() + iRound2);
        path.lineTo(i.d(path, i.d(path, i.d(path, i.d(path, i.d(path, rect.right - iRound3, rect.centerY() + i13, rect, i14), rect.centerY() + i13, rect, i14), rect.centerY() + i14, rect, i13), rect.centerY() + i14, rect, i13), rect.bottom - iRound3, rect, iRound2), rect.bottom - iRound3);
        path.lineTo(j.e(path, j.e(path, j.e(path, j.e(path, j.e(path, rect.centerX(), rect.bottom, rect, iRound2), rect.bottom - iRound3, rect, i13), rect.bottom - iRound3, rect, i13), rect.centerY() + i14, rect, i14), rect.centerY() + i14, rect, i14), rect.centerY() + i13);
        path.lineTo(rect.left + iRound3, rect.centerY() + i13);
        path.lineTo(rect.left + iRound3, rect.centerY() + iRound2);
        path.close();
        return path;
    }

    public static Path o(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        Float[] fArr = eVar.f17412l;
        int iHeight = rect.height() / 2;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 2) {
            iRound = Math.round(iHeight * 0.5f);
            iRound2 = Math.round(iMin * 0.5f);
        } else {
            iRound = i.e(fArr[0], iHeight);
            iRound2 = i.e(fArr[1], iMin);
        }
        int i10 = iMin / 32;
        Path path = f10835b;
        path.addRect(rect.left, rect.centerY() - iRound, rect.left + i10, rect.centerY() + iRound, Path.Direction.CW);
        path.addRect((i10 * 2) + rect.left, rect.centerY() - iRound, (i10 * 4) + rect.left, rect.centerY() + iRound, Path.Direction.CW);
        int i11 = i10 * 5;
        path.moveTo(rect.left + i11, rect.centerY() - iRound);
        path.lineTo(rect.right - iRound2, rect.centerY() - iRound);
        path.lineTo(rect.right - iRound2, rect.top);
        path.lineTo(rect.right, rect.centerY());
        path.lineTo(rect.right - iRound2, rect.bottom);
        path.lineTo(rect.right - iRound2, rect.centerY() + iRound);
        path.lineTo(rect.left + i11, rect.centerY() + iRound);
        path.close();
        return path;
    }

    public static Path p(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        int iRound5;
        float f10;
        float f11;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 5) {
            float f12 = iMin;
            float f13 = 0.25f * f12;
            iRound = Math.round(f13);
            iRound2 = Math.round(f13);
            iRound3 = Math.round(f13);
            iRound4 = Math.round(f12 * 0.4375f);
            iRound5 = Math.round(rect.height() * 0.75f);
        } else {
            float f14 = iMin;
            iRound = i.e(fArr[0], f14);
            iRound2 = i.e(fArr[1], f14);
            iRound3 = i.e(fArr[2], f14);
            iRound4 = i.e(fArr[3], f14);
            iRound5 = i.e(fArr[4], rect.height());
            int i10 = iRound2 * 2;
            if (iRound > i10) {
                iRound = i10;
            }
            int i11 = iRound4 + iRound3;
            if (i11 >= iRound5) {
                iRound5 = i11;
            }
            if (iRound5 > rect.height()) {
                iRound5 = rect.height();
                iRound3 = iRound5 - iRound4;
            }
            if (iRound5 - iRound3 < iRound) {
                iRound3 = iRound5 - iRound;
            }
        }
        Path path = f10835b;
        path.moveTo(rect.left, rect.bottom);
        path.lineTo(rect.left, rect.top + iRound4);
        RectF rectF = f10834a;
        int i12 = rect.left;
        int i13 = rect.top;
        int i14 = iRound4 * 2;
        rectF.set(i12, i13, i12 + i14, i13 + i14);
        path.arcTo(rectF, 180.0f, 90.0f);
        int i15 = iRound / 2;
        path.lineTo(((rect.right - iRound2) + i15) - iRound4, rect.top);
        int i16 = rect.right;
        int i17 = rect.top;
        rectF.set(((i16 - iRound2) + i15) - i14, i17, (i16 - iRound2) + i15, i17 + i14);
        path.arcTo(rectF, 270.0f, 90.0f);
        path.lineTo((rect.right - iRound2) + i15, (rect.top + iRound5) - iRound3);
        path.lineTo(rect.right, (rect.top + iRound5) - iRound3);
        path.lineTo(rect.right - iRound2, rect.top + iRound5);
        path.lineTo(rect.right - (iRound2 * 2), (rect.top + iRound5) - iRound3);
        path.lineTo((rect.right - iRound2) - i15, (rect.top + iRound5) - iRound3);
        float f15 = (rect.right - iRound2) - i15;
        if (iRound4 >= iRound) {
            path.lineTo(f15, rect.top + iRound4);
            int i18 = rect.right;
            int i19 = (iRound4 - iRound) * 2;
            int i20 = rect.top;
            rectF.set(((i18 - iRound2) - i15) - i19, i20 + iRound, (i18 - iRound2) - i15, i20 + iRound + i19);
            path.arcTo(rectF, 0.0f, -90.0f);
            path.lineTo(((rect.right - iRound2) + i15) - iRound4, rect.top + iRound);
            path.lineTo(rect.left + iRound4, rect.top + iRound);
            int i21 = rect.left;
            int i22 = rect.top;
            rectF.set(i21 + iRound, i22 + iRound, i21 + iRound + i19, i22 + iRound + i19);
            path.arcTo(rectF, 270.0f, -90.0f);
            f10 = rect.left + iRound;
            f11 = rect.top + iRound4;
        } else {
            path.lineTo(f15, rect.top + iRound);
            f10 = rect.left + iRound;
            f11 = rect.top + iRound;
        }
        path.lineTo(f10, f11);
        path.lineTo(rect.left + iRound, rect.bottom);
        path.close();
        return path;
    }
}
