package p;

import alldocumentreader.office.viewer.filereader.R;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i extends t7.a<Drawable> {
    public final /* synthetic */ View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f15132e;

    public i(View view, String str) {
        this.d = view;
        this.f15132e = str;
    }

    @Override // t7.c
    public final void e(Object obj) {
        Drawable drawable = (Drawable) obj;
        View view = this.d;
        if (((String) view.getTag(R.id.action_container)).equals(this.f15132e)) {
            view.setBackground(drawable);
        }
    }

    @Override // t7.c
    public final void h() {
    }
}
