package i6;

import android.graphics.PointF;
import f6.m;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f12374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f12375b;

    public g(b bVar, b bVar2) {
        this.f12374a = bVar;
        this.f12375b = bVar2;
    }

    @Override // i6.j
    public final f6.a<PointF, PointF> e() {
        return new m((f6.c) this.f12374a.e(), (f6.c) this.f12375b.e());
    }

    @Override // i6.j
    public final List<n6.a<PointF>> f() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // i6.j
    public final boolean g() {
        return this.f12374a.g() && this.f12375b.g();
    }
}
