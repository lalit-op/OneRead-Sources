package n;

import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import android.app.Activity;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14644a;

    public /* synthetic */ h(int i10) {
        this.f14644a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14644a) {
            case 0:
                Toast toast = l.f14646a;
                if (toast != null) {
                    toast.show();
                }
                break;
            case 1:
                Toast toast2 = l.f14646a;
                if (toast2 != null) {
                    toast2.show();
                }
                break;
            default:
                String str = PDFPreviewActivity.f1235q1;
                Activity activity = defpackage.c.f4814j;
                if (activity != null) {
                    String strT = fd.b.t("Amk9ZR5kD2xVdC9fN29fZQVzH28HX1Rpbg==", "efdQAjHu");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    l.d(activity, new alldocumentreader.office.viewer.filereader.viewer.pdf.b(activity, 0));
                }
                break;
        }
    }
}
