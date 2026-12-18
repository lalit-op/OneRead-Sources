package p;

import alldocumentreader.office.viewer.filereader.R;
import android.graphics.drawable.Drawable;
import android.view.View;
import j7.q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Drawable f15124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f15125c;
    public final /* synthetic */ String d;

    public class a extends t7.a<Drawable> {
        public a() {
        }

        @Override // t7.c
        public final void e(Object obj) {
            Drawable drawable = (Drawable) obj;
            d dVar = d.this;
            if (((String) dVar.f15123a.getTag(R.id.action_container)).equals(dVar.d)) {
                dVar.f15123a.setBackground(drawable);
            }
        }

        @Override // t7.c
        public final void h() {
        }
    }

    public d(View view, Drawable drawable, float f10, String str) {
        this.f15123a = view;
        this.f15124b = drawable;
        this.f15125c = f10;
        this.d = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f15123a;
        view2.removeOnLayoutChangeListener(this);
        com.bumptech.glide.b.e(view2).j(this.f15124b).m(new j7.h(), new q((int) this.f15125c)).f(view2.getMeasuredWidth(), view2.getMeasuredHeight()).s(new a());
    }
}
