package p;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g extends t7.a<Drawable> {
    public final /* synthetic */ View d;

    public g(View view) {
        this.d = view;
    }

    @Override // t7.c
    public final void e(Object obj) {
        this.d.setBackground((Drawable) obj);
    }

    @Override // t7.c
    public final void h() {
    }
}
