package j6;

import c6.k;
import e6.p;

/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.a f12884c;
    public final boolean d;

    public j(String str, int i10, i6.a aVar, boolean z10) {
        this.f12882a = str;
        this.f12883b = i10;
        this.f12884c = aVar;
        this.d = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new p(kVar, aVar, this);
    }

    public final String toString() {
        return "ShapePath{name=" + this.f12882a + ", index=" + this.f12883b + '}';
    }
}
