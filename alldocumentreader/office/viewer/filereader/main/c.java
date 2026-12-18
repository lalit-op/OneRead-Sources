package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.pages.FileSearchActivity;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f447b;

    public /* synthetic */ c(androidx.fragment.app.e eVar, int i10) {
        this.f446a = i10;
        this.f447b = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f446a;
        Context context = this.f447b;
        switch (i10) {
            case 0:
                kotlin.jvm.internal.f.f(context, fd.b.t("SWMDbjJlFHQ=", "pemlFlHE"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("XG9UZXBwGGdl", "OD49Py4A"), fd.b.t("Gm8DZTpzP2EiYxBfMGwBY2s=", "NQUoSM90"));
                FileSearchActivity.a.b(FileSearchActivity.f563w, context);
                break;
            default:
                int i11 = n.f489m0;
                kotlin.jvm.internal.f.f(context, fd.b.t("QGMibhBlNXQ=", "Nxi68M82"));
                alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(context);
                break;
        }
    }
}
