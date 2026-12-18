package e6;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l, f6.a.InterfaceC0111a, j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6.k f10609c;
    public final f6.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f6.a<?, PointF> f10610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j6.a f10611f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10613h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10607a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final aa.c f10612g = new aa.c();

    public e(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.a aVar2) {
        this.f10608b = aVar2.f12850a;
        this.f10609c = kVar;
        f6.a<?, ?> aVarE = aVar2.f12852c.e();
        this.d = (f6.j) aVarE;
        f6.a<PointF, PointF> aVarE2 = aVar2.f12851b.e();
        this.f10610e = aVarE2;
        this.f10611f = aVar2;
        aVar.d(aVarE);
        aVar.d(aVarE2);
        aVarE.a(this);
        aVarE2.a(this);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10613h = false;
        this.f10609c.invalidateSelf();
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
                    this.f10612g.f255a.add(rVar);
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
        if (obj == c6.p.f4983g) {
            aVar = this.d;
        } else if (obj != c6.p.f4986j) {
            return;
        } else {
            aVar = this.f10610e;
        }
        aVar.j(cVar);
    }

    @Override // e6.b
    public final String getName() {
        return this.f10608b;
    }

    @Override // e6.l
    public final Path getPath() {
        float f10;
        float f11;
        float f12;
        float f13;
        boolean z10 = this.f10613h;
        Path path = this.f10607a;
        if (z10) {
            return path;
        }
        path.reset();
        j6.a aVar = this.f10611f;
        if (aVar.f12853e) {
            this.f10613h = true;
            return path;
        }
        PointF pointFF = this.d.f();
        float f14 = pointFF.x / 2.0f;
        float f15 = pointFF.y / 2.0f;
        float f16 = f14 * 0.55228f;
        float f17 = f15 * 0.55228f;
        path.reset();
        if (aVar.d) {
            f10 = -f15;
            path.moveTo(0.0f, f10);
            float f18 = 0.0f - f16;
            float f19 = -f14;
            f11 = 0.0f - f17;
            path.cubicTo(f18, f10, f19, f11, f19, 0.0f);
            f12 = f17 + 0.0f;
            path.cubicTo(f19, f12, f18, f15, 0.0f, f15);
            f13 = f16 + 0.0f;
        } else {
            f10 = -f15;
            path.moveTo(0.0f, f10);
            float f20 = f16 + 0.0f;
            f11 = 0.0f - f17;
            path.cubicTo(f20, f10, f14, f11, f14, 0.0f);
            f12 = f17 + 0.0f;
            path.cubicTo(f14, f12, f20, f15, 0.0f, f15);
            f13 = 0.0f - f16;
            f14 = -f14;
        }
        path.cubicTo(f13, f15, f14, f12, f14, 0.0f);
        path.cubicTo(f14, f11, f13, f10, 0.0f, f10);
        PointF pointFF2 = this.f10610e.f();
        path.offset(pointFF2.x, pointFF2.y);
        path.close();
        this.f10612g.h(path);
        this.f10613h = true;
        return path;
    }
}
