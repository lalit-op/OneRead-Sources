package e6;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n implements f6.a.InterfaceC0111a, j, l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10670c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c6.k f10671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f6.a<?, PointF> f10672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f6.j f10673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f6.c f10674h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10676j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10668a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f10669b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final aa.c f10675i = new aa.c();

    public n(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.e eVar) {
        this.f10670c = eVar.f12863a;
        this.d = eVar.f12866e;
        this.f10671e = kVar;
        f6.a<PointF, PointF> aVarE = eVar.f12864b.e();
        this.f10672f = aVarE;
        f6.a<?, ?> aVarE2 = eVar.f12865c.e();
        this.f10673g = (f6.j) aVarE2;
        f6.a<?, ?> aVarE3 = eVar.d.e();
        this.f10674h = (f6.c) aVarE3;
        aVar.d(aVarE);
        aVar.d(aVarE2);
        aVar.d(aVarE3);
        aVarE.a(this);
        aVarE2.a(this);
        aVarE3.a(this);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10676j = false;
        this.f10671e.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            b bVar = (b) arrayList.get(i10);
            if (bVar instanceof r) {
                r rVar = (r) bVar;
                if (rVar.f10698c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f10675i.f255a.add(rVar);
                    rVar.d(this);
                }
            }
            i10++;
        }
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        m6.f.d(dVar, i10, arrayList, dVar2, this);
    }

    @Override // h6.e
    public final void g(n6.c cVar, Object obj) {
        f6.a aVar;
        if (obj == c6.p.f4984h) {
            aVar = this.f10673g;
        } else if (obj == c6.p.f4986j) {
            aVar = this.f10672f;
        } else if (obj != c6.p.f4985i) {
            return;
        } else {
            aVar = this.f10674h;
        }
        aVar.j(cVar);
    }

    @Override // e6.b
    public final String getName() {
        return this.f10670c;
    }

    @Override // e6.l
    public final Path getPath() {
        boolean z10 = this.f10676j;
        Path path = this.f10668a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.f10676j = true;
            return path;
        }
        PointF pointFF = this.f10673g.f();
        float f10 = pointFF.x / 2.0f;
        float f11 = pointFF.y / 2.0f;
        f6.c cVar = this.f10674h;
        float fK = cVar == null ? 0.0f : cVar.k();
        float fMin = Math.min(f10, f11);
        if (fK > fMin) {
            fK = fMin;
        }
        PointF pointFF2 = this.f10672f.f();
        path.moveTo(pointFF2.x + f10, (pointFF2.y - f11) + fK);
        path.lineTo(pointFF2.x + f10, (pointFF2.y + f11) - fK);
        RectF rectF = this.f10669b;
        if (fK > 0.0f) {
            float f12 = pointFF2.x + f10;
            float f13 = fK * 2.0f;
            float f14 = pointFF2.y + f11;
            rectF.set(f12 - f13, f14 - f13, f12, f14);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointFF2.x - f10) + fK, pointFF2.y + f11);
        if (fK > 0.0f) {
            float f15 = pointFF2.x - f10;
            float f16 = pointFF2.y + f11;
            float f17 = fK * 2.0f;
            rectF.set(f15, f16 - f17, f17 + f15, f16);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointFF2.x - f10, (pointFF2.y - f11) + fK);
        if (fK > 0.0f) {
            float f18 = pointFF2.x - f10;
            float f19 = pointFF2.y - f11;
            float f20 = fK * 2.0f;
            rectF.set(f18, f19, f18 + f20, f20 + f19);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointFF2.x + f10) - fK, pointFF2.y - f11);
        if (fK > 0.0f) {
            float f21 = pointFF2.x + f10;
            float f22 = fK * 2.0f;
            float f23 = pointFF2.y - f11;
            rectF.set(f21 - f22, f23, f21, f22 + f23);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f10675i.h(path);
        this.f10676j = true;
        return path;
    }
}
