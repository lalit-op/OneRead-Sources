package e6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.model.content.ShapeStroke;

/* JADX INFO: loaded from: classes.dex */
public final class q extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.a f10691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f10692p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f10693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f6.a<Integer, Integer> f10694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f6.p f10695s;

    public q(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, ShapeStroke shapeStroke) {
        super(kVar, aVar, shapeStroke.f5240g.toPaintCap(), shapeStroke.f5241h.toPaintJoin(), shapeStroke.f5242i, shapeStroke.f5238e, shapeStroke.f5239f, shapeStroke.f5237c, shapeStroke.f5236b);
        this.f10691o = aVar;
        this.f10692p = shapeStroke.f5235a;
        this.f10693q = shapeStroke.f5243j;
        f6.a<Integer, Integer> aVarE = shapeStroke.d.e();
        this.f10694r = aVarE;
        aVarE.a(this);
        aVar.d(aVarE);
    }

    @Override // e6.a, e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f10693q) {
            return;
        }
        f6.b bVar = (f6.b) this.f10694r;
        int iK = bVar.k(bVar.b(), bVar.d());
        d6.a aVar = this.f10589i;
        aVar.setColor(iK);
        f6.p pVar = this.f10695s;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        super.f(canvas, matrix, i10);
    }

    @Override // e6.a, h6.e
    public final void g(n6.c cVar, Object obj) {
        super.g(cVar, obj);
        Integer num = c6.p.f4979b;
        f6.a<Integer, Integer> aVar = this.f10694r;
        if (obj == num) {
            aVar.j(cVar);
            return;
        }
        if (obj == c6.p.C) {
            f6.p pVar = this.f10695s;
            com.airbnb.lottie.model.layer.a aVar2 = this.f10691o;
            if (pVar != null) {
                aVar2.m(pVar);
            }
            if (cVar == null) {
                this.f10695s = null;
                return;
            }
            f6.p pVar2 = new f6.p(cVar, null);
            this.f10695s = pVar2;
            pVar2.a(this);
            aVar2.d(aVar);
        }
    }

    @Override // e6.b
    public final String getName() {
        return this.f10692p;
    }
}
