package f6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k extends f<n6.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n6.d f11079i;

    public k(List<n6.a<n6.d>> list) {
        super(list);
        this.f11079i = new n6.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        T t;
        T t10 = aVar.f14781b;
        if (t10 == 0 || (t = aVar.f14782c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        n6.d dVar = (n6.d) t10;
        n6.d dVar2 = (n6.d) t;
        n6.c cVar = this.f11059e;
        if (cVar != null) {
            aVar.f14784f.floatValue();
            e();
            n6.d dVar3 = (n6.d) cVar.d(dVar, dVar2);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        float f11 = dVar.f14798a;
        float f12 = dVar2.f14798a;
        PointF pointF = m6.f.f14382a;
        float fB = a.i.b(f12, f11, f10, f11);
        float f13 = dVar.f14799b;
        float fB2 = a.i.b(dVar2.f14799b, f13, f10, f13);
        n6.d dVar4 = this.f11079i;
        dVar4.f14798a = fB;
        dVar4.f14799b = fB2;
        return dVar4;
    }
}
