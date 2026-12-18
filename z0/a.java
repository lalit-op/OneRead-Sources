package z0;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f19620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f19621b;

    public a(c cVar) {
        this.f19621b = cVar;
    }

    public final void a(Bitmap bitmap) {
        c cVar = this.f19621b;
        cVar.getClass();
        if (bitmap == null) {
            return;
        }
        new b(cVar, bitmap).start();
    }

    public final Bitmap b(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return null;
        }
        Bitmap bitmap = this.f19620a;
        if (bitmap == null || bitmap.getWidth() != i10 || this.f19620a.getHeight() != i11) {
            Bitmap bitmap2 = this.f19620a;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.f19620a = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        }
        return this.f19620a;
    }
}
