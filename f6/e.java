package f6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f<Integer> {
    public e(List<n6.a<Integer>> list) {
        super(list);
    }

    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        return Integer.valueOf(k(aVar, f10));
    }

    public final int k(n6.a<Integer> aVar, float f10) {
        if (aVar.f14781b == null || aVar.f14782c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        n6.c cVar = this.f11059e;
        Integer num = aVar.f14781b;
        if (cVar != null) {
            aVar.f14784f.floatValue();
            Integer num2 = aVar.f14782c;
            e();
            Integer num3 = (Integer) cVar.d(num, num2);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        if (aVar.f14787i == 784923401) {
            aVar.f14787i = num.intValue();
        }
        int i10 = aVar.f14787i;
        if (aVar.f14788j == 784923401) {
            aVar.f14788j = aVar.f14782c.intValue();
        }
        int i11 = aVar.f14788j;
        PointF pointF = m6.f.f14382a;
        return (int) ((f10 * (i11 - i10)) + i10);
    }
}
