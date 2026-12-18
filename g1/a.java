package g1;

import a.i;
import a.j;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import p1.b;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f11412a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f11413b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f11414c = new ArrayList();
    public static final Matrix d = new Matrix();

    /* JADX WARN: Code duplicated, block: B:263:0x08fa A[PHI: r12
  0x08fa: PHI (r12v2 float) = (r12v1 float), (r12v1 float), (r12v7 float), (r12v7 float) binds: [B:251:0x08da, B:253:0x08dd, B:259:0x08ee, B:261:0x08f2] A[DONT_GENERATE, DONT_INLINE]] */
    public static Object a(e eVar, Rect rect) {
        b bVar;
        float fFloatValue;
        Float f10;
        Float f11;
        float fWidth;
        float fWidth2;
        Float f12;
        float fWidth3;
        float fWidth4;
        Float f13;
        float fHeight;
        float fHeight2;
        Float f14;
        b bVar2;
        float fWidth5;
        float fFloatValue2;
        Path path = f11413b;
        path.reset();
        ArrayList arrayList = f11414c;
        arrayList.clear();
        int i10 = eVar.f17411k;
        if (i10 == 16) {
            float fMin = Math.min(rect.height(), rect.width()) * 0.25f;
            Float[] fArr = eVar.f17412l;
            if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
                fMin = Math.min(rect.height(), rect.width()) * fArr[0].floatValue();
            }
            b bVar3 = eVar.f17400c;
            c1.b bVar4 = new c1.b();
            Path path2 = new Path();
            path2.addRect(rect.left, rect.top + fMin, rect.right - fMin, rect.bottom, Path.Direction.CW);
            bVar4.f4821b = bVar3;
            bVar4.f4820a = path2;
            bVar4.a(eVar.f17405i);
            arrayList.add(bVar4);
            if (bVar3 != null) {
                bVar = new b();
                bVar.f15138c = (byte) 0;
                int i11 = bVar3.d;
                bVar.d = Color.rgb(a0.b.f(0.2d, Color.red(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.2d, Color.green(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.2d, Color.blue(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            } else {
                bVar = bVar3;
            }
            c1.b bVar5 = new c1.b();
            Path path3 = new Path();
            path3.moveTo(rect.left + fMin, rect.top);
            path3.lineTo(rect.right, rect.top);
            path3.lineTo(rect.right - fMin, rect.top + fMin);
            path3.lineTo(rect.left, rect.top + fMin);
            path3.close();
            bVar5.f4821b = bVar;
            bVar5.f4820a = path3;
            bVar5.a(eVar.f17405i);
            arrayList.add(bVar5);
            if (bVar3 != null) {
                bVar = new b();
                bVar.f15138c = (byte) 0;
                int i12 = bVar3.d;
                bVar.d = Color.rgb(a0.b.f(-0.2d, Color.red(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.green(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.blue(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            c1.b bVar6 = new c1.b();
            Path path4 = new Path();
            path4.moveTo(rect.right - fMin, rect.top + fMin);
            path4.lineTo(rect.right, rect.top);
            path4.lineTo(rect.right, rect.bottom - fMin);
            path4.lineTo(rect.right - fMin, rect.bottom);
            path4.close();
            bVar6.a(eVar.f17405i);
            bVar6.f4821b = bVar;
            bVar6.f4820a = path4;
            arrayList.add(bVar6);
            return arrayList;
        }
        RectF rectF = f11412a;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 270.0f;
        if (i10 == 19) {
            Float[] fArr2 = eVar.f17412l;
            if (!eVar.f17413m) {
                if (fArr2 == null || fArr2.length < 1) {
                    fFloatValue = 0.0f;
                } else {
                    Float f15 = fArr2[0];
                    fFloatValue4 = f15 != null ? f15.floatValue() / 3.0f : 0.0f;
                    if (fArr2.length < 2 || (f10 = fArr2[1]) == null) {
                        fFloatValue = 0.0f;
                    } else {
                        fFloatValue = f10.floatValue() / 3.0f;
                    }
                }
                if (fFloatValue4 < 0.0f) {
                    fFloatValue4 += 360.0f;
                }
                fFloatValue3 = fFloatValue < 0.0f ? fFloatValue + 360.0f : fFloatValue;
            } else if (fArr2 != null && fArr2.length >= 2) {
                fFloatValue4 = fArr2[0].floatValue() * 1.6666666f;
                fFloatValue3 = fArr2[1].floatValue() * 1.6666666f;
            }
            b bVar7 = eVar.f17400c;
            new c1.b();
            new Path();
            if (bVar7 != null) {
                c1.b bVar8 = new c1.b();
                Path path5 = new Path();
                path5.moveTo(rect.exactCenterX(), rect.exactCenterY());
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path5.arcTo(rectF, fFloatValue4, ((fFloatValue3 - fFloatValue4) + 360.0f) % 360.0f);
                path5.close();
                bVar8.f4820a = path5;
                bVar8.f4821b = bVar7;
                arrayList.add(bVar8);
            }
            if (eVar.m()) {
                c1.b bVar9 = new c1.b();
                Path path6 = new Path();
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path6.arcTo(rectF, fFloatValue4, ((fFloatValue3 - fFloatValue4) + 360.0f) % 360.0f);
                bVar9.f4820a = path6;
                bVar9.a(eVar.f17405i);
                arrayList.add(bVar9);
            }
            return arrayList;
        }
        if (i10 == 65) {
            return l(eVar, rect);
        }
        if (i10 == 234) {
            return g(rect);
        }
        if (i10 == 56) {
            float fWidth6 = rect.width() / 2.0f;
            float fTan = ((float) Math.tan(Math.toRadians(36.0d))) * fWidth6;
            path.moveTo(rect.left + fWidth6, rect.top);
            path.lineTo(rect.right, rect.top + fTan);
            path.lineTo(rect.right - ((rect.height() - fTan) * ((float) Math.tan(Math.toRadians(18.0d)))), rect.bottom);
            path.lineTo(((rect.height() - fTan) * ((float) Math.tan(Math.toRadians(18.0d)))) + rect.left, rect.bottom);
            path.lineTo(rect.left, rect.top + fTan);
            path.close();
            return path;
        }
        Matrix matrix = d;
        float fFloatValue5 = 0.2f;
        if (i10 == 57) {
            float fMin2 = Math.min(rect.width(), rect.height());
            Float[] fArr3 = eVar.f17412l;
            if (fArr3 != null && fArr3.length >= 1 && (f11 = fArr3[0]) != null) {
                fFloatValue5 = f11.floatValue();
            }
            float f16 = fMin2 * fFloatValue5;
            rectF.set(0.0f, 0.0f, fMin2, fMin2);
            path.addOval(rectF, Path.Direction.CCW);
            double dAcos = fFloatValue5 <= 0.25f ? Math.acos((fFloatValue5 * 0.5f) / (0.5f - fFloatValue5)) : (((double) (0.5f - fFloatValue5)) * 1.0471975511965976d) / 0.25d;
            float f17 = fMin2 - f16;
            rectF.set(f16, f16, f17, f17);
            float f18 = (float) (((2.0d * dAcos) / 3.141592653589793d) * 180.0d);
            path.arcTo(rectF, (float) (((5.497787143782138d - dAcos) / 3.141592653589793d) * 180.0d), f18, true);
            path.close();
            path.arcTo(rectF, (float) (((2.356194490192345d - dAcos) / 3.141592653589793d) * 180.0d), f18, true);
            path.close();
            matrix.reset();
            matrix.postScale(rect.width() / fMin2, rect.height() / fMin2);
            path.transform(matrix);
            path.offset(rect.left, rect.top);
            return path;
        }
        if (i10 == 73) {
            float fWidth7 = rect.width();
            float fHeight3 = rect.height();
            path.moveTo((fWidth7 * 0.4f) + rect.left, rect.top);
            path.lineTo((0.6f * fWidth7) + rect.left, (0.2857f * fHeight3) + rect.top);
            path.lineTo((0.5167f * fWidth7) + rect.left, (0.3f * fHeight3) + rect.top);
            path.lineTo(rect.right - (0.23f * fWidth7), rect.bottom - (0.44f * fHeight3));
            path.lineTo(rect.right - (0.3448f * fWidth7), rect.bottom - (0.4f * fHeight3));
            path.lineTo(rect.right, rect.bottom);
            path.lineTo((0.4615f * fWidth7) + rect.left, rect.bottom - (0.3167f * fHeight3));
            path.lineTo((0.5455f * fWidth7) + rect.left, rect.bottom - (fHeight3 * 0.35f));
            path.lineTo((0.25f * fWidth7) + rect.left, (0.4545f * fHeight3) + rect.top);
            path.lineTo((fWidth7 * 0.35f) + rect.left, (0.3921f * fHeight3) + rect.top);
            path.lineTo(rect.left, (fHeight3 * 0.19f) + rect.top);
            path.close();
            return path;
        }
        if (i10 == 74) {
            path.moveTo(0.0f, 30.0f);
            path.cubicTo(0.0f, -10.0f, 40.0f, 0.0f, 50.0f, 20.0f);
            path.cubicTo(60.0f, 0.0f, 100.0f, -10.0f, 100.0f, 30.0f);
            path.cubicTo(100.0f, 60.0f, 60.0f, 100.0f, 50.0f, 100.0f);
            path.cubicTo(40.0f, 100.0f, 0.0f, 60.0f, 0.0f, 30.0f);
            path.close();
            matrix.reset();
            matrix.postScale(rect.width() / 100.0f, rect.height() / 100.0f);
            path.transform(matrix);
            path.offset(rect.left, rect.top);
            return path;
        }
        if (i10 == 95) {
            return c(eVar, rect);
        }
        if (i10 == 96) {
            return u(eVar, rect);
        }
        switch (i10) {
            case 3:
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path.addOval(rectF, Path.Direction.CW);
                return path;
            case 4:
                path.moveTo(rect.exactCenterX(), rect.top);
                path.lineTo(rect.right, rect.exactCenterY());
                path.lineTo(rect.exactCenterX(), rect.bottom);
                path.lineTo(rect.left, rect.exactCenterY());
                path.close();
                return path;
            case 5:
                float fWidth8 = rect.width() * 0.5f;
                Float[] fArr4 = eVar.f17412l;
                if (fArr4 != null && fArr4.length >= 1 && fArr4[0] != null) {
                    fWidth8 = rect.width() * fArr4[0].floatValue();
                }
                path.moveTo(rect.left + fWidth8, rect.top);
                path.lineTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.close();
                return path;
            case 6:
                path.moveTo(rect.left, rect.top);
                path.lineTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.close();
                return path;
            case 7:
                Float[] fArr5 = eVar.f17412l;
                if (eVar.f17413m) {
                    fWidth = Math.min(rect.width(), rect.height()) * 0.2f;
                    if (fArr5 != null && fArr5.length >= 1 && fArr5[0] != null) {
                        fWidth2 = Math.min(rect.width(), rect.height());
                        f12 = fArr5[0];
                        fWidth = fWidth2 * f12.floatValue();
                    }
                } else {
                    fWidth = rect.width() * 0.25f;
                    if (fArr5 != null && fArr5.length >= 1 && fArr5[0] != null) {
                        fWidth2 = rect.width();
                        f12 = fArr5[0];
                        fWidth = fWidth2 * f12.floatValue();
                    }
                }
                path.reset();
                path.moveTo(rect.left + fWidth, rect.top);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.right - fWidth, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.close();
                return path;
            case 8:
                Float[] fArr6 = eVar.f17412l;
                if (eVar.f17413m) {
                    float fMin3 = Math.min(rect.width(), rect.height()) * 0.2f;
                    if (fArr6 != null && fArr6.length >= 1 && fArr6[0] != null) {
                        fMin3 = Math.min(rect.width(), rect.height()) * fArr6[0].floatValue();
                    }
                    path.moveTo(rect.left + fMin3, rect.top);
                    path.lineTo(rect.right - fMin3, rect.top);
                    path.lineTo(rect.right, rect.bottom);
                    path.lineTo(rect.left, rect.bottom);
                } else {
                    float fWidth9 = rect.width() * 0.25f;
                    if (fArr6 != null && fArr6.length >= 1 && fArr6[0] != null) {
                        fWidth9 = rect.width() * fArr6[0].floatValue();
                    }
                    path.moveTo(rect.left, rect.top);
                    path.lineTo(rect.right, rect.top);
                    path.lineTo(rect.right - fWidth9, rect.bottom);
                    path.lineTo(rect.left + fWidth9, rect.bottom);
                }
                path.close();
                return path;
            case 9:
                Float[] fArr7 = eVar.f17412l;
                if (eVar.f17413m) {
                    fWidth3 = Math.min(rect.width(), rect.height()) * 0.25f;
                    if (fArr7 != null && fArr7.length >= 1 && fArr7[0] != null) {
                        fWidth4 = Math.min(rect.width(), rect.height());
                        f13 = fArr7[0];
                        fWidth3 = fWidth4 * f13.floatValue();
                    }
                } else {
                    fWidth3 = rect.width() * 0.25f;
                    if (fArr7 != null && fArr7.length >= 1 && fArr7[0] != null) {
                        fWidth4 = rect.width();
                        f13 = fArr7[0];
                        fWidth3 = fWidth4 * f13.floatValue();
                    }
                }
                path.moveTo(rect.left + fWidth3, rect.top);
                path.lineTo(rect.right - fWidth3, rect.top);
                path.lineTo(rect.right, rect.exactCenterY());
                path.lineTo(rect.right - fWidth3, rect.bottom);
                path.lineTo(rect.left + fWidth3, rect.bottom);
                path.lineTo(rect.left, rect.exactCenterY());
                path.close();
                return path;
            case 10:
                float fMin4 = Math.min(rect.width(), rect.height()) * 0.25f;
                Float[] fArr8 = eVar.f17412l;
                if (fArr8 != null && fArr8.length >= 1 && fArr8[0] != null) {
                    fMin4 = Math.min(rect.width(), rect.height()) * fArr8[0].floatValue();
                }
                path.moveTo(rect.left + fMin4, rect.top);
                path.lineTo(rect.right - fMin4, rect.top);
                path.lineTo(rect.right, rect.top + fMin4);
                path.lineTo(rect.right, rect.bottom - fMin4);
                path.lineTo(rect.right - fMin4, rect.bottom);
                path.lineTo(rect.left + fMin4, rect.bottom);
                path.lineTo(rect.left, rect.bottom - fMin4);
                path.lineTo(rect.left, rect.top + fMin4);
                path.close();
                return path;
            case 11:
                float fMin5 = Math.min(rect.height(), rect.width()) * 0.25f;
                Float[] fArr9 = eVar.f17412l;
                if (fArr9 != null && fArr9.length >= 1 && fArr9[0] != null) {
                    fMin5 = Math.min(rect.height(), rect.width()) * fArr9[0].floatValue();
                }
                path.moveTo(rect.left, rect.top + fMin5);
                path.lineTo(rect.left + fMin5, rect.top + fMin5);
                path.lineTo(rect.left + fMin5, rect.top);
                path.lineTo(rect.right - fMin5, rect.top);
                path.lineTo(rect.right - fMin5, rect.top + fMin5);
                path.lineTo(rect.right, rect.top + fMin5);
                path.lineTo(rect.right, rect.bottom - fMin5);
                path.lineTo(rect.right - fMin5, rect.bottom - fMin5);
                path.lineTo(rect.right - fMin5, rect.bottom);
                path.lineTo(rect.left + fMin5, rect.bottom);
                path.lineTo(rect.left + fMin5, rect.bottom - fMin5);
                path.lineTo(rect.left, rect.bottom - fMin5);
                path.close();
                return path;
            default:
                switch (i10) {
                    case 21:
                        float fMin6 = Math.min(rect.height(), rect.width()) * 0.16f;
                        Float[] fArr10 = eVar.f17412l;
                        if (fArr10 != null && fArr10.length >= 1 && fArr10[0] != null) {
                            fMin6 = Math.min(rect.height(), rect.width()) * fArr10[0].floatValue();
                        }
                        float f19 = rect.right;
                        float f20 = rect.top;
                        rectF.set(f19 - fMin6, f20 - fMin6, f19 + fMin6, f20 + fMin6);
                        path.arcTo(rectF, 180.0f, -90.0f);
                        float f21 = rect.right;
                        float f22 = rect.bottom;
                        rectF.set(f21 - fMin6, f22 - fMin6, f21 + fMin6, f22 + fMin6);
                        path.arcTo(rectF, 270.0f, -90.0f);
                        float f23 = rect.left;
                        float f24 = rect.bottom;
                        rectF.set(f23 - fMin6, f24 - fMin6, f23 + fMin6, f24 + fMin6);
                        path.arcTo(rectF, 0.0f, -90.0f);
                        float f25 = rect.left;
                        float f26 = rect.top;
                        rectF.set(f25 - fMin6, f26 - fMin6, f25 + fMin6, f26 + fMin6);
                        path.arcTo(rectF, 90.0f, -90.0f);
                        path.close();
                        return path;
                    case 22:
                        Float[] fArr11 = eVar.f17412l;
                        if (eVar.f17413m) {
                            fHeight = Math.min(rect.height(), rect.width()) * 0.175f;
                            if (fArr11 != null && fArr11.length >= 1 && fArr11[0] != null) {
                                fHeight2 = Math.min(rect.height(), rect.width());
                                f14 = fArr11[0];
                                fHeight = fHeight2 * f14.floatValue();
                            }
                        } else {
                            fHeight = 0.25f * rect.height();
                            if (fArr11 != null && fArr11.length > 0 && fArr11[0] != null) {
                                fHeight2 = rect.height();
                                f14 = fArr11[0];
                                fHeight = fHeight2 * f14.floatValue();
                            }
                        }
                        b bVar10 = eVar.f17400c;
                        if (bVar10 != null) {
                            bVar2 = new b();
                            bVar2.f15138c = (byte) 0;
                            int i13 = bVar10.d;
                            bVar2.d = Color.rgb(a0.b.f(0.4d, Color.red(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.4d, Color.green(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.4d, Color.blue(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                        } else {
                            bVar2 = bVar10;
                        }
                        c1.b bVar11 = new c1.b();
                        Path path7 = new Path();
                        float f27 = rect.left;
                        float f28 = rect.top;
                        rectF.set(f27, f28, rect.right, f28 + fHeight);
                        path7.addOval(rectF, Path.Direction.CW);
                        bVar11.f4821b = bVar2;
                        bVar11.f4820a = path7;
                        bVar11.a(eVar.f17405i);
                        arrayList.add(bVar11);
                        c1.b bVar12 = new c1.b();
                        Path path8 = new Path();
                        path8.arcTo(rectF, 180.0f, -180.0f);
                        float f29 = rect.left;
                        float f30 = rect.bottom;
                        rectF.set(f29, f30 - fHeight, rect.right, f30);
                        path8.arcTo(rectF, 0.0f, 180.0f);
                        path8.close();
                        bVar12.a(eVar.f17405i);
                        bVar12.f4821b = bVar10;
                        bVar12.f4820a = path8;
                        arrayList.add(bVar12);
                        return arrayList;
                    case 23:
                        Float[] fArr12 = eVar.f17412l;
                        if (eVar.f17413m) {
                            fWidth5 = Math.min(rect.height(), rect.width()) * 0.25f;
                            if (fArr12 != null && fArr12.length >= 1 && fArr12[0] != null) {
                                fWidth5 = Math.min(rect.height(), rect.width()) * fArr12[0].floatValue();
                            }
                            fFloatValue2 = fWidth5;
                        } else {
                            fWidth5 = rect.width() * 0.25f;
                            float fHeight4 = rect.height() * 0.25f;
                            if (fArr12 == null || fArr12.length < 1 || fArr12[0] == null) {
                                fFloatValue2 = fHeight4;
                            } else {
                                fWidth5 = rect.width() * fArr12[0].floatValue();
                                fFloatValue2 = fArr12[0].floatValue() * rect.height();
                            }
                        }
                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                        path.addOval(rectF, Path.Direction.CW);
                        rectF.set(rect.left + fWidth5, rect.top + fFloatValue2, rect.right - fWidth5, rect.bottom - fFloatValue2);
                        path.addOval(rectF, Path.Direction.CCW);
                        return path;
                    default:
                        switch (i10) {
                            case 84:
                                return b(eVar, rect);
                            case 85:
                                return q(eVar, rect);
                            case 86:
                                return t(eVar, rect);
                            case 87:
                                return p(eVar, rect);
                            case 88:
                                return s(eVar, rect);
                            default:
                                switch (i10) {
                                    case ShapeTypes.SQUARE_TABS /* 183 */:
                                        return v(eVar, rect);
                                    case ShapeTypes.PLAQUE_TABS /* 184 */:
                                        float fWidth10 = rect.width() * 0.5f;
                                        Float[] fArr13 = eVar.f17412l;
                                        if (fArr13 != null && fArr13.length >= 1 && fArr13[0] != null) {
                                            fWidth10 = rect.width() * (1.0f - fArr13[0].floatValue());
                                        }
                                        int i14 = rect.left;
                                        rectF.set(i14, rect.top, (rect.right * 2) - i14, rect.bottom);
                                        path.arcTo(rectF, 90.0f, 180.0f);
                                        float f31 = rect.right;
                                        rectF.set(f31 - fWidth10, rect.top, f31 + fWidth10, rect.bottom);
                                        path.arcTo(rectF, 270.0f, -180.0f);
                                        return path;
                                    case ShapeTypes.CHART_X /* 185 */:
                                        return e(eVar, rect);
                                    case ShapeTypes.CHART_STAR /* 186 */:
                                        return d(eVar, rect);
                                    default:
                                        switch (i10) {
                                            case 217:
                                                return o(rect);
                                            case 218:
                                                return i(rect);
                                            case 219:
                                                return k(rect);
                                            case 220:
                                                return r(eVar, rect);
                                            case 221:
                                                return f(eVar, rect);
                                            case 222:
                                                return w(eVar, rect);
                                            case 223:
                                                return m(eVar, rect);
                                            case 224:
                                                return n(eVar, rect);
                                            case 225:
                                                return h(eVar, rect);
                                            case 226:
                                                return j(eVar, rect);
                                            default:
                                                return null;
                                        }
                                }
                        }
                }
        }
    }

    public static ArrayList b(e eVar, Rect rect) {
        b bVar;
        float fMin = Math.min(rect.height(), rect.width()) * 0.125f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
            fMin = Math.min(rect.height(), rect.width()) * fArr[0].floatValue();
        }
        b bVar2 = eVar.f17400c;
        if (bVar2 != null) {
            bVar = new b();
            bVar.f15138c = (byte) 0;
            int i10 = bVar2.d;
            bVar.d = Color.rgb(a0.b.f(0.2d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.2d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.2d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        } else {
            bVar = bVar2;
        }
        c1.b bVar3 = new c1.b();
        Path path = new Path();
        path.moveTo(rect.left, rect.top);
        path.lineTo(rect.right, rect.top);
        path.lineTo(rect.right - fMin, rect.top + fMin);
        path.lineTo(rect.left + fMin, rect.top + fMin);
        path.close();
        bVar3.a(eVar.f17405i);
        bVar3.f4821b = bVar;
        bVar3.f4820a = path;
        ArrayList arrayList = f11414c;
        arrayList.add(bVar3);
        if (bVar2 != null) {
            bVar = new b();
            bVar.f15138c = (byte) 0;
            int i11 = bVar2.d;
            bVar.d = Color.rgb(a0.b.f(-0.4d, Color.red(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.4d, Color.green(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.4d, Color.blue(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        c1.b bVar4 = new c1.b();
        Path path2 = new Path();
        path2.moveTo(rect.right - fMin, rect.top + fMin);
        path2.lineTo(rect.right, rect.top);
        path2.lineTo(rect.right, rect.bottom);
        path2.lineTo(rect.right - fMin, rect.bottom - fMin);
        path2.close();
        bVar4.a(eVar.f17405i);
        bVar4.f4821b = bVar;
        bVar4.f4820a = path2;
        arrayList.add(bVar4);
        if (bVar2 != null) {
            bVar = new b();
            bVar.f15138c = (byte) 0;
            int i12 = bVar2.d;
            bVar.d = Color.rgb(a0.b.f(-0.2d, Color.red(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.green(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.blue(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        c1.b bVar5 = new c1.b();
        Path path3 = new Path();
        path3.moveTo(rect.left + fMin, rect.bottom - fMin);
        path3.lineTo(rect.right - fMin, rect.bottom - fMin);
        path3.lineTo(rect.right, rect.bottom);
        path3.lineTo(rect.left, rect.bottom);
        path3.close();
        bVar5.a(eVar.f17405i);
        bVar5.f4821b = bVar;
        bVar5.f4820a = path3;
        arrayList.add(bVar5);
        if (bVar2 != null) {
            bVar = new b();
            bVar.f15138c = (byte) 0;
            int i13 = bVar2.d;
            bVar.d = Color.rgb(a0.b.f(0.4d, Color.red(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.4d, Color.green(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.4d, Color.blue(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        c1.b bVar6 = new c1.b();
        Path path4 = new Path();
        path4.moveTo(rect.left, rect.top);
        path4.lineTo(rect.left + fMin, rect.top + fMin);
        path4.lineTo(rect.left + fMin, rect.bottom - fMin);
        path4.lineTo(rect.left, rect.bottom);
        path4.close();
        bVar6.a(eVar.f17405i);
        bVar6.f4821b = bVar;
        bVar6.f4820a = path4;
        c1.b bVarB = a.a.b(arrayList, bVar6);
        Path path5 = new Path();
        path5.addRect(rect.left + fMin, rect.top + fMin, rect.right - fMin, rect.bottom - fMin, Path.Direction.CW);
        bVarB.a(eVar.f17405i);
        bVarB.f4821b = bVar2;
        bVarB.f4820a = path5;
        arrayList.add(bVarB);
        return arrayList;
    }

    public static Path c(e eVar, Rect rect) {
        float fFloatValue;
        float f10;
        float fMin = Math.min(rect.width(), rect.height()) * 0.25f;
        Float[] fArr = eVar.f17412l;
        float fFloatValue2 = 180.0f;
        float fFloatValue3 = 0.0f;
        if (!eVar.f17413m) {
            if (fArr == null || fArr.length < 1) {
                fMin = rect.width() * 0.25f;
                fFloatValue = 180.0f;
            } else {
                Float f11 = fArr[0];
                fFloatValue = f11 != null ? f11.floatValue() * 0.3295496f : 0.0f;
                fMin = (fArr.length < 2 || fArr[1] == null) ? rect.width() * 0.25f : fArr[1].floatValue() * rect.width();
            }
            if (fFloatValue >= 0.0f) {
                fFloatValue3 = (90.0f - fFloatValue) + 90.0f;
            } else {
                fFloatValue += 360.0f;
                fFloatValue3 = 360.0f - (fFloatValue - 180.0f);
            }
            fFloatValue2 = fFloatValue;
        } else if (fArr != null && fArr.length >= 3) {
            Float f12 = fArr[0];
            fFloatValue2 = f12 != null ? (f12.floatValue() * 10.0f) / 6.0f : 180.0f;
            Float f13 = fArr[1];
            fFloatValue3 = f13 != null ? (f13.floatValue() * 10.0f) / 6.0f : 0.0f;
            if (fArr[2] != null) {
                fMin = fArr[2].floatValue() * Math.min(rect.width(), rect.height());
            }
        }
        RectF rectF = f11412a;
        Path path = f11413b;
        if (fFloatValue3 >= fFloatValue2) {
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            path.arcTo(rectF, fFloatValue2, fFloatValue3 - fFloatValue2);
            rectF.set(rect.left + fMin, rect.top + fMin, rect.right - fMin, rect.bottom - fMin);
            f10 = fFloatValue2 - fFloatValue3;
        } else {
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            path.arcTo(rectF, fFloatValue2, (fFloatValue3 + 360.0f) - fFloatValue2);
            rectF.set(rect.left + fMin, rect.top + fMin, rect.right - fMin, rect.bottom - fMin);
            f10 = (fFloatValue2 - fFloatValue3) - 360.0f;
        }
        path.arcTo(rectF, fFloatValue3, f10);
        path.close();
        return path;
    }

    public static ArrayList d(e eVar, Rect rect) {
        float fMin = Math.min(rect.width(), rect.height()) * 0.08f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
            fMin = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
        }
        b bVar = eVar.f17400c;
        RectF rectF = f11412a;
        ArrayList arrayList = f11414c;
        if (bVar != null) {
            c1.b bVar2 = new c1.b();
            Path path = new Path();
            float f10 = rect.right;
            float f11 = fMin * 3.0f;
            float f12 = rect.top;
            float f13 = fMin * 2.0f;
            rectF.set(f10 - f11, f12, f10 - fMin, f12 + f13);
            path.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(rect.right - fMin, rect.exactCenterY() - f13, rect.right + fMin, rect.exactCenterY());
            path.arcTo(rectF, 180.0f, -90.0f);
            rectF.set(rect.right - fMin, rect.exactCenterY(), rect.right + fMin, rect.exactCenterY() + f13);
            path.arcTo(rectF, 270.0f, -90.0f);
            float f14 = rect.right;
            float f15 = rect.bottom;
            rectF.set(f14 - f11, f15 - f13, f14 - fMin, f15);
            path.arcTo(rectF, 0.0f, 90.0f);
            float f16 = rect.left;
            float f17 = rect.bottom;
            rectF.set(f16 + fMin, f17 - f13, f16 + f11, f17);
            path.arcTo(rectF, 90.0f, 90.0f);
            rectF.set(rect.left - fMin, rect.exactCenterY(), rect.left + fMin, rect.exactCenterY() + f13);
            path.arcTo(rectF, 0.0f, -90.0f);
            rectF.set(rect.left - fMin, rect.exactCenterY() - f13, rect.left + fMin, rect.exactCenterY());
            path.arcTo(rectF, 90.0f, -90.0f);
            float f18 = rect.left;
            float f19 = rect.top;
            rectF.set(f18 + fMin, f19, f18 + f11, f19 + f13);
            path.arcTo(rectF, 180.0f, 90.0f);
            path.close();
            bVar2.f4820a = path;
            bVar2.f4821b = bVar;
            arrayList.add(bVar2);
        }
        if (eVar.m()) {
            c1.b bVar3 = new c1.b();
            Path path2 = new Path();
            float f20 = 2.0f * fMin;
            path2.moveTo(rect.right - f20, rect.top);
            float f21 = rect.right;
            float f22 = 3.0f * fMin;
            float f23 = rect.top;
            rectF.set(f21 - f22, f23, f21 - fMin, f23 + f20);
            path2.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(rect.right - fMin, rect.exactCenterY() - f20, rect.right + fMin, rect.exactCenterY());
            path2.arcTo(rectF, 180.0f, -90.0f);
            rectF.set(rect.right - fMin, rect.exactCenterY(), rect.right + fMin, rect.exactCenterY() + f20);
            path2.arcTo(rectF, 270.0f, -90.0f);
            float f24 = rect.right;
            float f25 = rect.bottom;
            rectF.set(f24 - f22, f25 - f20, f24 - fMin, f25);
            path2.arcTo(rectF, 0.0f, 90.0f);
            path2.moveTo(rect.left + f20, rect.bottom);
            float f26 = rect.left;
            float f27 = rect.bottom;
            rectF.set(f26 + fMin, f27 - f20, f26 + f22, f27);
            path2.arcTo(rectF, 90.0f, 90.0f);
            rectF.set(rect.left - fMin, rect.exactCenterY(), rect.left + fMin, rect.exactCenterY() + f20);
            path2.arcTo(rectF, 0.0f, -90.0f);
            rectF.set(rect.left - fMin, rect.exactCenterY() - f20, rect.left + fMin, rect.exactCenterY());
            path2.arcTo(rectF, 90.0f, -90.0f);
            float f28 = rect.left;
            float f29 = rect.top;
            rectF.set(fMin + f28, f29, f28 + f22, f20 + f29);
            path2.arcTo(rectF, 180.0f, 90.0f);
            bVar3.f4820a = path2;
            bVar3.a(eVar.f17405i);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public static ArrayList e(e eVar, Rect rect) {
        float fMin;
        float fMin2;
        Float[] fArr = eVar.f17412l;
        if (fArr == null || fArr.length < 1 || fArr[0] == null) {
            fMin = Math.min(rect.width(), rect.height());
            fMin2 = 0.18f;
        } else {
            fMin2 = Math.min(rect.width(), rect.height());
            fMin = fArr[0].floatValue();
        }
        float f10 = fMin * fMin2;
        b bVar = eVar.f17400c;
        RectF rectF = f11412a;
        ArrayList arrayList = f11414c;
        if (bVar != null) {
            c1.b bVar2 = new c1.b();
            Path path = new Path();
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            path.addRoundRect(rectF, new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, Path.Direction.CW);
            bVar2.f4820a = path;
            bVar2.f4821b = bVar;
            arrayList.add(bVar2);
        }
        if (eVar.m()) {
            c1.b bVar3 = new c1.b();
            Path path2 = new Path();
            float f11 = rect.right;
            float f12 = 2.0f * f10;
            float f13 = rect.top;
            rectF.set(f11 - f12, f13, f11, f13 + f12);
            path2.arcTo(rectF, 270.0f, 90.0f);
            float f14 = rect.right;
            float f15 = rect.bottom;
            rectF.set(f14 - f12, f15 - f12, f14, f15);
            path2.arcTo(rectF, 0.0f, 90.0f);
            path2.moveTo(rect.left + f10, rect.bottom);
            float f16 = rect.left;
            float f17 = rect.bottom;
            rectF.set(f16, f17 - f12, f16 + f12, f17);
            path2.arcTo(rectF, 90.0f, 90.0f);
            float f18 = rect.left;
            float f19 = rect.top;
            rectF.set(f18, f19, f18 + f12, f12 + f19);
            path2.arcTo(rectF, 180.0f, 90.0f);
            bVar3.f4820a = path2;
            bVar3.a(eVar.f17405i);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public static Path f(e eVar, Rect rect) {
        Float[] fArr = eVar.f17412l;
        float fFloatValue = 45.0f;
        float fFloatValue2 = 270.0f;
        if (fArr != null && fArr.length >= 2) {
            Float f10 = fArr[0];
            fFloatValue = f10 != null ? (f10.floatValue() * 10.0f) / 6.0f : 45.0f;
            Float f11 = fArr[1];
            if (f11 != null) {
                fFloatValue2 = (f11.floatValue() * 10.0f) / 6.0f;
            }
        }
        RectF rectF = f11412a;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Path path = f11413b;
        path.arcTo(rectF, fFloatValue, fFloatValue2 - fFloatValue);
        path.close();
        return path;
    }

    public static Path g(Rect rect) {
        Path path = f11413b;
        path.reset();
        RectF rectF = f11412a;
        rectF.set(0.0f, 160.0f, 90.0f, 285.0f);
        path.arcTo(rectF, 120.0f, 148.0f);
        rectF.set(41.0f, 44.0f, 188.0f, 250.0f);
        path.arcTo(rectF, 172.5f, 127.5f);
        rectF.set(140.0f, 14.0f, 264.0f, 220.0f);
        path.arcTo(rectF, 218.0f, 90.0f);
        rectF.set(230.0f, 0.0f, 340.0f, 210.0f);
        path.arcTo(rectF, 219.0f, 92.0f);
        rectF.set(296.0f, 0.0f, 428.0f, 246.0f);
        path.arcTo(rectF, 232.0f, 101.0f);
        rectF.set(342.0f, 60.0f, 454.0f, 214.0f);
        path.arcTo(rectF, 293.0f, 89.0f);
        rectF.set(324.0f, 130.0f, 468.0f, 327.0f);
        path.arcTo(rectF, 319.0f, 119.0f);
        rectF.set(280.0f, 240.0f, 405.0f, 412.0f);
        path.arcTo(rectF, 1.0f, 122.0f);
        rectF.set(168.0f, 274.0f, 312.0f, 468.0f);
        path.arcTo(rectF, 16.0f, 130.0f);
        rectF.set(57.0f, 249.0f, 213.0f, 441.0f);
        path.arcTo(rectF, 56.0f, 74.0f);
        rectF.set(11.0f, 259.0f, 99.0f, 386.0f);
        path.arcTo(rectF, 84.0f, 140.0f);
        path.close();
        Matrix matrix = d;
        matrix.reset();
        matrix.postScale(rect.width() / 468.0f, rect.height() / 468.0f);
        path.transform(matrix);
        path.offset(rect.left, rect.top);
        return path;
    }

    public static Path h(e eVar, Rect rect) {
        float fMin = Math.min(rect.height(), rect.width()) * 0.5f;
        float fMin2 = Math.min(rect.height(), rect.width()) * 0.5f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 2) {
            if (fArr[0] != null) {
                fMin2 = Math.min(rect.height(), rect.width()) * fArr[0].floatValue();
            }
            if (fArr[1] != null) {
                fMin = Math.min(rect.height(), rect.width()) * fArr[1].floatValue();
            }
        }
        float fHeight = rect.height() - fMin2;
        Path path = f11413b;
        path.moveTo(rect.left, rect.top);
        path.lineTo(rect.left + fMin, rect.top);
        path.lineTo(rect.left + fMin, rect.top + fHeight);
        path.lineTo(rect.right, rect.top + fHeight);
        path.lineTo(rect.right, rect.bottom);
        path.lineTo(rect.left, rect.bottom);
        path.close();
        return path;
    }

    public static Path i(Rect rect) {
        float fWidth = rect.width() * 0.1f;
        float fWidth2 = rect.width() * 0.35f;
        float fHeight = rect.height() * 0.2f;
        Path path = f11413b;
        path.moveTo(rect.left + fWidth2, rect.top);
        path.lineTo(rect.right - fWidth2, rect.top);
        path.lineTo(rect.right - fWidth, rect.top + fHeight);
        path.lineTo(rect.right, rect.exactCenterY());
        path.lineTo(rect.right - fWidth, rect.bottom - fHeight);
        path.lineTo(rect.right - fWidth2, rect.bottom);
        path.lineTo(rect.left + fWidth2, rect.bottom);
        path.lineTo(rect.left + fWidth, rect.bottom - fHeight);
        path.lineTo(rect.left, rect.exactCenterY());
        path.lineTo(rect.left + fWidth, rect.top + fHeight);
        path.close();
        return path;
    }

    public static Path j(e eVar, Rect rect) {
        float fHeight = rect.height() * 0.5f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
            fHeight = rect.height() * fArr[0].floatValue();
        }
        float fWidth = (rect.width() * fHeight) / rect.height();
        Path path = f11413b;
        path.moveTo(rect.left, rect.top + fHeight);
        path.lineTo(rect.left + fWidth, rect.top);
        path.lineTo(rect.right, rect.top);
        path.lineTo(rect.left, rect.bottom);
        path.close();
        return path;
    }

    public static Path k(Rect rect) {
        float fWidth = rect.width() * 0.133f;
        float fWidth2 = rect.width() * 0.35f;
        float fHeight = rect.height() * 0.133f;
        float fHeight2 = rect.height() * 0.35f;
        Path path = f11413b;
        path.moveTo(rect.left + fWidth2, rect.top);
        path.lineTo(rect.right - fWidth2, rect.top);
        path.lineTo(rect.right - fWidth, rect.top + fHeight);
        path.lineTo(rect.right, rect.top + fHeight2);
        path.lineTo(rect.right, rect.bottom - fHeight2);
        path.lineTo(rect.right - fWidth, rect.bottom - fHeight);
        path.lineTo(rect.right - fWidth2, rect.bottom);
        path.lineTo(rect.left + fWidth2, rect.bottom);
        path.lineTo(rect.left + fWidth, rect.bottom - fHeight);
        path.lineTo(rect.left, rect.bottom - fHeight2);
        path.lineTo(rect.left, rect.top + fHeight2);
        path.lineTo(rect.left + fWidth, rect.top + fHeight);
        path.close();
        return path;
    }

    public static ArrayList l(e eVar, Rect rect) {
        float f10;
        c1.b bVar;
        Float[] fArr = eVar.f17412l;
        boolean z10 = eVar.f17413m;
        ArrayList arrayList = f11414c;
        if (z10) {
            float fMin = Math.min(rect.width(), rect.height()) * 0.25f;
            if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
                fMin = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
            }
            b bVar2 = eVar.f17400c;
            c1.b bVar3 = new c1.b();
            Path path = new Path();
            path.moveTo(rect.left, rect.top);
            path.lineTo(rect.right, rect.top);
            path.lineTo(rect.right, rect.bottom - fMin);
            path.lineTo(rect.right - fMin, rect.bottom);
            path.lineTo(rect.left, rect.bottom);
            path.close();
            bVar3.a(eVar.f17405i);
            bVar3.f4820a = path;
            bVar3.f4821b = bVar2;
            arrayList.add(bVar3);
            if (bVar2 != null) {
                b bVar4 = new b();
                bVar4.f15138c = (byte) 0;
                int i10 = bVar2.d;
                bVar4.d = Color.rgb(a0.b.f(-0.2d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                bVar2 = bVar4;
            }
            bVar = new c1.b();
            Path path2 = new Path();
            path2.moveTo(rect.right - (((((float) Math.sin(Math.toRadians(75.0d))) * fMin) * ((float) Math.sqrt(6.0d))) / 3.0f), rect.bottom - (((((float) Math.sin(Math.toRadians(75.0d))) * fMin) * ((float) Math.sqrt(6.0d))) / 3.0f));
            path2.lineTo(rect.right, rect.bottom - fMin);
            path2.lineTo(rect.right - fMin, rect.bottom);
            path2.close();
            bVar.a(eVar.f17405i);
            bVar.f4820a = path2;
            bVar.f4821b = bVar2;
        } else {
            float fMin2 = Math.min(rect.width(), rect.height()) * 0.125f;
            if (fArr != null && fArr.length >= 1) {
                fMin2 = Math.min(rect.width(), rect.height()) * (1.0f - fArr[0].floatValue());
            }
            if (rect.height() > rect.width()) {
                fMin2 = (float) (((double) fMin2) * 1.4286d);
                f10 = 0.7f;
            } else {
                f10 = 1.4286f;
            }
            c1.b bVar5 = new c1.b();
            Path path3 = new Path();
            path3.moveTo(rect.left, rect.top);
            path3.lineTo(rect.right, rect.top);
            path3.lineTo(rect.right, rect.bottom - fMin2);
            float f11 = f10 * fMin2;
            path3.lineTo(rect.right - f11, rect.bottom);
            path3.lineTo(rect.left, rect.bottom);
            path3.close();
            b bVar6 = eVar.f17400c;
            bVar5.a(eVar.f17405i);
            bVar5.f4820a = path3;
            bVar5.f4821b = bVar6;
            arrayList.add(bVar5);
            if (bVar6 != null) {
                b bVar7 = new b();
                bVar7.f15138c = (byte) 0;
                int i11 = bVar6.d;
                bVar7.d = Color.rgb(a0.b.f(-0.2d, Color.red(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.green(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.blue(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                bVar6 = bVar7;
            }
            bVar = new c1.b();
            Path path4 = new Path();
            path4.moveTo(rect.right - (((((float) Math.sin(Math.toRadians(75.0d))) * f11) * ((float) Math.sqrt(6.0d))) / 3.0f), rect.bottom - (((((float) Math.sin(Math.toRadians(75.0d))) * fMin2) * ((float) Math.sqrt(6.0d))) / 3.0f));
            path4.lineTo(rect.right, rect.bottom - fMin2);
            path4.lineTo(rect.right - f11, rect.bottom);
            path4.close();
            bVar.a(eVar.f17405i);
            bVar.f4820a = path4;
            bVar.f4821b = bVar6;
        }
        arrayList.add(bVar);
        return arrayList;
    }

    public static Path m(e eVar, Rect rect) {
        float fMin = Math.min(rect.height(), rect.width()) * 0.1f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
            fMin = Math.min(rect.height(), rect.width()) * fArr[0].floatValue();
        }
        RectF rectF = f11412a;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Path path = f11413b;
        path.addRect(rectF, Path.Direction.CW);
        rectF.set(rect.left + fMin, rect.top + fMin, rect.right - fMin, rect.bottom - fMin);
        path.addRect(rectF, Path.Direction.CCW);
        return path;
    }

    public static Path n(e eVar, Rect rect) {
        float fMin = Math.min(rect.height(), rect.width()) * 0.33333f;
        float fMin2 = Math.min(rect.height(), rect.width()) * 0.33333f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 2) {
            if (fArr[0] != null) {
                fMin2 = Math.min(rect.height(), rect.width()) * fArr[0].floatValue();
            }
            if (fArr[1] != null) {
                fMin = Math.min(rect.height(), rect.width()) * fArr[1].floatValue();
            }
        }
        float fWidth = (rect.width() * fMin2) / rect.height();
        float fHeight = (rect.height() * fMin) / rect.width();
        Path path = f11413b;
        path.reset();
        path.moveTo(rect.left, rect.top);
        path.lineTo(rect.right, rect.top);
        path.lineTo(rect.right - fWidth, rect.top + fMin2);
        path.lineTo(rect.left + fMin, rect.top + fMin2);
        path.lineTo(rect.left + fMin, rect.bottom - fHeight);
        path.lineTo(rect.left, rect.bottom);
        path.close();
        return path;
    }

    public static Path o(Rect rect) {
        float fWidth = rect.width() * 0.1f;
        float fWidth2 = rect.width() * 0.275f;
        float fHeight = rect.height() * 0.2f;
        float fHeight2 = rect.height() * 0.35f;
        Path path = f11413b;
        path.reset();
        path.moveTo(rect.exactCenterX(), rect.top);
        path.lineTo(rect.right - fWidth, rect.top + fHeight);
        path.lineTo(rect.right, rect.bottom - fHeight2);
        path.lineTo(rect.right - fWidth2, rect.bottom);
        path.lineTo(rect.left + fWidth2, rect.bottom);
        path.lineTo(rect.left, rect.bottom - fHeight2);
        path.lineTo(rect.left + fWidth, rect.top + fHeight);
        path.close();
        return path;
    }

    public static ArrayList p(e eVar, Rect rect) {
        float fHeight;
        float fHeight2;
        Float f10;
        float fHeight3 = rect.height() * 0.5f;
        Float[] fArr = eVar.f17412l;
        if (eVar.f17413m) {
            fHeight = Math.min(rect.width(), rect.height()) * 0.08333f;
            if (fArr != null && fArr.length >= 2) {
                if (fArr[0] != null) {
                    fHeight = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
                }
                if (fArr[1] != null) {
                    fHeight2 = rect.height();
                    f10 = fArr[1];
                    fHeight3 = fHeight2 * f10.floatValue();
                }
            }
        } else {
            fHeight = rect.height() * 0.08333f;
            if (fArr != null && fArr.length >= 2) {
                if (fArr[0] != null) {
                    fHeight = fArr[0].floatValue() * rect.height();
                }
                if (fArr[1] != null) {
                    fHeight2 = rect.height();
                    f10 = fArr[1];
                    fHeight3 = fHeight2 * f10.floatValue();
                }
            }
        }
        if ((fHeight * 2.0f) + rect.top + fHeight3 > rect.bottom) {
            fHeight = (rect.height() - fHeight3) / 2.0f;
        }
        b bVar = eVar.f17400c;
        RectF rectF = f11412a;
        ArrayList arrayList = f11414c;
        if (bVar != null) {
            c1.b bVar2 = new c1.b();
            Path path = new Path();
            float f11 = fHeight * 2.0f;
            rectF.set(rect.exactCenterX(), rect.bottom - f11, (rect.width() / 2.0f) + rect.right, rect.bottom);
            path.arcTo(rectF, 90.0f, 90.0f);
            rectF.set(rect.left - (rect.width() / 2.0f), rect.top + fHeight3, rect.exactCenterX(), rect.top + fHeight3 + f11);
            path.arcTo(rectF, 0.0f, -90.0f);
            rectF.set(rect.left - (rect.width() / 2.0f), (rect.top + fHeight3) - f11, rect.exactCenterX(), rect.top + fHeight3);
            path.arcTo(rectF, 90.0f, -90.0f);
            rectF.set(rect.exactCenterX(), rect.top, (rect.width() / 2.0f) + rect.right, rect.top + f11);
            path.arcTo(rectF, 180.0f, 90.0f);
            path.close();
            bVar2.f4820a = path;
            bVar2.f4821b = bVar;
            arrayList.add(bVar2);
        }
        if (eVar.m()) {
            c1.b bVar3 = new c1.b();
            Path path2 = new Path();
            float f12 = fHeight * 2.0f;
            rectF.set(rect.exactCenterX(), rect.bottom - f12, (rect.width() / 2.0f) + rect.right, rect.bottom);
            path2.arcTo(rectF, 90.0f, 90.0f);
            rectF.set(rect.left - (rect.width() / 2.0f), rect.top + fHeight3, rect.exactCenterX(), rect.top + fHeight3 + f12);
            path2.arcTo(rectF, 0.0f, -90.0f);
            rectF.set(rect.left - (rect.width() / 2.0f), (rect.top + fHeight3) - f12, rect.exactCenterX(), rect.top + fHeight3);
            path2.arcTo(rectF, 90.0f, -90.0f);
            rectF.set(rect.exactCenterX(), rect.top, (rect.width() / 2.0f) + rect.right, rect.top + f12);
            path2.arcTo(rectF, 180.0f, 90.0f);
            bVar3.f4820a = path2;
            bVar3.a(eVar.f17405i);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public static ArrayList q(e eVar, Rect rect) {
        int iHeight;
        float fHeight;
        Float f10;
        float fFloatValue;
        Float[] fArr = eVar.f17412l;
        if (eVar.f17413m) {
            if (fArr == null || fArr.length < 1) {
                iHeight = Math.min(rect.width(), rect.height());
                fFloatValue = iHeight;
                fHeight = 0.08f;
            } else {
                fHeight = Math.min(rect.width(), rect.height());
                f10 = fArr[0];
                fFloatValue = f10.floatValue();
            }
        } else if (fArr == null || fArr.length < 1 || fArr[0] == null) {
            iHeight = rect.height();
            fFloatValue = iHeight;
            fHeight = 0.08f;
        } else {
            fHeight = rect.height();
            f10 = fArr[0];
            fFloatValue = f10.floatValue();
        }
        float f11 = fFloatValue * fHeight;
        b bVar = eVar.f17400c;
        RectF rectF = f11412a;
        ArrayList arrayList = f11414c;
        if (bVar != null) {
            c1.b bVar2 = new c1.b();
            Path path = new Path();
            int i10 = rect.left;
            float f12 = rect.bottom;
            float f13 = f11 * 2.0f;
            rectF.set(i10, f12 - f13, (rect.right * 2) - i10, f12);
            path.arcTo(rectF, 90.0f, 90.0f);
            int i11 = rect.left;
            float f14 = rect.top;
            rectF.set(i11, f14, (rect.right * 2) - i11, f13 + f14);
            path.arcTo(rectF, 180.0f, 90.0f);
            path.close();
            bVar2.f4820a = path;
            bVar2.f4821b = bVar;
            arrayList.add(bVar2);
        }
        if (eVar.m()) {
            c1.b bVar3 = new c1.b();
            Path path2 = new Path();
            int i12 = rect.left;
            float f15 = rect.bottom;
            float f16 = f11 * 2.0f;
            rectF.set(i12, f15 - f16, (rect.right * 2) - i12, f15);
            path2.arcTo(rectF, 90.0f, 90.0f);
            int i13 = rect.left;
            float f17 = rect.top;
            rectF.set(i13, f17, (rect.right * 2) - i13, f16 + f17);
            path2.arcTo(rectF, 180.0f, 90.0f);
            bVar3.f4820a = path2;
            bVar3.a(eVar.f17405i);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public static Path r(e eVar, Rect rect) {
        Float[] fArr = eVar.f17412l;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 270.0f;
        if (fArr != null && fArr.length >= 2) {
            Float f10 = fArr[0];
            fFloatValue = f10 != null ? f10.floatValue() * 1.6666666f : 0.0f;
            Float f11 = fArr[1];
            if (f11 != null) {
                fFloatValue2 = f11.floatValue() * 1.6666666f;
            }
        }
        Path path = f11413b;
        path.moveTo(rect.centerX(), rect.centerY());
        RectF rectF = f11412a;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        path.arcTo(rectF, fFloatValue, ((fFloatValue2 - fFloatValue) + 360.0f) % 360.0f);
        path.close();
        return path;
    }

    public static ArrayList s(e eVar, Rect rect) {
        float fHeight;
        float fHeight2;
        Float f10;
        float fHeight3 = rect.height() * 0.5f;
        Float[] fArr = eVar.f17412l;
        if (eVar.f17413m) {
            fHeight = Math.min(rect.width(), rect.height()) * 0.08333f;
            if (fArr != null && fArr.length >= 2) {
                if (fArr[0] != null) {
                    fHeight = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
                }
                if (fArr[1] != null) {
                    fHeight2 = rect.height();
                    f10 = fArr[1];
                    fHeight3 = fHeight2 * f10.floatValue();
                }
            }
        } else {
            fHeight = rect.height() * 0.08333f;
            if (fArr != null && fArr.length >= 2) {
                if (fArr[0] != null) {
                    fHeight = fArr[0].floatValue() * rect.height();
                }
                if (fArr[1] != null) {
                    fHeight2 = rect.height();
                    f10 = fArr[1];
                    fHeight3 = fHeight2 * f10.floatValue();
                }
            }
        }
        if ((fHeight * 2.0f) + rect.top + fHeight3 > rect.bottom) {
            fHeight = (rect.height() - fHeight3) / 2.0f;
        }
        b bVar = eVar.f17400c;
        RectF rectF = f11412a;
        ArrayList arrayList = f11414c;
        if (bVar != null) {
            c1.b bVar2 = new c1.b();
            Path path = new Path();
            float fWidth = rect.left - (rect.width() / 2.0f);
            float f11 = rect.top;
            float f12 = fHeight * 2.0f;
            rectF.set(fWidth, f11, (rect.right + rect.left) / 2.0f, f11 + f12);
            path.arcTo(rectF, 270.0f, 90.0f);
            int i10 = rect.right;
            rectF.set((rect.left + i10) / 2.0f, (rect.top + fHeight3) - f12, (rect.width() / 2.0f) + i10, rect.top + fHeight3);
            path.arcTo(rectF, 180.0f, -90.0f);
            int i11 = rect.right;
            rectF.set((rect.left + i11) / 2.0f, rect.top + fHeight3, (rect.width() / 2.0f) + i11, rect.top + fHeight3 + f12);
            path.arcTo(rectF, 270.0f, -90.0f);
            float fWidth2 = rect.left - (rect.width() / 2.0f);
            float f13 = rect.bottom;
            rectF.set(fWidth2, f13 - f12, (rect.right + rect.left) / 2.0f, f13);
            path.arcTo(rectF, 0.0f, 90.0f);
            path.close();
            bVar2.f4820a = path;
            bVar2.f4821b = bVar;
            arrayList.add(bVar2);
        }
        if (eVar.m()) {
            c1.b bVar3 = new c1.b();
            Path path2 = new Path();
            float fWidth3 = rect.left - (rect.width() / 2.0f);
            float f14 = rect.top;
            float f15 = fHeight * 2.0f;
            rectF.set(fWidth3, f14, (rect.right + rect.left) / 2.0f, f14 + f15);
            path2.arcTo(rectF, 270.0f, 90.0f);
            int i12 = rect.right;
            rectF.set((rect.left + i12) / 2.0f, (rect.top + fHeight3) - f15, (rect.width() / 2.0f) + i12, rect.top + fHeight3);
            path2.arcTo(rectF, 180.0f, -90.0f);
            int i13 = rect.right;
            rectF.set((rect.left + i13) / 2.0f, rect.top + fHeight3, (rect.width() / 2.0f) + i13, rect.top + fHeight3 + f15);
            path2.arcTo(rectF, 270.0f, -90.0f);
            float fWidth4 = rect.left - (rect.width() / 2.0f);
            float f16 = rect.bottom;
            rectF.set(fWidth4, f16 - f15, (rect.right + rect.left) / 2.0f, f16);
            path2.arcTo(rectF, 0.0f, 90.0f);
            bVar3.f4820a = path2;
            bVar3.a(eVar.f17405i);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public static ArrayList t(e eVar, Rect rect) {
        int iHeight;
        float fHeight;
        Float f10;
        float fFloatValue;
        Float[] fArr = eVar.f17412l;
        if (eVar.f17413m) {
            if (fArr == null || fArr.length < 1 || fArr[0] == null) {
                iHeight = Math.min(rect.width(), rect.height());
                fFloatValue = iHeight;
                fHeight = 0.08f;
            } else {
                fHeight = Math.min(rect.width(), rect.height());
                f10 = fArr[0];
                fFloatValue = f10.floatValue();
            }
        } else if (fArr == null || fArr.length < 1 || fArr[0] == null) {
            iHeight = rect.height();
            fFloatValue = iHeight;
            fHeight = 0.08f;
        } else {
            fHeight = rect.height();
            f10 = fArr[0];
            fFloatValue = f10.floatValue();
        }
        float f11 = fFloatValue * fHeight;
        b bVar = eVar.f17400c;
        RectF rectF = f11412a;
        ArrayList arrayList = f11414c;
        if (bVar != null) {
            c1.b bVar2 = new c1.b();
            Path path = new Path();
            int i10 = rect.left * 2;
            int i11 = rect.right;
            float f12 = rect.top;
            float f13 = f11 * 2.0f;
            rectF.set(i10 - i11, f12, i11, f12 + f13);
            path.arcTo(rectF, 270.0f, 90.0f);
            int i12 = rect.left * 2;
            int i13 = rect.right;
            float f14 = rect.bottom;
            rectF.set(i12 - i13, f14 - f13, i13, f14);
            path.arcTo(rectF, 0.0f, 90.0f);
            path.close();
            bVar2.f4820a = path;
            bVar2.f4821b = bVar;
            arrayList.add(bVar2);
        }
        if (eVar.m()) {
            c1.b bVar3 = new c1.b();
            Path path2 = new Path();
            int i14 = rect.left * 2;
            int i15 = rect.right;
            float f15 = rect.top;
            float f16 = f11 * 2.0f;
            rectF.set(i14 - i15, f15, i15, f15 + f16);
            path2.arcTo(rectF, 270.0f, 90.0f);
            int i16 = rect.left * 2;
            int i17 = rect.right;
            float f17 = rect.bottom;
            rectF.set(i16 - i17, f17 - f16, i17, f17);
            path2.arcTo(rectF, 0.0f, 90.0f);
            bVar3.f4820a = path2;
            bVar3.a(eVar.f17405i);
            arrayList.add(bVar3);
        }
        return arrayList;
    }

    public static ArrayList u(e eVar, Rect rect) {
        float fHeight;
        float fFloatValue;
        float fHeight2 = rect.height() * 0.04653f * 2.0f;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (eVar.f17413m) {
                if (fArr[0] != null) {
                    fHeight = rect.height();
                    fFloatValue = fArr[0].floatValue();
                    fHeight2 = fFloatValue * fHeight * 2.0f;
                }
            } else if (fArr[0] != null) {
                fHeight = rect.height();
                fFloatValue = fArr[0].floatValue() - 0.77f;
                fHeight2 = fFloatValue * fHeight * 2.0f;
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        RectF rectF = f11412a;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        path.addOval(rectF, Path.Direction.CW);
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        bVar2.f4821b = bVar;
        ArrayList arrayList = f11414c;
        arrayList.add(bVar2);
        float fWidth = (rect.width() / 4.0f) + rect.left;
        float fWidth2 = rect.right - (rect.width() / 4.0f);
        float fHeight3 = (rect.bottom - (rect.height() / 4.0f)) - Math.abs(fHeight2);
        float fAbs = Math.abs(fHeight2) + (rect.bottom - (rect.height() / 4.0f));
        c1.b bVar3 = new c1.b();
        Path path2 = new Path();
        rectF.set(fWidth, fHeight3, fWidth2, fAbs);
        path2.arcTo(rectF, fHeight2 >= 0.0f ? 15.0f : 195.0f, 150.0f);
        bVar3.f4820a = path2;
        bVar3.a(eVar.f17405i);
        bVar3.f4821b = bVar;
        arrayList.add(bVar3);
        if (bVar != null) {
            b bVar4 = new b();
            bVar4.f15138c = (byte) 0;
            int i10 = bVar.d;
            bVar4.d = Color.rgb(a0.b.f(-0.2d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.2d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            bVar = bVar4;
        }
        float fExactCenterX = rect.exactCenterX() - (rect.width() / 5.0f);
        float fExactCenterX2 = rect.exactCenterX() - (rect.width() / 10.0f);
        float fExactCenterY = rect.exactCenterY() - (rect.height() / 5.0f);
        float fExactCenterY2 = rect.exactCenterY() - (rect.height() / 10.0f);
        c1.b bVar5 = new c1.b();
        Path path3 = new Path();
        rectF.set(fExactCenterX, fExactCenterY, fExactCenterX2, fExactCenterY2);
        path3.addOval(rectF, Path.Direction.CW);
        bVar5.f4820a = path3;
        bVar5.a(eVar.f17405i);
        bVar5.f4821b = bVar;
        arrayList.add(bVar5);
        float fWidth3 = (rect.width() / 10.0f) + rect.exactCenterX();
        float fWidth4 = (rect.width() / 5.0f) + rect.exactCenterX();
        c1.b bVar6 = new c1.b();
        Path path4 = new Path();
        rectF.set(fWidth3, fExactCenterY, fWidth4, fExactCenterY2);
        path4.addOval(rectF, Path.Direction.CW);
        bVar6.f4820a = path4;
        bVar6.a(eVar.f17405i);
        bVar6.f4821b = bVar;
        arrayList.add(bVar6);
        return arrayList;
    }

    public static Path v(e eVar, Rect rect) {
        float fWidth;
        float fHeight;
        Float[] fArr = eVar.f17412l;
        if (fArr == null || fArr.length < 1) {
            fWidth = rect.width() * 0.25f;
            fHeight = rect.height() * 0.25f;
        } else if (fArr[0] != null) {
            fWidth = fArr[0].floatValue() * rect.width();
            fHeight = fArr[0].floatValue() * rect.height();
        } else {
            fWidth = 0.0f;
            fHeight = 0.0f;
        }
        RectF rectF = f11412a;
        rectF.set(rect.left + fWidth, rect.top + fHeight, rect.right - fWidth, rect.bottom - fHeight);
        Path path = f11413b;
        path.addOval(rectF, Path.Direction.CW);
        path.moveTo(rect.centerX(), rect.top);
        float f10 = fHeight * 0.75f;
        path.lineTo(i.c(rect.top, f10, path, (rect.width() / 14) + rect.centerX(), rect) - (rect.width() / 14), rect.top + f10);
        path.close();
        path.moveTo(rect.centerX(), rect.bottom);
        path.lineTo((rect.width() / 14) + j.c(rect.bottom, f10, path, rect.centerX() - (rect.width() / 14), rect), rect.bottom - f10);
        path.close();
        path.moveTo(rect.left, rect.centerY());
        float f11 = fWidth * 0.75f;
        path.lineTo(rect.left + f11, rect.centerY() - (rect.height() / 14));
        path.lineTo(rect.left + f11, (rect.height() / 14) + rect.centerY());
        path.close();
        path.moveTo(rect.right, rect.centerY());
        path.lineTo(rect.right - f11, (rect.height() / 14) + rect.centerY());
        path.lineTo(rect.right - f11, rect.centerY() - (rect.height() / 14));
        path.close();
        float fSqrt = ((float) (Math.sqrt(0.5d) * ((double) rect.width()))) / 2.0f;
        float fSqrt2 = ((float) (Math.sqrt(0.5d) * ((double) rect.height()))) / 2.0f;
        float fSqrt3 = ((float) (Math.sqrt(0.5d) * ((double) (rect.width() - (f11 * 2.0f))))) / 2.0f;
        float fSqrt4 = ((float) (Math.sqrt(0.5d) * ((double) (rect.height() - (f10 * 2.0f))))) / 2.0f;
        float fHeight2 = (rect.height() + rect.width()) / 28;
        float fWidth2 = (float) (((double) (rect.width() * fHeight2)) / Math.sqrt(Math.pow(rect.height(), 2.0d) + Math.pow(rect.width(), 2.0d)));
        float fHeight3 = (float) (((double) (fHeight2 * rect.height())) / Math.sqrt(Math.pow(rect.height(), 2.0d) + Math.pow(rect.width(), 2.0d)));
        float f12 = fSqrt3 + fWidth2;
        float f13 = fSqrt4 - fHeight3;
        float f14 = fSqrt3 - fWidth2;
        float f15 = fSqrt4 + fHeight3;
        path.moveTo(rect.centerX() + fSqrt, rect.centerY() + fSqrt2);
        path.lineTo(i.c(rect.centerY(), f13, path, rect.centerX() + f12, rect) + f14, rect.centerY() + f15);
        path.close();
        path.moveTo(rect.centerX() - fSqrt, rect.centerY() - fSqrt2);
        path.lineTo(j.c(rect.centerY(), f13, path, rect.centerX() - f12, rect) - f14, rect.centerY() - f15);
        path.close();
        path.moveTo(rect.centerX() + fSqrt, rect.centerY() - fSqrt2);
        path.lineTo(j.c(rect.centerY(), f13, path, rect.centerX() + f12, rect) + f14, rect.centerY() - f15);
        path.close();
        path.moveTo(rect.centerX() - fSqrt, rect.centerY() + fSqrt2);
        path.lineTo(i.c(rect.centerY(), f13, path, rect.centerX() - f12, rect) - f14, rect.centerY() + f15);
        path.close();
        return path;
    }

    public static Path w(e eVar, Rect rect) {
        float fWidth;
        float fHeight;
        Float[] fArr = eVar.f17412l;
        if (fArr == null || fArr.length < 1 || fArr[0] == null) {
            fWidth = rect.width() / 2.0f;
            fHeight = rect.height() / 2.0f;
        } else {
            fWidth = fArr[0].floatValue() * (rect.width() / 2.0f);
            fHeight = fArr[0].floatValue() * (rect.height() / 2.0f);
        }
        Path path = f11413b;
        path.moveTo(rect.right, rect.centerY());
        RectF rectF = f11412a;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        path.arcTo(rectF, 0.0f, 270.0f);
        path.quadTo((fWidth / 2.0f) + rect.centerX(), rect.top, rect.centerX() + fWidth, rect.centerY() - fHeight);
        path.quadTo(rect.right, rect.centerY() - (fHeight / 2.0f), rect.right, rect.centerY());
        path.close();
        return path;
    }
}
