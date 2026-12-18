package f6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f<j6.c> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j6.c f11068i;

    public d(List<n6.a<j6.c>> list) {
        super(list);
        j6.c cVar = list.get(0).f14781b;
        int length = cVar != null ? cVar.f12855b.length : 0;
        this.f11068i = new j6.c(new float[length], new int[length]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f6.a
    public final Object g(n6.a aVar, float f10) {
        j6.c cVar = (j6.c) aVar.f14781b;
        j6.c cVar2 = (j6.c) aVar.f14782c;
        j6.c cVar3 = this.f11068i;
        cVar3.getClass();
        int[] iArr = cVar.f12855b;
        int length = iArr.length;
        int[] iArr2 = cVar2.f12855b;
        if (length != iArr2.length) {
            StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb2.append(iArr.length);
            sb2.append(" vs ");
            throw new IllegalArgumentException(a.j.j(sb2, iArr2.length, ")"));
        }
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f11 = cVar.f12854a[i10];
            float f12 = cVar2.f12854a[i10];
            PointF pointF = m6.f.f14382a;
            cVar3.f12854a[i10] = a.i.b(f12, f11, f10, f11);
            cVar3.f12855b[i10] = a.m.C(iArr[i10], f10, iArr2[i10]);
        }
        return cVar3;
    }
}
