package p;

import alldocumentreader.office.viewer.filereader.R;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Drawable f15121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15122c;

    public class a extends t7.a<Drawable> {
        public a() {
        }

        @Override // t7.c
        public final void e(Object obj) {
            Drawable drawable = (Drawable) obj;
            b bVar = b.this;
            if (((String) bVar.f15120a.getTag(R.id.action_container)).equals(bVar.f15122c)) {
                bVar.f15120a.setBackground(drawable);
            }
        }

        @Override // t7.c
        public final void h() {
        }
    }

    public b(View view, Drawable drawable, String str) {
        this.f15120a = view;
        this.f15121b = drawable;
        this.f15122c = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f15120a;
        view2.removeOnLayoutChangeListener(this);
        j jVarE = com.bumptech.glide.b.e(view2);
        jVarE.getClass();
        ((com.bumptech.glide.i) new com.bumptech.glide.i(jVarE.f5363a, jVarE, Drawable.class, jVarE.f5364b).t(this.f15121b).p(new s7.d().d(c7.f.f5023a)).k(new j7.h())).f(view2.getMeasuredWidth(), view2.getMeasuredHeight()).s(new a());
    }
}
