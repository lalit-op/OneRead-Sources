package p;

import alldocumentreader.office.viewer.filereader.R;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Drawable f15130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p.a f15131c;
    public final /* synthetic */ String d;

    public class a extends t7.a<Drawable> {
        public a() {
        }

        @Override // t7.c
        public final void e(Object obj) {
            Drawable drawable = (Drawable) obj;
            h hVar = h.this;
            if (((String) hVar.f15129a.getTag(R.id.action_container)).equals(hVar.d)) {
                hVar.f15129a.setBackground(drawable);
            }
        }

        @Override // t7.c
        public final void h() {
        }
    }

    public h(View view, Drawable drawable, p.a aVar, String str) {
        this.f15129a = view;
        this.f15130b = drawable;
        this.f15131c = aVar;
        this.d = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f15129a;
        view2.removeOnLayoutChangeListener(this);
        ((com.bumptech.glide.i) com.bumptech.glide.b.e(view2).j(this.f15130b).k(this.f15131c)).f(view2.getMeasuredWidth(), view2.getMeasuredHeight()).s(new a());
    }
}
