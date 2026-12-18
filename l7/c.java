package l7;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b<Drawable> {
    public c(Drawable drawable) {
        super(drawable);
    }

    @Override // c7.l
    public final void b() {
    }

    @Override // c7.l
    public final Class<Drawable> c() {
        return this.f13793a.getClass();
    }

    @Override // c7.l
    public final int getSize() {
        T t = this.f13793a;
        return Math.max(1, t.getIntrinsicHeight() * t.getIntrinsicWidth() * 4);
    }
}
