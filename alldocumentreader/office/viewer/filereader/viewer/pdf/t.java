package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class t extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1439a;

    public t(PDFPreviewActivity pDFPreviewActivity) {
        this.f1439a = pDFPreviewActivity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        PDFPreviewActivity pDFPreviewActivity = this.f1439a;
        if (pDFPreviewActivity.t != null) {
            pDFPreviewActivity.K0(false);
            pDFPreviewActivity.t.setSkipLoad(false);
            pDFPreviewActivity.F0();
            pDFPreviewActivity.l0();
            Handler handler = pDFPreviewActivity.f1267q;
            PDFPreviewActivity.f fVar = pDFPreviewActivity.f1254j1;
            handler.removeCallbacks(fVar);
            handler.postDelayed(fVar, 2000L);
            pDFPreviewActivity.t.A();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        PDFPreviewActivity pDFPreviewActivity = this.f1439a;
        e0 e0Var = pDFPreviewActivity.t;
        if (e0Var != null) {
            e0Var.setSkipLoad(true);
        }
        pDFPreviewActivity.B0 = true;
        pDFPreviewActivity.I.setIsFullScreen(true);
        try {
            k.a.d.a(pDFPreviewActivity);
            alldocumentreader.office.viewer.filereader.utils.o.p(pDFPreviewActivity, true, k.a.b(pDFPreviewActivity));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
