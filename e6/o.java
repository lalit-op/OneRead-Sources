package e6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class o implements d, l, i, f6.a.InterfaceC0111a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f10677a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f10678b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6.k f10679c;
    public final com.airbnb.lottie.model.layer.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f6.c f10682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f6.c f10683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f6.o f10684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f10685j;

    public o(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.f fVar) {
        this.f10679c = kVar;
        this.d = aVar;
        this.f10680e = fVar.f12867a;
        this.f10681f = fVar.f12870e;
        f6.a<Float, Float> aVarE = fVar.f12868b.e();
        this.f10682g = (f6.c) aVarE;
        aVar.d(aVarE);
        aVarE.a(this);
        f6.a<Float, Float> aVarE2 = fVar.f12869c.e();
        this.f10683h = (f6.c) aVarE2;
        aVar.d(aVarE2);
        aVarE2.a(this);
        i6.i iVar = fVar.d;
        iVar.getClass();
        f6.o oVar = new f6.o(iVar);
        this.f10684i = oVar;
        oVar.a(aVar);
        oVar.b(this);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10679c.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        this.f10685j.b(list, list2);
    }

    @Override // e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f10685j.c(rectF, matrix, z10);
    }

    @Override // e6.i
    public final void d(ListIterator<b> listIterator) {
        if (this.f10685j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f10685j = new c(this.f10679c, this.d, "Repeater", this.f10681f, arrayList, null);
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        m6.f.d(dVar, i10, arrayList, dVar2, this);
    }

    @Override // e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f10682g.f().floatValue();
        float fFloatValue2 = this.f10683h.f().floatValue();
        f6.o oVar = this.f10684i;
        float fFloatValue3 = oVar.f11096m.f().floatValue() / 100.0f;
        float fFloatValue4 = oVar.f11097n.f().floatValue() / 100.0f;
        int i11 = (int) fFloatValue;
        while (true) {
            i11--;
            if (i11 < 0) {
                return;
            }
            Matrix matrix2 = this.f10677a;
            matrix2.set(matrix);
            float f10 = i11;
            matrix2.preConcat(oVar.e(f10 + fFloatValue2));
            PointF pointF = m6.f.f14382a;
            this.f10685j.f(canvas, matrix2, (int) ((((fFloatValue4 - fFloatValue3) * (f10 / fFloatValue)) + fFloatValue3) * i10));
        }
    }

    @Override // h6.e
    public final void g(n6.c cVar, Object obj) {
        f6.c cVar2;
        if (this.f10684i.c(cVar, obj)) {
            return;
        }
        if (obj == c6.p.f4993q) {
            cVar2 = this.f10682g;
        } else if (obj != c6.p.f4994r) {
            return;
        } else {
            cVar2 = this.f10683h;
        }
        cVar2.j(cVar);
    }

    @Override // e6.b
    public final String getName() {
        return this.f10680e;
    }

    @Override // e6.l
    public final Path getPath() {
        Path path = this.f10685j.getPath();
        Path path2 = this.f10678b;
        path2.reset();
        float fFloatValue = this.f10682g.f().floatValue();
        float fFloatValue2 = this.f10683h.f().floatValue();
        int i10 = (int) fFloatValue;
        while (true) {
            i10--;
            if (i10 < 0) {
                return path2;
            }
            Matrix matrix = this.f10677a;
            matrix.set(this.f10684i.e(i10 + fFloatValue2));
            path2.addPath(path, matrix);
        }
    }
}
