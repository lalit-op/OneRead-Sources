package j7;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements a7.h<Bitmap> {
    @Override // a7.h
    public final c7.l a(com.bumptech.glide.g gVar, c7.l lVar, int i10, int i11) {
        if (!w7.j.h(i10, i11)) {
            throw new IllegalArgumentException(a.i.h("Cannot apply transformation on width: ", i10, " or height: ", i11, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        d7.c cVar = com.bumptech.glide.b.b(gVar).f5342a;
        Bitmap bitmap = (Bitmap) lVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(cVar, bitmap, i10, i11);
        return bitmap.equals(bitmapC) ? lVar : d.a(bitmapC, cVar);
    }

    public abstract Bitmap c(d7.c cVar, Bitmap bitmap, int i10, int i11);
}
