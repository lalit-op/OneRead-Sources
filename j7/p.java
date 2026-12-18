package j7;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class p implements a7.f<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l7.d f12913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.c f12914b;

    public p(l7.d dVar, d7.c cVar) {
        this.f12913a = dVar;
        this.f12914b = cVar;
    }

    @Override // a7.f
    public final boolean a(Uri uri, a7.e eVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // a7.f
    public final c7.l<Bitmap> b(Uri uri, int i10, int i11, a7.e eVar) {
        c7.l lVarC = this.f12913a.c(uri);
        if (lVarC == null) {
            return null;
        }
        return i.a(this.f12914b, (Drawable) ((l7.b) lVarC).get(), i10, i11);
    }
}
