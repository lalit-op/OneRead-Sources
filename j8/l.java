package j8;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.b f12965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f12966b;

    public l(g8.b bVar, byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f12965a = bVar;
        this.f12966b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f12965a.equals(lVar.f12965a)) {
            return Arrays.equals(this.f12966b, lVar.f12966b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f12965a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12966b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f12965a + ", bytes=[...]}";
    }
}
