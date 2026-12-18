package r;

import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import android.animation.ValueAnimator;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15658a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f15659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15660c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ d(PDFPreviewActivity pDFPreviewActivity, ViewGroup.LayoutParams layoutParams, int i10) {
        this.d = pDFPreviewActivity;
        this.f15659b = layoutParams;
        this.f15660c = i10;
    }

    public /* synthetic */ d(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        this.f15659b = layoutParams;
        this.f15660c = i10;
        this.d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f15658a;
        ViewGroup.LayoutParams layoutParams = this.f15659b;
        int i11 = this.f15660c;
        KeyEvent.Callback callback = this.d;
        switch (i10) {
            case 0:
                View view = (View) callback;
                kotlin.jvm.internal.f.f(view, fd.b.t("VnYHZXc=", "VOADSTYW"));
                kotlin.jvm.internal.f.f(valueAnimator, fd.b.t("NG4hbSV0Jm9u", "1kUHDOHr"));
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uFW51bj5sPyAGeR5lRWs1dDxpFi4VbAdhdA==", "zXKSMX9P"));
                }
                float fFloatValue = ((Float) animatedValue).floatValue();
                layoutParams.height = (int) (i11 * fFloatValue);
                view.setLayoutParams(layoutParams);
                view.setAlpha(fFloatValue);
                return;
            default:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) callback;
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (layoutParams != null) {
                    layoutParams.height = (int) (i11 * fFloatValue2);
                    ViewGroup viewGroup = pDFPreviewActivity.A;
                    if (viewGroup != null) {
                        viewGroup.setLayoutParams(layoutParams);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
