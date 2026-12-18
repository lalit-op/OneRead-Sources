package e6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d, f6.a.InterfaceC0111a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d6.a f10615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.a f10616c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f10618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f6.a<Integer, Integer> f10619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f6.e f10620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f6.p f10621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c6.k f10622j;

    public f(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.h hVar) {
        i6.d dVar;
        Path path = new Path();
        this.f10614a = path;
        this.f10615b = new d6.a(1);
        this.f10618f = new ArrayList();
        this.f10616c = aVar;
        this.d = hVar.f12876c;
        this.f10617e = hVar.f12878f;
        this.f10622j = kVar;
        i6.a aVar2 = hVar.d;
        if (aVar2 == null || (dVar = hVar.f12877e) == null) {
            this.f10619g = null;
            this.f10620h = null;
            return;
        }
        path.setFillType(hVar.f12875b);
        f6.a<Integer, Integer> aVarE = aVar2.e();
        this.f10619g = aVarE;
        aVarE.a(this);
        aVar.d(aVarE);
        f6.a<?, ?> aVarE2 = dVar.e();
        this.f10620h = (f6.e) aVarE2;
        aVarE2.a(this);
        aVar.d(aVarE2);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10622j.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            b bVar = list2.get(i10);
            if (bVar instanceof l) {
                this.f10618f.add((l) bVar);
            }
        }
    }

    @Override // e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f10614a;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f10618f;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((l) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        m6.f.d(dVar, i10, arrayList, dVar2, this);
    }

    @Override // e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f10617e) {
            return;
        }
        f6.b bVar = (f6.b) this.f10619g;
        int iK = bVar.k(bVar.b(), bVar.d());
        d6.a aVar = this.f10615b;
        aVar.setColor(iK);
        int iA = (int) a.a.a(i10 / 255.0f, this.f10620h.f().intValue(), 100.0f, 255.0f);
        PointF pointF = m6.f.f14382a;
        int i11 = 0;
        aVar.setAlpha(Math.max(0, Math.min(FunctionEval.FunctionID.EXTERNAL_FUNC, iA)));
        f6.p pVar = this.f10621i;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        Path path = this.f10614a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f10618f;
            if (i11 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                fd.b.v();
                return;
            } else {
                path.addPath(((l) arrayList.get(i11)).getPath(), matrix);
                i11++;
            }
        }
    }

    @Override // h6.e
    public final void g(n6.c cVar, Object obj) {
        f6.a aVar;
        if (obj == c6.p.f4978a) {
            aVar = this.f10619g;
        } else {
            if (obj != c6.p.d) {
                if (obj == c6.p.C) {
                    f6.p pVar = this.f10621i;
                    com.airbnb.lottie.model.layer.a aVar2 = this.f10616c;
                    if (pVar != null) {
                        aVar2.m(pVar);
                    }
                    if (cVar == null) {
                        this.f10621i = null;
                        return;
                    }
                    f6.p pVar2 = new f6.p(cVar, null);
                    this.f10621i = pVar2;
                    pVar2.a(this);
                    aVar2.d(this.f10621i);
                    return;
                }
                return;
            }
            aVar = this.f10620h;
        }
        aVar.j(cVar);
    }

    @Override // e6.b
    public final String getName() {
        return this.d;
    }
}
