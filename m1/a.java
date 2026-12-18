package m1;

import a.i;
import a.j;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import c1.b;
import java.util.ArrayList;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Matrix f14267a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RectF f14268b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f14269c = new ArrayList(2);

    public static PointF a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        PointF pointF = new PointF();
        float f18 = 1.0f - f17;
        float f19 = f18 * f18 * f18;
        float f20 = 0.0f * f19;
        float f21 = f19 * f10;
        float f22 = 3.0f * f17;
        float f23 = f22 * f18 * f18;
        float f24 = f22 * f17 * f18;
        float f25 = (f13 * f24) + (f11 * f23) + f20;
        float f26 = f17 * f17 * f17;
        pointF.x = (f15 * f26) + f25;
        float f27 = f26 * f16;
        pointF.y = f27 + (f24 * f14) + (f23 * f12) + f21;
        return pointF;
    }

    public static ArrayList b(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        if (f16 < 1.0E-5f && ((double) f16) - 1.0d > 9.999999747378752E-6d) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        arrayList.add(0, pointF);
        arrayList.add(1, pointF2);
        float f17 = 1.0f - f16;
        float f18 = f16 * 3.0f;
        float f19 = f18 * f17 * f17;
        float f20 = f18 * f16 * f17;
        float f21 = f17 * f17 * f17;
        float f22 = f16 * f16 * f16;
        float f23 = f16 / f17;
        float f24 = (3.0f * f22) + f19;
        float f25 = (((f14 - (f21 * f10)) - (f19 * f10)) - (f20 * f12)) - (f22 * f12);
        if (f24 < 1.0E-5f) {
            return null;
        }
        pointF.x = (f25 / f24) + f10;
        pointF2.x = ((f25 * f23) / f24) + f12;
        float f26 = (((f15 - (f21 * f11)) - (f19 * f11)) - (f20 * f13)) - (f22 * f13);
        if (f24 < 1.0E-5f) {
            return null;
        }
        pointF.y = (f26 / f24) + f11;
        pointF2.y = ((f23 * f26) / f24) + f13;
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    public static ArrayList c(e eVar, Rect rect) {
        int iE;
        Float f10;
        float f11;
        float fFloatValue;
        int i10;
        float f12;
        int i11;
        float f13;
        float f14;
        float f15;
        Float[] fArr = eVar.f17412l;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iRound = 0;
        if (eVar.f17413m) {
            if (fArr == null || fArr.length != 2) {
                iE = Math.round(iHeight * 0.125f);
            } else {
                iE = i.e(fArr[0], iHeight);
                f11 = iWidth;
                fFloatValue = fArr[1].floatValue();
                iRound = Math.round(fFloatValue * f11);
            }
        } else if (fArr == null || fArr.length < 1) {
            iE = Math.round(iHeight * 0.125f);
        } else {
            Float f16 = fArr[0];
            float f17 = iHeight;
            iE = f16 != null ? i.e(f16, f17) : Math.round(f17 * 0.125f);
            if (fArr.length >= 2 && (f10 = fArr[1]) != null) {
                f11 = iWidth;
                fFloatValue = f10.floatValue() - 0.5f;
                iRound = Math.round(fFloatValue * f11);
            }
        }
        int iAbs = (iWidth - Math.abs(iRound * 2)) / 2;
        b bVar = new b();
        if (eVar.m()) {
            bVar.a(eVar.f17405i);
            bVar.f4821b = eVar.f17405i.f15682b;
        }
        Path path = new Path();
        if (iRound > 0) {
            path.moveTo(rect.left, rect.top + iE);
            int i12 = rect.left;
            float f18 = i12;
            float f19 = iAbs;
            float f20 = 0.3333f * f19;
            float f21 = rect.top + iE;
            float f22 = iE * 3.333f;
            float f23 = 0.6667f * f19;
            path.cubicTo(f18 + f20, f21 - f22, f18 + f23, f21 + f22, i12 + iAbs, f21);
            int i13 = rect.left;
            float f24 = i13;
            float f25 = 1.3333f * f19;
            float f26 = rect.top + iE;
            float f27 = f19 * 1.6667f;
            int i14 = iAbs * 2;
            path.cubicTo(f24 + f25, f26 - f22, f24 + f27, f26 + f22, i13 + i14, f26);
            path.lineTo(rect.right, rect.bottom - iE);
            int i15 = rect.right;
            float f28 = i15;
            float f29 = rect.bottom - iE;
            path.cubicTo(f28 - f20, f29 + f22, f28 - f23, f29 - f22, i15 - iAbs, f29);
            int i16 = rect.right;
            float f30 = i16;
            f12 = f30 - f25;
            i11 = rect.bottom;
            float f31 = i11 - iE;
            f13 = f31 + f22;
            f14 = f31 - f22;
            i10 = i16 - i14;
            f15 = f30 - f27;
        } else {
            int i17 = iAbs * 2;
            path.moveTo(rect.right - i17, rect.top + iE);
            int i18 = rect.right;
            float f32 = i18;
            float f33 = iAbs;
            float f34 = 1.6667f * f33;
            float f35 = rect.top + iE;
            float f36 = iE * 3.333f;
            float f37 = 1.3333f * f33;
            path.cubicTo(f32 - f34, f35 - f36, f32 - f37, f35 + f36, i18 - iAbs, f35);
            float f38 = rect.right;
            float f39 = 0.6667f * f33;
            float f40 = rect.top + iE;
            float f41 = 0.3333f * f33;
            path.cubicTo(f38 - f39, f40 - f36, f38 - f41, f40 + f36, f38, f40);
            path.lineTo(rect.left + i17, rect.bottom - iE);
            int i19 = rect.left;
            float f42 = i19;
            float f43 = rect.bottom - iE;
            path.cubicTo(f42 + f34, f43 + f36, f42 + f37, f43 - f36, i19 + iAbs, f43);
            i10 = rect.left;
            float f44 = i10;
            f12 = f39 + f44;
            i11 = rect.bottom;
            float f45 = i11 - iE;
            f13 = f45 + f36;
            f14 = f45 - f36;
            f15 = f44 + f41;
        }
        path.cubicTo(f12, f13, f15, f14, i10, i11 - iE);
        path.close();
        bVar.f4820a = path;
        bVar.f4821b = eVar.f17400c;
        ArrayList arrayList = f14269c;
        arrayList.add(bVar);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    public static ArrayList d(e eVar, Rect rect) {
        float fFloatValue;
        int iRound;
        float f10;
        int iRound2;
        Float f11;
        Float f12;
        Float[] fArr = eVar.f17412l;
        float fMin = Math.min(rect.width(), rect.height());
        if (eVar.f17413m) {
            if (fArr == null || fArr.length != 3) {
                iRound2 = Math.round(0.25f * fMin);
                Math.round((fMin / 2.0f) * 0.5f);
                iRound = Math.round(0.125f * fMin);
                f10 = 0.25f;
            } else {
                if (fArr[0].floatValue() - fArr[2].floatValue() > 0.2f) {
                    fArr[2] = Float.valueOf(fArr[0].floatValue() - 0.2f);
                }
                if (fArr[1].floatValue() > 0.75f) {
                    fArr[1] = Float.valueOf(0.75f);
                }
                float fFloatValue2 = 0.5f - (fArr[1].floatValue() / 2.0f);
                iRound2 = i.e(fArr[0], fMin);
                Math.round(fArr[1].floatValue() * (fMin / 2.0f));
                iRound = i.e(fArr[2], fMin);
                f10 = fFloatValue2;
            }
        } else if (fArr == null || fArr.length < 1) {
            iRound2 = Math.round(0.25f * fMin);
            Math.round((fMin / 2.0f) * 0.5f);
            iRound = Math.round(0.125f * fMin);
            f10 = 0.25f;
        } else {
            Float f13 = fArr[0];
            if (f13 != null) {
                fFloatValue = f13.floatValue();
                Math.round((0.5f - fArr[0].floatValue()) * fMin);
            } else {
                Math.round(fMin * 0.25f);
                fFloatValue = 0.25f;
            }
            int iRound3 = (fArr.length < 2 || (f12 = fArr[1]) == null) ? Math.round(0.25f * fMin) : Math.round((1.0f - f12.floatValue()) * fMin);
            iRound = Math.round((fArr.length < 3 || (f11 = fArr[2]) == null) ? fMin * 0.125f : f11.floatValue() * fMin);
            f10 = fFloatValue;
            iRound2 = iRound3;
        }
        Matrix matrix = f14267a;
        matrix.reset();
        matrix.postScale(rect.width() / fMin, rect.height() / fMin);
        ArrayList arrayList = f14269c;
        if (iRound >= iRound2) {
            float f14 = iRound2;
            float f15 = fMin / 2.0f;
            ArrayList arrayListB = b(0.0f, f14, fMin, f14, f15, 0.0f, 0.5f);
            b bVar = new b();
            if (eVar.m()) {
                bVar.a(eVar.f17405i);
                bVar.f4821b = eVar.f17405i.f15682b;
            }
            Path path = new Path();
            path.moveTo(0.0f, f14);
            path.cubicTo((((PointF) arrayListB.get(0)).x + f15) / 2.0f, ((PointF) arrayListB.get(0)).y, (((PointF) arrayListB.get(1)).x + f15) / 2.0f, ((PointF) arrayListB.get(1)).y, fMin, f14);
            float f16 = fMin * 0.125f;
            path.lineTo(fMin - f16, f15);
            path.lineTo(fMin, fMin);
            path.cubicTo((((PointF) arrayListB.get(1)).x + f15) / 2.0f, (((PointF) arrayListB.get(1)).y + fMin) - f14, (((PointF) arrayListB.get(0)).x + f15) / 2.0f, (((PointF) arrayListB.get(0)).y + fMin) - f14, 0.0f, fMin);
            path.lineTo(f16, f15);
            path.close();
            path.transform(matrix);
            path.offset(rect.left, rect.top);
            bVar.f4820a = path;
            bVar.f4821b = eVar.f17400c;
            arrayList.add(bVar);
            return arrayList;
        }
        float f17 = iRound2;
        float f18 = fMin / 2.0f;
        ArrayList arrayListB2 = b(0.0f, f17, fMin, f17, f18, iRound2 - iRound, 0.5f);
        PointF pointFA = a(f17, (((PointF) arrayListB2.get(0)).x + f18) / 2.0f, ((PointF) arrayListB2.get(0)).y, (((PointF) arrayListB2.get(1)).x + f18) / 2.0f, ((PointF) arrayListB2.get(1)).y, fMin, f17, 0.125f);
        a(f17, (((PointF) arrayListB2.get(0)).x + f18) / 2.0f, ((PointF) arrayListB2.get(0)).y, (((PointF) arrayListB2.get(1)).x + f18) / 2.0f, ((PointF) arrayListB2.get(1)).y, fMin, f17, f10);
        float f19 = f10 + 0.125f;
        PointF pointFA2 = a(f17, (((PointF) arrayListB2.get(0)).x + f18) / 2.0f, ((PointF) arrayListB2.get(0)).y, (((PointF) arrayListB2.get(1)).x + f18) / 2.0f, ((PointF) arrayListB2.get(1)).y, fMin, f17, f19);
        float f20 = 0.125f / f19;
        ArrayList arrayListB3 = b(0.0f, f17, pointFA2.x, pointFA2.y, pointFA.x, pointFA.y, f20);
        b bVar2 = new b();
        if (eVar.m()) {
            bVar2.a(eVar.f17405i);
            bVar2.f4821b = eVar.f17405i.f15682b;
        }
        Path path2 = new Path();
        path2.moveTo(0.0f, f17);
        path2.cubicTo(((PointF) arrayListB3.get(0)).x, ((PointF) arrayListB3.get(0)).y, ((PointF) arrayListB3.get(1)).x, ((PointF) arrayListB3.get(1)).y, pointFA2.x, pointFA2.y);
        path2.lineTo(pointFA2.x, (pointFA2.y + fMin) - f17);
        path2.cubicTo(((PointF) arrayListB3.get(1)).x, (((PointF) arrayListB3.get(1)).y + fMin) - f17, ((PointF) arrayListB3.get(0)).x, (((PointF) arrayListB3.get(0)).y + fMin) - f17, 0.0f, fMin);
        float f21 = (fMin + f17) / 2.0f;
        float f22 = iRound;
        ArrayList arrayListB4 = b(0.0f, f21, fMin, f21, f18, f21 - f22, 0.5f);
        PointF pointFA3 = a(f21, (((PointF) arrayListB4.get(0)).x + f18) / 2.0f, ((PointF) arrayListB4.get(0)).y, (((PointF) arrayListB4.get(1)).x + f18) / 2.0f, ((PointF) arrayListB4.get(1)).y, fMin, f21, 0.125f);
        path2.lineTo(pointFA3.x, pointFA3.y);
        path2.close();
        ArrayList arrayListB5 = b(fMin - pointFA2.x, pointFA2.y, fMin, f17, fMin - pointFA.x, pointFA.y, 1.0f - f20);
        path2.moveTo(fMin - pointFA2.x, pointFA2.y);
        path2.cubicTo(((PointF) arrayListB5.get(0)).x, ((PointF) arrayListB5.get(0)).y, ((PointF) arrayListB5.get(1)).x, ((PointF) arrayListB5.get(1)).y, fMin, f17);
        path2.lineTo(fMin - pointFA3.x, pointFA3.y);
        path2.lineTo(fMin, fMin);
        path2.cubicTo(((PointF) arrayListB5.get(1)).x, (((PointF) arrayListB5.get(1)).y + fMin) - f17, ((PointF) arrayListB5.get(0)).x, (((PointF) arrayListB5.get(0)).y + fMin) - f17, fMin - pointFA2.x, (pointFA2.y + fMin) - f17);
        path2.close();
        path2.transform(matrix);
        path2.offset(rect.left, rect.top);
        bVar2.f4820a = path2;
        bVar2.f4821b = eVar.f17400c;
        arrayList.add(bVar2);
        ArrayList arrayListB6 = b(0.0f, f22, fMin, f22, f18, 0.0f, 0.5f);
        PointF pointFA4 = a(f22, (((PointF) arrayListB6.get(0)).x + f18) / 2.0f, ((PointF) arrayListB6.get(0)).y, (((PointF) arrayListB6.get(1)).x + f18) / 2.0f, ((PointF) arrayListB6.get(1)).y, fMin, f22, f10);
        float f23 = pointFA4.x;
        float f24 = pointFA4.y;
        ArrayList arrayListB7 = b(f23, f24, fMin - f23, f24, f18, 0.0f, 0.5f);
        b bVar3 = new b();
        if (eVar.m()) {
            bVar3.a(eVar.f17405i);
            bVar3.f4821b = eVar.f17405i.f15682b;
        }
        Path path3 = new Path();
        path3.moveTo(pointFA4.x, pointFA4.y);
        path3.cubicTo((((PointF) arrayListB7.get(0)).x + f18) / 2.0f, ((PointF) arrayListB7.get(0)).y, (((PointF) arrayListB7.get(1)).x + f18) / 2.0f, ((PointF) arrayListB7.get(1)).y, fMin - pointFA4.x, pointFA4.y);
        path3.lineTo(fMin - pointFA4.x, (pointFA4.y + fMin) - f17);
        path3.cubicTo((((PointF) arrayListB7.get(1)).x + f18) / 2.0f, (((PointF) arrayListB7.get(1)).y + fMin) - f17, (((PointF) arrayListB7.get(0)).x + f18) / 2.0f, (((PointF) arrayListB7.get(0)).y + fMin) - f17, pointFA4.x, (pointFA4.y + fMin) - f17);
        path3.close();
        path3.moveTo(pointFA4.x, (pointFA4.y + fMin) - f17);
        path3.lineTo(pointFA2.x, (pointFA2.y + fMin) - f17);
        path3.moveTo(fMin - pointFA4.x, (pointFA4.y + fMin) - f17);
        path3.lineTo(fMin - pointFA2.x, (pointFA2.y + fMin) - f17);
        bVar3.f4820a = path3;
        path3.transform(matrix);
        path3.offset(rect.left, rect.top);
        bVar3.f4820a = path3;
        bVar3.f4821b = eVar.f17400c;
        arrayList.add(bVar3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    public static ArrayList e(e eVar, Rect rect) {
        float fFloatValue;
        int iRound;
        float f10;
        int i10;
        Float f11;
        Float f12;
        Float[] fArr = eVar.f17412l;
        float fMin = Math.min(rect.width(), rect.height());
        if (eVar.f17413m) {
            if (fArr == null || fArr.length != 3) {
                int iRound2 = Math.round(0.25f * fMin);
                Math.round((fMin / 2.0f) * 0.5f);
                iRound = Math.round(0.125f * fMin);
                i10 = iRound2;
                f10 = 0.25f;
            } else {
                if (fArr[0].floatValue() - fArr[2].floatValue() > 0.2f) {
                    fArr[2] = Float.valueOf(fArr[0].floatValue() - 0.2f);
                }
                if (fArr[1].floatValue() > 0.75f) {
                    fArr[1] = Float.valueOf(0.75f);
                }
                float fFloatValue2 = 0.5f - (fArr[1].floatValue() / 2.0f);
                int iE = i.e(fArr[0], fMin);
                Math.round(fArr[1].floatValue() * (fMin / 2.0f));
                iRound = i.e(fArr[2], fMin);
                i10 = iE;
                f10 = fFloatValue2;
            }
        } else if (fArr == null || fArr.length < 1) {
            int iRound3 = Math.round(0.25f * fMin);
            Math.round((fMin / 2.0f) * 0.5f);
            iRound = Math.round(0.125f * fMin);
            i10 = iRound3;
            f10 = 0.25f;
        } else {
            Float f13 = fArr[0];
            if (f13 != null) {
                fFloatValue = f13.floatValue();
                Math.round((0.5f - fArr[0].floatValue()) * fMin);
            } else {
                Math.round(fMin * 0.25f);
                fFloatValue = 0.25f;
            }
            int iRound4 = (fArr.length < 2 || (f12 = fArr[1]) == null) ? Math.round(0.25f * fMin) : i.e(f12, fMin);
            iRound = Math.round((fArr.length < 3 || (f11 = fArr[2]) == null) ? fMin * 0.125f : (1.0f - f11.floatValue()) * fMin);
            f10 = fFloatValue;
            i10 = iRound4;
        }
        Matrix matrix = f14267a;
        matrix.reset();
        matrix.postScale(rect.width() / fMin, rect.height() / fMin);
        ArrayList arrayList = f14269c;
        if (iRound >= i10) {
            float f14 = fMin / 2.0f;
            float f15 = i10;
            ArrayList arrayListB = b(0.0f, 0.0f, fMin, 0.0f, f14, f15, 0.5f);
            b bVar = new b();
            if (eVar.m()) {
                bVar.a(eVar.f17405i);
                bVar.f4821b = eVar.f17405i.f15682b;
            }
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.cubicTo((((PointF) arrayListB.get(0)).x + f14) / 2.0f, ((PointF) arrayListB.get(0)).y, (((PointF) arrayListB.get(1)).x + f14) / 2.0f, ((PointF) arrayListB.get(1)).y, fMin, 0.0f);
            float f16 = 0.125f * fMin;
            path.lineTo(fMin - f16, f14);
            float f17 = fMin - f15;
            path.lineTo(fMin, f17);
            path.cubicTo((((PointF) arrayListB.get(1)).x + f14) / 2.0f, (((PointF) arrayListB.get(1)).y + fMin) - f15, (((PointF) arrayListB.get(0)).x + f14) / 2.0f, (((PointF) arrayListB.get(0)).y + fMin) - f15, 0.0f, f17);
            path.lineTo(f16, f14);
            path.close();
            path.transform(matrix);
            path.offset(rect.left, rect.top);
            bVar.f4820a = path;
            bVar.f4821b = eVar.f17400c;
            arrayList.add(bVar);
            return arrayList;
        }
        float f18 = fMin / 2.0f;
        float f19 = iRound;
        ArrayList arrayListB2 = b(0.0f, 0.0f, fMin, 0.0f, f18, f19, 0.5f);
        PointF pointFA = a(0.0f, (((PointF) arrayListB2.get(0)).x + f18) / 2.0f, ((PointF) arrayListB2.get(0)).y, (((PointF) arrayListB2.get(1)).x + f18) / 2.0f, ((PointF) arrayListB2.get(1)).y, fMin, 0.0f, 0.125f);
        a(0.0f, (((PointF) arrayListB2.get(0)).x + f18) / 2.0f, ((PointF) arrayListB2.get(0)).y, (((PointF) arrayListB2.get(1)).x + f18) / 2.0f, ((PointF) arrayListB2.get(1)).y, fMin, 0.0f, f10);
        float f20 = f10 + 0.125f;
        PointF pointFA2 = a(0.0f, (((PointF) arrayListB2.get(0)).x + f18) / 2.0f, ((PointF) arrayListB2.get(0)).y, (((PointF) arrayListB2.get(1)).x + f18) / 2.0f, ((PointF) arrayListB2.get(1)).y, fMin, 0.0f, f20);
        float f21 = 0.125f / f20;
        ArrayList arrayListB3 = b(0.0f, 0.0f, pointFA2.x, pointFA2.y, pointFA.x, pointFA.y, f21);
        b bVar2 = new b();
        if (eVar.m()) {
            bVar2.a(eVar.f17405i);
            bVar2.f4821b = eVar.f17405i.f15682b;
        }
        Path path2 = new Path();
        path2.moveTo(0.0f, 0.0f);
        float f22 = f10;
        path2.cubicTo(((PointF) arrayListB3.get(0)).x, ((PointF) arrayListB3.get(0)).y, ((PointF) arrayListB3.get(1)).x, ((PointF) arrayListB3.get(1)).y, pointFA2.x, pointFA2.y);
        float f23 = i10;
        path2.lineTo(pointFA2.x, (pointFA2.y + fMin) - f23);
        float f24 = fMin - f23;
        path2.cubicTo(((PointF) arrayListB3.get(1)).x, (((PointF) arrayListB3.get(1)).y + fMin) - f23, ((PointF) arrayListB3.get(0)).x, (((PointF) arrayListB3.get(0)).y + fMin) - f23, 0.0f, f24);
        float f25 = f24 / 2.0f;
        ArrayList arrayListB4 = b(0.0f, f25, fMin, f25, f18, f25 + f19, 0.5f);
        PointF pointFA3 = a(f25, (((PointF) arrayListB4.get(0)).x + f18) / 2.0f, ((PointF) arrayListB4.get(0)).y, (((PointF) arrayListB4.get(1)).x + f18) / 2.0f, ((PointF) arrayListB4.get(1)).y, fMin, f25, 0.125f);
        path2.lineTo(pointFA3.x, pointFA3.y);
        path2.close();
        ArrayList arrayListB5 = b(fMin - pointFA2.x, pointFA2.y, fMin, 0.0f, fMin - pointFA.x, pointFA.y, 1.0f - f21);
        path2.moveTo(fMin - pointFA2.x, pointFA2.y);
        path2.cubicTo(((PointF) arrayListB5.get(0)).x, ((PointF) arrayListB5.get(0)).y, ((PointF) arrayListB5.get(1)).x, ((PointF) arrayListB5.get(1)).y, fMin, 0.0f);
        path2.lineTo(fMin - pointFA3.x, pointFA3.y);
        path2.lineTo(fMin, f24);
        path2.cubicTo(((PointF) arrayListB5.get(1)).x, (((PointF) arrayListB5.get(1)).y + fMin) - f23, ((PointF) arrayListB5.get(0)).x, (((PointF) arrayListB5.get(0)).y + fMin) - f23, fMin - pointFA2.x, (pointFA2.y + fMin) - f23);
        path2.close();
        path2.transform(matrix);
        path2.offset(rect.left, rect.top);
        bVar2.f4820a = path2;
        bVar2.f4821b = eVar.f17400c;
        arrayList.add(bVar2);
        float f26 = fMin - f19;
        ArrayList arrayListB6 = b(0.0f, f26, fMin, f26, f18, fMin, 0.5f);
        PointF pointFA4 = a(f26, (((PointF) arrayListB6.get(0)).x + f18) / 2.0f, ((PointF) arrayListB6.get(0)).y, (((PointF) arrayListB6.get(1)).x + f18) / 2.0f, ((PointF) arrayListB6.get(1)).y, fMin, f26, f22);
        float f27 = pointFA4.x;
        float f28 = pointFA4.y;
        ArrayList arrayListB7 = b(f27, f28, fMin - f27, f28, f18, fMin, 0.5f);
        b bVar3 = new b();
        if (eVar.m()) {
            bVar3.a(eVar.f17405i);
            bVar3.f4821b = eVar.f17405i.f15682b;
        }
        Path path3 = new Path();
        path3.moveTo(pointFA4.x, pointFA4.y);
        path3.cubicTo((((PointF) arrayListB7.get(0)).x + f18) / 2.0f, ((PointF) arrayListB7.get(0)).y, (((PointF) arrayListB7.get(1)).x + f18) / 2.0f, ((PointF) arrayListB7.get(1)).y, fMin - pointFA4.x, pointFA4.y);
        path3.lineTo(fMin - pointFA4.x, pointFA4.y - f24);
        path3.cubicTo((((PointF) arrayListB7.get(1)).x + f18) / 2.0f, ((PointF) arrayListB7.get(1)).y - f24, (((PointF) arrayListB7.get(0)).x + f18) / 2.0f, ((PointF) arrayListB7.get(0)).y - f24, pointFA4.x, pointFA4.y - f24);
        path3.close();
        path3.moveTo(pointFA4.x, pointFA4.y - f24);
        path3.lineTo(pointFA2.x, pointFA2.y);
        path3.moveTo(fMin - pointFA4.x, pointFA4.y - f24);
        path3.lineTo(fMin - pointFA2.x, pointFA2.y);
        bVar3.f4820a = path3;
        path3.transform(matrix);
        path3.offset(rect.left, rect.top);
        bVar3.f4820a = path3;
        bVar3.f4821b = eVar.f17400c;
        arrayList.add(bVar3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0512  */
    /* JADX WARN: Code duplicated, block: B:106:0x0529  */
    /* JADX WARN: Code duplicated, block: B:112:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0228  */
    /* JADX WARN: Code duplicated, block: B:91:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0384  */
    /* JADX WARN: Code duplicated, block: B:97:0x0454  */
    public static ArrayList f(e eVar, Rect rect) {
        float fRound;
        float fRound2;
        float fRound3;
        float fRound4;
        Float f10;
        int iRgb;
        int iRgb2;
        float fFloatValue;
        int iRound;
        float fFloatValue2;
        int iRound2;
        Float f11;
        b bVar;
        float f12;
        b bVarB;
        b bVarB2;
        b bVarB3;
        p1.b bVar2;
        float f13;
        int iRgb3;
        b bVarB4;
        int iRgb4;
        int iE;
        Float f14;
        float f15;
        float fFloatValue3;
        int i10;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        ArrayList arrayList = f14269c;
        arrayList.clear();
        int i11 = eVar.f17411k;
        RectF rectF = f14268b;
        int iRound3 = 0;
        if (i11 == 53) {
            Float[] fArr = eVar.f17412l;
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i12 = iWidth / 8;
            if (eVar.f17413m) {
                if (fArr == null || fArr.length != 2) {
                    fRound3 = Math.round(iHeight * 0.16667f);
                    fFloatValue = (iWidth / 2) * 0.5f;
                } else {
                    fRound3 = i.e(fArr[0], iHeight);
                    fFloatValue = fArr[1].floatValue() * (iWidth / 2);
                }
                fRound4 = Math.round(fFloatValue);
            } else {
                if (fArr == null || fArr.length < 1) {
                    fRound = Math.round(iHeight * 0.125f);
                    fRound2 = Math.round(iWidth * 0.25f);
                } else {
                    Float f21 = fArr[0];
                    float f22 = iWidth;
                    fRound2 = f21 != null ? Math.round((0.5f - f21.floatValue()) * f22) : Math.round(f22 * 0.25f);
                    fRound = Math.round((fArr.length < 2 || (f10 = fArr[1]) == null) ? iHeight * 0.125f : f10.floatValue() * iHeight);
                }
                fRound3 = fRound;
                fRound4 = fRound2;
            }
            float f23 = i12 / 4;
            float f24 = fRound3 / 4.0f;
            b bVar3 = new b();
            if (eVar.m()) {
                bVar3.a(eVar.f17405i);
                bVar3.f4821b = eVar.f17405i.f15682b;
            }
            Path path = new Path();
            path.moveTo(rect.left, rect.top);
            float f25 = iHeight - fRound3;
            float f26 = f25 / 2.0f;
            path.lineTo(rect.left + i12, rect.top + f26);
            float f27 = 2.0f * f24;
            float f28 = 2.0f * f23;
            float f29 = f24 * 4.0f;
            rectF.set(i.c(rect.top, f25, path, i.c(rect.top, f25, path, rect.left, rect) - fRound4, rect) - fRound4, rect.top + f27, (rect.centerX() - fRound4) + f28, rect.top + f29);
            path.arcTo(rectF, 180.0f, 90.0f);
            float f30 = f23 * 3.0f;
            float f31 = 4.0f * f23;
            rectF.set((i.c(rect.top, f27, path, (rect.centerX() - fRound4) + f30, rect) - fRound4) + f28, rect.top, (rect.centerX() - fRound4) + f31, rect.top + f27);
            path.arcTo(rectF, 90.0f, -180.0f);
            path.close();
            bVar3.f4820a = path;
            bVar3.f4821b = eVar.f17400c;
            b bVarB5 = a.a.b(arrayList, bVar3);
            if (eVar.m()) {
                bVarB5.a(eVar.f17405i);
                bVarB5.f4821b = eVar.f17405i.f15682b;
            }
            Path path2 = new Path();
            path2.moveTo((rect.centerX() - fRound4) + f23, rect.bottom);
            rectF.set(rect.centerX() - fRound4, rect.bottom - f27, (rect.centerX() - fRound4) + f28, rect.bottom);
            path2.arcTo(rectF, 90.0f, 90.0f);
            path2.lineTo(rect.centerX() - fRound4, (3.0f * f24) + rect.top);
            rectF.set(rect.centerX() - fRound4, rect.top + f27, (rect.centerX() - fRound4) + f28, rect.top + f29);
            path2.arcTo(rectF, 180.0f, -90.0f);
            rectF.set((i.c(rect.top, f29, path2, (rect.centerX() + fRound4) - f23, rect) + fRound4) - f28, rect.top + f27, rect.centerX() + fRound4, rect.top + f29);
            path2.arcTo(rectF, 90.0f, -90.0f);
            rectF.set((j.c(rect.bottom, f24, path2, rect.centerX() + fRound4, rect) + fRound4) - f28, rect.bottom - f27, rect.centerX() + fRound4, rect.bottom);
            path2.arcTo(rectF, 0.0f, 90.0f);
            path2.close();
            bVarB5.f4820a = path2;
            bVarB5.f4821b = eVar.f17400c;
            b bVarB6 = a.a.b(arrayList, bVarB5);
            if (eVar.m()) {
                bVarB6.a(eVar.f17405i);
                bVarB6.f4821b = eVar.f17405i.f15682b;
            }
            Path path3 = new Path();
            path3.moveTo(rect.right, rect.top);
            path3.lineTo(rect.right - i12, rect.top + f26);
            rectF.set((i.c(rect.top, f25, path3, i.c(rect.top, f25, path3, rect.right, rect) + fRound4, rect) + fRound4) - f28, rect.top + f27, rect.centerX() + fRound4, rect.top + f29);
            path3.arcTo(rectF, 0.0f, -90.0f);
            rectF.set((i.c(rect.top, f27, path3, (rect.centerX() + fRound4) - f30, rect) + fRound4) - f31, rect.top, (rect.centerX() + fRound4) - f28, rect.top + f27);
            path3.arcTo(rectF, 90.0f, 180.0f);
            path3.close();
            bVarB6.f4820a = path3;
            bVarB6.f4821b = eVar.f17400c;
            b bVarB7 = a.a.b(arrayList, bVarB6);
            if (eVar.m()) {
                bVarB7.a(eVar.f17405i);
                bVarB7.f4821b = eVar.f17405i.f15682b;
            }
            Path path4 = new Path();
            path4.moveTo((rect.centerX() - fRound4) + f23, rect.top + f29);
            rectF.set(rect.centerX() - fRound4, rect.top + f27, (rect.centerX() - fRound4) + f28, rect.top + f29);
            path4.arcTo(rectF, 90.0f, 180.0f);
            rectF.set((i.c(rect.top, f27, path4, (rect.centerX() - fRound4) + f30, rect) - fRound4) + f28, rect.top, (rect.centerX() - fRound4) + f31, rect.top + f27);
            path4.arcTo(rectF, 90.0f, -90.0f);
            float f32 = i12;
            path4.lineTo((rect.centerX() - fRound4) + f32, rect.top + f29);
            path4.close();
            p1.b bVar4 = new p1.b();
            bVar4.f15138c = (byte) 0;
            p1.b bVar5 = eVar.f17400c;
            if (bVar5 == null || bVar5.f15138c != 0) {
                iRgb = -1890233003;
            } else {
                int i13 = bVar5.d;
                iRgb = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            bVar4.d = iRgb;
            bVarB7.f4821b = bVar4;
            bVarB7.f4820a = path4;
            b bVarB8 = a.a.b(arrayList, bVarB7);
            if (eVar.m()) {
                bVarB8.a(eVar.f17405i);
                bVarB8.f4821b = eVar.f17405i.f15682b;
            }
            Path path5 = new Path();
            path5.moveTo((rect.centerX() + fRound4) - f23, rect.top + f29);
            rectF.set((rect.centerX() + fRound4) - f28, rect.top + f27, rect.centerX() + fRound4, rect.top + f29);
            path5.arcTo(rectF, 90.0f, -180.0f);
            rectF.set((i.c(rect.top, f27, path5, (rect.centerX() + fRound4) - f30, rect) + fRound4) - f31, rect.top, (rect.centerX() + fRound4) - f28, rect.top + f27);
            path5.arcTo(rectF, 90.0f, 90.0f);
            path5.lineTo((rect.centerX() + fRound4) - f32, rect.top + f29);
            path5.close();
            if (bVar5 == 0 || bVar5.f15138c != 0) {
                iRgb2 = -1890233003;
            } else {
                int i14 = bVar5.d;
                iRgb2 = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i14) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i14) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i14) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            bVar4.d = iRgb2;
            bVarB8.f4821b = bVar4;
            bVarB8.f4820a = path5;
            arrayList.add(bVarB8);
            return arrayList;
        }
        if (i11 != 54) {
            if (i11 != 64) {
                if (i11 == 188) {
                    return c(eVar, rect);
                }
                if (i11 == 244) {
                    return h(eVar, rect);
                }
                if (i11 == 97) {
                    return i(eVar, rect);
                }
                if (i11 == 98) {
                    return g(eVar, rect);
                }
                if (i11 == 107) {
                    return e(eVar, rect);
                }
                if (i11 != 108) {
                    return null;
                }
                return d(eVar, rect);
            }
            Float[] fArr2 = eVar.f17412l;
            int iWidth2 = rect.width();
            int iHeight2 = rect.height();
            if (eVar.f17413m) {
                if (fArr2 == null || fArr2.length != 2) {
                    iE = Math.round(iHeight2 * 0.125f);
                } else {
                    iE = i.e(fArr2[0], iHeight2);
                    f15 = iWidth2;
                    fFloatValue3 = fArr2[1].floatValue();
                    iRound3 = Math.round(fFloatValue3 * f15);
                }
            } else if (fArr2 == null || fArr2.length < 1) {
                iE = Math.round(iHeight2 * 0.125f);
            } else {
                Float f33 = fArr2[0];
                float f34 = iHeight2;
                iE = f33 != null ? i.e(f33, f34) : Math.round(f34 * 0.125f);
                if (fArr2.length >= 2 && (f14 = fArr2[1]) != null) {
                    f15 = iWidth2;
                    fFloatValue3 = f14.floatValue() - 0.5f;
                    iRound3 = Math.round(fFloatValue3 * f15);
                }
            }
            int iAbs = iWidth2 - Math.abs(iRound3 * 2);
            b bVar6 = new b();
            if (eVar.m()) {
                bVar6.a(eVar.f17405i);
                bVar6.f4821b = eVar.f17405i.f15682b;
            }
            Path path6 = new Path();
            if (iRound3 > 0) {
                path6.moveTo(rect.left, rect.top + iE);
                int i15 = rect.left;
                float f35 = i15;
                float f36 = iAbs;
                float f37 = rect.top + iE;
                float f38 = iE;
                float f39 = f38 * 3.3333f;
                float f40 = f36 * 0.6667f;
                path6.cubicTo((0.3333f * f36) + f35, f37 - f39, f35 + f40, f37 + f39, i15 + iAbs, f37);
                path6.lineTo(rect.right, rect.bottom - iE);
                int i16 = rect.right;
                float f41 = i16;
                i10 = rect.bottom;
                float f42 = i10 - iE;
                float f43 = f42 + f39;
                float f44 = f42 - (f38 * 3.333f);
                f16 = i16 - iAbs;
                f17 = f44;
                f19 = f41 - f40;
                f20 = f41 - (f36 * 0.333f);
                f18 = f43;
            } else {
                path6.moveTo(rect.right - iAbs, rect.top + iE);
                float f45 = rect.right;
                float f46 = iAbs;
                float f47 = f46 * 0.6667f;
                float f48 = rect.top + iE;
                float f49 = 3.333f * iE;
                path6.cubicTo(f45 - f47, f48 - f49, f45 - (0.3333f * f46), f48 + f49, f45, f48);
                path6.lineTo(rect.left + iAbs, rect.bottom - iE);
                float f50 = rect.left;
                i10 = rect.bottom;
                float f51 = i10 - iE;
                f16 = f50;
                f17 = f51 - f49;
                f18 = f51 + f49;
                f19 = (f46 * 0.333f) + f50;
                f20 = f50 + f47;
            }
            path6.cubicTo(f20, f18, f19, f17, f16, i10 - iE);
            path6.close();
            bVar6.f4820a = path6;
            bVar6.f4821b = eVar.f17400c;
            arrayList.add(bVar6);
            return arrayList;
        }
        Float[] fArr3 = eVar.f17412l;
        int iWidth3 = rect.width();
        int iHeight3 = rect.height();
        int i17 = iWidth3 / 8;
        if (!eVar.f17413m) {
            if (fArr3 == null || fArr3.length < 1) {
                iRound = Math.round(iHeight3 * 0.125f);
                fFloatValue2 = iWidth3 * 0.25f;
            } else {
                Float f52 = fArr3[0];
                float f53 = iWidth3;
                int iRound4 = f52 != null ? Math.round((0.5f - f52.floatValue()) * f53) : Math.round(f53 * 0.25f);
                iRound = (fArr3.length < 2 || (f11 = fArr3[1]) == null) ? Math.round(iHeight3 * 0.125f) : Math.round((1.0f - f11.floatValue()) * iHeight3);
                iRound2 = iRound4;
            }
            float f54 = i17 / 4;
            float f55 = iRound / 4;
            bVar = new b();
            if (eVar.m()) {
                bVar.a(eVar.f17405i);
                bVar.f4821b = eVar.f17405i.f15682b;
            }
            Path path7 = new Path();
            path7.moveTo(rect.left, rect.top + iRound);
            int i18 = (iHeight3 - iRound) / 2;
            path7.lineTo(rect.left + i17, rect.bottom - i18);
            float f56 = f54 * 3.0f;
            f12 = f54 * 2.0f;
            float f57 = 2.0f * f55;
            rectF.set(j.e(path7, j.e(path7, rect.left, rect.bottom, rect, iRound2) + f56, rect.bottom, rect, iRound2) + f12, rect.bottom - f57, (rect.centerX() - iRound2) + i17, rect.bottom);
            path7.arcTo(rectF, 90.0f, -180.0f);
            path7.lineTo((rect.centerX() - iRound2) + f54, rect.bottom - f57);
            float f58 = 4.0f * f55;
            rectF.set(rect.centerX() - iRound2, rect.bottom - f58, (rect.centerX() - iRound2) + f12, rect.bottom - f57);
            path7.arcTo(rectF, 90.0f, 90.0f);
            path7.lineTo(rect.centerX() - iRound2, rect.top + iRound);
            path7.close();
            bVar.f4820a = path7;
            bVar.f4821b = eVar.f17400c;
            bVarB = a.a.b(arrayList, bVar);
            if (eVar.m()) {
                bVarB.a(eVar.f17405i);
                bVarB.f4821b = eVar.f17405i.f15682b;
            }
            Path path8 = new Path();
            path8.moveTo(rect.right, rect.top + iRound);
            path8.lineTo(rect.right - i17, rect.bottom - i18);
            float f59 = 4.0f * f54;
            rectF.set(i.d(path8, i.d(path8, rect.right, rect.bottom, rect, iRound2) - f56, rect.bottom, rect, iRound2) - f59, rect.bottom - f57, (rect.centerX() + iRound2) - f12, rect.bottom);
            path8.arcTo(rectF, 90.0f, 180.0f);
            path8.lineTo((rect.centerX() + iRound2) - f54, rect.bottom - f57);
            rectF.set((rect.centerX() + iRound2) - f12, rect.bottom - f58, rect.centerX() + iRound2, rect.bottom - f57);
            path8.arcTo(rectF, 90.0f, -90.0f);
            path8.lineTo(rect.centerX() + iRound2, rect.top + iRound);
            path8.close();
            bVarB.f4820a = path8;
            bVarB.f4821b = eVar.f17400c;
            bVarB2 = a.a.b(arrayList, bVarB);
            if (eVar.m()) {
                bVarB2.a(eVar.f17405i);
                bVarB2.f4821b = eVar.f17405i.f15682b;
            }
            Path path9 = new Path();
            path9.moveTo(rect.centerX() - iRound2, rect.top + f55);
            rectF.set(rect.centerX() - iRound2, rect.top, (rect.centerX() - iRound2) + f12, rect.top + f57);
            path9.arcTo(rectF, 180.0f, 90.0f);
            rectF.set(i.d(path9, (rect.centerX() + iRound2) - f54, rect.top, rect, iRound2) - f12, rect.top, rect.centerX() + iRound2, rect.top + f57);
            path9.arcTo(rectF, 270.0f, 90.0f);
            path9.lineTo(rect.centerX() + iRound2, rect.bottom - (3.0f * f55));
            rectF.set((rect.centerX() + iRound2) - f12, rect.bottom - f58, rect.centerX() + iRound2, rect.bottom - f57);
            path9.arcTo(rectF, 0.0f, -90.0f);
            path9.lineTo((rect.centerX() - iRound2) + f54, rect.bottom - f58);
            rectF.set(rect.centerX() - iRound2, rect.bottom - f58, (rect.centerX() - iRound2) + f12, rect.bottom - f57);
            path9.arcTo(rectF, 270.0f, -90.0f);
            path9.close();
            bVarB2.f4820a = path9;
            bVarB2.f4821b = eVar.f17400c;
            bVarB3 = a.a.b(arrayList, bVarB2);
            if (eVar.m()) {
                bVarB3.a(eVar.f17405i);
                bVarB3.f4821b = eVar.f17405i.f15682b;
            }
            Path path10 = new Path();
            path10.moveTo((rect.centerX() - iRound2) + i17, rect.bottom - f58);
            path10.lineTo((rect.centerX() - iRound2) + f54, rect.bottom - f58);
            rectF.set(rect.centerX() - iRound2, rect.bottom - f58, (rect.centerX() - iRound2) + f12, rect.bottom - f57);
            path10.arcTo(rectF, 270.0f, -180.0f);
            path10.lineTo((rect.centerX() - iRound2) + f56, rect.bottom - f57);
            rectF.set((rect.centerX() - iRound2) + f12, rect.bottom - f57, (rect.centerX() - iRound2) + f59, rect.bottom);
            path10.arcTo(rectF, 270.0f, 90.0f);
            path10.close();
            p1.b bVar7 = new p1.b();
            bVar7.f15138c = (byte) 0;
            bVar2 = eVar.f17400c;
            if (bVar2 == null && bVar2.f15138c == 0) {
                int i19 = bVar2.d;
                f13 = f12;
                iRgb3 = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i19) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i19) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i19) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            } else {
                f13 = f12;
                iRgb3 = -1890233003;
            }
            bVar7.d = iRgb3;
            bVarB3.f4821b = bVar7;
            bVarB3.f4820a = path10;
            bVarB4 = a.a.b(arrayList, bVarB3);
            if (eVar.m()) {
                bVarB4.a(eVar.f17405i);
                bVarB4.f4821b = eVar.f17405i.f15682b;
            }
            Path path11 = new Path();
            path11.moveTo((rect.centerX() + iRound2) - i17, rect.bottom - f58);
            path11.lineTo((rect.centerX() + iRound2) - f54, rect.bottom - f58);
            rectF.set((rect.centerX() + iRound2) - f13, rect.bottom - f58, rect.centerX() + iRound2, rect.bottom - f57);
            path11.arcTo(rectF, 270.0f, 180.0f);
            path11.lineTo((rect.centerX() + iRound2) - f56, rect.bottom - f57);
            rectF.set((rect.centerX() + iRound2) - f59, rect.bottom - f57, (rect.centerX() + iRound2) - f13, rect.bottom);
            path11.arcTo(rectF, 270.0f, -90.0f);
            path11.close();
            if (bVar2 == null && bVar2.f15138c == 0) {
                int i20 = bVar2.d;
                iRgb4 = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i20) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i20) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i20) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            } else {
                iRgb4 = -1890233003;
            }
            bVar7.d = iRgb4;
            bVarB4.f4821b = bVar7;
            bVarB4.f4820a = path11;
            arrayList.add(bVarB4);
            return arrayList;
        }
        if (fArr3 == null || fArr3.length != 2) {
            iRound = Math.round(iHeight3 * 0.16667f);
            fFloatValue2 = (iWidth3 / 2) * 0.5f;
        } else {
            iRound = i.e(fArr3[0], iHeight3);
            fFloatValue2 = fArr3[1].floatValue() * (iWidth3 / 2);
        }
        iRound2 = Math.round(fFloatValue2);
        float f510 = i17 / 4;
        float f511 = iRound / 4;
        bVar = new b();
        if (eVar.m()) {
            bVar.a(eVar.f17405i);
            bVar.f4821b = eVar.f17405i.f15682b;
        }
        Path path12 = new Path();
        path12.moveTo(rect.left, rect.top + iRound);
        int i110 = (iHeight3 - iRound) / 2;
        path12.lineTo(rect.left + i17, rect.bottom - i110);
        float f512 = f510 * 3.0f;
        f12 = f510 * 2.0f;
        float f513 = 2.0f * f511;
        rectF.set(j.e(path12, j.e(path12, rect.left, rect.bottom, rect, iRound2) + f512, rect.bottom, rect, iRound2) + f12, rect.bottom - f513, (rect.centerX() - iRound2) + i17, rect.bottom);
        path12.arcTo(rectF, 90.0f, -180.0f);
        path12.lineTo((rect.centerX() - iRound2) + f510, rect.bottom - f513);
        float f514 = 4.0f * f511;
        rectF.set(rect.centerX() - iRound2, rect.bottom - f514, (rect.centerX() - iRound2) + f12, rect.bottom - f513);
        path12.arcTo(rectF, 90.0f, 90.0f);
        path12.lineTo(rect.centerX() - iRound2, rect.top + iRound);
        path12.close();
        bVar.f4820a = path12;
        bVar.f4821b = eVar.f17400c;
        bVarB = a.a.b(arrayList, bVar);
        if (eVar.m()) {
            bVarB.a(eVar.f17405i);
            bVarB.f4821b = eVar.f17405i.f15682b;
        }
        Path path13 = new Path();
        path13.moveTo(rect.right, rect.top + iRound);
        path13.lineTo(rect.right - i17, rect.bottom - i110);
        float f515 = 4.0f * f510;
        rectF.set(i.d(path13, i.d(path13, rect.right, rect.bottom, rect, iRound2) - f512, rect.bottom, rect, iRound2) - f515, rect.bottom - f513, (rect.centerX() + iRound2) - f12, rect.bottom);
        path13.arcTo(rectF, 90.0f, 180.0f);
        path13.lineTo((rect.centerX() + iRound2) - f510, rect.bottom - f513);
        rectF.set((rect.centerX() + iRound2) - f12, rect.bottom - f514, rect.centerX() + iRound2, rect.bottom - f513);
        path13.arcTo(rectF, 90.0f, -90.0f);
        path13.lineTo(rect.centerX() + iRound2, rect.top + iRound);
        path13.close();
        bVarB.f4820a = path13;
        bVarB.f4821b = eVar.f17400c;
        bVarB2 = a.a.b(arrayList, bVarB);
        if (eVar.m()) {
            bVarB2.a(eVar.f17405i);
            bVarB2.f4821b = eVar.f17405i.f15682b;
        }
        Path path14 = new Path();
        path14.moveTo(rect.centerX() - iRound2, rect.top + f511);
        rectF.set(rect.centerX() - iRound2, rect.top, (rect.centerX() - iRound2) + f12, rect.top + f513);
        path14.arcTo(rectF, 180.0f, 90.0f);
        rectF.set(i.d(path14, (rect.centerX() + iRound2) - f510, rect.top, rect, iRound2) - f12, rect.top, rect.centerX() + iRound2, rect.top + f513);
        path14.arcTo(rectF, 270.0f, 90.0f);
        path14.lineTo(rect.centerX() + iRound2, rect.bottom - (3.0f * f511));
        rectF.set((rect.centerX() + iRound2) - f12, rect.bottom - f514, rect.centerX() + iRound2, rect.bottom - f513);
        path14.arcTo(rectF, 0.0f, -90.0f);
        path14.lineTo((rect.centerX() - iRound2) + f510, rect.bottom - f514);
        rectF.set(rect.centerX() - iRound2, rect.bottom - f514, (rect.centerX() - iRound2) + f12, rect.bottom - f513);
        path14.arcTo(rectF, 270.0f, -90.0f);
        path14.close();
        bVarB2.f4820a = path14;
        bVarB2.f4821b = eVar.f17400c;
        bVarB3 = a.a.b(arrayList, bVarB2);
        if (eVar.m()) {
            bVarB3.a(eVar.f17405i);
            bVarB3.f4821b = eVar.f17405i.f15682b;
        }
        Path path15 = new Path();
        path15.moveTo((rect.centerX() - iRound2) + i17, rect.bottom - f514);
        path15.lineTo((rect.centerX() - iRound2) + f510, rect.bottom - f514);
        rectF.set(rect.centerX() - iRound2, rect.bottom - f514, (rect.centerX() - iRound2) + f12, rect.bottom - f513);
        path15.arcTo(rectF, 270.0f, -180.0f);
        path15.lineTo((rect.centerX() - iRound2) + f512, rect.bottom - f513);
        rectF.set((rect.centerX() - iRound2) + f12, rect.bottom - f513, (rect.centerX() - iRound2) + f515, rect.bottom);
        path15.arcTo(rectF, 270.0f, 90.0f);
        path15.close();
        p1.b bVar8 = new p1.b();
        bVar8.f15138c = (byte) 0;
        bVar2 = eVar.f17400c;
        if (bVar2 == null) {
            f13 = f12;
            iRgb3 = -1890233003;
        } else {
            f13 = f12;
            iRgb3 = -1890233003;
        }
        bVar8.d = iRgb3;
        bVarB3.f4821b = bVar8;
        bVarB3.f4820a = path15;
        bVarB4 = a.a.b(arrayList, bVarB3);
        if (eVar.m()) {
            bVarB4.a(eVar.f17405i);
            bVarB4.f4821b = eVar.f17405i.f15682b;
        }
        Path path16 = new Path();
        path16.moveTo((rect.centerX() + iRound2) - i17, rect.bottom - f514);
        path16.lineTo((rect.centerX() + iRound2) - f510, rect.bottom - f514);
        rectF.set((rect.centerX() + iRound2) - f13, rect.bottom - f514, rect.centerX() + iRound2, rect.bottom - f513);
        path16.arcTo(rectF, 270.0f, 180.0f);
        path16.lineTo((rect.centerX() + iRound2) - f512, rect.bottom - f513);
        rectF.set((rect.centerX() + iRound2) - f515, rect.bottom - f513, (rect.centerX() + iRound2) - f13, rect.bottom);
        path16.arcTo(rectF, 270.0f, -90.0f);
        path16.close();
        if (bVar2 == null) {
            iRgb4 = -1890233003;
        } else {
            iRgb4 = -1890233003;
        }
        bVar8.d = iRgb4;
        bVarB4.f4821b = bVar8;
        bVarB4.f4820a = path16;
        arrayList.add(bVarB4);
        return arrayList;
    }

    public static ArrayList g(e eVar, Rect rect) {
        float fFloatValue;
        float f10;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 1) {
            fFloatValue = iMin;
            f10 = 0.125f;
        } else {
            f10 = iMin;
            fFloatValue = fArr[0].floatValue();
        }
        int iRound = Math.round(fFloatValue * f10);
        float f11 = iRound / 2.0f;
        b bVar = new b();
        if (eVar.m()) {
            bVar.a(eVar.f17405i);
            bVar.f4821b = eVar.f17405i.f15682b;
        }
        Path path = new Path();
        float f12 = 3.0f * f11;
        path.moveTo(rect.left, rect.top + f12);
        RectF rectF = f14268b;
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = iRound * 2;
        rectF.set(i10, i11 + iRound, i10 + iRound, i11 + i12);
        path.arcTo(rectF, 180.0f, -180.0f);
        path.lineTo(rect.left + iRound, rect.bottom - f11);
        int i13 = rect.left;
        int i14 = rect.bottom;
        rectF.set(i13, i14 - iRound, i13 + iRound, i14);
        path.arcTo(rectF, 0.0f, 180.0f);
        path.close();
        bVar.f4820a = path;
        bVar.f4821b = eVar.f17400c;
        ArrayList arrayList = f14269c;
        b bVarB = a.a.b(arrayList, bVar);
        if (eVar.m()) {
            bVarB.a(eVar.f17405i);
            bVarB.f4821b = eVar.f17405i.f15682b;
        }
        Path path2 = new Path();
        path2.moveTo(rect.left + iRound, rect.top + f12);
        int i15 = rect.left;
        int i16 = rect.top;
        rectF.set(i15, i16 + iRound, i15 + iRound, i16 + i12);
        path2.arcTo(rectF, 0.0f, 270.0f);
        path2.lineTo(rect.right - f11, rect.top + iRound);
        int i17 = rect.right;
        int i18 = rect.top;
        rectF.set(i17 - iRound, i18, i17, i18 + iRound);
        path2.arcTo(rectF, 90.0f, -90.0f);
        path2.lineTo(rect.right, (rect.bottom - iRound) - f11);
        int i19 = rect.right;
        int i20 = rect.bottom;
        rectF.set(i19 - iRound, i20 - i12, i19, i20 - iRound);
        path2.arcTo(rectF, 0.0f, 90.0f);
        path2.lineTo(rect.left + iRound, rect.bottom - iRound);
        path2.close();
        bVarB.f4820a = path2;
        bVarB.f4821b = eVar.f17400c;
        b bVarB2 = a.a.b(arrayList, bVarB);
        if (eVar.m()) {
            bVarB2.a(eVar.f17405i);
            bVarB2.f4821b = eVar.f17405i.f15682b;
        }
        Path path3 = new Path();
        path3.moveTo(rect.right - iRound, rect.top + f11);
        int i21 = rect.right;
        float f13 = rect.top;
        float f14 = 0.5f * f11;
        float f15 = 1.5f * f11;
        rectF.set(i21 - iRound, f13 + f14, i21 - f11, f13 + f15);
        path3.arcTo(rectF, 180.0f, -180.0f);
        path3.lineTo(rect.right - f11, rect.top + iRound);
        path3.lineTo(rect.right - iRound, rect.top + iRound);
        path3.close();
        bVarB2.f4820a = path3;
        bVarB2.f4821b = eVar.f17400c;
        b bVarB3 = a.a.b(arrayList, bVarB2);
        if (eVar.m()) {
            bVarB3.a(eVar.f17405i);
            bVarB3.f4821b = eVar.f17405i.f15682b;
        }
        Path path4 = new Path();
        path4.moveTo(rect.left + f11, rect.top + i12);
        int i22 = rect.left;
        int i23 = rect.top;
        rectF.set(i22, i23 + iRound, i22 + iRound, i23 + i12);
        path4.arcTo(rectF, 90.0f, -90.0f);
        int i24 = rect.left;
        float f16 = rect.top + iRound;
        rectF.set(i24 + f11, f16 + f14, i24 + iRound, f16 + f15);
        path4.arcTo(rectF, 0.0f, -180.0f);
        path4.close();
        bVarB3.f4820a = path4;
        p1.b bVar2 = new p1.b();
        bVar2.f15138c = (byte) 0;
        p1.b bVar3 = eVar.f17400c;
        int iRgb = -1890233003;
        if (bVar3 == null || bVar3.f15138c != 0) {
            bVar2.d = -1890233003;
        } else {
            int i25 = bVar3.d;
            bVar2.d = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i25) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i25) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i25) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVarB3.f4821b = bVar2;
        b bVarB4 = a.a.b(arrayList, bVarB3);
        if (eVar.m()) {
            bVarB4.a(eVar.f17405i);
            bVarB4.f4821b = eVar.f17405i.f15682b;
        }
        Path path5 = new Path();
        path5.moveTo(rect.right - f11, rect.top + f11);
        int i26 = rect.right;
        float f17 = rect.top;
        rectF.set(i26 - iRound, f14 + f17, i26 - f11, f17 + f15);
        path5.arcTo(rectF, 0.0f, 180.0f);
        int i27 = rect.right;
        int i28 = rect.top;
        rectF.set(i27 - iRound, i28, i27, i28 + iRound);
        path5.arcTo(rectF, 180.0f, 270.0f);
        path5.close();
        bVarB4.f4820a = path5;
        if (bVar3 != null && bVar3.f15138c == 0) {
            int i29 = bVar3.d;
            iRgb = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i29) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i29) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i29) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVar2.d = iRgb;
        bVarB4.f4821b = bVar2;
        arrayList.add(bVarB4);
        return arrayList;
    }

    public static ArrayList h(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iE;
        int iE2;
        int iRgb;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        int iHeight = rect.height();
        if (!eVar.f17413m) {
            return null;
        }
        if (fArr == null || fArr.length != 3) {
            float f10 = iHeight;
            int iRound3 = Math.round(f10 * 0.5f);
            iRound = Math.round(iMin * 0.5f);
            int iRound4 = Math.round(rect.width() * 0.16667f);
            iRound2 = Math.round(f10 * 0.16667f);
            iE = iRound4;
            iE2 = iRound3;
        } else {
            float f11 = iHeight;
            iE2 = i.e(fArr[0], f11);
            iRound = i.e(fArr[1], iMin);
            iE = i.e(fArr[2], rect.width());
            iRound2 = i.e(fArr[2], f11);
        }
        int i10 = iHeight - iRound2;
        b bVar = new b();
        if (eVar.m()) {
            bVar.a(eVar.f17405i);
            bVar.f4821b = eVar.f17405i.f15682b;
        }
        Path path = new Path();
        int i11 = i10 / 2;
        path.moveTo(rect.left, rect.top + i11);
        path.lineTo(rect.left + iRound, rect.top);
        int i12 = (i10 - iE2) / 2;
        path.lineTo(rect.left + iRound, rect.top + i12);
        path.lineTo(rect.centerX(), rect.top + i12);
        int i13 = iE / 4;
        int i14 = iRound2 / 2;
        path.arcTo(new RectF(rect.centerX() - i13, rect.top + i12, rect.centerX() + i13, rect.top + i12 + i14), 270.0f, 180.0f);
        path.arcTo(new RectF(rect.centerX() - i13, rect.top + i12 + i14, rect.centerX() + i13, rect.top + i12 + iRound2), 270.0f, -180.0f);
        path.lineTo(rect.right - iRound, (rect.bottom - i12) - iE2);
        path.lineTo(rect.right - iRound, rect.bottom - i10);
        path.lineTo(rect.right, rect.bottom - i11);
        path.lineTo(rect.right - iRound, rect.bottom);
        path.lineTo(rect.right - iRound, rect.bottom - i12);
        path.arcTo(new RectF(rect.centerX() - i13, (rect.bottom - i12) - i14, rect.centerX() + i13, rect.bottom - i12), 90.0f, 90.0f);
        path.lineTo(rect.centerX() - i13, rect.top + i12 + iE2);
        path.lineTo(rect.left + iRound, rect.top + i12 + iE2);
        path.lineTo(rect.left + iRound, rect.top + i10);
        path.close();
        bVar.f4820a = path;
        bVar.f4821b = eVar.f17400c;
        ArrayList arrayList = f14269c;
        b bVarB = a.a.b(arrayList, bVar);
        if (eVar.m()) {
            bVarB.a(eVar.f17405i);
            bVarB.f4821b = eVar.f17405i.f15682b;
        }
        Path path2 = new Path();
        path2.arcTo(new RectF(rect.centerX() - i13, rect.top + i12 + i14, rect.centerX() + i13, rect.top + i12 + iRound2), 270.0f, -180.0f);
        path2.close();
        p1.b bVar2 = new p1.b();
        bVar2.f15138c = (byte) 0;
        p1.b bVar3 = eVar.f17400c;
        if (bVar3 == null || bVar3.f15138c != 0) {
            iRgb = -1890233003;
        } else {
            int i15 = bVar3.d;
            iRgb = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i15) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i15) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i15) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVar2.d = iRgb;
        bVarB.f4821b = bVar2;
        bVarB.f4820a = path2;
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList i(e eVar, Rect rect) {
        float fFloatValue;
        float f10;
        int iRgb;
        int iRgb2;
        Float[] fArr = eVar.f17412l;
        int iMin = Math.min(rect.width(), rect.height());
        if (fArr == null || fArr.length != 1) {
            fFloatValue = iMin;
            f10 = 0.125f;
        } else {
            f10 = iMin;
            fFloatValue = fArr[0].floatValue();
        }
        int iRound = Math.round(fFloatValue * f10);
        float f11 = iRound / 2.0f;
        b bVar = new b();
        if (eVar.m()) {
            bVar.a(eVar.f17405i);
            bVar.f4821b = eVar.f17405i.f15682b;
        }
        Path path = new Path();
        path.moveTo(rect.left + f11, rect.bottom);
        RectF rectF = f14268b;
        int i10 = rect.left;
        int i11 = rect.bottom;
        rectF.set(i10, i11 - iRound, i10 + iRound, i11);
        path.arcTo(rectF, 90.0f, -90.0f);
        path.lineTo(rect.left + iRound, rect.top + f11);
        int i12 = rect.left;
        int i13 = rect.top;
        int i14 = iRound * 2;
        rectF.set(i12 + iRound, i13, i12 + i14, i13 + iRound);
        path.arcTo(rectF, 180.0f, 270.0f);
        path.lineTo(rect.right - iRound, rect.top + iRound);
        path.lineTo(rect.right - iRound, rect.bottom - f11);
        int i15 = rect.right;
        int i16 = rect.bottom;
        rectF.set(i15 - i14, i16 - iRound, i15 - iRound, i16);
        path.arcTo(rectF, 0.0f, 90.0f);
        path.close();
        bVar.f4820a = path;
        bVar.f4821b = eVar.f17400c;
        ArrayList arrayList = f14269c;
        b bVarB = a.a.b(arrayList, bVar);
        if (eVar.m()) {
            bVarB.a(eVar.f17405i);
            bVarB.f4821b = eVar.f17405i.f15682b;
        }
        Path path2 = new Path();
        path2.moveTo((3.0f * f11) + rect.left, rect.top);
        int i17 = rect.left;
        int i18 = rect.top;
        rectF.set(i17 + iRound, i18, i17 + i14, i18 + iRound);
        path2.arcTo(rectF, 270.0f, 180.0f);
        path2.lineTo(rect.right - f11, rect.top + iRound);
        int i19 = rect.right;
        int i20 = rect.top;
        rectF.set(i19 - iRound, i20, i19, i20 + iRound);
        path2.arcTo(rectF, 90.0f, -180.0f);
        path2.close();
        bVarB.f4820a = path2;
        bVarB.f4821b = eVar.f17400c;
        b bVarB2 = a.a.b(arrayList, bVarB);
        if (eVar.m()) {
            bVarB2.a(eVar.f17405i);
            bVarB2.f4821b = eVar.f17405i.f15682b;
        }
        Path path3 = new Path();
        path3.moveTo(rect.left + iRound, rect.bottom - iRound);
        path3.lineTo(rect.left + iRound, rect.bottom - f11);
        path3.lineTo(rect.left + f11, rect.bottom - f11);
        float f12 = rect.left;
        float f13 = 0.5f * f11;
        int i21 = rect.bottom;
        float f14 = 1.5f * f11;
        rectF.set(f12 + f13, i21 - iRound, f12 + f14, i21 - f11);
        path3.arcTo(rectF, 90.0f, -180.0f);
        path3.close();
        bVarB2.f4820a = path3;
        bVarB2.f4821b = eVar.f17400c;
        b bVarB3 = a.a.b(arrayList, bVarB2);
        if (eVar.m()) {
            bVarB3.a(eVar.f17405i);
            bVarB3.f4821b = eVar.f17405i.f15682b;
        }
        Path path4 = new Path();
        path4.moveTo(rect.left + iRound, rect.bottom - f11);
        int i22 = rect.left;
        int i23 = rect.bottom;
        rectF.set(i22, i23 - iRound, i22 + iRound, i23);
        path4.arcTo(rectF, 0.0f, 270.0f);
        float f15 = rect.left;
        int i24 = rect.bottom;
        rectF.set(f15 + f13, i24 - iRound, f15 + f14, i24 - f11);
        path4.arcTo(rectF, 270.0f, 180.0f);
        path4.close();
        bVarB3.f4820a = path4;
        p1.b bVar2 = new p1.b();
        bVar2.f15138c = (byte) 0;
        p1.b bVar3 = eVar.f17400c;
        if (bVar3 == null || bVar3.f15138c != 0) {
            iRgb = -1890233003;
        } else {
            int i25 = bVar3.d;
            iRgb = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i25) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i25) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i25) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVar2.d = iRgb;
        bVarB3.f4821b = bVar2;
        b bVarB4 = a.a.b(arrayList, bVarB3);
        if (eVar.m()) {
            bVarB4.a(eVar.f17405i);
            bVarB4.f4821b = eVar.f17405i.f15682b;
        }
        Path path5 = new Path();
        path5.moveTo(rect.left + i14, rect.top + f11);
        int i26 = rect.left;
        int i27 = rect.top;
        rectF.set(i26 + iRound, i27, i26 + i14, i27 + iRound);
        path5.arcTo(rectF, 0.0f, 90.0f);
        float f16 = rect.left + iRound;
        int i28 = rect.top;
        rectF.set(f13 + f16, i28 + f11, f16 + f14, i28 + iRound);
        path5.arcTo(rectF, 90.0f, 180.0f);
        path5.close();
        bVarB4.f4820a = path5;
        if (bVar3 == null || bVar3.f15138c != 0) {
            iRgb2 = -1890233003;
        } else {
            int i29 = bVar3.d;
            iRgb2 = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i29) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i29) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i29) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVar2.d = iRgb2;
        bVarB4.f4821b = bVar2;
        arrayList.add(bVarB4);
        return arrayList;
    }
}
