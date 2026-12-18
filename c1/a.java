package c1;

import a.m;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.system.g;
import java.util.ArrayList;
import java.util.List;
import n1.c;
import w1.e;
import w1.h;
import w1.p;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rect f4817a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Matrix f4818b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4819c = new a();

    /* JADX WARN: Code duplicated, block: B:136:0x0776  */
    /* JADX WARN: Code duplicated, block: B:138:0x077f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0789  */
    /* JADX WARN: Code duplicated, block: B:142:0x078d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x0792  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:179:0x0931 A[PHI: r1
  0x0931: PHI (r1v37 float) = (r1v36 float), (r1v36 float), (r1v39 float) binds: [B:170:0x08f9, B:172:0x08fc, B:177:0x0919] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0a33 A[PHI: r3
  0x0a33: PHI (r3v37 float) = (r3v36 float), (r3v36 float), (r3v39 float) binds: [B:190:0x09fb, B:192:0x09fe, B:197:0x0a1b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:211:0x0aa8 A[PHI: r3
  0x0aa8: PHI (r3v26 float) = (r3v25 float), (r3v25 float), (r3v28 float) binds: [B:202:0x0a70, B:204:0x0a73, B:209:0x0a90] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0049 A[LOOP:5: B:19:0x0043->B:21:0x0049, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:229:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:231:0x0b9b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:237:0x0bae A[LOOP:6: B:235:0x0ba8->B:237:0x0bae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:242:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:244:0x0bf1 A[LOOP:7: B:243:0x0bef->B:244:0x0bf1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6 A[LOOP:3: B:32:0x00a4->B:33:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0145  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c A[LOOP:4: B:51:0x014a->B:52:0x014c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    public static void a(Canvas canvas, g gVar, int i10, e eVar, Rect rect, float f10) {
        Object objM;
        List list;
        int size;
        int i11;
        Path pathB;
        List list2;
        int i12;
        Path path;
        int i13;
        RectF rectF;
        float fMin;
        Float[] fArr;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        ArrayList arrayListB;
        int i14;
        ArrayList arrayListF;
        int size2;
        int i15;
        List list3;
        int size3;
        int i16;
        float fFloatValue5;
        float f11;
        float f12;
        eVar.getClass();
        int i17 = eVar.f17411k;
        if (i17 == 15) {
            objM = m.M(eVar, rect);
            if (!(objM instanceof Path)) {
                list = (List) objM;
                size = list.size();
                for (i11 = 0; i11 < size; i11++) {
                    c(canvas, gVar, i10, eVar, (Path) list.get(i11), rect, f10);
                }
                return;
            }
            pathB = (Path) objM;
        } else {
            if (i17 != 16) {
                switch (i17) {
                    case 1:
                    case 2:
                        path = k1.a.f13193b;
                        path.reset();
                        i13 = eVar.f17411k;
                        if (i13 != 1) {
                            rectF = k1.a.f13192a;
                            if (i13 != 2) {
                                fMin = Math.min(rect.width(), rect.height()) * 0.18f;
                                fArr = eVar.f17412l;
                                if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
                                    fMin = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
                                }
                                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                path.addRoundRect(rectF, new float[]{fMin, fMin, fMin, fMin, fMin, fMin, fMin, fMin}, Path.Direction.CW);
                            } else if (i13 == 136 && i13 != 202) {
                                switch (i13) {
                                    case 210:
                                        float fMin2 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr2 = eVar.f17412l;
                                        if (fArr2 != null && fArr2.length >= 1 && fArr2[0] != null) {
                                            fMin2 = Math.min(rect.width(), rect.height()) * fArr2[0].floatValue();
                                        }
                                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                        path.addRoundRect(rectF, new float[]{0.0f, 0.0f, fMin2, fMin2, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
                                        break;
                                    case 211:
                                        float fMin3 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr3 = eVar.f17412l;
                                        if (fArr3 == null || fArr3.length < 2) {
                                            fFloatValue = 0.0f;
                                        } else {
                                            if (fArr3[0] != null) {
                                                fMin3 = Math.min(rect.width(), rect.height()) * fArr3[0].floatValue();
                                            }
                                            if (fArr3[1] != null) {
                                                fFloatValue = fArr3[1].floatValue() * Math.min(rect.width(), rect.height());
                                            } else {
                                                fFloatValue = 0.0f;
                                            }
                                        }
                                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                        path.addRoundRect(rectF, new float[]{fMin3, fMin3, fMin3, fMin3, fFloatValue, fFloatValue, fFloatValue, fFloatValue}, Path.Direction.CW);
                                        break;
                                    case 212:
                                        float fMin4 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr4 = eVar.f17412l;
                                        if (fArr4 == null || fArr4.length < 2) {
                                            fFloatValue2 = 0.0f;
                                        } else {
                                            if (fArr4[0] != null) {
                                                fMin4 = Math.min(rect.width(), rect.height()) * fArr4[0].floatValue();
                                            }
                                            if (fArr4[1] != null) {
                                                fFloatValue2 = fArr4[1].floatValue() * Math.min(rect.width(), rect.height());
                                            } else {
                                                fFloatValue2 = 0.0f;
                                            }
                                        }
                                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                        path.addRoundRect(rectF, new float[]{fMin4, fMin4, fFloatValue2, fFloatValue2, fMin4, fMin4, fFloatValue2, fFloatValue2}, Path.Direction.CW);
                                        break;
                                    case 213:
                                        float fMin5 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr5 = eVar.f17412l;
                                        if (fArr5 != null && fArr5.length >= 1 && fArr5[0] != null) {
                                            fMin5 = Math.min(rect.width(), rect.height()) * fArr5[0].floatValue();
                                        }
                                        path.moveTo(rect.left, rect.top);
                                        path.lineTo(rect.right - fMin5, rect.top);
                                        path.lineTo(rect.right, rect.top + fMin5);
                                        path.lineTo(rect.right, rect.bottom);
                                        path.lineTo(rect.left, rect.bottom);
                                        path.close();
                                        break;
                                    case 214:
                                        float fMin6 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr6 = eVar.f17412l;
                                        if (fArr6 == null || fArr6.length < 2) {
                                            fFloatValue3 = 0.0f;
                                        } else {
                                            if (fArr6[0] != null) {
                                                fMin6 = Math.min(rect.width(), rect.height()) * fArr6[0].floatValue();
                                            }
                                            if (fArr6[1] != null) {
                                                fFloatValue3 = fArr6[1].floatValue() * Math.min(rect.width(), rect.height());
                                            } else {
                                                fFloatValue3 = 0.0f;
                                            }
                                        }
                                        path.moveTo(rect.left + fMin6, rect.top);
                                        path.lineTo(rect.right - fMin6, rect.top);
                                        path.lineTo(rect.right, rect.top + fMin6);
                                        path.lineTo(rect.right, rect.bottom - fFloatValue3);
                                        path.lineTo(rect.right - fFloatValue3, rect.bottom);
                                        path.lineTo(rect.left + fFloatValue3, rect.bottom);
                                        path.lineTo(rect.left, rect.bottom - fFloatValue3);
                                        path.lineTo(rect.left, rect.top + fMin6);
                                        path.close();
                                        break;
                                    case 215:
                                        float fMin7 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr7 = eVar.f17412l;
                                        if (fArr7 == null || fArr7.length < 2) {
                                            fFloatValue4 = 0.0f;
                                        } else {
                                            fFloatValue4 = fArr7[0] != null ? fArr7[0].floatValue() * Math.min(rect.width(), rect.height()) : 0.0f;
                                            if (fArr7[1] != null) {
                                                fMin7 = Math.min(rect.width(), rect.height()) * fArr7[1].floatValue();
                                            }
                                        }
                                        path.reset();
                                        path.moveTo(rect.left + fFloatValue4, rect.top);
                                        path.lineTo(rect.right - fMin7, rect.top);
                                        path.lineTo(rect.right, rect.top + fMin7);
                                        path.lineTo(rect.right, rect.bottom - fFloatValue4);
                                        path.lineTo(rect.right - fFloatValue4, rect.bottom);
                                        path.lineTo(rect.left + fMin7, rect.bottom);
                                        path.lineTo(rect.left, rect.bottom - fMin7);
                                        path.lineTo(rect.left, rect.top + fFloatValue4);
                                        path.close();
                                        break;
                                    case 216:
                                        float fMin8 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        float fMin9 = Math.min(rect.width(), rect.height()) * 0.18f;
                                        Float[] fArr8 = eVar.f17412l;
                                        if (fArr8 != null && fArr8.length >= 2) {
                                            if (fArr8[0] != null) {
                                                fMin8 = Math.min(rect.width(), rect.height()) * fArr8[0].floatValue();
                                            }
                                            if (fArr8[1] != null) {
                                                fMin9 = fArr8[1].floatValue() * Math.min(rect.width(), rect.height());
                                            }
                                        }
                                        path.reset();
                                        path.moveTo(rect.left + fMin8, rect.top);
                                        path.lineTo(rect.right - fMin9, rect.top);
                                        path.lineTo(rect.right, rect.top + fMin9);
                                        path.lineTo(rect.right, rect.bottom);
                                        path.lineTo(rect.left, rect.bottom);
                                        path.lineTo(rect.left, rect.top + fMin8);
                                        float f13 = rect.left;
                                        float f14 = rect.top;
                                        float f15 = fMin8 * 2.0f;
                                        rectF.set(f13, f14, f13 + f15, f15 + f14);
                                        path.arcTo(rectF, 180.0f, 90.0f);
                                        path.close();
                                        break;
                                    default:
                                        pathB = null;
                                        break;
                                }
                            } else {
                                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                            }
                        } else {
                            path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                        }
                        pathB = path;
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        objM = g1.a.a(eVar, rect);
                        if (!(objM instanceof Path)) {
                            list2 = (List) objM;
                            for (i12 = 0; i12 < list2.size(); i12++) {
                                b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                            }
                        }
                        pathB = (Path) objM;
                        break;
                    case 12:
                        pathB = c.b(eVar, rect);
                        if (pathB == null) {
                        }
                        break;
                    case 13:
                        objM = m.M(eVar, rect);
                        if (!(objM instanceof Path)) {
                            list = (List) objM;
                            size = list.size();
                            while (i11 < size) {
                                c(canvas, gVar, i10, eVar, (Path) list.get(i11), rect, f10);
                            }
                        }
                        pathB = (Path) objM;
                        break;
                    default:
                        switch (i17) {
                            case 19:
                            case 21:
                            case 22:
                            case 23:
                                objM = g1.a.a(eVar, rect);
                                if (!(objM instanceof Path)) {
                                    list2 = (List) objM;
                                    while (i12 < list2.size()) {
                                        b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                                    }
                                }
                                pathB = (Path) objM;
                                break;
                            case 20:
                                if (eVar instanceof h) {
                                    arrayListB = i1.a.b((h) eVar, rect, f10);
                                    for (i14 = 0; i14 < arrayListB.size(); i14++) {
                                        b(canvas, gVar, i10, eVar, new b((b) arrayListB.get(i14)), rect, f10);
                                    }
                                }
                                break;
                            default:
                                switch (i17) {
                                    default:
                                        switch (i17) {
                                            case 37:
                                            case 38:
                                            case 39:
                                            case 40:
                                                break;
                                            case 41:
                                            case 42:
                                            case 43:
                                            case 44:
                                            case 45:
                                            case 46:
                                            case 47:
                                            case 48:
                                            case 49:
                                            case 50:
                                            case 51:
                                            case 52:
                                            case 61:
                                            case 62:
                                            case 63:
                                                o1.a.d.getClass();
                                                objM = o1.a.w(eVar, rect);
                                                if (!(objM instanceof Path)) {
                                                    list3 = (List) objM;
                                                    size3 = list3.size();
                                                    for (i16 = 0; i16 < size3; i16++) {
                                                        b(canvas, gVar, i10, eVar, (b) list3.get(i16), rect, f10);
                                                    }
                                                }
                                                pathB = (Path) objM;
                                                break;
                                            case 53:
                                            case 54:
                                            case 64:
                                                arrayListF = m1.a.f(eVar, rect);
                                                if (arrayListF != null) {
                                                    size2 = arrayListF.size();
                                                    for (i15 = 0; i15 < size2; i15++) {
                                                        b(canvas, gVar, i10, eVar, (b) arrayListF.get(i15), rect, f10);
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 55:
                                            case 66:
                                            case 67:
                                            case 68:
                                            case 69:
                                            case 70:
                                                objM = m.M(eVar, rect);
                                                if (!(objM instanceof Path)) {
                                                    list = (List) objM;
                                                    size = list.size();
                                                    while (i11 < size) {
                                                        c(canvas, gVar, i10, eVar, (Path) list.get(i11), rect, f10);
                                                    }
                                                }
                                                pathB = (Path) objM;
                                                break;
                                            case 56:
                                            case 57:
                                            case 65:
                                            case 73:
                                            case 74:
                                                objM = g1.a.a(eVar, rect);
                                                if (!(objM instanceof Path)) {
                                                    list2 = (List) objM;
                                                    while (i12 < list2.size()) {
                                                        b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                                                    }
                                                }
                                                pathB = (Path) objM;
                                                break;
                                            case 58:
                                            case 59:
                                            case 60:
                                            case 71:
                                            case 72:
                                                pathB = c.b(eVar, rect);
                                                if (pathB == null) {
                                                }
                                                break;
                                            default:
                                                switch (i17) {
                                                    case 76:
                                                    case 77:
                                                    case 78:
                                                    case 79:
                                                    case 80:
                                                    case 81:
                                                    case 82:
                                                    case 83:
                                                    case 89:
                                                    case 90:
                                                    case 91:
                                                    case ShapeTypes.RIGHT_BRACE /* 93 */:
                                                    case ShapeTypes.BRACKET_PAIR /* 94 */:
                                                    case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                                                        objM = m.M(eVar, rect);
                                                        if (!(objM instanceof Path)) {
                                                            list = (List) objM;
                                                            size = list.size();
                                                            while (i11 < size) {
                                                                c(canvas, gVar, i10, eVar, (Path) list.get(i11), rect, f10);
                                                            }
                                                        }
                                                        pathB = (Path) objM;
                                                        break;
                                                    case 84:
                                                    case 85:
                                                    case 86:
                                                    case 87:
                                                    case 88:
                                                    case ShapeTypes.BRACE_PAIR /* 95 */:
                                                    case 96:
                                                        objM = g1.a.a(eVar, rect);
                                                        if (!(objM instanceof Path)) {
                                                            list2 = (List) objM;
                                                            while (i12 < list2.size()) {
                                                                b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                                                            }
                                                        }
                                                        pathB = (Path) objM;
                                                        break;
                                                    case 92:
                                                        pathB = c.b(eVar, rect);
                                                        if (pathB == null) {
                                                        }
                                                        break;
                                                    case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                                                    case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                                                        arrayListF = m1.a.f(eVar, rect);
                                                        if (arrayListF != null) {
                                                            size2 = arrayListF.size();
                                                            while (i15 < size2) {
                                                                b(canvas, gVar, i10, eVar, (b) arrayListF.get(i15), rect, f10);
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        switch (i17) {
                                                            case 101:
                                                            case 102:
                                                            case 103:
                                                            case 104:
                                                            case 105:
                                                                objM = m.M(eVar, rect);
                                                                if (!(objM instanceof Path)) {
                                                                    list = (List) objM;
                                                                    size = list.size();
                                                                    while (i11 < size) {
                                                                        c(canvas, gVar, i10, eVar, (Path) list.get(i11), rect, f10);
                                                                    }
                                                                }
                                                                pathB = (Path) objM;
                                                                break;
                                                            case 106:
                                                                o1.a.d.getClass();
                                                                objM = o1.a.w(eVar, rect);
                                                                if (!(objM instanceof Path)) {
                                                                    list3 = (List) objM;
                                                                    size3 = list3.size();
                                                                    while (i16 < size3) {
                                                                        b(canvas, gVar, i10, eVar, (b) list3.get(i16), rect, f10);
                                                                    }
                                                                }
                                                                pathB = (Path) objM;
                                                                break;
                                                            case 107:
                                                            case 108:
                                                                arrayListF = m1.a.f(eVar, rect);
                                                                if (arrayListF != null) {
                                                                    size2 = arrayListF.size();
                                                                    while (i15 < size2) {
                                                                        b(canvas, gVar, i10, eVar, (b) arrayListF.get(i15), rect, f10);
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                            case 109:
                                                            case 110:
                                                            case 111:
                                                            case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                                                            case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                                                            case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
                                                            case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                                                            case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                                                            case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                                                            case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                                                            case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
                                                            case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                                                            case ShapeTypes.CLOUD /* 121 */:
                                                            case ShapeTypes.RIBBON /* 122 */:
                                                            case ShapeTypes.RIBBON_2 /* 123 */:
                                                            case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                                                            case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                                                            case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                                                            case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                                                            case 128:
                                                                h1.a.d.getClass();
                                                                h1.a.a(canvas, gVar, i10, eVar, rect, f10);
                                                                break;
                                                            default:
                                                                switch (i17) {
                                                                    case ShapeTypes.DOUBLE_WAVE /* 130 */:
                                                                    case ShapeTypes.PLUS /* 131 */:
                                                                    case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                                                                    case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                                                                    case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                                                                    case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                                                                        h1.a.d.getClass();
                                                                        h1.a.a(canvas, gVar, i10, eVar, rect, f10);
                                                                        break;
                                                                    case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                                                                        path = k1.a.f13193b;
                                                                        path.reset();
                                                                        i13 = eVar.f17411k;
                                                                        if (i13 != 1) {
                                                                            rectF = k1.a.f13192a;
                                                                            if (i13 != 2) {
                                                                                fMin = Math.min(rect.width(), rect.height()) * 0.18f;
                                                                                fArr = eVar.f17412l;
                                                                                if (fArr != null) {
                                                                                    fMin = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
                                                                                }
                                                                                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                                                                path.addRoundRect(rectF, new float[]{fMin, fMin, fMin, fMin, fMin, fMin, fMin, fMin}, Path.Direction.CW);
                                                                            } else if (i13 == 136) {
                                                                                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                            } else {
                                                                                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                            }
                                                                        } else {
                                                                            path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                        }
                                                                        pathB = path;
                                                                        break;
                                                                    default:
                                                                        switch (i17) {
                                                                            case ShapeTypes.MATH_PLUS /* 176 */:
                                                                            case ShapeTypes.MATH_MINUS /* 177 */:
                                                                                h1.a.d.getClass();
                                                                                h1.a.a(canvas, gVar, i10, eVar, rect, f10);
                                                                                break;
                                                                            case ShapeTypes.MATH_MULTIPLY /* 178 */:
                                                                            case ShapeTypes.MATH_DIVIDE /* 179 */:
                                                                            case ShapeTypes.MATH_EQUAL /* 180 */:
                                                                            case ShapeTypes.MATH_NOT_EQUAL /* 181 */:
                                                                                o1.a.d.getClass();
                                                                                objM = o1.a.w(eVar, rect);
                                                                                if (!(objM instanceof Path)) {
                                                                                    list3 = (List) objM;
                                                                                    size3 = list3.size();
                                                                                    while (i16 < size3) {
                                                                                        b(canvas, gVar, i10, eVar, (b) list3.get(i16), rect, f10);
                                                                                    }
                                                                                }
                                                                                pathB = (Path) objM;
                                                                                break;
                                                                            case ShapeTypes.CORNER_TABS /* 182 */:
                                                                                objM = m.M(eVar, rect);
                                                                                if (!(objM instanceof Path)) {
                                                                                    list = (List) objM;
                                                                                    size = list.size();
                                                                                    while (i11 < size) {
                                                                                        c(canvas, gVar, i10, eVar, (Path) list.get(i11), rect, f10);
                                                                                    }
                                                                                }
                                                                                pathB = (Path) objM;
                                                                                break;
                                                                            case ShapeTypes.SQUARE_TABS /* 183 */:
                                                                            case ShapeTypes.PLAQUE_TABS /* 184 */:
                                                                            case ShapeTypes.CHART_X /* 185 */:
                                                                            case ShapeTypes.CHART_STAR /* 186 */:
                                                                                objM = g1.a.a(eVar, rect);
                                                                                if (!(objM instanceof Path)) {
                                                                                    list2 = (List) objM;
                                                                                    while (i12 < list2.size()) {
                                                                                        b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                                                                                    }
                                                                                }
                                                                                pathB = (Path) objM;
                                                                                break;
                                                                            case ShapeTypes.CHART_PLUS /* 187 */:
                                                                                pathB = c.b(eVar, rect);
                                                                                if (pathB == null) {
                                                                                }
                                                                                break;
                                                                            case 188:
                                                                                arrayListF = m1.a.f(eVar, rect);
                                                                                if (arrayListF != null) {
                                                                                    size2 = arrayListF.size();
                                                                                    while (i15 < size2) {
                                                                                        b(canvas, gVar, i10, eVar, (b) arrayListF.get(i15), rect, f10);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 189:
                                                                            case 190:
                                                                            case 191:
                                                                            case 192:
                                                                            case 193:
                                                                            case 194:
                                                                            case 195:
                                                                            case 196:
                                                                            case 197:
                                                                            case 198:
                                                                            case 199:
                                                                            case 200:
                                                                                ArrayList arrayListA = e1.a.a(eVar, rect);
                                                                                if (arrayListA != null) {
                                                                                    int size4 = arrayListA.size();
                                                                                    for (int i18 = 0; i18 < size4; i18++) {
                                                                                        b(canvas, gVar, i10, eVar, (b) arrayListA.get(i18), rect, f10);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                Matrix matrix = f4818b;
                                                                                if (i17 == 202) {
                                                                                    path = k1.a.f13193b;
                                                                                    path.reset();
                                                                                    i13 = eVar.f17411k;
                                                                                    if (i13 != 1) {
                                                                                        rectF = k1.a.f13192a;
                                                                                        if (i13 != 2) {
                                                                                            fMin = Math.min(rect.width(), rect.height()) * 0.18f;
                                                                                            fArr = eVar.f17412l;
                                                                                            if (fArr != null) {
                                                                                                fMin = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
                                                                                            }
                                                                                            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                                                                            path.addRoundRect(rectF, new float[]{fMin, fMin, fMin, fMin, fMin, fMin, fMin, fMin}, Path.Direction.CW);
                                                                                        } else if (i13 == 136) {
                                                                                            path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                                        } else {
                                                                                            path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                                        }
                                                                                    } else {
                                                                                        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                                    }
                                                                                    pathB = path;
                                                                                    break;
                                                                                } else {
                                                                                    switch (i17) {
                                                                                        case 210:
                                                                                        case 211:
                                                                                        case 212:
                                                                                        case 213:
                                                                                        case 214:
                                                                                        case 215:
                                                                                        case 216:
                                                                                            path = k1.a.f13193b;
                                                                                            path.reset();
                                                                                            i13 = eVar.f17411k;
                                                                                            if (i13 != 1) {
                                                                                                rectF = k1.a.f13192a;
                                                                                                if (i13 != 2) {
                                                                                                    fMin = Math.min(rect.width(), rect.height()) * 0.18f;
                                                                                                    fArr = eVar.f17412l;
                                                                                                    if (fArr != null) {
                                                                                                        fMin = Math.min(rect.width(), rect.height()) * fArr[0].floatValue();
                                                                                                    }
                                                                                                    rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                                                                                                    path.addRoundRect(rectF, new float[]{fMin, fMin, fMin, fMin, fMin, fMin, fMin, fMin}, Path.Direction.CW);
                                                                                                } else if (i13 == 136) {
                                                                                                    path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                                                } else {
                                                                                                    path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                                                }
                                                                                            } else {
                                                                                                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                                                                                            }
                                                                                            pathB = path;
                                                                                            break;
                                                                                        case 217:
                                                                                        case 218:
                                                                                        case 219:
                                                                                        case 220:
                                                                                        case 221:
                                                                                        case 222:
                                                                                        case 223:
                                                                                        case 224:
                                                                                        case 225:
                                                                                        case 226:
                                                                                        case 234:
                                                                                            objM = g1.a.a(eVar, rect);
                                                                                            if (!(objM instanceof Path)) {
                                                                                                list2 = (List) objM;
                                                                                                while (i12 < list2.size()) {
                                                                                                    b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                                                                                                }
                                                                                            }
                                                                                            pathB = (Path) objM;
                                                                                            break;
                                                                                        case 227:
                                                                                        case 228:
                                                                                        case 229:
                                                                                        case 230:
                                                                                        case 231:
                                                                                        case 232:
                                                                                            Path path2 = j1.a.f12658a;
                                                                                            path2.reset();
                                                                                            switch (eVar.f17411k) {
                                                                                                case 227:
                                                                                                    float fMin10 = (Math.min(rect.width(), rect.height()) * 0.24f) / 2.0f;
                                                                                                    Float[] fArr9 = eVar.f17412l;
                                                                                                    if (fArr9 != null && fArr9.length >= 1 && fArr9[0] != null) {
                                                                                                        fMin10 = (fArr9[0].floatValue() * Math.min(rect.width(), rect.height())) / 2.0f;
                                                                                                    }
                                                                                                    float fWidth = (rect.width() / 8.0f) + rect.left;
                                                                                                    float fWidth2 = rect.right - (rect.width() / 8.0f);
                                                                                                    float fHeight = (rect.height() / 8.0f) + rect.top;
                                                                                                    float fHeight2 = rect.bottom - (rect.height() / 8.0f);
                                                                                                    path2.moveTo(fWidth, rect.exactCenterY() - fMin10);
                                                                                                    path2.lineTo(rect.exactCenterX() - fMin10, rect.exactCenterY() - fMin10);
                                                                                                    path2.lineTo(rect.exactCenterX() - fMin10, fHeight);
                                                                                                    path2.lineTo(rect.exactCenterX() + fMin10, fHeight);
                                                                                                    path2.lineTo(rect.exactCenterX() + fMin10, rect.exactCenterY() - fMin10);
                                                                                                    path2.lineTo(fWidth2, rect.exactCenterY() - fMin10);
                                                                                                    path2.lineTo(fWidth2, rect.exactCenterY() + fMin10);
                                                                                                    path2.lineTo(rect.exactCenterX() + fMin10, rect.exactCenterY() + fMin10);
                                                                                                    path2.lineTo(rect.exactCenterX() + fMin10, fHeight2);
                                                                                                    path2.lineTo(rect.exactCenterX() - fMin10, fHeight2);
                                                                                                    path2.lineTo(rect.exactCenterX() - fMin10, rect.exactCenterY() + fMin10);
                                                                                                    path2.lineTo(fWidth, rect.exactCenterY() + fMin10);
                                                                                                    path2.close();
                                                                                                    pathB = path2;
                                                                                                    break;
                                                                                                case 228:
                                                                                                    float fHeight3 = (rect.height() * 0.24f) / 2.0f;
                                                                                                    Float[] fArr10 = eVar.f17412l;
                                                                                                    if (fArr10 != null && fArr10.length >= 1 && fArr10[0] != null) {
                                                                                                        fHeight3 = (fArr10[0].floatValue() * rect.height()) / 2.0f;
                                                                                                    }
                                                                                                    path2.addRect(rect.left + (rect.width() / 8.0f), rect.exactCenterY() - fHeight3, rect.right - (rect.width() / 8.0f), rect.exactCenterY() + fHeight3, Path.Direction.CW);
                                                                                                    pathB = path2;
                                                                                                    break;
                                                                                                case 229:
                                                                                                    float fHeight4 = rect.height() * 0.24f;
                                                                                                    Float[] fArr11 = eVar.f17412l;
                                                                                                    if (fArr11 != null && fArr11.length >= 1 && fArr11[0] != null) {
                                                                                                        fHeight4 = rect.height() * fArr11[0].floatValue();
                                                                                                    }
                                                                                                    float fHeight5 = rect.height() / rect.width();
                                                                                                    float f16 = fHeight5 * fHeight5;
                                                                                                    float fSqrt = (fHeight4 * ((float) Math.sqrt(f16 + 1.0f))) / 2.0f;
                                                                                                    float fSqrt2 = (((float) Math.sqrt((rect.height() * rect.height()) + (rect.width() * rect.width()))) * ((float) Math.sqrt((1.0f / f16) + 1.0f))) / 4.0f;
                                                                                                    float f17 = (rect.right + rect.left) / 2.0f;
                                                                                                    float fExactCenterY = rect.exactCenterY();
                                                                                                    float f18 = (1.0f / fHeight5) + fHeight5;
                                                                                                    float f19 = (fSqrt2 - fSqrt) / f18;
                                                                                                    float f20 = (fHeight5 * f19) + fSqrt;
                                                                                                    float f21 = (fSqrt2 + fSqrt) / f18;
                                                                                                    float f22 = (fHeight5 * f21) - fSqrt;
                                                                                                    path2.moveTo(f17, fExactCenterY - fSqrt);
                                                                                                    float f23 = f17 + f19;
                                                                                                    float f24 = fExactCenterY - f20;
                                                                                                    path2.lineTo(f23, f24);
                                                                                                    float f25 = f17 + f21;
                                                                                                    float f26 = fExactCenterY - f22;
                                                                                                    path2.lineTo(f25, f26);
                                                                                                    float f27 = fSqrt / fHeight5;
                                                                                                    path2.lineTo(f17 + f27, fExactCenterY);
                                                                                                    float f28 = f22 + fExactCenterY;
                                                                                                    path2.lineTo(f25, f28);
                                                                                                    float f29 = f20 + fExactCenterY;
                                                                                                    path2.lineTo(f23, f29);
                                                                                                    path2.lineTo(f17, fSqrt + fExactCenterY);
                                                                                                    float f30 = f17 - f19;
                                                                                                    path2.lineTo(f30, f29);
                                                                                                    float f31 = f17 - f21;
                                                                                                    path2.lineTo(f31, f28);
                                                                                                    path2.lineTo(f17 - f27, fExactCenterY);
                                                                                                    path2.lineTo(f31, f26);
                                                                                                    path2.lineTo(f30, f24);
                                                                                                    path2.close();
                                                                                                    pathB = path2;
                                                                                                    break;
                                                                                                case 230:
                                                                                                    float fHeight6 = (rect.height() * 0.2352f) / 2.0f;
                                                                                                    float fHeight7 = rect.height() * 0.0588f;
                                                                                                    float fHeight8 = rect.height() * 0.1176f;
                                                                                                    Float[] fArr12 = eVar.f17412l;
                                                                                                    if (fArr12 != null && fArr12.length >= 3) {
                                                                                                        if (fArr12[0] != null) {
                                                                                                            fHeight6 = (fArr12[0].floatValue() * rect.height()) / 2.0f;
                                                                                                        }
                                                                                                        if (fArr12[1] != null) {
                                                                                                            fHeight7 = rect.height() * fArr12[1].floatValue();
                                                                                                        }
                                                                                                        if (fArr12[2] != null) {
                                                                                                            fHeight8 = fArr12[2].floatValue() * rect.height();
                                                                                                        }
                                                                                                    }
                                                                                                    float f32 = fHeight6;
                                                                                                    float f33 = fHeight7;
                                                                                                    float f34 = fHeight8;
                                                                                                    path2.addRect((rect.width() / 8.0f) + rect.left, rect.exactCenterY() - f32, rect.right - (rect.width() / 8.0f), rect.exactCenterY() + f32, Path.Direction.CW);
                                                                                                    path2.moveTo(rect.exactCenterX() + f34, ((rect.exactCenterY() - f32) - f33) - f34);
                                                                                                    path2.addCircle(rect.exactCenterX(), ((rect.exactCenterY() - f32) - f33) - f34, f34, Path.Direction.CW);
                                                                                                    path2.moveTo(rect.exactCenterX(), rect.exactCenterY() + f32 + f33 + f34);
                                                                                                    path2.addCircle(rect.exactCenterX(), rect.exactCenterY() + f32 + f33 + f34, f34, Path.Direction.CW);
                                                                                                    pathB = path2;
                                                                                                    break;
                                                                                                case 231:
                                                                                                    float fHeight9 = rect.height() * 0.2352f;
                                                                                                    float fHeight10 = (rect.height() * 0.1176f) / 2.0f;
                                                                                                    Float[] fArr13 = eVar.f17412l;
                                                                                                    if (fArr13 != null && fArr13.length >= 2) {
                                                                                                        if (fArr13[0] != null) {
                                                                                                            fHeight9 = rect.height() * fArr13[0].floatValue();
                                                                                                        }
                                                                                                        if (fArr13[1] != null) {
                                                                                                            fHeight10 = (fArr13[1].floatValue() * rect.height()) / 2.0f;
                                                                                                        }
                                                                                                    }
                                                                                                    float f35 = fHeight9;
                                                                                                    float f36 = fHeight10;
                                                                                                    path2.reset();
                                                                                                    path2.addRect((rect.width() / 8.0f) + rect.left, (rect.exactCenterY() - f36) - f35, rect.right - (rect.width() / 8.0f), rect.exactCenterY() - f36, Path.Direction.CW);
                                                                                                    path2.moveTo((rect.width() / 8.0f) + rect.left, rect.exactCenterY() + f36);
                                                                                                    path2.addRect((rect.width() / 8.0f) + rect.left, rect.exactCenterY() + f36, rect.right - (rect.width() / 8.0f), rect.exactCenterY() + f36 + f35, Path.Direction.CW);
                                                                                                    pathB = path2;
                                                                                                    break;
                                                                                                case 232:
                                                                                                    float fHeight11 = rect.height() * 0.2352f;
                                                                                                    float fHeight12 = (rect.height() * 0.1176f) / 2.0f;
                                                                                                    Float[] fArr14 = eVar.f17412l;
                                                                                                    if (fArr14 == null || fArr14.length < 3) {
                                                                                                        fFloatValue5 = 110.0f;
                                                                                                    } else {
                                                                                                        if (fArr14[0] != null) {
                                                                                                            fHeight11 = rect.height() * fArr14[0].floatValue();
                                                                                                        }
                                                                                                        Float f37 = fArr14[1];
                                                                                                        fFloatValue5 = f37 != null ? (f37.floatValue() * 10.0f) / 6.0f : 110.0f;
                                                                                                        if (fArr14[2] != null) {
                                                                                                            fHeight12 = (fArr14[2].floatValue() * rect.height()) / 2.0f;
                                                                                                        }
                                                                                                    }
                                                                                                    float f38 = -((float) Math.tan(Math.toRadians(fFloatValue5)));
                                                                                                    float f39 = f38 * f38;
                                                                                                    float fSqrt3 = (((float) Math.sqrt(f39 + 1.0f)) * fHeight11) / 2.0f;
                                                                                                    float fHeight13 = (rect.height() / 2.0f) - ((fSqrt3 - (rect.height() / 2.0f)) / f39);
                                                                                                    float fExactCenterX = rect.exactCenterX();
                                                                                                    float fExactCenterY2 = rect.exactCenterY();
                                                                                                    float fHeight14 = ((rect.height() / 2.0f) - fSqrt3) / f38;
                                                                                                    float fHeight15 = rect.height() / 2.0f;
                                                                                                    float f40 = (fHeight13 + fSqrt3) / ((1.0f / f38) + f38);
                                                                                                    float f41 = (f38 * f40) - fSqrt3;
                                                                                                    float f42 = fHeight12 + fHeight11;
                                                                                                    float f43 = (f42 - fSqrt3) / f38;
                                                                                                    float f44 = (f42 + fSqrt3) / f38;
                                                                                                    float f45 = (fHeight12 - fSqrt3) / f38;
                                                                                                    float f46 = (fSqrt3 + fHeight12) / f38;
                                                                                                    path2.reset();
                                                                                                    path2.moveTo((rect.width() / 8.0f) + rect.left, (rect.exactCenterY() - fHeight12) - fHeight11);
                                                                                                    if (f38 >= 0.0f) {
                                                                                                        float f47 = fExactCenterY2 - f42;
                                                                                                        path2.lineTo(fExactCenterX + f43, f47);
                                                                                                        path2.lineTo(fExactCenterX + fHeight14, fExactCenterY2 - fHeight15);
                                                                                                        path2.lineTo(fExactCenterX + f40, fExactCenterY2 - f41);
                                                                                                        path2.lineTo(fExactCenterX + f44, f47);
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), (rect.exactCenterY() - fHeight12) - fHeight11);
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), rect.exactCenterY() - fHeight12);
                                                                                                        float f48 = fExactCenterY2 - fHeight12;
                                                                                                        path2.lineTo(fExactCenterX + f46, f48);
                                                                                                        float f49 = fExactCenterY2 + fHeight12;
                                                                                                        path2.lineTo(fExactCenterX - f45, f49);
                                                                                                        f11 = f48;
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), rect.exactCenterY() + fHeight12);
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), rect.exactCenterY() + fHeight12 + fHeight11);
                                                                                                        float f50 = f42 + fExactCenterY2;
                                                                                                        path2.lineTo(fExactCenterX - f43, f50);
                                                                                                        path2.lineTo(fExactCenterX - fHeight14, fHeight15 + fExactCenterY2);
                                                                                                        path2.lineTo(fExactCenterX - f40, fExactCenterY2 + f41);
                                                                                                        path2.lineTo(fExactCenterX - f44, f50);
                                                                                                        path2.lineTo((rect.width() / 8.0f) + rect.left, rect.exactCenterY() + fHeight12 + fHeight11);
                                                                                                        path2.lineTo((rect.width() / 8.0f) + rect.left, rect.exactCenterY() + fHeight12);
                                                                                                        path2.lineTo(fExactCenterX - f46, f49);
                                                                                                        f12 = fExactCenterX + f45;
                                                                                                    } else {
                                                                                                        float f51 = fExactCenterY2 - f42;
                                                                                                        path2.lineTo(fExactCenterX + f44, f51);
                                                                                                        path2.lineTo(fExactCenterX + f40, fExactCenterY2 - f41);
                                                                                                        path2.lineTo(fExactCenterX + fHeight14, fExactCenterY2 - fHeight15);
                                                                                                        path2.lineTo(fExactCenterX + f43, f51);
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), (rect.exactCenterY() - fHeight12) - fHeight11);
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), rect.exactCenterY() - fHeight12);
                                                                                                        float f52 = fExactCenterY2 - fHeight12;
                                                                                                        path2.lineTo(fExactCenterX + f45, f52);
                                                                                                        float f53 = fExactCenterY2 + fHeight12;
                                                                                                        path2.lineTo(fExactCenterX - f46, f53);
                                                                                                        f11 = f52;
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), rect.exactCenterY() + fHeight12);
                                                                                                        path2.lineTo(rect.right - (rect.width() / 8.0f), rect.exactCenterY() + fHeight12 + fHeight11);
                                                                                                        float f54 = f42 + fExactCenterY2;
                                                                                                        path2.lineTo(fExactCenterX - f44, f54);
                                                                                                        path2.lineTo(fExactCenterX - f40, f41 + fExactCenterY2);
                                                                                                        path2.lineTo(fExactCenterX - fHeight14, fExactCenterY2 + fHeight15);
                                                                                                        path2.lineTo(fExactCenterX - f43, f54);
                                                                                                        path2.lineTo((rect.width() / 8.0f) + rect.left, rect.exactCenterY() + fHeight12 + fHeight11);
                                                                                                        path2.lineTo((rect.width() / 8.0f) + rect.left, rect.exactCenterY() + fHeight12);
                                                                                                        path2.lineTo(fExactCenterX - f45, f53);
                                                                                                        f12 = fExactCenterX + f46;
                                                                                                    }
                                                                                                    path2.lineTo(f12, f11);
                                                                                                    path2.lineTo((rect.width() / 8.0f) + rect.left, rect.exactCenterY() - fHeight12);
                                                                                                    path2.close();
                                                                                                    pathB = path2;
                                                                                                    break;
                                                                                                default:
                                                                                                    pathB = null;
                                                                                                    break;
                                                                                            }
                                                                                            break;
                                                                                        case UnknownRecord.BITMAP_00E9 /* 233 */:
                                                                                            matrix.reset();
                                                                                            matrix.postScale(f10, f10);
                                                                                            ArrayList arrayList = ((w1.c) eVar).f17407p;
                                                                                            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                                                                                b bVar = new b((b) arrayList.get(i19));
                                                                                                bVar.f4820a.transform(matrix);
                                                                                                bVar.f4820a.offset(rect.left, rect.top);
                                                                                                b(canvas, gVar, i10, eVar, bVar, rect, f10);
                                                                                            }
                                                                                            break;
                                                                                        case 235:
                                                                                        case 236:
                                                                                        case 237:
                                                                                        case 238:
                                                                                        case UnknownRecord.PHONETICPR_00EF /* 239 */:
                                                                                            pathB = c.b(eVar, rect);
                                                                                            if (pathB == null) {
                                                                                            }
                                                                                            break;
                                                                                        case 240:
                                                                                        case 241:
                                                                                        case 242:
                                                                                        case 243:
                                                                                        case 245:
                                                                                        case 246:
                                                                                            pathB = l1.a.b(eVar, rect);
                                                                                            if (pathB == null) {
                                                                                            }
                                                                                            break;
                                                                                        case 244:
                                                                                            arrayListF = m1.a.f(eVar, rect);
                                                                                            if (arrayListF != null) {
                                                                                                size2 = arrayListF.size();
                                                                                                while (i15 < size2) {
                                                                                                    b(canvas, gVar, i10, eVar, (b) arrayListF.get(i15), rect, f10);
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 247:
                                                                                        case 248:
                                                                                        case 249:
                                                                                            matrix.reset();
                                                                                            matrix.postScale(f10, f10);
                                                                                            ArrayList arrayList2 = ((p) eVar).f17407p;
                                                                                            Rect rect2 = new Rect(rect);
                                                                                            if (rect.width() == 0 || rect.height() == 0) {
                                                                                                RectF rectF2 = new RectF();
                                                                                                ((b) arrayList2.get(0)).f4820a.computeBounds(rectF2, true);
                                                                                                rect2.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                                                                            }
                                                                                            for (int i20 = 0; i20 < arrayList2.size(); i20++) {
                                                                                                b bVar2 = new b((b) arrayList2.get(i20));
                                                                                                bVar2.f4820a.transform(matrix);
                                                                                                bVar2.f4820a.offset(rect.left, rect.top);
                                                                                                b(canvas, gVar, i10, eVar, bVar2, rect2, f10);
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    case 32:
                                    case 33:
                                    case 34:
                                        if (eVar instanceof h) {
                                            arrayListB = i1.a.b((h) eVar, rect, f10);
                                            while (i14 < arrayListB.size()) {
                                                b(canvas, gVar, i10, eVar, new b((b) arrayListB.get(i14)), rect, f10);
                                            }
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                return;
            }
            objM = g1.a.a(eVar, rect);
            if (!(objM instanceof Path)) {
                list2 = (List) objM;
                while (i12 < list2.size()) {
                    b(canvas, gVar, i10, eVar, new b((b) list2.get(i12)), rect, f10);
                }
                return;
            }
            pathB = (Path) objM;
        }
        c(canvas, gVar, i10, eVar, pathB, rect, f10);
    }

    public static void b(Canvas canvas, g gVar, int i10, e eVar, b bVar, Rect rect, float f10) {
        canvas.save();
        Paint paintA = b1.c.f4683c.a();
        d(canvas, rect, eVar.f17403g, eVar.f17401e, eVar.f17402f);
        int alpha = paintA.getAlpha();
        p1.b bVar2 = bVar.f4821b;
        if (bVar2 != null) {
            paintA.setStyle(Paint.Style.FILL);
            b1.a.e(canvas, gVar, i10, bVar2, rect, f10, bVar.f4820a, paintA);
            paintA.setAlpha(alpha);
        }
        if (bVar.f4822c) {
            paintA.setStyle(Paint.Style.STROKE);
            paintA.setStrokeWidth(bVar.d.f15680a * f10);
            if (bVar.d.f15683c && !bVar.f4823e) {
                float f11 = 5.0f * f10;
                paintA.setPathEffect(new DashPathEffect(new float[]{f11, f11}, 10.0f));
            }
            b1.a.e(canvas, gVar, i10, bVar.d.f15682b, rect, f10, bVar.f4820a, paintA);
            paintA.setAlpha(alpha);
        }
        canvas.restore();
    }

    public static void c(Canvas canvas, g gVar, int i10, e eVar, Path path, Rect rect, float f10) {
        if (path == null) {
            return;
        }
        canvas.save();
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        Paint.Style style = paintA.getStyle();
        int alpha = paintA.getAlpha();
        d(canvas, rect, eVar.f17403g, eVar.f17401e, eVar.f17402f);
        p1.b bVar = eVar.f17400c;
        if (bVar != null) {
            paintA.setStyle(Paint.Style.FILL);
            b1.a.e(canvas, gVar, i10, bVar, rect, f10, path, paintA);
            paintA.setAlpha(alpha);
        }
        if (eVar.m()) {
            paintA.setStyle(Paint.Style.STROKE);
            paintA.setStrokeWidth(eVar.f17405i.f15680a * f10);
            if (eVar.f17405i.f15683c) {
                float f11 = 5.0f * f10;
                paintA.setPathEffect(new DashPathEffect(new float[]{f11, f11}, 10.0f));
            }
            b1.a.e(canvas, gVar, i10, eVar.f17405i.f15682b, rect, f10, path, paintA);
            paintA.setAlpha(alpha);
        }
        paintA.setAlpha(alpha);
        paintA.setColor(color);
        paintA.setStyle(style);
        canvas.restore();
    }

    public static void d(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        if (z11) {
            canvas.translate(rect.left, rect.bottom);
            canvas.scale(1.0f, -1.0f);
            canvas.translate(-rect.left, -rect.top);
            f10 = -f10;
        }
        if (z10) {
            canvas.translate(rect.right, rect.top);
            canvas.scale(-1.0f, 1.0f);
            canvas.translate(-rect.left, -rect.top);
            f10 = -f10;
        }
        if (f10 != 0.0f) {
            canvas.rotate(f10, rect.centerX(), rect.centerY());
        }
    }
}
