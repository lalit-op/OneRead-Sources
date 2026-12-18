package alldocumentreader.office.viewer.filereader.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f1049b;

    public interface a {
        void a();

        void b(int i10);
    }

    public q(final View view) {
        fd.b.t("Fm8idDJpKHc=", "YmldsnME");
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: alldocumentreader.office.viewer.filereader.utils.p
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                String strT = fd.b.t("SHI2bwBWJGV3", "hqlYtMzR");
                View view2 = view;
                kotlin.jvm.internal.f.f(view2, strT);
                String strT2 = fd.b.t("BmgHc0Ew", "GnRQm0cg");
                q qVar = this;
                kotlin.jvm.internal.f.f(qVar, strT2);
                Rect rect = new Rect();
                view2.getWindowVisibleDisplayFrame(rect);
                int iHeight = rect.height();
                int i10 = qVar.f1048a;
                if (i10 != 0) {
                    if (i10 == iHeight) {
                        return;
                    }
                    int i11 = i10 - iHeight;
                    if (i11 > 200) {
                        q.a aVar = qVar.f1049b;
                        if (aVar != null) {
                            aVar.b(i11);
                        }
                    } else {
                        if (iHeight - i10 <= 200) {
                            return;
                        }
                        q.a aVar2 = qVar.f1049b;
                        if (aVar2 != null) {
                            aVar2.a();
                        }
                    }
                }
                qVar.f1048a = iHeight;
            }
        });
    }
}
