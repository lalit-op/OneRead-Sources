package k8;

import j8.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterable<m> f13350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f13351b;

    public a() {
        throw null;
    }

    public a(Iterable iterable, byte[] bArr) {
        this.f13350a = iterable;
        this.f13351b = bArr;
    }

    @Override // k8.e
    public final Iterable<m> a() {
        return this.f13350a;
    }

    @Override // k8.e
    public final byte[] b() {
        return this.f13351b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f13350a.equals(eVar.a())) {
            if (Arrays.equals(this.f13351b, eVar instanceof a ? ((a) eVar).f13351b : eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f13350a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f13351b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f13350a + ", extras=" + Arrays.toString(this.f13351b) + "}";
    }
}
