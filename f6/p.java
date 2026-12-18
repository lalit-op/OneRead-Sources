package f6;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class p<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f11098i;

    public p(n6.c cVar, A a4) {
        super(Collections.emptyList());
        j(cVar);
        this.f11098i = a4;
    }

    @Override // f6.a
    public final float c() {
        return 1.0f;
    }

    @Override // f6.a
    public final A f() {
        n6.c cVar = this.f11059e;
        A a4 = this.f11098i;
        return (A) cVar.d(a4, a4);
    }

    @Override // f6.a
    public final A g(n6.a<K> aVar, float f10) {
        return f();
    }

    @Override // f6.a
    public final void h() {
        if (this.f11059e != null) {
            super.h();
        }
    }

    @Override // f6.a
    public final void i(float f10) {
        this.d = f10;
    }
}
