package j6;

import android.graphics.Path;
import c6.k;

/* JADX INFO: loaded from: classes.dex */
public final class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f12875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12876c;
    public final i6.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i6.d f12877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12878f;

    public h(String str, boolean z10, Path.FillType fillType, i6.a aVar, i6.d dVar, boolean z11) {
        this.f12876c = str;
        this.f12874a = z10;
        this.f12875b = fillType;
        this.d = aVar;
        this.f12877e = dVar;
        this.f12878f = z11;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new e6.f(kVar, aVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f12874a + '}';
    }
}
