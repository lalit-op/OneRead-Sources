package vc;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n[] f17253a = new n[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f17254b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f17255c = new Matrix[4];
    public final PointF d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f17256e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f17257f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f17258g = new n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f17259h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f17260i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f17261j = true;

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f17253a[i10] = new n();
            this.f17254b[i10] = new Matrix();
            this.f17255c[i10] = new Matrix();
        }
    }

    public final void a(k kVar, float f10, RectF rectF, g.a aVar, Path path) {
        int i10;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        n[] nVarArr;
        float fCenterX;
        float f11;
        e eVar;
        Path path2;
        c cVar;
        fd.b bVar;
        float f12;
        float f13;
        float f14;
        l lVar = this;
        k kVar2 = kVar;
        RectF rectF2 = rectF;
        aVar = aVar;
        Path path3 = path;
        path.rewind();
        Path path4 = lVar.f17256e;
        path4.rewind();
        Path path5 = lVar.f17257f;
        path5.rewind();
        path5.addRect(rectF2, Path.Direction.CW);
        int i11 = 0;
        while (true) {
            i10 = 4;
            matrixArr = lVar.f17255c;
            fArr = lVar.f17259h;
            matrixArr2 = lVar.f17254b;
            nVarArr = lVar.f17253a;
            if (i11 >= 4) {
                break;
            }
            if (i11 == 1) {
                cVar = kVar2.f17236g;
            } else if (i11 != 2) {
                cVar = i11 != 3 ? kVar2.f17235f : kVar2.f17234e;
            } else {
                cVar = kVar2.f17237h;
            }
            if (i11 == 1) {
                bVar = kVar2.f17233c;
            } else if (i11 != 2) {
                bVar = i11 != 3 ? kVar2.f17232b : kVar2.f17231a;
            } else {
                bVar = kVar2.d;
            }
            n nVar = nVarArr[i11];
            bVar.getClass();
            bVar.z(f10, cVar.a(rectF2), nVar);
            int i12 = i11 + 1;
            float f15 = i12 * 90;
            matrixArr2[i11].reset();
            PointF pointF = lVar.d;
            if (i11 != 1) {
                if (i11 != 2) {
                    f13 = i11 != 3 ? rectF2.right : rectF2.left;
                    f14 = rectF2.top;
                } else {
                    f12 = rectF2.left;
                }
                pointF.set(f13, f14);
                matrixArr2[i11].setTranslate(pointF.x, pointF.y);
                matrixArr2[i11].preRotate(f15);
                n nVar2 = nVarArr[i11];
                fArr[0] = nVar2.f17266c;
                fArr[1] = nVar2.d;
                matrixArr2[i11].mapPoints(fArr);
                matrixArr[i11].reset();
                matrixArr[i11].setTranslate(fArr[0], fArr[1]);
                matrixArr[i11].preRotate(f15);
                rectF2 = rectF;
                i11 = i12;
            } else {
                f12 = rectF2.right;
            }
            f13 = f12;
            f14 = rectF2.bottom;
            pointF.set(f13, f14);
            matrixArr2[i11].setTranslate(pointF.x, pointF.y);
            matrixArr2[i11].preRotate(f15);
            n nVar3 = nVarArr[i11];
            fArr[0] = nVar3.f17266c;
            fArr[1] = nVar3.d;
            matrixArr2[i11].mapPoints(fArr);
            matrixArr[i11].reset();
            matrixArr[i11].setTranslate(fArr[0], fArr[1]);
            matrixArr[i11].preRotate(f15);
            rectF2 = rectF;
            i11 = i12;
        }
        char c4 = 1;
        char c10 = 0;
        int i13 = 0;
        while (i13 < i10) {
            n nVar4 = nVarArr[i13];
            fArr[c10] = nVar4.f17264a;
            fArr[c4] = nVar4.f17265b;
            matrixArr2[i13].mapPoints(fArr);
            if (i13 == 0) {
                path3.moveTo(fArr[c10], fArr[c4]);
            } else {
                path3.lineTo(fArr[c10], fArr[c4]);
            }
            nVarArr[i13].c(matrixArr2[i13], path3);
            if (aVar != null) {
                n nVar5 = nVarArr[i13];
                Matrix matrix = matrixArr2[i13];
                g gVar = g.this;
                BitSet bitSet = gVar.d;
                nVar5.getClass();
                bitSet.set(i13, false);
                nVar5.b(nVar5.f17268f);
                gVar.f17188b[i13] = new m(new ArrayList(nVar5.f17270h), matrix);
            }
            int i14 = i13 + 1;
            int i15 = i14 % 4;
            n nVar6 = nVarArr[i13];
            fArr[0] = nVar6.f17266c;
            fArr[1] = nVar6.d;
            matrixArr2[i13].mapPoints(fArr);
            n nVar7 = nVarArr[i15];
            float f16 = nVar7.f17264a;
            float[] fArr2 = lVar.f17260i;
            fArr2[0] = f16;
            fArr2[1] = nVar7.f17265b;
            matrixArr2[i15].mapPoints(fArr2);
            Path path6 = path4;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            n nVar8 = nVarArr[i13];
            fArr[0] = nVar8.f17266c;
            fArr[1] = nVar8.d;
            matrixArr2[i13].mapPoints(fArr);
            if (i13 == 1 || i13 == 3) {
                fCenterX = rectF.centerX();
                f11 = fArr[0];
            } else {
                fCenterX = rectF.centerY();
                f11 = fArr[1];
            }
            float fAbs = Math.abs(fCenterX - f11);
            n nVar9 = lVar.f17258g;
            nVar9.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i13 == 1) {
                eVar = kVar2.f17240k;
            } else if (i13 != 2) {
                eVar = i13 != 3 ? kVar2.f17239j : kVar2.f17238i;
            } else {
                eVar = kVar2.f17241l;
            }
            eVar.b(fMax, fAbs, f10, nVar9);
            Path path7 = new Path();
            nVar9.c(matrixArr[i13], path7);
            if (lVar.f17261j && (eVar.a() || lVar.b(path7, i13) || lVar.b(path7, i15))) {
                path7.op(path7, path5, Path.Op.DIFFERENCE);
                fArr[0] = nVar9.f17264a;
                fArr[1] = nVar9.f17265b;
                matrixArr[i13].mapPoints(fArr);
                path2 = path6;
                path2.moveTo(fArr[0], fArr[1]);
                nVar9.c(matrixArr[i13], path2);
                path3 = path;
            } else {
                path2 = path6;
                path3 = path;
                nVar9.c(matrixArr[i13], path3);
            }
            if (aVar != 0) {
                Matrix matrix2 = matrixArr[i13];
                g gVar2 = g.this;
                gVar2.d.set(i13 + 4, false);
                nVar9.b(nVar9.f17268f);
                gVar2.f17189c[i13] = new m(new ArrayList(nVar9.f17270h), matrix2);
            }
            lVar = this;
            kVar2 = kVar;
            path4 = path2;
            i13 = i14;
            c4 = 1;
            i10 = 4;
            c10 = 0;
        }
        Path path8 = path4;
        path.close();
        path8.close();
        if (path8.isEmpty()) {
            return;
        }
        path3.op(path8, Path.Op.UNION);
    }

    public final boolean b(Path path, int i10) {
        Path path2 = new Path();
        this.f17253a[i10].c(this.f17254b[i10], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
