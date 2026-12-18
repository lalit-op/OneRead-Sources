package l6;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonReader.a f13757a = JsonReader.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:127:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    public static j6.b a(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) throws JsonEncodingException, EOFException {
        String strI;
        j6.b aVar2;
        j6.b iVar;
        byte b10;
        aVar.b();
        int iG = 2;
        while (true) {
            if (!aVar.r()) {
                strI = null;
                break;
            }
            int iN = aVar.N(f13757a);
            if (iN == 0) {
                strI = aVar.I();
                break;
            }
            if (iN != 1) {
                aVar.P();
                aVar.R();
            } else {
                iG = aVar.G();
            }
        }
        if (strI == null) {
            return null;
        }
        boolean zU = false;
        int iG2 = 0;
        boolean zU2 = false;
        switch (strI) {
            case "el":
                JsonReader.a aVar3 = d.f13755a;
                boolean z10 = iG == 3;
                String strI2 = null;
                i6.j jVarB = null;
                i6.e eVarA0 = null;
                boolean zU3 = false;
                while (aVar.r()) {
                    int iN2 = aVar.N(d.f13755a);
                    if (iN2 == 0) {
                        strI2 = aVar.I();
                    } else if (iN2 == 1) {
                        jVarB = a.b(aVar, eVar);
                    } else if (iN2 == 2) {
                        eVarA0 = rb.a.a0(aVar, eVar);
                    } else if (iN2 == 3) {
                        zU3 = aVar.u();
                    } else if (iN2 != 4) {
                        aVar.P();
                        aVar.R();
                    } else {
                        z10 = aVar.G() == 3;
                    }
                }
                aVar2 = new j6.a(strI2, jVarB, eVarA0, z10, zU3);
                break;
            case "fl":
                JsonReader.a aVar4 = y.f13790a;
                int iG3 = 1;
                i6.d dVar = null;
                String strI3 = null;
                boolean zU4 = false;
                i6.a aVarX = null;
                boolean zU5 = false;
                while (aVar.r()) {
                    int iN3 = aVar.N(y.f13790a);
                    if (iN3 == 0) {
                        strI3 = aVar.I();
                    } else if (iN3 == 1) {
                        aVarX = rb.a.X(aVar, eVar);
                    } else if (iN3 == 2) {
                        dVar = rb.a.Z(aVar, eVar);
                    } else if (iN3 == 3) {
                        zU4 = aVar.u();
                    } else if (iN3 == 4) {
                        iG3 = aVar.G();
                    } else if (iN3 != 5) {
                        aVar.P();
                        aVar.R();
                    } else {
                        zU5 = aVar.u();
                    }
                }
                if (dVar == null) {
                    dVar = new i6.d(Collections.singletonList(new n6.a(100)));
                }
                aVar2 = new j6.h(strI3, zU4, iG3 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarX, dVar, zU5);
                break;
            case "gf":
                JsonReader.a aVar5 = k.f13764a;
                Path.FillType fillType = Path.FillType.WINDING;
                i6.d dVarZ = null;
                String strI4 = null;
                GradientType gradientType = null;
                i6.c cVar = null;
                i6.e eVarA1 = null;
                i6.e eVarA2 = null;
                boolean zU6 = false;
                while (aVar.r()) {
                    switch (aVar.N(k.f13764a)) {
                        case 0:
                            strI4 = aVar.I();
                            break;
                        case 1:
                            aVar.b();
                            int iG4 = -1;
                            while (aVar.r()) {
                                int iN4 = aVar.N(k.f13765b);
                                if (iN4 == 0) {
                                    iG4 = aVar.G();
                                } else if (iN4 != 1) {
                                    aVar.P();
                                    aVar.R();
                                } else {
                                    cVar = new i6.c(o.a(1.0f, eVar, new j(iG4), aVar), 0);
                                }
                            }
                            aVar.m();
                            break;
                        case 2:
                            dVarZ = rb.a.Z(aVar, eVar);
                            break;
                        case 3:
                            gradientType = aVar.G() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            eVarA1 = rb.a.a0(aVar, eVar);
                            break;
                        case 5:
                            eVarA2 = rb.a.a0(aVar, eVar);
                            break;
                        case 6:
                            fillType = aVar.G() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zU6 = aVar.u();
                            break;
                        default:
                            aVar.P();
                            aVar.R();
                            break;
                    }
                }
                aVar2 = new j6.d(strI4, gradientType, fillType, cVar, dVarZ == null ? new i6.d(Collections.singletonList(new n6.a(100))) : dVarZ, eVarA1, eVarA2, zU6);
                break;
            case "gr":
                JsonReader.a aVar6 = z.f13791a;
                ArrayList arrayList = new ArrayList();
                String strI5 = null;
                while (aVar.r()) {
                    int iN5 = aVar.N(z.f13791a);
                    if (iN5 == 0) {
                        strI5 = aVar.I();
                    } else if (iN5 == 1) {
                        zU = aVar.u();
                    } else if (iN5 != 2) {
                        aVar.R();
                    } else {
                        aVar.a();
                        while (aVar.r()) {
                            j6.b bVarA = a(aVar, eVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        aVar.h();
                    }
                }
                iVar = new j6.i(arrayList, strI5, zU);
                aVar2 = iVar;
                break;
            case "gs":
                JsonReader.a aVar7 = l.f13766a;
                ArrayList arrayList2 = new ArrayList();
                i6.d dVarZ2 = null;
                String strI6 = null;
                GradientType gradientType2 = null;
                i6.c cVar2 = null;
                i6.e eVarA3 = null;
                i6.e eVarA4 = null;
                i6.b bVarY = null;
                ShapeStroke.LineCapType lineCapType = null;
                ShapeStroke.LineJoinType lineJoinType = null;
                float fD = 0.0f;
                i6.b bVar = null;
                boolean zU7 = false;
                while (aVar.r()) {
                    switch (aVar.N(l.f13766a)) {
                        case 0:
                            strI6 = aVar.I();
                            break;
                        case 1:
                            aVar.b();
                            int iG5 = -1;
                            while (aVar.r()) {
                                int iN6 = aVar.N(l.f13767b);
                                if (iN6 == 0) {
                                    iG5 = aVar.G();
                                } else if (iN6 != 1) {
                                    aVar.P();
                                    aVar.R();
                                } else {
                                    cVar2 = new i6.c(o.a(1.0f, eVar, new j(iG5), aVar), 0);
                                }
                            }
                            aVar.m();
                            break;
                        case 2:
                            dVarZ2 = rb.a.Z(aVar, eVar);
                            break;
                        case 3:
                            gradientType2 = aVar.G() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            eVarA3 = rb.a.a0(aVar, eVar);
                            break;
                        case 5:
                            eVarA4 = rb.a.a0(aVar, eVar);
                            break;
                        case 6:
                            bVarY = rb.a.Y(aVar, eVar, true);
                            break;
                        case 7:
                            lineCapType = ShapeStroke.LineCapType.values()[aVar.G() - 1];
                            break;
                        case 8:
                            lineJoinType = ShapeStroke.LineJoinType.values()[aVar.G() - 1];
                            break;
                        case 9:
                            fD = (float) aVar.D();
                            break;
                        case 10:
                            zU7 = aVar.u();
                            break;
                        case 11:
                            aVar.a();
                            while (aVar.r()) {
                                aVar.b();
                                i6.b bVarY2 = null;
                                String strI7 = null;
                                while (aVar.r()) {
                                    int iN7 = aVar.N(l.f13768c);
                                    if (iN7 == 0) {
                                        strI7 = aVar.I();
                                    } else if (iN7 != 1) {
                                        aVar.P();
                                        aVar.R();
                                    } else {
                                        bVarY2 = rb.a.Y(aVar, eVar, true);
                                    }
                                }
                                aVar.m();
                                if (strI7.equals("o")) {
                                    bVar = bVarY2;
                                } else if (strI7.equals("d") || strI7.equals("g")) {
                                    eVar.f4914n = true;
                                    arrayList2.add(bVarY2);
                                }
                            }
                            aVar.h();
                            if (arrayList2.size() == 1) {
                                arrayList2.add(arrayList2.get(0));
                            }
                            break;
                        default:
                            aVar.P();
                            aVar.R();
                            break;
                    }
                }
                aVar2 = new com.airbnb.lottie.model.content.a(strI6, gradientType2, cVar2, dVarZ2 == null ? new i6.d(Collections.singletonList(new n6.a(100))) : dVarZ2, eVarA3, eVarA4, bVarY, lineCapType, lineJoinType, fD, arrayList2, bVar, zU7);
                break;
            case "mm":
                JsonReader.a aVar8 = r.f13782a;
                MergePaths.MergePathsMode mergePathsModeForId = null;
                String strI8 = null;
                while (aVar.r()) {
                    int iN8 = aVar.N(r.f13782a);
                    if (iN8 == 0) {
                        strI8 = aVar.I();
                    } else if (iN8 == 1) {
                        mergePathsModeForId = MergePaths.MergePathsMode.forId(aVar.G());
                    } else if (iN8 != 2) {
                        aVar.P();
                        aVar.R();
                    } else {
                        zU2 = aVar.u();
                    }
                }
                MergePaths mergePaths = new MergePaths(strI8, mergePathsModeForId, zU2);
                eVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                aVar2 = mergePaths;
                break;
            case "rc":
                JsonReader.a aVar9 = u.f13785a;
                String strI9 = null;
                i6.j jVarB2 = null;
                i6.e eVarA5 = null;
                i6.b bVarY3 = null;
                boolean zU8 = false;
                while (aVar.r()) {
                    int iN9 = aVar.N(u.f13785a);
                    if (iN9 == 0) {
                        strI9 = aVar.I();
                    } else if (iN9 == 1) {
                        jVarB2 = a.b(aVar, eVar);
                    } else if (iN9 == 2) {
                        eVarA5 = rb.a.a0(aVar, eVar);
                    } else if (iN9 == 3) {
                        bVarY3 = rb.a.Y(aVar, eVar, true);
                    } else if (iN9 != 4) {
                        aVar.R();
                    } else {
                        zU8 = aVar.u();
                    }
                }
                aVar2 = new j6.e(strI9, jVarB2, eVarA5, bVarY3, zU8);
                break;
            case "rp":
                JsonReader.a aVar10 = v.f13786a;
                String strI10 = null;
                i6.b bVarY4 = null;
                i6.b bVarY5 = null;
                i6.i iVarA = null;
                boolean zU9 = false;
                while (aVar.r()) {
                    int iN10 = aVar.N(v.f13786a);
                    if (iN10 == 0) {
                        strI10 = aVar.I();
                    } else if (iN10 == 1) {
                        bVarY4 = rb.a.Y(aVar, eVar, false);
                    } else if (iN10 == 2) {
                        bVarY5 = rb.a.Y(aVar, eVar, false);
                    } else if (iN10 == 3) {
                        iVarA = c.a(aVar, eVar);
                    } else if (iN10 != 4) {
                        aVar.R();
                    } else {
                        zU9 = aVar.u();
                    }
                }
                aVar2 = new j6.f(strI10, bVarY4, bVarY5, iVarA, zU9);
                break;
            case "sh":
                JsonReader.a aVar11 = a0.f13747a;
                i6.a aVar12 = null;
                boolean zU10 = false;
                String strI11 = null;
                while (aVar.r()) {
                    int iN11 = aVar.N(a0.f13747a);
                    if (iN11 == 0) {
                        strI11 = aVar.I();
                    } else if (iN11 == 1) {
                        iG2 = aVar.G();
                    } else if (iN11 == 2) {
                        aVar12 = new i6.a(o.a(m6.g.c(), eVar, x.f13788a, aVar), 1);
                    } else if (iN11 != 3) {
                        aVar.R();
                    } else {
                        zU10 = aVar.u();
                    }
                }
                iVar = new j6.j(strI11, iG2, aVar12, zU10);
                aVar2 = iVar;
                break;
            case "sr":
                JsonReader.a aVar13 = t.f13784a;
                String strI12 = null;
                PolystarShape.Type typeForValue = null;
                i6.b bVarY6 = null;
                i6.j jVarB3 = null;
                i6.b bVarY7 = null;
                i6.b bVarY8 = null;
                i6.b bVarY9 = null;
                i6.b bVarY10 = null;
                i6.b bVarY11 = null;
                boolean zU11 = false;
                while (aVar.r()) {
                    switch (aVar.N(t.f13784a)) {
                        case 0:
                            strI12 = aVar.I();
                            break;
                        case 1:
                            typeForValue = PolystarShape.Type.forValue(aVar.G());
                            break;
                        case 2:
                            bVarY6 = rb.a.Y(aVar, eVar, false);
                            break;
                        case 3:
                            jVarB3 = a.b(aVar, eVar);
                            break;
                        case 4:
                            bVarY7 = rb.a.Y(aVar, eVar, false);
                            break;
                        case 5:
                            bVarY9 = rb.a.Y(aVar, eVar, true);
                            break;
                        case 6:
                            bVarY11 = rb.a.Y(aVar, eVar, false);
                            break;
                        case 7:
                            bVarY8 = rb.a.Y(aVar, eVar, true);
                            break;
                        case 8:
                            bVarY10 = rb.a.Y(aVar, eVar, false);
                            break;
                        case 9:
                            zU11 = aVar.u();
                            break;
                        default:
                            aVar.P();
                            aVar.R();
                            break;
                    }
                }
                aVar2 = new PolystarShape(strI12, typeForValue, bVarY6, jVarB3, bVarY7, bVarY8, bVarY9, bVarY10, bVarY11, zU11);
                break;
            case "st":
                JsonReader.a aVar14 = b0.f13750a;
                ArrayList arrayList3 = new ArrayList();
                i6.d dVarZ3 = null;
                String strI13 = null;
                i6.b bVar2 = null;
                i6.a aVarX2 = null;
                i6.b bVarY12 = null;
                ShapeStroke.LineCapType lineCapType2 = null;
                ShapeStroke.LineJoinType lineJoinType2 = null;
                float fD2 = 0.0f;
                boolean zU12 = false;
                while (aVar.r()) {
                    switch (aVar.N(b0.f13750a)) {
                        case 0:
                            strI13 = aVar.I();
                            break;
                        case 1:
                            aVarX2 = rb.a.X(aVar, eVar);
                            break;
                        case 2:
                            bVarY12 = rb.a.Y(aVar, eVar, true);
                            break;
                        case 3:
                            dVarZ3 = rb.a.Z(aVar, eVar);
                            break;
                        case 4:
                            lineCapType2 = ShapeStroke.LineCapType.values()[aVar.G() - 1];
                            break;
                        case 5:
                            lineJoinType2 = ShapeStroke.LineJoinType.values()[aVar.G() - 1];
                            break;
                        case 6:
                            fD2 = (float) aVar.D();
                            break;
                        case 7:
                            zU12 = aVar.u();
                            break;
                        case 8:
                            aVar.a();
                            while (aVar.r()) {
                                aVar.b();
                                i6.b bVarY13 = null;
                                String strI14 = null;
                                while (aVar.r()) {
                                    int iN12 = aVar.N(b0.f13751b);
                                    if (iN12 == 0) {
                                        strI14 = aVar.I();
                                    } else if (iN12 != 1) {
                                        aVar.P();
                                        aVar.R();
                                    } else {
                                        bVarY13 = rb.a.Y(aVar, eVar, true);
                                    }
                                }
                                aVar.m();
                                strI14.getClass();
                                int iHashCode = strI14.hashCode();
                                if (iHashCode != 100) {
                                    if (iHashCode != 103) {
                                        if (iHashCode == 111 && strI14.equals("o")) {
                                            b10 = 2;
                                        } else {
                                            b10 = -1;
                                        }
                                    } else if (strI14.equals("g")) {
                                        b10 = 1;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (strI14.equals("d")) {
                                    b10 = 0;
                                } else {
                                    b10 = -1;
                                }
                                if (b10 == 0 || b10 == 1) {
                                    eVar.f4914n = true;
                                    arrayList3.add(bVarY13);
                                } else if (b10 == 2) {
                                    bVar2 = bVarY13;
                                }
                            }
                            aVar.h();
                            if (arrayList3.size() == 1) {
                                arrayList3.add(arrayList3.get(0));
                            }
                            break;
                        default:
                            aVar.R();
                            break;
                    }
                }
                aVar2 = new ShapeStroke(strI13, bVar2, arrayList3, aVarX2, dVarZ3 == null ? new i6.d(Collections.singletonList(new n6.a(100))) : dVarZ3, bVarY12, lineCapType2, lineJoinType2, fD2, zU12);
                break;
            case "tm":
                JsonReader.a aVar15 = c0.f13754a;
                String strI15 = null;
                ShapeTrimPath.Type typeForId = null;
                i6.b bVarY14 = null;
                i6.b bVarY15 = null;
                i6.b bVarY16 = null;
                boolean zU13 = false;
                while (aVar.r()) {
                    int iN13 = aVar.N(c0.f13754a);
                    if (iN13 == 0) {
                        bVarY14 = rb.a.Y(aVar, eVar, false);
                    } else if (iN13 == 1) {
                        bVarY15 = rb.a.Y(aVar, eVar, false);
                    } else if (iN13 == 2) {
                        bVarY16 = rb.a.Y(aVar, eVar, false);
                    } else if (iN13 == 3) {
                        strI15 = aVar.I();
                    } else if (iN13 == 4) {
                        typeForId = ShapeTrimPath.Type.forId(aVar.G());
                    } else if (iN13 != 5) {
                        aVar.R();
                    } else {
                        zU13 = aVar.u();
                    }
                }
                aVar2 = new ShapeTrimPath(strI15, typeForId, bVarY14, bVarY15, bVarY16, zU13);
                break;
            case "tr":
                aVar2 = c.a(aVar, eVar);
                break;
            default:
                m6.c.b("Unknown shape type ".concat(strI));
                aVar2 = null;
                break;
        }
        while (aVar.r()) {
            aVar.R();
        }
        aVar.m();
        return aVar2;
    }
}
