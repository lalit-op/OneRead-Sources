package e6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f6.a.InterfaceC0111a, j, d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c6.k f10585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.a f10586f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f10588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d6.a f10589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f6.c f10590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f6.e f10591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f10592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f6.c f10593m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f6.p f10594n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f10582a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f10583b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f10584c = new Path();
    public final RectF d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10587g = new ArrayList();

    /* JADX INFO: renamed from: e6.a$a, reason: collision with other inner class name */
    public static final class C0106a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f10595a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f10596b;

        public C0106a(r rVar) {
            this.f10596b = rVar;
        }
    }

    public a(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f10, i6.d dVar, i6.b bVar, List<i6.b> list, i6.b bVar2) {
        d6.a aVar2 = new d6.a(1);
        this.f10589i = aVar2;
        this.f10585e = kVar;
        this.f10586f = aVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f10);
        this.f10591k = (f6.e) dVar.e();
        this.f10590j = (f6.c) bVar.e();
        this.f10593m = (f6.c) (bVar2 == null ? null : bVar2.e());
        this.f10592l = new ArrayList(list.size());
        this.f10588h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f10592l.add(list.get(i10).e());
        }
        aVar.d(this.f10591k);
        aVar.d(this.f10590j);
        for (int i11 = 0; i11 < this.f10592l.size(); i11++) {
            aVar.d((f6.a) this.f10592l.get(i11));
        }
        f6.c cVar = this.f10593m;
        if (cVar != null) {
            aVar.d(cVar);
        }
        this.f10591k.a(this);
        this.f10590j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((f6.a) this.f10592l.get(i12)).a(this);
        }
        f6.c cVar2 = this.f10593m;
        if (cVar2 != null) {
            cVar2.a(this);
        }
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10585e.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        C0106a c0106a = null;
        r rVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            b bVar = (b) arrayList2.get(size);
            if (bVar instanceof r) {
                r rVar2 = (r) bVar;
                if (rVar2.f10698c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    rVar = rVar2;
                }
            }
        }
        if (rVar != null) {
            rVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f10587g;
            if (size2 < 0) {
                break;
            }
            b bVar2 = list2.get(size2);
            if (bVar2 instanceof r) {
                r rVar3 = (r) bVar2;
                if (rVar3.f10698c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (c0106a != null) {
                        arrayList.add(c0106a);
                    }
                    C0106a c0106a2 = new C0106a(rVar3);
                    rVar3.d(this);
                    c0106a = c0106a2;
                }
            }
            if (bVar2 instanceof l) {
                if (c0106a == null) {
                    c0106a = new C0106a(rVar);
                }
                c0106a.f10595a.add((l) bVar2);
            }
        }
        if (c0106a != null) {
            arrayList.add(c0106a);
        }
    }

    @Override // e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f10583b;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f10587g;
            if (i10 >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fK = this.f10590j.k() / 2.0f;
                rectF2.set(rectF2.left - fK, rectF2.top - fK, rectF2.right + fK, rectF2.bottom + fK);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                fd.b.v();
                return;
            }
            C0106a c0106a = (C0106a) arrayList.get(i10);
            for (int i11 = 0; i11 < c0106a.f10595a.size(); i11++) {
                path.addPath(((l) c0106a.f10595a.get(i11)).getPath(), matrix);
            }
            i10++;
        }
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        m6.f.d(dVar, i10, arrayList, dVar2, this);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01b5  */
    @Override // e6.d
    public void f(Canvas canvas, Matrix matrix, int i10) {
        float f10;
        float f11;
        float fMin;
        float[] fArr;
        a aVar = this;
        float[] fArr2 = m6.g.d.get();
        boolean z10 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            fd.b.v();
            return;
        }
        f6.e eVar = aVar.f10591k;
        float f12 = 100.0f;
        int iA = (int) a.a.a(i10 / 255.0f, eVar.k(eVar.b(), eVar.d()), 100.0f, 255.0f);
        PointF pointF = m6.f.f14382a;
        int iMax = Math.max(0, Math.min(FunctionEval.FunctionID.EXTERNAL_FUNC, iA));
        d6.a aVar2 = aVar.f10589i;
        aVar2.setAlpha(iMax);
        aVar2.setStrokeWidth(m6.g.d(matrix) * aVar.f10590j.k());
        if (aVar2.getStrokeWidth() <= 0.0f) {
            fd.b.v();
            return;
        }
        ArrayList arrayList = aVar.f10592l;
        float f13 = 1.0f;
        if (!arrayList.isEmpty()) {
            float fD = m6.g.d(matrix);
            int i11 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = aVar.f10588h;
                if (i11 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((f6.a) arrayList.get(i11)).f()).floatValue();
                fArr[i11] = fFloatValue;
                if (i11 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i11] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i11] = 0.1f;
                }
                fArr[i11] = fArr[i11] * fD;
                i11++;
            }
            f6.c cVar = aVar.f10593m;
            aVar2.setPathEffect(new DashPathEffect(fArr, cVar == null ? 0.0f : cVar.f().floatValue() * fD));
        }
        fd.b.v();
        f6.p pVar = aVar.f10594n;
        if (pVar != null) {
            aVar2.setColorFilter((ColorFilter) pVar.f());
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = aVar.f10587g;
            if (i12 >= arrayList2.size()) {
                fd.b.v();
                return;
            }
            C0106a c0106a = (C0106a) arrayList2.get(i12);
            r rVar = c0106a.f10596b;
            Path path = aVar.f10583b;
            ArrayList arrayList3 = c0106a.f10595a;
            if (rVar != null) {
                path.reset();
                int size2 = arrayList3.size();
                while (true) {
                    size2--;
                    if (size2 < 0) {
                        break;
                    } else {
                        path.addPath(((l) arrayList3.get(size2)).getPath(), matrix);
                    }
                }
                PathMeasure pathMeasure = aVar.f10582a;
                pathMeasure.setPath(path, z10);
                float length = pathMeasure.getLength();
                while (pathMeasure.nextContour()) {
                    length += pathMeasure.getLength();
                }
                r rVar2 = c0106a.f10596b;
                float fFloatValue2 = (rVar2.f10700f.f().floatValue() * length) / 360.0f;
                float fFloatValue3 = ((rVar2.d.f().floatValue() * length) / f12) + fFloatValue2;
                float fFloatValue4 = ((rVar2.f10699e.f().floatValue() * length) / f12) + fFloatValue2;
                int size3 = arrayList3.size() - 1;
                float f14 = 0.0f;
                while (size3 >= 0) {
                    Path path2 = aVar.f10584c;
                    path2.set(((l) arrayList3.get(size3)).getPath());
                    path2.transform(matrix);
                    pathMeasure.setPath(path2, z10);
                    float length2 = pathMeasure.getLength();
                    if (fFloatValue4 > length) {
                        float f15 = fFloatValue4 - length;
                        if (f15 >= f14 + length2 || f14 >= f15) {
                            f10 = f14 + length2;
                            if (f10 < fFloatValue3 && f14 <= fFloatValue4) {
                                if (f10 > fFloatValue4 || fFloatValue3 >= f14) {
                                    f11 = fFloatValue3 < f14 ? 0.0f : (fFloatValue3 - f14) / length2;
                                    fMin = fFloatValue4 > f10 ? 1.0f : (fFloatValue4 - f14) / length2;
                                }
                                canvas.drawPath(path2, aVar2);
                            }
                        } else {
                            f11 = fFloatValue3 > length ? (fFloatValue3 - length) / length2 : 0.0f;
                            fMin = Math.min(f15 / length2, f13);
                        }
                        m6.g.a(path2, f11, fMin, 0.0f);
                        canvas.drawPath(path2, aVar2);
                    } else {
                        f10 = f14 + length2;
                        if (f10 < fFloatValue3) {
                        }
                    }
                    f14 += length2;
                    size3--;
                    z10 = false;
                    aVar = this;
                    f13 = 1.0f;
                }
                fd.b.v();
            } else {
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((l) arrayList3.get(size4)).getPath(), matrix);
                }
                fd.b.v();
                canvas.drawPath(path, aVar2);
                fd.b.v();
            }
            i12++;
            z10 = false;
            f12 = 100.0f;
            aVar = this;
            f13 = 1.0f;
        }
    }

    @Override // h6.e
    public void g(n6.c cVar, Object obj) {
        f6.a aVar;
        if (obj == c6.p.d) {
            aVar = this.f10591k;
        } else {
            if (obj != c6.p.f4991o) {
                if (obj == c6.p.C) {
                    f6.p pVar = this.f10594n;
                    com.airbnb.lottie.model.layer.a aVar2 = this.f10586f;
                    if (pVar != null) {
                        aVar2.m(pVar);
                    }
                    if (cVar == null) {
                        this.f10594n = null;
                        return;
                    }
                    f6.p pVar2 = new f6.p(cVar, null);
                    this.f10594n = pVar2;
                    pVar2.a(this);
                    aVar2.d(this.f10594n);
                    return;
                }
                return;
            }
            aVar = this.f10590j;
        }
        aVar.j(cVar);
    }
}
