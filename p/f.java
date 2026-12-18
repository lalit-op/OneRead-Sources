package p;

import alldocumentreader.office.viewer.filereader.R;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Drawable f15127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15128c;

    public class a extends t7.a<Drawable> {
        public a() {
        }

        @Override // t7.c
        public final void e(Object obj) {
            Drawable drawable = (Drawable) obj;
            f fVar = f.this;
            if (((String) fVar.f15126a.getTag(R.id.action_container)).equals(fVar.f15128c)) {
                fVar.f15126a.setBackground(drawable);
            }
        }

        @Override // t7.c
        public final void h() {
        }
    }

    public f(View view, Drawable drawable, String str) {
        this.f15126a = view;
        this.f15127b = drawable;
        this.f15128c = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f15126a;
        view2.removeOnLayoutChangeListener(this);
        com.bumptech.glide.b.e(view2).j(this.f15127b).f(view2.getMeasuredWidth(), view2.getMeasuredHeight()).s(new a());
    }
}
