package yd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends b0.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19452b;

    public g(String str, byte[] bArr) {
        this.f19451a = str;
        this.f19452b = bArr;
    }

    @Override // yd.b0.d.a
    public final byte[] a() {
        return this.f19452b;
    }

    @Override // yd.b0.d.a
    public final String b() {
        return this.f19451a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.d.a)) {
            return false;
        }
        b0.d.a aVar = (b0.d.a) obj;
        if (this.f19451a.equals(aVar.b())) {
            if (Arrays.equals(this.f19452b, aVar instanceof g ? ((g) aVar).f19452b : aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f19451a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19452b);
    }

    public final String toString() {
        return "File{filename=" + this.f19451a + ", contents=" + Arrays.toString(this.f19452b) + "}";
    }
}
