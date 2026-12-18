package c7;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a7.b f5014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a7.b f5015c;

    public c(a7.b bVar, a7.b bVar2) {
        this.f5014b = bVar;
        this.f5015c = bVar2;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        this.f5014b.b(messageDigest);
        this.f5015c.b(messageDigest);
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f5014b.equals(cVar.f5014b) && this.f5015c.equals(cVar.f5015c);
    }

    @Override // a7.b
    public final int hashCode() {
        return this.f5015c.hashCode() + (this.f5014b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f5014b + ", signature=" + this.f5015c + '}';
    }
}
