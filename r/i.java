package r;

import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import android.animation.ValueAnimator;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15671a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f15672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15673c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ i(PDFPreviewActivity pDFPreviewActivity, ViewGroup.LayoutParams layoutParams, int i10) {
        this.d = pDFPreviewActivity;
        this.f15672b = layoutParams;
        this.f15673c = i10;
    }

    public /* synthetic */ i(ViewGroup.LayoutParams layoutParams, int i10, ViewGroup viewGroup) {
        this.f15672b = layoutParams;
        this.f15673c = i10;
        this.d = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f15671a;
        ViewGroup.LayoutParams layoutParams = this.f15672b;
        int i11 = this.f15673c;
        KeyEvent.Callback callback = this.d;
        switch (i10) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) callback;
                kotlin.jvm.internal.f.f(viewGroup, fd.b.t("QHYkZXc=", "euhgLnfR"));
                kotlin.jvm.internal.f.f(valueAnimator, fd.b.t("BW4kbQV0JG9u", "shmonnYv"));
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uAW5pbgBsDSAGeR5lRWs1dDxpFi4VbAdhdA==", "nDua3iAa"));
                }
                float fFloatValue = ((Float) animatedValue).floatValue();
                layoutParams.height = (int) (i11 * fFloatValue);
                viewGroup.setLayoutParams(layoutParams);
                viewGroup.setAlpha(fFloatValue);
                return;
            default:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) callback;
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (layoutParams != null) {
                    layoutParams.height = (int) (i11 * fFloatValue2);
                    ViewGroup viewGroup2 = pDFPreviewActivity.A;
                    if (viewGroup2 != null) {
                        viewGroup2.setLayoutParams(layoutParams);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
