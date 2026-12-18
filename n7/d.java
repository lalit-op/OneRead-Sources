package n7;

import android.graphics.Bitmap;
import com.bumptech.glide.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends l7.b<c> {
    public d(c cVar) {
        super(cVar);
    }

    @Override // c7.l
    public final void b() {
        c cVar = (c) this.f13793a;
        cVar.stop();
        cVar.d = true;
        f fVar = cVar.f14809a.f14818a;
        fVar.f14822c.clear();
        Bitmap bitmap = fVar.f14830l;
        if (bitmap != null) {
            fVar.f14823e.d(bitmap);
            fVar.f14830l = null;
        }
        fVar.f14824f = false;
        f.a aVar = fVar.f14827i;
        j jVar = fVar.d;
        if (aVar != null) {
            jVar.i(aVar);
            fVar.f14827i = null;
        }
        f.a aVar2 = fVar.f14829k;
        if (aVar2 != null) {
            jVar.i(aVar2);
            fVar.f14829k = null;
        }
        f.a aVar3 = fVar.f14832n;
        if (aVar3 != null) {
            jVar.i(aVar3);
            fVar.f14832n = null;
        }
        fVar.f14820a.clear();
        fVar.f14828j = true;
    }

    @Override // c7.l
    public final Class<c> c() {
        return c.class;
    }

    @Override // c7.l
    public final int getSize() {
        f fVar = ((c) this.f13793a).f14809a.f14818a;
        return fVar.f14820a.f() + fVar.f14833o;
    }

    @Override // l7.b, c7.i
    public final void initialize() {
        ((c) this.f13793a).f14809a.f14818a.f14830l.prepareToDraw();
    }
}
