package i1;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import c1.b;
import java.util.ArrayList;
import r1.c;
import w1.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f12263a = new ArrayList();

    public static ArrayList a(h hVar, Rect rect, float f10) {
        float fWidth = rect.width() * 0.5f;
        float fHeight = rect.height() * 0.5f;
        Float[] fArr = hVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = rect.width() * fArr[0].floatValue();
            }
            if (fArr[1] != null) {
                fHeight = rect.height() * fArr[1].floatValue();
            }
        }
        float f11 = rect.left + fWidth;
        float f12 = rect.top;
        float f13 = (fHeight / 2.0f) + f12;
        float f14 = (rect.right + f11) / 2.0f;
        float f15 = f12 + fHeight;
        b bVar = new b();
        Path path = new Path();
        path.reset();
        path.moveTo(rect.left, rect.top);
        path.quadTo(f11, rect.top, f11, f13);
        path.moveTo(f11, f13);
        path.quadTo(f11, f15, f14, f15);
        path.moveTo(f14, f15);
        float f16 = rect.right;
        path.quadTo(f16, f15, f16, rect.bottom);
        p1.b bVar2 = hVar.f17400c;
        if (bVar2 == null) {
            bVar2 = hVar.f17405i.f15682b;
        }
        bVar.f4820a = path;
        bVar.a(hVar.f17405i);
        ArrayList arrayList = f12263a;
        arrayList.add(bVar);
        if (hVar.p()) {
            b bVar3 = new b();
            bVar3.f4823e = true;
            float f17 = rect.right;
            bVar3.f4820a = d1.b.g(f14, f15, f17, f15, f17, rect.bottom, hVar.f17418o, hVar.f17405i.f15680a, f10).f10149a;
            if (hVar.f17418o.f17410c != 5) {
                bVar3.f4821b = bVar2;
            } else {
                bVar3.a(hVar.f17405i);
            }
            arrayList.add(bVar3);
        }
        if (hVar.q()) {
            b bVar4 = new b();
            bVar4.f4823e = true;
            float f18 = rect.top;
            bVar4.f4820a = d1.b.g(f11, f13, f11, f18, rect.left, f18, hVar.f17417n, hVar.f17405i.f15680a, f10).f10149a;
            if (hVar.f17417n.f17410c != 5) {
                bVar4.f4821b = bVar2;
            } else {
                bVar4.a(hVar.f17405i);
            }
            arrayList.add(bVar4);
        }
        return arrayList;
    }

    public static ArrayList b(h hVar, Rect rect, float f10) {
        Rect rect2;
        c cVar;
        p1.b bVar;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        c cVar2;
        byte b14;
        byte b15;
        p1.b bVar2;
        PointF pointF;
        PointF pointF2;
        ArrayList arrayList = f12263a;
        arrayList.clear();
        int i10 = hVar.f17411k;
        if (i10 != 20) {
            switch (i10) {
                case 32:
                    break;
                case 33:
                    rect.width();
                    Float[] fArr = hVar.f17412l;
                    if (fArr != null && fArr.length >= 1 && fArr[0] != null) {
                        rect.width();
                        fArr[0].floatValue();
                    }
                    b bVar3 = new b();
                    Path path = new Path();
                    int iCeil = rect.left;
                    int i11 = rect.top;
                    int i12 = rect.right;
                    int iCeil2 = rect.bottom;
                    if (hVar.q() && ((b13 = hVar.f17417n.f17410c) == 1 || b13 == 2)) {
                        double d = iCeil;
                        int i13 = i12 - iCeil;
                        iCeil = (int) (Math.ceil(((d1.b.c(hVar.f17405i.f15680a) * f10) / Math.abs(i13)) * i13 * 0.75f) + d);
                    }
                    if (hVar.p() && ((b12 = hVar.f17418o.f17410c) == 1 || b12 == 2)) {
                        iCeil2 = (int) (Math.ceil(((d1.b.c(hVar.f17405i.f15680a) * f10) / Math.abs(iCeil2 - i11)) * (i11 - iCeil2) * 0.75f) + ((double) iCeil2));
                    }
                    float f11 = iCeil;
                    path.moveTo(f11, i11);
                    path.lineTo(rect.right, rect.top);
                    float f12 = iCeil2;
                    path.lineTo(i12, f12);
                    p1.b bVar4 = hVar.f17400c;
                    if (bVar4 == null) {
                        bVar4 = hVar.f17405i.f15682b;
                    }
                    p1.b bVar5 = bVar4;
                    bVar3.f4820a = path;
                    bVar3.a(hVar.f17405i);
                    arrayList.add(bVar3);
                    if (hVar.p()) {
                        b bVar6 = new b();
                        bVar6.f4823e = true;
                        float f13 = rect.right;
                        bVar6.f4820a = d1.b.f(f13, f12, f13, rect.bottom, hVar.f17418o, hVar.f17405i.f15680a, f10).f10149a;
                        if (hVar.f17418o.f17410c != 5) {
                            bVar6.f4821b = bVar5;
                        } else {
                            bVar6.a(hVar.f17405i);
                        }
                        arrayList.add(bVar6);
                    }
                    if (hVar.q()) {
                        b bVar7 = new b();
                        bVar7.f4823e = true;
                        float f14 = rect.top;
                        bVar7.f4820a = d1.b.f(f11, f14, rect.left, f14, hVar.f17417n, hVar.f17405i.f15680a, f10).f10149a;
                        if (hVar.f17417n.f17410c != 5) {
                            bVar7.f4821b = bVar5;
                        } else {
                            bVar7.a(hVar.f17405i);
                        }
                        arrayList.add(bVar7);
                    }
                    return arrayList;
                case 34:
                    float fWidth = rect.width() * 0.5f;
                    Float[] fArr2 = hVar.f17412l;
                    if (fArr2 != null && fArr2.length >= 1 && fArr2[0] != null) {
                        fWidth = rect.width() * fArr2[0].floatValue();
                    }
                    float f15 = fWidth;
                    b bVar8 = new b();
                    Path path2 = new Path();
                    int iCeil3 = rect.left;
                    int i14 = rect.top;
                    int iCeil4 = rect.right;
                    int i15 = rect.bottom;
                    if (hVar.q() && ((b15 = hVar.f17417n.f17410c) == 1 || b15 == 2)) {
                        double d10 = iCeil3;
                        int i16 = iCeil4 - iCeil3;
                        iCeil3 = (int) (Math.ceil(((d1.b.c(hVar.f17405i.f15680a) * f10) / Math.abs(i16)) * i16 * 0.75f) + d10);
                    }
                    if (hVar.p() && ((b14 = hVar.f17418o.f17410c) == 1 || b14 == 2)) {
                        iCeil4 = (int) (Math.ceil(((d1.b.c(hVar.f17405i.f15680a) * f10) / Math.abs(iCeil4 - iCeil3)) * (iCeil3 - iCeil4) * 0.75f) + ((double) iCeil4));
                    }
                    path2.moveTo(iCeil3, i14);
                    path2.lineTo(rect.left + f15, rect.top);
                    path2.lineTo(rect.left + f15, rect.bottom);
                    path2.lineTo(iCeil4, i15);
                    p1.b bVar9 = hVar.f17400c;
                    if (bVar9 == null && (cVar2 = hVar.f17405i) != null) {
                        bVar9 = cVar2.f15682b;
                    }
                    p1.b bVar10 = bVar9;
                    bVar8.f4820a = path2;
                    bVar8.a(hVar.f17405i);
                    arrayList.add(bVar8);
                    if (hVar.p()) {
                        b bVar11 = new b();
                        bVar11.f4823e = true;
                        float f16 = rect.left + f15;
                        float f17 = rect.bottom;
                        bVar11.f4820a = d1.b.f(f16, f17, rect.right, f17, hVar.f17418o, hVar.f17405i.f15680a, f10).f10149a;
                        if (hVar.f17418o.f17410c != 5) {
                            bVar11.f4821b = bVar10;
                        } else {
                            bVar11.a(hVar.f17405i);
                        }
                        arrayList.add(bVar11);
                    }
                    if (hVar.q()) {
                        b bVar12 = new b();
                        bVar12.f4823e = true;
                        float f18 = rect.left;
                        float f19 = rect.top;
                        bVar12.f4820a = d1.b.f(f18 + f15, f19, f18, f19, hVar.f17417n, hVar.f17405i.f15680a, f10).f10149a;
                        if (hVar.f17417n.f17410c != 5) {
                            bVar12.f4821b = bVar10;
                        } else {
                            bVar12.a(hVar.f17405i);
                        }
                        arrayList.add(bVar12);
                    }
                    return arrayList;
                default:
                    switch (i10) {
                        case 37:
                            b bVar13 = new b();
                            Path path3 = new Path();
                            path3.reset();
                            path3.moveTo(rect.left, rect.top);
                            float f20 = rect.right;
                            path3.quadTo(f20, rect.top, f20, rect.bottom);
                            p1.b bVar14 = hVar.f17400c;
                            if (bVar14 == null) {
                                bVar14 = hVar.f17405i.f15682b;
                            }
                            p1.b bVar15 = bVar14;
                            bVar13.f4820a = path3;
                            bVar13.a(hVar.f17405i);
                            arrayList.add(bVar13);
                            if (hVar.p()) {
                                b bVar16 = new b();
                                bVar16.f4823e = true;
                                float f21 = rect.left;
                                float f22 = rect.top;
                                float f23 = rect.right;
                                bVar16.f4820a = d1.b.g(f21, f22, f23, f22, f23, rect.bottom, hVar.f17418o, hVar.f17405i.f15680a, f10).f10149a;
                                if (hVar.f17418o.f17410c != 5) {
                                    bVar16.f4821b = bVar15;
                                } else {
                                    bVar16.a(hVar.f17405i);
                                }
                                arrayList.add(bVar16);
                            }
                            if (hVar.q()) {
                                b bVar17 = new b();
                                bVar17.f4823e = true;
                                float f24 = rect.right;
                                float f25 = rect.bottom;
                                float f26 = rect.top;
                                bVar17.f4820a = d1.b.g(f24, f25, f24, f26, rect.left, f26, hVar.f17417n, hVar.f17405i.f15680a, f10).f10149a;
                                if (hVar.f17417n.f17410c != 5) {
                                    bVar17.f4821b = bVar15;
                                } else {
                                    bVar17.a(hVar.f17405i);
                                }
                                arrayList.add(bVar17);
                            }
                            return arrayList;
                        case 38:
                            float fWidth2 = rect.width() * 0.5f;
                            Float[] fArr3 = hVar.f17412l;
                            if (fArr3 != null && fArr3.length >= 1 && fArr3[0] != null) {
                                fWidth2 = rect.width() * fArr3[0].floatValue();
                            }
                            float f27 = fWidth2;
                            p1.b bVar18 = hVar.f17400c;
                            if (bVar18 == null) {
                                bVar18 = hVar.f17405i.f15682b;
                            }
                            p1.b bVar19 = bVar18;
                            if (hVar.p()) {
                                b bVar20 = new b();
                                bVar20.f4823e = true;
                                float f28 = rect.left + f27;
                                float fExactCenterY = rect.exactCenterY();
                                float f29 = rect.left + f27;
                                float f30 = rect.bottom;
                                bVar2 = bVar19;
                                d1.a aVarG = d1.b.g(f28, fExactCenterY, f29, f30, rect.right, f30, hVar.f17418o, hVar.f17405i.f15680a, f10);
                                byte b16 = hVar.f17418o.f17410c;
                                PointF pointF3 = (b16 == 1 || b16 == 2) ? aVarG.f10150b : null;
                                bVar20.f4820a = aVarG.f10149a;
                                if (b16 != 5) {
                                    bVar20.f4821b = bVar2;
                                } else {
                                    bVar20.a(hVar.f17405i);
                                }
                                arrayList.add(bVar20);
                                pointF = pointF3;
                            } else {
                                bVar2 = bVar19;
                                pointF = null;
                            }
                            if (hVar.q()) {
                                b bVar21 = new b();
                                bVar21.f4823e = true;
                                float f31 = rect.left + f27;
                                float fExactCenterY2 = rect.exactCenterY();
                                float f32 = rect.left;
                                float f33 = rect.top;
                                d1.a aVarG2 = d1.b.g(f31, fExactCenterY2, f32 + f27, f33, f32, f33, hVar.f17417n, hVar.f17405i.f15680a, f10);
                                byte b17 = hVar.f17417n.f17410c;
                                PointF pointF4 = (b17 == 1 || b17 == 2) ? aVarG2.f10150b : null;
                                bVar21.f4820a = aVarG2.f10149a;
                                if (b17 != 5) {
                                    bVar21.f4821b = bVar2;
                                } else {
                                    bVar21.a(hVar.f17405i);
                                }
                                arrayList.add(bVar21);
                                pointF2 = pointF4;
                            } else {
                                pointF2 = null;
                            }
                            b bVar22 = new b();
                            Path path4 = new Path();
                            path4.reset();
                            float f34 = rect.left;
                            float f35 = rect.top;
                            if (pointF2 != null) {
                                PointF pointFH = d1.b.h(f34, f35, pointF2.x, pointF2.y, hVar.f17417n.f17410c);
                                path4.moveTo(pointFH.x, pointFH.y);
                            } else {
                                path4.moveTo(f34, f35);
                            }
                            float f36 = rect.left + f27;
                            path4.quadTo(f36, rect.top, f36, rect.exactCenterY());
                            path4.moveTo(rect.left + f27, rect.exactCenterY());
                            if (pointF != null) {
                                PointF pointFH2 = d1.b.h(rect.right, rect.bottom, pointF.x, pointF.y, hVar.f17418o.f17410c);
                                path4.quadTo(rect.left + f27, rect.bottom, pointFH2.x, pointFH2.y);
                            } else {
                                float f37 = rect.left + f27;
                                float f38 = rect.bottom;
                                path4.quadTo(f37, f38, rect.right, f38);
                            }
                            bVar22.f4820a = path4;
                            bVar22.a(hVar.f17405i);
                            arrayList.add(bVar22);
                            return arrayList;
                        case 39:
                            return a(hVar, rect, f10);
                        case 40:
                            return a(hVar, rect, f10);
                        default:
                            return null;
                    }
            }
        }
        b bVar23 = new b();
        Path path5 = new Path();
        int i17 = rect.left;
        int i18 = rect.top;
        int i19 = rect.right;
        int i20 = rect.bottom;
        double dSqrt = Math.sqrt((rect.height() * rect.height()) + (rect.width() * rect.width()));
        if (hVar.q() && ((b11 = hVar.f17417n.f17410c) == 1 || b11 == 2)) {
            int iC = d1.b.c(hVar.f17405i.f15680a);
            int i21 = i19 - i17;
            if (Math.abs(i21) >= 1) {
                i17 = (int) (((((double) (iC * f10)) / dSqrt) * ((double) i21) * 0.75d) + ((double) i17));
            }
            int i22 = i20 - i18;
            if (Math.abs(i22) >= 1) {
                i18 = (int) (((((double) (iC * f10)) / dSqrt) * ((double) i22) * 0.75d) + ((double) i18));
            }
        } else {
            bVar23 = bVar23;
        }
        if (hVar.p() && ((b10 = hVar.f17418o.f17410c) == 1 || b10 == 2)) {
            int iC2 = d1.b.c(hVar.f17405i.f15680a);
            if (Math.abs(i19 - i17) >= 1) {
                i19 = (int) (((((double) (iC2 * f10)) / dSqrt) * ((double) (i17 - i19)) * 0.75d) + ((double) i19));
            }
            if (Math.abs(i20 - i18) >= 1) {
                i20 = (int) (((((double) (iC2 * f10)) / dSqrt) * ((double) (i18 - i20)) * 0.75d) + ((double) i20));
            }
        } else {
            arrayList = arrayList;
        }
        path5.moveTo(i17, i18);
        path5.lineTo(i19, i20);
        p1.b bVar24 = hVar.f17400c;
        p1.b bVar25 = (bVar24 != null || (cVar = hVar.f17405i) == null || (bVar = cVar.f15682b) == null) ? bVar24 : bVar;
        b bVar26 = bVar23;
        bVar26.f4821b = bVar25;
        bVar26.a(hVar.f17405i);
        bVar26.f4820a = path5;
        ArrayList arrayList2 = arrayList;
        arrayList2.add(bVar26);
        if (hVar.p()) {
            b bVar27 = new b();
            bVar27.f4823e = true;
            rect2 = rect;
            bVar27.f4820a = d1.b.f(rect2.left, rect2.top, rect2.right, rect2.bottom, hVar.f17418o, hVar.f17405i.f15680a, f10).f10149a;
            if (hVar.f17418o.f17410c != 5) {
                bVar27.f4821b = bVar25;
            } else {
                bVar27.a(hVar.f17405i);
            }
            arrayList2.add(bVar27);
        } else {
            rect2 = rect;
        }
        if (hVar.q()) {
            b bVar28 = new b();
            bVar28.f4823e = true;
            bVar28.f4820a = d1.b.f(rect2.right, rect2.bottom, rect2.left, rect2.top, hVar.f17417n, hVar.f17405i.f15680a, f10).f10149a;
            if (hVar.f17417n.f17410c != 5) {
                bVar28.f4821b = bVar25;
            } else {
                bVar28.a(hVar.f17405i);
            }
            arrayList2.add(bVar28);
        }
        return arrayList2;
    }
}
