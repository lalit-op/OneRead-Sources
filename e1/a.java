package e1;

import a.i;
import a.j;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import c1.b;
import java.util.ArrayList;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f10518a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f10519b = new ArrayList(2);

    public static ArrayList a(e eVar, Rect rect) {
        int iRgb;
        int iRgb2;
        int iRgb3;
        int iRgb4;
        int iRgb5;
        int iRgb6;
        int iRgb7;
        int iRgb8;
        int iRgb9;
        int iRgb10;
        int iRgb11;
        int iRgb12;
        ArrayList arrayList = f10519b;
        arrayList.clear();
        int i10 = eVar.f17411k;
        RectF rectF = f10518a;
        switch (i10) {
            case 189:
                b bVar = new b();
                Path path = new Path();
                rectF.set(rect);
                path.addRect(rectF, Path.Direction.CW);
                bVar.f4820a = path;
                bVar.f4821b = eVar.f17400c;
                arrayList.add(bVar);
                return arrayList;
            case 190:
                b bVar2 = new b();
                Path path2 = new Path();
                rectF.set(rect);
                path2.addRect(rectF, Path.Direction.CW);
                bVar2.f4820a = path2;
                bVar2.f4821b = eVar.f17400c;
                b bVarB = a.a.b(arrayList, bVar2);
                Path path3 = new Path();
                float fMin = Math.min(rect.width(), rect.height());
                float f10 = 0.28f * fMin;
                float f11 = fMin * 0.375f;
                path3.addRect(rect.centerX() - f10, rect.centerY(), rect.centerX() + f10, rect.centerY() + f11, Path.Direction.CW);
                float f12 = 0.14f * fMin;
                float f13 = 0.33f * fMin;
                path3.moveTo(rect.centerX() + f12, rect.centerY() - f13);
                float f14 = 0.24f * fMin;
                path3.lineTo(j.c(rect.centerY(), f13, path3, rect.centerX() + f14, rect) + f14, rect.centerY() - (0.135f * fMin));
                path3.lineTo(rect.centerX() + f12, rect.centerY() - (0.235f * fMin));
                path3.close();
                bVarB.f4820a = path3;
                p1.b bVar3 = new p1.b();
                bVar3.f15138c = (byte) 0;
                p1.b bVar4 = eVar.f17400c;
                if (bVar4 == null || bVar4.f15138c != 0) {
                    iRgb = -1890233003;
                } else {
                    int i11 = bVar4.d;
                    iRgb = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i11) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar3.d = iRgb;
                bVarB.f4821b = bVar3;
                b bVarB2 = a.a.b(arrayList, bVarB);
                Path path4 = new Path();
                path4.moveTo(rect.centerX() - f11, rect.centerY());
                path4.lineTo(j.c(rect.centerY(), f11, path4, rect.centerX(), rect) + f11, rect.centerY());
                path4.close();
                float f15 = 0.05f * fMin;
                path4.addRect(rect.centerX() - f15, (fMin * 0.18f) + rect.centerY(), rect.centerX() + f15, rect.centerY() + f11, Path.Direction.CW);
                bVarB2.f4820a = path4;
                p1.b bVar5 = new p1.b();
                bVar5.f15138c = (byte) 0;
                if (bVar4 == null || bVar4.f15138c != 0) {
                    iRgb2 = -1891351484;
                } else {
                    int i12 = bVar4.d;
                    iRgb2 = Color.rgb(a0.b.f(-0.5d, Color.red(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i12) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar5.d = iRgb2;
                bVarB2.f4821b = bVar5;
                arrayList.add(bVarB2);
                return arrayList;
            case 191:
                b bVar6 = new b();
                Path path5 = new Path();
                rectF.set(rect);
                path5.addRect(rectF, Path.Direction.CW);
                bVar6.f4820a = path5;
                bVar6.f4821b = eVar.f17400c;
                arrayList.add(bVar6);
                int iMin = Math.min(rect.width(), rect.height());
                b bVar7 = new b();
                Path path6 = new Path();
                float f16 = iMin;
                float f17 = 0.2f * f16;
                path6.moveTo(rect.centerX() - f17, rect.centerY() - (0.16f * f16));
                rectF.set(rect.centerX() - f17, rect.centerY() - (0.36f * f16), rect.centerX() + f17, (0.04f * f16) + rect.centerY());
                path6.arcTo(rectF, 180.0f, 240.0f);
                float f18 = 0.05f * f16;
                float f19 = 0.15f * f16;
                rectF.set(rect.centerX() + f18, (0.012f * f16) + rect.centerY(), rect.centerX() + f19, (0.112f * f16) + rect.centerY());
                path6.arcTo(rectF, 270.0f, -90.0f);
                float f20 = f16 * 0.18f;
                float f21 = 0.1f * f16;
                rectF.set(i.c(rect.centerY(), f21, path6, i.c(rect.centerY(), f20, path6, i.c(rect.centerY(), f20, path6, rect.centerX() + f18, rect) - f18, rect) - f18, rect) - f18, rect.centerY() - (0.073f * f16), rect.centerX() + f19, (0.273f * f16) + rect.centerY());
                path6.arcTo(rectF, 180.0f, 90.0f);
                rectF.set(rect.centerX() - f21, rect.centerY() - (0.26f * f16), rect.centerX() + f21, rect.centerY() - (0.06f * f16));
                path6.arcTo(rectF, 60.0f, -240.0f);
                path6.close();
                path6.addCircle(rect.centerX(), (0.28f * f16) + rect.centerY(), f16 * 0.08f, Path.Direction.CW);
                bVar7.f4820a = path6;
                p1.b bVar8 = new p1.b();
                bVar8.f15138c = (byte) 0;
                p1.b bVar9 = eVar.f17400c;
                if (bVar9 == null || bVar9.f15138c != 0) {
                    iRgb3 = -1890233003;
                } else {
                    int i13 = bVar9.d;
                    iRgb3 = Color.rgb(a0.b.f(-0.5d, Color.red(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i13) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar8.d = iRgb3;
                bVar7.f4821b = bVar8;
                arrayList.add(bVar7);
                return arrayList;
            case 192:
                b bVar10 = new b();
                Path path7 = new Path();
                rectF.set(rect);
                path7.addRect(rectF, Path.Direction.CW);
                bVar10.f4820a = path7;
                bVar10.f4821b = eVar.f17400c;
                b bVarB3 = a.a.b(arrayList, bVar10);
                Path path8 = new Path();
                float fMin2 = Math.min(rect.width(), rect.height());
                path8.addCircle(rect.centerX(), rect.centerY(), fMin2 * 0.375f, Path.Direction.CW);
                bVarB3.f4820a = path8;
                p1.b bVar11 = new p1.b();
                bVar11.f15138c = (byte) 0;
                p1.b bVar12 = eVar.f17400c;
                if (bVar12 == null || bVar12.f15138c != 0) {
                    iRgb4 = -1891351484;
                } else {
                    int i14 = bVar12.d;
                    iRgb4 = Color.rgb(a0.b.f(-0.5d, Color.red(i14) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i14) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i14) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar11.d = iRgb4;
                bVarB3.f4821b = bVar11;
                b bVarB4 = a.a.b(arrayList, bVarB3);
                Path path9 = new Path();
                float f22 = 0.06f * fMin2;
                path9.addCircle(rect.centerX(), rect.centerY() - (0.22f * fMin2), f22, Path.Direction.CW);
                float f23 = 0.12f * fMin2;
                float f24 = 0.11f * fMin2;
                path9.moveTo(rect.centerX() - f23, rect.centerY() - f24);
                float fC = j.c(rect.centerY(), f24, path9, rect.centerX() + f22, rect) + f22;
                float f25 = 0.16f * fMin2;
                float f26 = 0.2f * fMin2;
                float f27 = fMin2 * 0.08f;
                path9.lineTo(j.c(rect.centerY(), f27, path9, i.c(rect.centerY(), f25, path9, i.c(rect.centerY(), f25, path9, i.c(rect.centerY(), f26, path9, i.c(rect.centerY(), f26, path9, i.c(rect.centerY(), f25, path9, i.c(rect.centerY(), f25, path9, fC, rect) + f23, rect) + f23, rect) - f23, rect) - f23, rect) - f22, rect) - f22, rect) - f23, rect.centerY() - f27);
                path9.close();
                bVarB4.f4820a = path9;
                p1.b bVar13 = new p1.b();
                bVar13.f15138c = (byte) 0;
                if (bVar12 == null || bVar12.f15138c != 0) {
                    iRgb5 = -1882337843;
                } else {
                    int i15 = bVar12.d;
                    iRgb5 = Color.rgb(a0.b.f(0.6000000238418579d, Color.red(i15) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.6000000238418579d, Color.green(i15) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.6000000238418579d, Color.blue(i15) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar13.d = iRgb5;
                bVarB4.f4821b = bVar13;
                arrayList.add(bVarB4);
                return arrayList;
            case 193:
                b bVar14 = new b();
                Path path10 = new Path();
                rectF.set(rect);
                path10.addRect(rectF, Path.Direction.CW);
                bVar14.f4820a = path10;
                bVar14.f4821b = eVar.f17400c;
                b bVarB5 = a.a.b(arrayList, bVar14);
                Path path11 = new Path();
                int iRound = Math.round(Math.min(rect.width(), rect.height()) * 0.75f);
                float fRound = Math.round((Math.sqrt(3.0d) / 4.0d) * ((double) iRound));
                path11.moveTo(rect.centerX() + fRound, rect.centerY());
                int i16 = iRound / 2;
                path11.lineTo(rect.centerX() - fRound, rect.centerY() + i16);
                path11.lineTo(rect.centerX() - fRound, rect.centerY() - i16);
                path11.close();
                bVarB5.f4820a = path11;
                p1.b bVar15 = new p1.b();
                bVar15.f15138c = (byte) 0;
                p1.b bVar16 = eVar.f17400c;
                if (bVar16 == null || bVar16.f15138c != 0) {
                    iRgb6 = -1891351484;
                } else {
                    int i17 = bVar16.d;
                    iRgb6 = Color.rgb(a0.b.f(-0.5d, Color.red(i17) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i17) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i17) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar15.d = iRgb6;
                bVarB5.f4821b = bVar15;
                arrayList.add(bVarB5);
                return arrayList;
            case 194:
                b bVar17 = new b();
                Path path12 = new Path();
                rectF.set(rect);
                path12.addRect(rectF, Path.Direction.CW);
                bVar17.f4820a = path12;
                bVar17.f4821b = eVar.f17400c;
                b bVarB6 = a.a.b(arrayList, bVar17);
                Path path13 = new Path();
                int iRound2 = Math.round(Math.min(rect.width(), rect.height()) * 0.75f);
                float fRound2 = Math.round((Math.sqrt(3.0d) / 4.0d) * ((double) iRound2));
                path13.moveTo(rect.centerX() - fRound2, rect.centerY());
                int i18 = iRound2 / 2;
                path13.lineTo(rect.centerX() + fRound2, rect.centerY() - i18);
                path13.lineTo(rect.centerX() + fRound2, rect.centerY() + i18);
                path13.close();
                p1.b bVar18 = new p1.b();
                bVar18.f15138c = (byte) 0;
                p1.b bVar19 = eVar.f17400c;
                if (bVar19 == null || bVar19.f15138c != 0) {
                    iRgb7 = -1891351484;
                } else {
                    int i19 = bVar19.d;
                    iRgb7 = Color.rgb(a0.b.f(-0.5d, Color.red(i19) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i19) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i19) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar18.d = iRgb7;
                bVarB6.f4821b = bVar18;
                bVarB6.f4820a = path13;
                arrayList.add(bVarB6);
                return arrayList;
            case 195:
                b bVar20 = new b();
                Path path14 = new Path();
                rectF.set(rect);
                path14.addRect(rectF, Path.Direction.CW);
                bVar20.f4820a = path14;
                bVar20.f4821b = eVar.f17400c;
                b bVarB7 = a.a.b(arrayList, bVar20);
                Path path15 = new Path();
                int iMin2 = Math.min(rect.width(), rect.height());
                float f28 = iMin2;
                float f29 = f28 * 0.375f;
                path15.addRect((0.275f * f28) + rect.centerX(), rect.centerY() - f29, rect.centerX() + f29, rect.centerY() + f29, Path.Direction.CW);
                path15.moveTo(((iMin2 * 3) / 16.0f) + rect.centerX(), rect.centerY());
                path15.lineTo(i.c(rect.centerY(), f29, path15, rect.centerX() - f29, rect) - f29, rect.centerY() - f29);
                path15.close();
                bVarB7.f4820a = path15;
                p1.b bVar21 = new p1.b();
                bVar21.f15138c = (byte) 0;
                p1.b bVar22 = eVar.f17400c;
                if (bVar22 == null || bVar22.f15138c != 0) {
                    iRgb8 = -1891351484;
                } else {
                    int i20 = bVar22.d;
                    iRgb8 = Color.rgb(a0.b.f(-0.5d, Color.red(i20) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i20) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i20) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar21.d = iRgb8;
                bVarB7.f4821b = bVar21;
                arrayList.add(bVarB7);
                return arrayList;
            case 196:
                b bVar23 = new b();
                Path path16 = new Path();
                rectF.set(rect);
                path16.addRect(rectF, Path.Direction.CW);
                bVar23.f4820a = path16;
                bVar23.f4821b = eVar.f17400c;
                b bVarB8 = a.a.b(arrayList, bVar23);
                Path path17 = new Path();
                int iMin3 = Math.min(rect.width(), rect.height());
                float f30 = iMin3;
                float f31 = f30 * 0.375f;
                path17.addRect(rect.centerX() - f31, rect.centerY() - f31, rect.centerX() - (f30 * 0.275f), rect.centerY() + f31, Path.Direction.CW);
                path17.moveTo(rect.centerX() - ((iMin3 * 3) / 16.0f), rect.centerY());
                path17.lineTo(j.c(rect.centerY(), f31, path17, rect.centerX() + f31, rect) + f31, rect.centerY() + f31);
                path17.close();
                bVarB8.f4820a = path17;
                p1.b bVar24 = new p1.b();
                bVar24.f15138c = (byte) 0;
                p1.b bVar25 = eVar.f17400c;
                if (bVar25 == null || bVar25.f15138c != 0) {
                    iRgb9 = -1891351484;
                } else {
                    int i21 = bVar25.d;
                    iRgb9 = Color.rgb(a0.b.f(-0.5d, Color.red(i21) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i21) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i21) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar24.d = iRgb9;
                bVarB8.f4821b = bVar24;
                arrayList.add(bVarB8);
                return arrayList;
            case 197:
                b bVar26 = new b();
                Path path18 = new Path();
                rectF.set(rect);
                path18.addRect(rectF, Path.Direction.CW);
                bVar26.f4820a = path18;
                bVar26.f4821b = eVar.f17400c;
                arrayList.add(bVar26);
                int iMin4 = Math.min(rect.width(), rect.height());
                b bVar27 = new b();
                Path path19 = new Path();
                float f32 = iMin4;
                float f33 = 0.4f * f32;
                float f34 = f32 * 0.2f;
                path19.moveTo(rect.centerX() - f33, rect.centerY() - f34);
                float f35 = 0.1f * f32;
                rectF.set(i.c(rect.centerY(), f35, path19, j.c(rect.centerY(), f34, path19, rect.centerX() - f34, rect) - f34, rect) - f34, rect.centerY(), rect.centerX(), rect.centerY() + f34);
                path19.arcTo(rectF, 180.0f, -90.0f);
                rectF.set(i.c(rect.centerY(), f34, path19, rect.centerX(), rect) - f35, rect.centerY(), rect.centerX() + f35, rect.centerY() + f34);
                path19.arcTo(rectF, 90.0f, -90.0f);
                float f36 = f32 * 0.3f;
                rectF.set(j.c(rect.centerY(), f34, path19, j.c(rect.centerY(), f34, path19, j.c(rect.centerY(), f33, path19, j.c(rect.centerY(), f34, path19, j.c(rect.centerY(), f34, path19, rect.centerX() + f35, rect), rect) + f34, rect) + f33, rect) + f36, rect) - f36, rect.centerY() - f34, rect.centerX() + f36, rect.centerY() + f33);
                path19.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(rect.centerX() - f33, rect.centerY() - f34, rect.centerX() + f34, rect.centerY() + f33);
                path19.arcTo(rectF, 90.0f, 90.0f);
                path19.close();
                bVar27.f4820a = path19;
                p1.b bVar28 = new p1.b();
                bVar28.f15138c = (byte) 0;
                p1.b bVar29 = eVar.f17400c;
                if (bVar29 == null || bVar29.f15138c != 0) {
                    iRgb10 = -1891351484;
                } else {
                    int i22 = bVar29.d;
                    iRgb10 = Color.rgb(a0.b.f(-0.5d, Color.red(i22) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i22) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i22) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar28.d = iRgb10;
                bVar27.f4821b = bVar28;
                arrayList.add(bVar27);
                return arrayList;
            case 198:
                b bVar30 = new b();
                Path path20 = new Path();
                rectF.set(rect);
                path20.addRect(rectF, Path.Direction.CW);
                bVar30.f4820a = path20;
                bVar30.f4821b = eVar.f17400c;
                arrayList.add(bVar30);
                int iMin5 = Math.min(rect.width(), rect.height());
                b bVar31 = new b();
                Path path21 = new Path();
                float f37 = iMin5;
                float f38 = 0.28f * f37;
                float f39 = 0.38f * f37;
                path21.moveTo(rect.centerX() - f38, rect.centerY() - f39);
                float f40 = 0.1f * f37;
                float f41 = f37 * 0.18f;
                path21.lineTo(i.c(rect.centerY(), f39, path21, j.c(rect.centerY(), f41, path21, j.c(rect.centerY(), f41, path21, j.c(rect.centerY(), f39, path21, rect.centerX() + f40, rect) + f40, rect) + f38, rect) + f38, rect) - f38, rect.centerY() + f39);
                path21.close();
                bVar31.f4820a = path21;
                p1.b bVar32 = new p1.b();
                bVar32.f15138c = (byte) 0;
                p1.b bVar33 = eVar.f17400c;
                if (bVar33 == null || bVar33.f15138c != 0) {
                    iRgb11 = -1890233003;
                } else {
                    int i23 = bVar33.d;
                    iRgb11 = Color.rgb(a0.b.f(-0.30000001192092896d, Color.red(i23) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.green(i23) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.30000001192092896d, Color.blue(i23) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar32.d = iRgb11;
                bVar31.f4821b = bVar32;
                b bVarB9 = a.a.b(arrayList, bVar31);
                Path path22 = new Path();
                path22.moveTo(rect.centerX() + f40, rect.centerY() - f39);
                path22.lineTo(j.c(rect.centerY(), f41, path22, rect.centerX() + f40, rect) + f38, rect.centerY() - f41);
                path22.close();
                bVarB9.f4820a = path22;
                p1.b bVar34 = new p1.b();
                bVar34.f15138c = (byte) 0;
                if (bVar33 == null || bVar33.f15138c != 0) {
                    iRgb12 = -1891351484;
                } else {
                    int i24 = bVar33.d;
                    iRgb12 = Color.rgb(a0.b.f(-0.5d, Color.red(i24) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i24) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i24) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                }
                bVar34.d = iRgb12;
                bVarB9.f4821b = bVar34;
                arrayList.add(bVarB9);
                return arrayList;
            case 199:
                return c(eVar, rect);
            case 200:
                return b(eVar, rect);
            default:
                return null;
        }
    }

    public static ArrayList b(e eVar, Rect rect) {
        int iRgb;
        b bVar = new b();
        Path path = new Path();
        RectF rectF = f10518a;
        rectF.set(rect);
        path.addRect(rectF, Path.Direction.CW);
        bVar.f4820a = path;
        bVar.f4821b = eVar.f17400c;
        ArrayList arrayList = f10519b;
        arrayList.add(bVar);
        int iMin = Math.min(rect.width(), rect.height());
        b bVar2 = new b();
        Path path2 = new Path();
        float f10 = iMin;
        float f11 = 0.38f * f10;
        float f12 = 0.2f * f10;
        path2.moveTo(rect.centerX() - f11, rect.centerY() - f12);
        float f13 = 0.31f * f10;
        float f14 = 0.18f * f10;
        float fC = j.c(rect.centerY(), f14, path2, j.c(rect.centerY(), f14, path2, j.c(rect.centerY(), f12, path2, rect.centerX() - f13, rect) - (0.3f * f10), rect) + f14, rect);
        float f15 = 0.22f * f10;
        float f16 = 0.15f * f10;
        float f17 = 0.12f * f10;
        float f18 = 0.34f * f10;
        float f19 = 0.37f * f10;
        float fC2 = i.c(rect.centerY(), f16, path2, i.c(rect.centerY(), f16, path2, j.c(rect.centerY(), f16, path2, j.c(rect.centerY(), f16, path2, j.c(rect.centerY(), f17, path2, j.c(rect.centerY(), f17, path2, j.c(rect.centerY(), f16, path2, fC + f15, rect) + f15, rect) + f13, rect) + f18, rect) + f19, rect) + f19, rect) + f18, rect);
        float f20 = 0.29f * f10;
        float f21 = 0.16f * f10;
        float fC3 = i.c(rect.centerY(), f21, path2, i.c(rect.centerY(), f21, path2, i.c(rect.centerY(), f17, path2, i.c(rect.centerY(), f17, path2, fC2 + f20, rect) + f15, rect) + f15, rect) - f20, rect) - f20;
        float f22 = 0.06f * f10;
        float fC4 = j.c(rect.centerY(), f22, path2, j.c(rect.centerY(), f22, path2, fC3, rect) - f13, rect) - (0.32f * f10);
        float f23 = f10 * 0.04f;
        path2.lineTo(j.c(rect.centerY(), f23, path2, fC4, rect) - f11, rect.centerY() - f23);
        path2.close();
        bVar2.f4820a = path2;
        p1.b bVar3 = new p1.b();
        bVar3.f15138c = (byte) 0;
        p1.b bVar4 = eVar.f17400c;
        if (bVar4 == null || bVar4.f15138c != 0) {
            iRgb = -1891351484;
        } else {
            int i10 = bVar4.d;
            iRgb = Color.rgb(a0.b.f(-0.5d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVar3.d = iRgb;
        bVar2.f4821b = bVar3;
        arrayList.add(bVar2);
        return arrayList;
    }

    public static ArrayList c(e eVar, Rect rect) {
        int iRgb;
        b bVar = new b();
        Path path = new Path();
        RectF rectF = f10518a;
        rectF.set(rect);
        path.addRect(rectF, Path.Direction.CW);
        bVar.f4820a = path;
        bVar.f4821b = eVar.f17400c;
        ArrayList arrayList = f10519b;
        arrayList.add(bVar);
        int iMin = Math.min(rect.width(), rect.height());
        b bVar2 = new b();
        Path path2 = new Path();
        float f10 = iMin;
        float f11 = 0.38f * f10;
        float f12 = 0.14f * f10;
        path2.moveTo(rect.centerX() - f11, rect.centerY() - f12);
        float f13 = 0.1f * f10;
        path2.lineTo(i.c(rect.centerY(), f12, path2, i.c(rect.centerY(), f11, path2, j.c(rect.centerY(), f11, path2, j.c(rect.centerY(), f12, path2, rect.centerX() - f12, rect) + f13, rect) + f13, rect) - f12, rect) - f11, rect.centerY() + f12);
        path2.close();
        float fMin = Math.min(5.0f, 0.01f * f10);
        float f14 = 0.18f * f10;
        path2.moveTo(rect.centerX() + f14, rect.centerY() - f12);
        float f15 = f10 * 0.28f;
        path2.lineTo(j.c(rect.centerY(), f15, path2, rect.centerX() + f11, rect) + f11, (rect.centerY() - f15) + fMin);
        path2.lineTo(rect.centerX() + f14, (rect.centerY() - f12) + fMin);
        path2.close();
        path2.moveTo(rect.centerX() + f14, rect.centerY());
        path2.lineTo(rect.centerX() + f11, rect.centerY());
        path2.lineTo(i.c(rect.centerY(), fMin, path2, rect.centerX() + f11, rect) + f14, rect.centerY() + fMin);
        path2.close();
        path2.moveTo(rect.centerX() + f14, rect.centerY() + f12);
        path2.lineTo(i.c(rect.centerY(), f15, path2, rect.centerX() + f11, rect) + f11, rect.centerY() + f15 + fMin);
        path2.lineTo(rect.centerX() + f14, rect.centerY() + f12 + fMin);
        path2.close();
        bVar2.f4820a = path2;
        p1.b bVar3 = new p1.b();
        bVar3.f15138c = (byte) 0;
        p1.b bVar4 = eVar.f17400c;
        if (bVar4 == null || bVar4.f15138c != 0) {
            iRgb = -1890233003;
        } else {
            int i10 = bVar4.d;
            iRgb = Color.rgb(a0.b.f(-0.5d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
        }
        bVar3.d = iRgb;
        bVar2.f4821b = bVar3;
        arrayList.add(bVar2);
        return arrayList;
    }
}
