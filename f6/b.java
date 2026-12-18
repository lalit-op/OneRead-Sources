package f6;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f<Integer> {
    public b(List<n6.a<Integer>> list) {
        super(list);
    }

    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        return Integer.valueOf(k(aVar, f10));
    }

    public final int k(n6.a<Integer> aVar, float f10) {
        Integer num = aVar.f14781b;
        if (num == null || aVar.f14782c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iIntValue = num.intValue();
        int iIntValue2 = aVar.f14782c.intValue();
        n6.c cVar = this.f11059e;
        if (cVar != null) {
            aVar.f14784f.floatValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            e();
            Integer num2 = (Integer) cVar.d(numValueOf, numValueOf2);
            if (num2 != null) {
                return num2.intValue();
            }
        }
        return a.m.C(iIntValue, m6.f.b(f10, 0.0f, 1.0f), iIntValue2);
    }
}
