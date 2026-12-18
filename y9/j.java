package y9;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends w8.f implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f19091c;
    public long d;

    @Override // y9.f
    public final int a(long j10) {
        f fVar = this.f19091c;
        fVar.getClass();
        return fVar.a(j10 - this.d);
    }

    @Override // y9.f
    public final long b(int i10) {
        f fVar = this.f19091c;
        fVar.getClass();
        return fVar.b(i10) + this.d;
    }

    @Override // y9.f
    public final List<a> c(long j10) {
        f fVar = this.f19091c;
        fVar.getClass();
        return fVar.c(j10 - this.d);
    }

    @Override // y9.f
    public final int d() {
        f fVar = this.f19091c;
        fVar.getClass();
        return fVar.d();
    }

    public final void i(long j10, f fVar, long j11) {
        this.f17603b = j10;
        this.f19091c = fVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.d = j10;
    }
}
