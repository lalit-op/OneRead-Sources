package j7;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c7.l<Bitmap>, c7.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f12891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.c f12892b;

    public d(Bitmap bitmap, d7.c cVar) {
        if (bitmap == null) {
            throw new NullPointerException("Bitmap must not be null");
        }
        this.f12891a = bitmap;
        if (cVar == null) {
            throw new NullPointerException("BitmapPool must not be null");
        }
        this.f12892b = cVar;
    }

    public static d a(Bitmap bitmap, d7.c cVar) {
        if (bitmap == null) {
            return null;
        }
        return new d(bitmap, cVar);
    }

    @Override // c7.l
    public final void b() {
        this.f12892b.d(this.f12891a);
    }

    @Override // c7.l
    public final Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // c7.l
    public final Bitmap get() {
        return this.f12891a;
    }

    @Override // c7.l
    public final int getSize() {
        return w7.j.c(this.f12891a);
    }

    @Override // c7.i
    public final void initialize() {
        this.f12891a.prepareToDraw();
    }
}
