package f6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f<Float> {
    public c(List<n6.a<Float>> list) {
        super(list);
    }

    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        return Float.valueOf(l(aVar, f10));
    }

    public final float k() {
        return l(b(), d());
    }

    public final float l(n6.a<Float> aVar, float f10) {
        if (aVar.f14781b == null || aVar.f14782c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        n6.c cVar = this.f11059e;
        Float f11 = aVar.f14781b;
        if (cVar != null) {
            aVar.f14784f.floatValue();
            Float f12 = aVar.f14782c;
            e();
            Float f13 = (Float) cVar.d(f11, f12);
            if (f13 != null) {
                return f13.floatValue();
            }
        }
        if (aVar.f14785g == -3987645.8f) {
            aVar.f14785g = f11.floatValue();
        }
        float f14 = aVar.f14785g;
        if (aVar.f14786h == -3987645.8f) {
            aVar.f14786h = aVar.f14782c.floatValue();
        }
        float f15 = aVar.f14786h;
        PointF pointF = m6.f.f14382a;
        return a.i.b(f15, f14, f10, f14);
    }
}
