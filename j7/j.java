package j7;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a7.h<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a7.h<Bitmap> f12897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12898c = true;

    public j(a7.h hVar) {
        this.f12897b = hVar;
    }

    @Override // a7.h
    public final c7.l a(com.bumptech.glide.g gVar, c7.l lVar, int i10, int i11) {
        d7.c cVar = com.bumptech.glide.b.b(gVar).f5342a;
        Drawable drawable = (Drawable) lVar.get();
        d dVarA = i.a(cVar, drawable, i10, i11);
        if (dVarA != null) {
            c7.l lVarA = this.f12897b.a(gVar, dVarA, i10, i11);
            if (!lVarA.equals(dVarA)) {
                return new n(gVar.getResources(), lVarA);
            }
            lVarA.b();
            return lVar;
        }
        if (!this.f12898c) {
            return lVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        this.f12897b.b(messageDigest);
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f12897b.equals(((j) obj).f12897b);
        }
        return false;
    }

    @Override // a7.b
    public final int hashCode() {
        return this.f12897b.hashCode();
    }
}
