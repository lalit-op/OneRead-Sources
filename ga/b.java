package ga;

import java.util.Collections;
import java.util.List;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f11620b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<y9.a> f11621a;

    public b() {
        this.f11621a = Collections.emptyList();
    }

    public b(y9.a aVar) {
        this.f11621a = Collections.singletonList(aVar);
    }

    @Override // y9.f
    public final int a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // y9.f
    public final long b(int i10) {
        ka.a.c(i10 == 0);
        return 0L;
    }

    @Override // y9.f
    public final List<y9.a> c(long j10) {
        return j10 >= 0 ? this.f11621a : Collections.emptyList();
    }

    @Override // y9.f
    public final int d() {
        return 1;
    }
}
