package g0;

import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h0.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f11390a;

    public a(b bVar) {
        this.f11390a = bVar;
    }

    @Override // h0.c.a
    public final void a() {
        b bVar = this.f11390a;
        ImageView imageView = bVar.f11395h;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        TextView textView = bVar.f11394g;
        if (textView != null) {
            textView.setVisibility(4);
        }
        bVar.R();
    }
}
