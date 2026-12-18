package f6;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class h extends n6.a<PointF> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Path f11072o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n6.a<PointF> f11073p;

    public h(c6.e eVar, n6.a<PointF> aVar) {
        super(eVar, aVar.f14781b, aVar.f14782c, aVar.d, aVar.f14783e, aVar.f14784f);
        this.f11073p = aVar;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        T t = this.f14782c;
        T t10 = this.f14781b;
        boolean z10 = (t == 0 || t10 == 0 || !((PointF) t10).equals(((PointF) t).x, ((PointF) t).y)) ? false : true;
        T t11 = this.f14782c;
        if (t11 == 0 || z10) {
            return;
        }
        PointF pointF = (PointF) t10;
        PointF pointF2 = (PointF) t11;
        n6.a<PointF> aVar = this.f11073p;
        PointF pointF3 = aVar.f14791m;
        PointF pointF4 = aVar.f14792n;
        m6.g.a aVar2 = m6.g.f14383a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f10 = pointF3.x + pointF.x;
            float f11 = pointF.y + pointF3.y;
            float f12 = pointF2.x;
            float f13 = f12 + pointF4.x;
            float f14 = pointF2.y;
            path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        }
        this.f11072o = path;
    }
}
