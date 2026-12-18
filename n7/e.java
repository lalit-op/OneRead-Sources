package n7;

import a.m;
import android.graphics.Bitmap;
import c7.l;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a7.h<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a7.h<Bitmap> f14819b;

    public e(a7.h<Bitmap> hVar) {
        m.q(hVar);
        this.f14819b = hVar;
    }

    @Override // a7.h
    public final l a(com.bumptech.glide.g gVar, l lVar, int i10, int i11) {
        c cVar = (c) lVar.get();
        j7.d dVar = new j7.d(cVar.f14809a.f14818a.f14830l, com.bumptech.glide.b.b(gVar).f5342a);
        a7.h<Bitmap> hVar = this.f14819b;
        l lVarA = hVar.a(gVar, dVar, i10, i11);
        if (!dVar.equals(lVarA)) {
            dVar.b();
        }
        cVar.f14809a.f14818a.c(hVar, (Bitmap) lVarA.get());
        return lVar;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        this.f14819b.b(messageDigest);
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f14819b.equals(((e) obj).f14819b);
        }
        return false;
    }

    @Override // a7.b
    public final int hashCode() {
        return this.f14819b.hashCode();
    }
}
