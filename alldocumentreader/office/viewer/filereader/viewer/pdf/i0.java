package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PdfEditActivity f1382a;

    public i0(PdfEditActivity pdfEditActivity) {
        this.f1382a = pdfEditActivity;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    @Override // java.lang.Runnable
    public final void run() {
        e0.d dVarX;
        PdfEditActivity pdfEditActivity = this.f1382a;
        try {
            if (!TextUtils.isEmpty(pdfEditActivity.u0)) {
                f.a aVarD = f.a.d();
                File file = new File(pdfEditActivity.u0);
                String str = System.currentTimeMillis() + "";
                aVarD.getClass();
                String strE = f.a.e(pdfEditActivity, file, str);
                if (TextUtils.isEmpty(strE)) {
                    dVarX = null;
                } else {
                    File file2 = new File(strE);
                    if (!file2.exists() || file2.length() <= 0) {
                        dVarX = null;
                    } else {
                        dVarX = LoadFileRepo.f404m.a(pdfEditActivity).x(file2);
                    }
                }
                if (dVarX != null) {
                    pdfEditActivity.f1267q.post(new h0(0, this, dVarX));
                    return;
                }
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("G2QTX1FvSXlvYitjaw==", "yVku29GH"), th2);
        }
        pdfEditActivity.f1267q.post(new defpackage.b(this, 6));
    }
}
