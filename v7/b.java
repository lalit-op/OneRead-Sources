package v7;

import a.m;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17012b;

    public b(Object obj) {
        m.q(obj);
        this.f17012b = obj;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f17012b.toString().getBytes(a7.b.f167a));
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f17012b.equals(((b) obj).f17012b);
        }
        return false;
    }

    @Override // a7.b
    public final int hashCode() {
        return this.f17012b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f17012b + '}';
    }
}
