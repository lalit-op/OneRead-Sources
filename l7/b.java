package l7;

import a.m;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c7.i;
import c7.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements l<T>, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f13793a;

    public b(T t) {
        m.q(t);
        this.f13793a = t;
    }

    @Override // c7.l
    public final Object get() {
        T t = this.f13793a;
        Drawable.ConstantState constantState = t.getConstantState();
        return constantState == null ? t : constantState.newDrawable();
    }

    @Override // c7.i
    public void initialize() {
        Bitmap bitmap;
        T t = this.f13793a;
        if (t instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof n7.c)) {
            return;
        } else {
            bitmap = ((n7.c) t).f14809a.f14818a.f14830l;
        }
        bitmap.prepareToDraw();
    }
}
