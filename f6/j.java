package f6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f11078i;

    public j(List<n6.a<PointF>> list) {
        super(list);
        this.f11078i = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        T t;
        T t10 = aVar.f14781b;
        if (t10 == 0 || (t = aVar.f14782c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t10;
        PointF pointF2 = (PointF) t;
        n6.c cVar = this.f11059e;
        if (cVar != null) {
            aVar.f14784f.floatValue();
            e();
            PointF pointF3 = (PointF) cVar.d(pointF, pointF2);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.f11078i;
        float f11 = pointF.x;
        float fB = a.i.b(pointF2.x, f11, f10, f11);
        float f12 = pointF.y;
        pointF4.set(fB, ((pointF2.y - f12) * f10) + f12);
        return pointF4;
    }
}
