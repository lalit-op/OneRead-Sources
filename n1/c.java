package n1;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Matrix f14657a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f14658b = new Path();

    public static Path a(int i10, int i11, int i12, int i13, int i14) {
        Path path;
        float fTan;
        float f10;
        float fSqrt;
        float fTan2;
        Path path2;
        float fSqrt2;
        float fTan3;
        int i15 = i11;
        int i16 = i12;
        int i17 = i13;
        int i18 = i14;
        float f11 = 360.0f;
        float f12 = 360.0f / (i18 * 2);
        Path path3 = f14658b;
        path3.moveTo(0.0f, -i15);
        float f13 = 90.0f;
        double d = 3.141592653589793d;
        double d10 = 2.0d;
        if (i16 <= 0 || i17 <= 0) {
            path = path3;
            float f14 = 270.0f;
            int i19 = 1;
            while (true) {
                int i20 = i19 + 1;
                if (i19 >= i18) {
                    break;
                }
                path.lineTo(0.0f, 0.0f);
                f14 = (((f14 + f12) % 360.0f) + f12) % 360.0f;
                if (f14 == 90.0f) {
                    fTan = i11;
                    f10 = 0.0f;
                } else {
                    double d11 = (((double) f14) * 3.141592653589793d) / 180.0d;
                    float fSqrt3 = (float) (((double) (i10 * i11)) / Math.sqrt(Math.pow(((double) i10) * Math.tan(d11), 2.0d) + Math.pow(i11, 2.0d)));
                    if (f14 > 90.0f && f14 < 270.0f) {
                        fSqrt3 = -fSqrt3;
                    }
                    fTan = (float) (Math.tan(d11) * ((double) fSqrt3));
                    f10 = fSqrt3;
                }
                path.lineTo(f10, fTan);
                i18 = i14;
                i19 = i20;
            }
            path.lineTo(0.0f, 0.0f);
        } else {
            int i21 = 1;
            float f15 = 270.0f;
            while (true) {
                int i22 = i21 + 1;
                if (i21 >= i18) {
                    break;
                }
                float f16 = (f15 + f12) % f11;
                if (f16 == f13) {
                    fTan2 = i17;
                    path2 = path3;
                    fSqrt = 0.0f;
                } else {
                    Path path4 = path3;
                    double d12 = i16 * i17;
                    double dPow = Math.pow(i17, d10);
                    double d13 = i16;
                    double d14 = (((double) f16) * d) / 180.0d;
                    fSqrt = (float) (d12 / Math.sqrt(Math.pow(d13 * Math.tan(d14), 2.0d) + dPow));
                    if (f16 > f13 && f16 < 270.0f) {
                        fSqrt = -fSqrt;
                    }
                    fTan2 = (float) (Math.tan(d14) * ((double) fSqrt));
                    path2 = path4;
                }
                path2.lineTo(fSqrt, fTan2);
                float f17 = (f16 + f12) % 360.0f;
                if (f17 == 90.0f) {
                    fTan3 = i15;
                    fSqrt2 = 0.0f;
                } else {
                    double d15 = (((double) f17) * 3.141592653589793d) / 180.0d;
                    fSqrt2 = (float) (((double) (i10 * i15)) / Math.sqrt(Math.pow(((double) i10) * Math.tan(d15), 2.0d) + Math.pow(i15, 2.0d)));
                    if (f17 > 90.0f && f17 < 270.0f) {
                        fSqrt2 = -fSqrt2;
                    }
                    fTan3 = (float) (Math.tan(d15) * ((double) fSqrt2));
                }
                path2.lineTo(fSqrt2, fTan3);
                i15 = i11;
                i17 = i13;
                path3 = path2;
                f15 = f17;
                i21 = i22;
                f11 = 360.0f;
                f13 = 90.0f;
                d = 3.141592653589793d;
                d10 = 2.0d;
                i16 = i12;
            }
            path = path3;
            double d16 = (((double) (270.0f - f12)) * 3.141592653589793d) / 180.0d;
            float f18 = -((float) (((double) (i12 * i13)) / Math.sqrt(Math.pow(Math.tan(d16) * ((double) i12), 2.0d) + Math.pow(i13, 2.0d))));
            path.lineTo(f18, (float) (Math.tan(d16) * ((double) f18)));
        }
        path.close();
        return path;
    }

    public static Path b(e eVar, Rect rect) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        float fFloatValue8;
        float fFloatValue9;
        float fFloatValue10;
        float fFloatValue11;
        float fFloatValue12;
        float fFloatValue13;
        float fFloatValue14;
        float fFloatValue15;
        float fFloatValue16;
        float fFloatValue17;
        float fFloatValue18;
        float fFloatValue19;
        float fFloatValue20;
        float fFloatValue21;
        float fFloatValue22;
        float fFloatValue23;
        float fFloatValue24;
        float fFloatValue25;
        float fFloatValue26;
        float fFloatValue27;
        float fFloatValue28;
        float fFloatValue29;
        float fFloatValue30;
        float fFloatValue31;
        float fFloatValue32;
        float fFloatValue33;
        float fFloatValue34;
        float fFloatValue35;
        float fFloatValue36;
        Path path = f14658b;
        path.reset();
        int i10 = eVar.f17411k;
        if (i10 != 12 && i10 != 92 && i10 != 187) {
            Matrix matrix = f14657a;
            if (i10 == 71) {
                path.moveTo(66.0f, 206.0f);
                path.lineTo(0.0f, 150.0f);
                path.lineTo(83.0f, 134.0f);
                path.lineTo(8.0f, 41.0f);
                path.lineTo(128.0f, 112.0f);
                path.lineTo(147.0f, 42.0f);
                path.lineTo(190.0f, 103.0f);
                path.lineTo(255.0f, 0.0f);
                path.lineTo(250.0f, 93.0f);
                path.lineTo(323.0f, 78.0f);
                path.lineTo(294.0f, 128.0f);
                path.lineTo(370.0f, 142.0f);
                path.lineTo(310.0f, 185.0f);
                path.lineTo(380.0f, 233.0f);
                path.lineTo(296.0f, 228.0f);
                path.lineTo(319.0f, 318.0f);
                path.lineTo(247.0f, 255.0f);
                path.lineTo(233.0f, 346.0f);
                path.lineTo(185.0f, 263.0f);
                path.lineTo(149.0f, 380.0f);
                path.lineTo(135.0f, 275.0f);
                path.lineTo(84.0f, 309.0f);
                path.lineTo(99.0f, 245.0f);
                path.lineTo(0.0f, 256.0f);
                path.close();
                matrix.reset();
                matrix.postScale(rect.width() / 380.0f, rect.height() / 380.0f);
                path.transform(matrix);
                path.offset(rect.left, rect.top);
                return path;
            }
            if (i10 == 72) {
                path.moveTo(70.0f, 203.0f);
                path.lineTo(20.0f, 143.0f);
                path.lineTo(95.0f, 137.0f);
                path.lineTo(79.0f, 64.0f);
                path.lineTo(151.0f, 113.0f);
                path.lineTo(170.0f, 32.0f);
                path.lineTo(202.0f, 76.0f);
                path.lineTo(260.0f, 0.0f);
                path.lineTo(255.0f, 101.0f);
                path.lineTo(316.0f, 55.0f);
                path.lineTo(287.0f, 114.0f);
                path.lineTo(380.0f, 115.0f);
                path.lineTo(298.0f, 164.0f);
                path.lineTo(321.0f, 198.0f);
                path.lineTo(287.0f, 215.0f);
                path.lineTo(331.0f, 273.0f);
                path.lineTo(257.0f, 251.0f);
                path.lineTo(262.0f, 304.0f);
                path.lineTo(215.0f, 280.0f);
                path.lineTo(204.0f, 330.0f);
                path.lineTo(174.0f, 304.0f);
                path.lineTo(153.0f, 345.0f);
                path.lineTo(132.0f, 317.0f);
                path.lineTo(86.0f, 380.0f);
                path.lineTo(85.0f, 319.0f);
                path.lineTo(23.0f, 313.0f);
                path.lineTo(58.0f, 269.0f);
                path.lineTo(0.0f, 225.0f);
                path.close();
                matrix.reset();
                matrix.postScale(rect.width() / 380.0f, rect.height() / 380.0f);
                path.transform(matrix);
                path.offset(rect.left, rect.top);
                return path;
            }
            switch (i10) {
                case 58:
                case 59:
                case 60:
                    break;
                default:
                    switch (i10) {
                        case 235:
                        case 236:
                        case 237:
                        case 238:
                        case UnknownRecord.PHONETICPR_00EF /* 239 */:
                            break;
                        default:
                            return path;
                    }
                    break;
            }
        }
        if (!eVar.f17413m) {
            Matrix matrix2 = a.f14655a;
            if (i10 != 12) {
                if (i10 == 92) {
                    Float[] fArr = eVar.f17412l;
                    float fMin = Math.min(rect.width(), rect.height());
                    if (fArr == null || fArr.length != 1) {
                        fFloatValue = fMin * 0.375f;
                        fFloatValue2 = fFloatValue;
                    } else {
                        if (fArr[0].floatValue() > 0.5f) {
                            fArr[0] = Float.valueOf(0.5f);
                        }
                        fFloatValue = (0.5f - fArr[0].floatValue()) * fMin;
                        fFloatValue2 = (0.5f - fArr[0].floatValue()) * fMin;
                    }
                    int i11 = ((int) fMin) / 2;
                    Path pathA = a(i11, i11, (int) fFloatValue, (int) fFloatValue2, 24);
                    matrix2.reset();
                    matrix2.postScale(rect.width() / fMin, rect.height() / fMin);
                    pathA.transform(matrix2);
                    pathA.offset(rect.centerX(), rect.centerY());
                    return pathA;
                }
                if (i10 == 187) {
                    Float[] fArr2 = eVar.f17412l;
                    float fMin2 = Math.min(rect.width(), rect.height());
                    if (fArr2 == null || fArr2.length != 1) {
                        fFloatValue3 = fMin2 * 0.125f;
                        fFloatValue4 = fFloatValue3;
                    } else {
                        if (fArr2[0].floatValue() > 0.5f) {
                            fArr2[0] = Float.valueOf(0.5f);
                        }
                        fFloatValue3 = (0.5f - fArr2[0].floatValue()) * fMin2;
                        fFloatValue4 = (0.5f - fArr2[0].floatValue()) * fMin2;
                    }
                    int i12 = (int) (fMin2 / 2.0f);
                    Path pathA2 = a(i12, i12, (int) fFloatValue3, (int) fFloatValue4, 4);
                    matrix2.reset();
                    matrix2.postScale(rect.width() / fMin2, rect.height() / fMin2);
                    pathA2.transform(matrix2);
                    pathA2.offset(rect.centerX(), rect.centerY());
                    return pathA2;
                }
                if (i10 != 235) {
                    switch (i10) {
                        case 58:
                            Float[] fArr3 = eVar.f17412l;
                            float fMin3 = Math.min(rect.width(), rect.height());
                            if (fArr3 == null || fArr3.length != 1) {
                                fFloatValue5 = fMin3 * 0.375f;
                                fFloatValue6 = fFloatValue5;
                            } else {
                                if (fArr3[0].floatValue() > 0.5f) {
                                    fArr3[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue5 = (0.5f - fArr3[0].floatValue()) * fMin3;
                                fFloatValue6 = (0.5f - fArr3[0].floatValue()) * fMin3;
                            }
                            int i13 = (int) (fMin3 / 2.0f);
                            Path pathA3 = a(i13, i13, (int) fFloatValue5, (int) fFloatValue6, 8);
                            matrix2.reset();
                            matrix2.postScale(rect.width() / fMin3, rect.height() / fMin3);
                            pathA3.transform(matrix2);
                            pathA3.offset(rect.centerX(), rect.centerY());
                            return pathA3;
                        case 59:
                            Float[] fArr4 = eVar.f17412l;
                            float fMin4 = Math.min(rect.width(), rect.height());
                            if (fArr4 == null || fArr4.length != 1) {
                                fFloatValue7 = fMin4 * 0.375f;
                                fFloatValue8 = fFloatValue7;
                            } else {
                                if (fArr4[0].floatValue() > 0.5f) {
                                    fArr4[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue7 = (0.5f - fArr4[0].floatValue()) * fMin4;
                                fFloatValue8 = (0.5f - fArr4[0].floatValue()) * fMin4;
                            }
                            int i14 = ((int) fMin4) / 2;
                            Path pathA4 = a(i14, i14, (int) fFloatValue7, (int) fFloatValue8, 16);
                            matrix2.reset();
                            matrix2.postScale(rect.width() / fMin4, rect.height() / fMin4);
                            pathA4.transform(matrix2);
                            pathA4.offset(rect.centerX(), rect.centerY());
                            return pathA4;
                        case 60:
                            Float[] fArr5 = eVar.f17412l;
                            float fMin5 = Math.min(rect.width(), rect.height());
                            if (fArr5 == null || fArr5.length != 1) {
                                fFloatValue9 = fMin5 * 0.375f;
                                fFloatValue10 = fFloatValue9;
                            } else {
                                if (fArr5[0].floatValue() > 0.5f) {
                                    fArr5[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue9 = (0.5f - fArr5[0].floatValue()) * fMin5;
                                fFloatValue10 = (0.5f - fArr5[0].floatValue()) * fMin5;
                            }
                            int i15 = ((int) fMin5) / 2;
                            Path pathA5 = a(i15, i15, (int) fFloatValue9, (int) fFloatValue10, 32);
                            matrix2.reset();
                            matrix2.postScale(rect.width() / fMin5, rect.height() / fMin5);
                            pathA5.transform(matrix2);
                            pathA5.offset(rect.centerX(), rect.centerY());
                            return pathA5;
                        default:
                            return null;
                    }
                }
            }
            float fMin6 = Math.min(rect.width(), rect.height());
            float f10 = 1.05146f * fMin6;
            float f11 = 1.10557f * fMin6;
            Path pathA6 = a((int) (f10 / 2.0f), (int) (f11 / 2.0f), (int) (f10 * 0.2f), (int) (f11 * 0.2f), 5);
            matrix2.reset();
            matrix2.postScale(rect.width() / fMin6, rect.height() / fMin6);
            pathA6.transform(matrix2);
            pathA6.offset(rect.centerX(), ((((f11 * rect.height()) / fMin6) - rect.height()) / 2.0f) + rect.centerY());
            return pathA6;
        }
        Matrix matrix3 = b.f14656a;
        if (i10 != 12) {
            if (i10 == 92) {
                Float[] fArr6 = eVar.f17412l;
                float fMin7 = Math.min(rect.width(), rect.height());
                if (fArr6 == null || fArr6.length != 1) {
                    fFloatValue15 = fMin7 * 0.368f;
                    fFloatValue16 = fFloatValue15;
                } else {
                    if (fArr6[0].floatValue() > 0.5f) {
                        fArr6[0] = Float.valueOf(0.5f);
                    }
                    fFloatValue15 = fArr6[0].floatValue() * fMin7;
                    fFloatValue16 = fArr6[0].floatValue() * fMin7;
                }
                int i16 = ((int) fMin7) / 2;
                Path pathA7 = a(i16, i16, (int) fFloatValue15, (int) fFloatValue16, 24);
                matrix3.reset();
                matrix3.postScale(rect.width() / fMin7, rect.height() / fMin7);
                pathA7.transform(matrix3);
                pathA7.offset(rect.centerX(), rect.centerY());
                return pathA7;
            }
            if (i10 == 187) {
                Float[] fArr7 = eVar.f17412l;
                float fMin8 = Math.min(rect.width(), rect.height());
                if (fArr7 == null || fArr7.length != 1) {
                    fFloatValue17 = fMin8 * 0.125f;
                    fFloatValue18 = fFloatValue17;
                } else {
                    if (fArr7[0].floatValue() > 0.5f) {
                        fArr7[0] = Float.valueOf(0.5f);
                    }
                    fFloatValue17 = fArr7[0].floatValue() * fMin8;
                    fFloatValue18 = fArr7[0].floatValue() * fMin8;
                }
                int i17 = (int) (fMin8 / 2.0f);
                Path pathA8 = a(i17, i17, (int) fFloatValue17, (int) fFloatValue18, 4);
                matrix3.reset();
                matrix3.postScale(rect.width() / fMin8, rect.height() / fMin8);
                pathA8.transform(matrix3);
                pathA8.offset(rect.centerX(), rect.centerY());
                return pathA8;
            }
            switch (i10) {
                case 58:
                    Float[] fArr8 = eVar.f17412l;
                    float fMin9 = Math.min(rect.width(), rect.height());
                    if (fArr8 == null || fArr8.length != 1) {
                        fFloatValue19 = fMin9 * 0.36f;
                        fFloatValue20 = fFloatValue19;
                    } else {
                        if (fArr8[0].floatValue() > 0.5f) {
                            fArr8[0] = Float.valueOf(0.5f);
                        }
                        fFloatValue19 = fArr8[0].floatValue() * fMin9;
                        fFloatValue20 = fArr8[0].floatValue() * fMin9;
                    }
                    int i18 = (int) (fMin9 / 2.0f);
                    Path pathA9 = a(i18, i18, (int) fFloatValue19, (int) fFloatValue20, 8);
                    matrix3.reset();
                    matrix3.postScale(rect.width() / fMin9, rect.height() / fMin9);
                    pathA9.transform(matrix3);
                    pathA9.offset(rect.centerX(), rect.centerY());
                    return pathA9;
                case 59:
                    Float[] fArr9 = eVar.f17412l;
                    float fMin10 = Math.min(rect.width(), rect.height());
                    if (fArr9 == null || fArr9.length != 1) {
                        fFloatValue21 = fMin10 * 0.368f;
                        fFloatValue22 = fFloatValue21;
                    } else {
                        if (fArr9[0].floatValue() > 0.5f) {
                            fArr9[0] = Float.valueOf(0.5f);
                        }
                        fFloatValue21 = fArr9[0].floatValue() * fMin10;
                        fFloatValue22 = fArr9[0].floatValue() * fMin10;
                    }
                    int i19 = ((int) fMin10) / 2;
                    Path pathA10 = a(i19, i19, (int) fFloatValue21, (int) fFloatValue22, 16);
                    matrix3.reset();
                    matrix3.postScale(rect.width() / fMin10, rect.height() / fMin10);
                    pathA10.transform(matrix3);
                    pathA10.offset(rect.centerX(), rect.centerY());
                    return pathA10;
                case 60:
                    Float[] fArr10 = eVar.f17412l;
                    float fMin11 = Math.min(rect.width(), rect.height());
                    if (fArr10 == null || fArr10.length != 1) {
                        fFloatValue23 = fMin11 * 0.368f;
                        fFloatValue24 = fFloatValue23;
                    } else {
                        if (fArr10[0].floatValue() > 0.5f) {
                            fArr10[0] = Float.valueOf(0.5f);
                        }
                        fFloatValue23 = fArr10[0].floatValue() * fMin11;
                        fFloatValue24 = fArr10[0].floatValue() * fMin11;
                    }
                    int i20 = ((int) fMin11) / 2;
                    Path pathA11 = a(i20, i20, (int) fFloatValue23, (int) fFloatValue24, 32);
                    matrix3.reset();
                    matrix3.postScale(rect.width() / fMin11, rect.height() / fMin11);
                    pathA11.transform(matrix3);
                    pathA11.offset(rect.centerX(), rect.centerY());
                    return pathA11;
                default:
                    switch (i10) {
                        case 235:
                            break;
                        case 236:
                            Float[] fArr11 = eVar.f17412l;
                            float fMin12 = Math.min(rect.width(), rect.height());
                            if (fArr11 == null || fArr11.length != 2) {
                                fFloatValue25 = fMin12 * 1.1547f;
                                fFloatValue26 = fFloatValue25 * 0.28f;
                                fFloatValue27 = 0.28f * fMin12;
                            } else {
                                fFloatValue25 = fArr11[1].floatValue() * fMin12;
                                if (fArr11[0].floatValue() > 0.5f) {
                                    fArr11[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue26 = fArr11[0].floatValue() * fFloatValue25;
                                fFloatValue27 = fArr11[0].floatValue() * fMin12;
                            }
                            Path pathA12 = a((int) (fFloatValue25 / 2.0f), (int) (fMin12 / 2.0f), (int) fFloatValue26, (int) fFloatValue27, 6);
                            matrix3.reset();
                            matrix3.postScale(rect.width() / fMin12, rect.height() / fMin12);
                            pathA12.transform(matrix3);
                            pathA12.offset(rect.centerX(), rect.centerY());
                            return pathA12;
                        case 237:
                            Float[] fArr12 = eVar.f17412l;
                            float fMin13 = Math.min(rect.width(), rect.height());
                            if (fArr12 == null || fArr12.length != 3) {
                                fFloatValue28 = fMin13 * 1.02572f;
                                fFloatValue29 = fMin13 * 1.0521f;
                                fFloatValue30 = fFloatValue28 * 0.32f;
                                fFloatValue31 = 0.32f * fFloatValue29;
                            } else {
                                fFloatValue28 = fArr12[1].floatValue() * fMin13;
                                fFloatValue29 = fArr12[2].floatValue() * fMin13;
                                if (fArr12[0].floatValue() > 0.5f) {
                                    fArr12[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue30 = fArr12[0].floatValue() * fFloatValue28;
                                fFloatValue31 = fArr12[0].floatValue() * fFloatValue29;
                            }
                            Path pathA13 = a((int) (fFloatValue28 / 2.0f), (int) (fFloatValue29 / 2.0f), (int) fFloatValue30, (int) fFloatValue31, 7);
                            matrix3.reset();
                            matrix3.postScale(rect.width() / fMin13, rect.height() / fMin13);
                            pathA13.transform(matrix3);
                            pathA13.offset(rect.centerX(), rect.centerY());
                            return pathA13;
                        case 238:
                            Float[] fArr13 = eVar.f17412l;
                            float fMin14 = Math.min(rect.width(), rect.height());
                            if (fArr13 == null || fArr13.length != 2) {
                                fFloatValue32 = fMin14 * 1.05146f;
                                fFloatValue33 = fFloatValue32 * 0.42f;
                                fFloatValue34 = 0.42f * fMin14;
                            } else {
                                fFloatValue32 = fArr13[1].floatValue() * fMin14;
                                if (fArr13[0].floatValue() > 0.5f) {
                                    fArr13[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue33 = fArr13[0].floatValue() * fFloatValue32;
                                fFloatValue34 = fArr13[0].floatValue() * fMin14;
                            }
                            Path pathA14 = a(((int) fFloatValue32) / 2, ((int) fMin14) / 2, (int) fFloatValue33, (int) fFloatValue34, 10);
                            matrix3.reset();
                            matrix3.postScale(rect.width() / fMin14, rect.height() / fMin14);
                            pathA14.transform(matrix3);
                            pathA14.offset(rect.centerX(), rect.centerY());
                            return pathA14;
                        case UnknownRecord.PHONETICPR_00EF /* 239 */:
                            Float[] fArr14 = eVar.f17412l;
                            float fMin15 = Math.min(rect.width(), rect.height());
                            if (fArr14 == null || fArr14.length != 1) {
                                fFloatValue35 = fMin15 * 0.368f;
                                fFloatValue36 = fFloatValue35;
                            } else {
                                if (fArr14[0].floatValue() > 0.5f) {
                                    fArr14[0] = Float.valueOf(0.5f);
                                }
                                fFloatValue35 = fArr14[0].floatValue() * fMin15;
                                fFloatValue36 = fArr14[0].floatValue() * fMin15;
                            }
                            int i21 = ((int) fMin15) / 2;
                            Path pathA15 = a(i21, i21, (int) fFloatValue35, (int) fFloatValue36, 12);
                            matrix3.reset();
                            matrix3.postScale(rect.width() / fMin15, rect.height() / fMin15);
                            pathA15.transform(matrix3);
                            pathA15.offset(rect.centerX(), rect.centerY());
                            return pathA15;
                        default:
                            return null;
                    }
                    break;
            }
        }
        Float[] fArr15 = eVar.f17412l;
        float fMin16 = Math.min(rect.width(), rect.height());
        if (fArr15 == null || fArr15.length != 3) {
            fFloatValue11 = fMin16 * 1.05146f;
            fFloatValue12 = fMin16 * 1.10557f;
            fFloatValue13 = fFloatValue11 * 0.2f;
            fFloatValue14 = fFloatValue12 * 0.2f;
        } else {
            fFloatValue11 = fArr15[1].floatValue() * fMin16;
            fFloatValue12 = fArr15[2].floatValue() * fMin16;
            if (fArr15[0].floatValue() > 0.5f) {
                fArr15[0] = Float.valueOf(0.5f);
            }
            fFloatValue13 = fArr15[0].floatValue() * fFloatValue11;
            fFloatValue14 = fArr15[0].floatValue() * fFloatValue12;
        }
        Path pathA16 = a((int) (fFloatValue11 / 2.0f), (int) (fFloatValue12 / 2.0f), (int) fFloatValue13, (int) fFloatValue14, 5);
        matrix3.reset();
        matrix3.postScale(rect.width() / fMin16, rect.height() / fMin16);
        pathA16.transform(matrix3);
        pathA16.offset(rect.centerX(), ((((fFloatValue12 * rect.height()) / fMin16) - rect.height()) / 2.0f) + rect.centerY());
        return pathA16;
    }
}
