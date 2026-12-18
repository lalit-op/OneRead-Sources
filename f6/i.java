package f6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f11074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f11075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f11076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f11077l;

    public i(List<? extends n6.a<PointF>> list) {
        super(list);
        this.f11074i = new PointF();
        this.f11075j = new float[2];
        this.f11077l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        h hVar = (h) aVar;
        Path path = hVar.f11072o;
        if (path == null) {
            return (PointF) aVar.f14781b;
        }
        n6.c cVar = this.f11059e;
        if (cVar != null) {
            hVar.f14784f.floatValue();
            Object obj = hVar.f14782c;
            e();
            PointF pointF = (PointF) cVar.d(hVar.f14781b, obj);
            if (pointF != null) {
                return pointF;
            }
        }
        h hVar2 = this.f11076k;
        PathMeasure pathMeasure = this.f11077l;
        if (hVar2 != hVar) {
            pathMeasure.setPath(path, false);
            this.f11076k = hVar;
        }
        float length = pathMeasure.getLength() * f10;
        float[] fArr = this.f11075j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f11074i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
