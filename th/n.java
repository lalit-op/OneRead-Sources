package th;

import android.graphics.Bitmap;
import android.widget.ProgressBar;
import lib.zj.pdfeditor.PageView;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends b<Void, Boolean> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f16365c;
    public final /* synthetic */ PageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(PageView pageView, c cVar, Bitmap bitmap) {
        super(cVar);
        this.d = pageView;
        this.f16365c = bitmap;
    }

    @Override // th.b
    public final /* bridge */ /* synthetic */ void b(Boolean bool) {
    }

    @Override // th.b
    public final void c(Boolean bool) {
        Bitmap bitmap;
        Boolean bool2 = bool;
        PageView pageView = this.d;
        if (pageView.f14087h == null || bool2 == null || !bool2.booleanValue() || (bitmap = this.f16365c) == null || bitmap.isRecycled()) {
            return;
        }
        ProgressBar progressBar = pageView.B;
        if (progressBar != null) {
            pageView.removeView(progressBar);
            pageView.B = null;
        }
        pageView.f14088i = bitmap;
        pageView.f14087h.setImageBitmap(bitmap);
        pageView.f14087h.invalidate();
        pageView.setBackgroundColor(0);
    }
}
