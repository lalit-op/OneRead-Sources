package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.base.AllReaderException;
import android.os.Handler;
import android.text.TextUtils;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f1443a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            x xVar = x.this;
            f8.b bVar = xVar.f1443a.f1446b;
            if (bVar != null) {
                bVar.u0();
            }
            y yVar = xVar.f1443a;
            if (!yVar.f1447c.isDestroyed() && !yVar.f1447c.isFinishing()) {
                n.l.f(true, yVar.f1447c);
            }
            fd.b.f11340n = false;
        }
    }

    public x(y yVar) {
        this.f1443a = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        a aVar;
        y yVar = this.f1443a;
        long j10 = 0;
        try {
            ZjPDFCore zjPDFCore = yVar.f1447c.f1277x0;
            PDFPreviewActivity pDFPreviewActivity = yVar.f1447c;
            if (zjPDFCore != null) {
                zjPDFCore.onDestroy();
                pDFPreviewActivity.f1277x0 = null;
                ZjPDFCore zjPDFCoreS0 = pDFPreviewActivity.s0(pDFPreviewActivity.u0);
                if (zjPDFCoreS0 != null) {
                    if (zjPDFCoreS0.needsPassword() && !TextUtils.isEmpty(pDFPreviewActivity.f1279y0)) {
                        zjPDFCoreS0.authenticatePassword(pDFPreviewActivity.f1279y0);
                    }
                    pDFPreviewActivity.f1277x0 = zjPDFCoreS0;
                    pDFPreviewActivity.f1267q.post(new s(pDFPreviewActivity, zjPDFCoreS0));
                } else {
                    fd.b.P(fd.b.t("AGUAYQhlBW41dydjPHJl", "n0y6GB0B"), new AllReaderException(fd.b.t("HGUZIAZvKGVwZhlpbA==", "Vl1SlRRq")));
                }
            }
            androidx.lifecycle.f fVar = yVar.f1446b;
            if (fVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.w) {
                j10 = ((alldocumentreader.office.viewer.filereader.pages.dialog.w) fVar).h() <= 0 ? 0L : 800L;
            }
            handler = pDFPreviewActivity.f1267q;
            aVar = new a();
        } catch (Throwable th2) {
            try {
                fd.b.P(fd.b.t("EWUNYVplLW5VdxVjPHJl", "e4cc7r6h"), th2);
                androidx.lifecycle.f fVar2 = yVar.f1446b;
                if (fVar2 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.w) {
                    j10 = ((alldocumentreader.office.viewer.filereader.pages.dialog.w) fVar2).h() <= 0 ? 0L : 800L;
                }
                handler = yVar.f1447c.f1267q;
                aVar = new a();
            } catch (Throwable th3) {
                androidx.lifecycle.f fVar3 = yVar.f1446b;
                if (fVar3 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.w) {
                    j10 = ((alldocumentreader.office.viewer.filereader.pages.dialog.w) fVar3).h() <= 0 ? 0L : 800L;
                }
                yVar.f1447c.f1267q.postDelayed(new a(), j10);
                throw th3;
            }
        }
        handler.postDelayed(aVar, j10);
    }
}
