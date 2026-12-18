package f6;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class m extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f11082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a<Float, Float> f11083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a<Float, Float> f11084k;

    public m(c cVar, c cVar2) {
        super(Collections.emptyList());
        this.f11082i = new PointF();
        this.f11083j = cVar;
        this.f11084k = cVar2;
        i(this.d);
    }

    @Override // f6.a
    public final PointF f() {
        return this.f11082i;
    }

    @Override // f6.a
    public final PointF g(n6.a<PointF> aVar, float f10) {
        return this.f11082i;
    }

    @Override // f6.a
    public final void i(float f10) {
        a<Float, Float> aVar = this.f11083j;
        aVar.i(f10);
        a<Float, Float> aVar2 = this.f11084k;
        aVar2.i(f10);
        this.f11082i.set(aVar.f().floatValue(), aVar2.f().floatValue());
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f11056a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((a.InterfaceC0111a) arrayList.get(i10)).a();
            i10++;
        }
    }
}
