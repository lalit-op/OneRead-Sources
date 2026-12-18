package d7;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class d implements c {
    @Override // d7.c
    public final void a(int i10) {
    }

    @Override // d7.c
    public final void b() {
    }

    @Override // d7.c
    public final Bitmap c(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // d7.c
    public void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // d7.c
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }
}
