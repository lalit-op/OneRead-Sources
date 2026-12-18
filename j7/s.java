package j7;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class s implements a7.f<Bitmap, Bitmap> {

    public static final class a implements c7.l<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f12919a;

        public a(Bitmap bitmap) {
            this.f12919a = bitmap;
        }

        @Override // c7.l
        public final void b() {
        }

        @Override // c7.l
        public final Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // c7.l
        public final Bitmap get() {
            return this.f12919a;
        }

        @Override // c7.l
        public final int getSize() {
            return w7.j.c(this.f12919a);
        }
    }

    @Override // a7.f
    public final /* bridge */ /* synthetic */ boolean a(Bitmap bitmap, a7.e eVar) {
        return true;
    }

    @Override // a7.f
    public final c7.l<Bitmap> b(Bitmap bitmap, int i10, int i11, a7.e eVar) {
        return new a(bitmap);
    }
}
