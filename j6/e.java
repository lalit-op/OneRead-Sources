package j6;

import android.graphics.PointF;
import c6.k;
import e6.n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.j<PointF, PointF> f12864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.e f12865c;
    public final i6.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12866e;

    public e(String str, i6.j<PointF, PointF> jVar, i6.e eVar, i6.b bVar, boolean z10) {
        this.f12863a = str;
        this.f12864b = jVar;
        this.f12865c = eVar;
        this.d = bVar;
        this.f12866e = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new n(kVar, aVar, this);
    }

    public final String toString() {
        return "RectangleShape{position=" + this.f12864b + ", size=" + this.f12865c + '}';
    }
}
