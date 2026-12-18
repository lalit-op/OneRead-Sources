package a7;

import c7.l;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f168b;

    @SafeVarargs
    public c(h<T>... hVarArr) {
        if (hVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f168b = Arrays.asList(hVarArr);
    }

    @Override // a7.h
    public final l a(com.bumptech.glide.g gVar, l lVar, int i10, int i11) {
        Iterator it = this.f168b.iterator();
        l lVar2 = lVar;
        while (it.hasNext()) {
            l lVarA = ((h) it.next()).a(gVar, lVar2, i10, i11);
            if (lVar2 != null && !lVar2.equals(lVar) && !lVar2.equals(lVarA)) {
                lVar2.b();
            }
            lVar2 = lVarA;
        }
        return lVar2;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        Iterator it = this.f168b.iterator();
        while (it.hasNext()) {
            ((h) it.next()).b(messageDigest);
        }
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f168b.equals(((c) obj).f168b);
        }
        return false;
    }

    @Override // a7.b
    public final int hashCode() {
        return this.f168b.hashCode();
    }
}
