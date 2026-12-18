package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.content.Context;
import android.view.OrientationEventListener;

/* JADX INFO: loaded from: classes.dex */
public final class v extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1441a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(PDFPreviewActivity pDFPreviewActivity, Context context) {
        super(context);
        this.f1441a = pDFPreviewActivity;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i10) {
        PDFPreviewActivity pDFPreviewActivity = this.f1441a;
        if ((45 > i10 || i10 > 135) && 225 <= i10) {
        }
        String str = PDFPreviewActivity.f1235q1;
        pDFPreviewActivity.getClass();
    }
}
