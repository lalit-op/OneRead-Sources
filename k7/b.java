package k7;

import a.m;
import c7.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f13349a;

    public b(byte[] bArr) {
        m.q(bArr);
        this.f13349a = bArr;
    }

    @Override // c7.l
    public final void b() {
    }

    @Override // c7.l
    public final Class<byte[]> c() {
        return byte[].class;
    }

    @Override // c7.l
    public final byte[] get() {
        return this.f13349a;
    }

    @Override // c7.l
    public final int getSize() {
        return this.f13349a.length;
    }
}
