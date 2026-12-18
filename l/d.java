package l;

import a.i;
import a.j;
import alldocumentreader.office.viewer.filereader.pages.FaqActivity;
import android.app.Activity;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b.InterfaceC0154b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f13704a;

    public d(c cVar) {
        this.f13704a = cVar;
    }

    @Override // l.b.InterfaceC0154b
    public final void e(Activity activity) {
        f.f(activity, fd.b.t("CWNDaSZpR3k=", "tvh7P3T1"));
        FaqActivity.f520q.getClass();
        FaqActivity.a.a(activity, 2, true);
    }

    @Override // l.b.InterfaceC0154b
    public final void f(Activity activity) {
        f.f(activity, fd.b.t("E2MaaRNpLnk=", "dj5gq3O8"));
        c cVar = this.f13704a;
        cVar.f13698p = 6;
        String strT = fd.b.t("FmE5ZTtzJW9HXz5peA==", "coI6UZUm");
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, j.i("G3QLbSxk", "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
        cVar.v(activity, 2);
        cVar.u(cVar.l() | 16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        cVar.f13688f = Long.valueOf(jCurrentTimeMillis);
        com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(cVar.f13684a), c.A, jCurrentTimeMillis);
    }
}
