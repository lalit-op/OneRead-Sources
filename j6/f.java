package j6;

import c6.k;
import e6.o;

/* JADX INFO: loaded from: classes.dex */
public final class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.b f12868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.b f12869c;
    public final i6.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12870e;

    public f(String str, i6.b bVar, i6.b bVar2, i6.i iVar, boolean z10) {
        this.f12867a = str;
        this.f12868b = bVar;
        this.f12869c = bVar2;
        this.d = iVar;
        this.f12870e = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new o(kVar, aVar, this);
    }
}
