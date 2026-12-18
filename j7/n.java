package j7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class n implements c7.l<BitmapDrawable>, c7.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f12910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c7.l<Bitmap> f12911b;

    public n(Resources resources, c7.l<Bitmap> lVar) {
        a.m.q(resources);
        this.f12910a = resources;
        a.m.q(lVar);
        this.f12911b = lVar;
    }

    @Override // c7.l
    public final void b() {
        this.f12911b.b();
    }

    @Override // c7.l
    public final Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // c7.l
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.f12910a, this.f12911b.get());
    }

    @Override // c7.l
    public final int getSize() {
        return this.f12911b.getSize();
    }

    @Override // c7.i
    public final void initialize() {
        c7.l<Bitmap> lVar = this.f12911b;
        if (lVar instanceof c7.i) {
            ((c7.i) lVar).initialize();
        }
    }
}
