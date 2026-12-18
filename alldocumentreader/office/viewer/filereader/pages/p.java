package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p implements FileMoreBottomDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileSearchActivity f911a;

    public p(FileSearchActivity fileSearchActivity) {
        this.f911a = fileSearchActivity;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void a(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("LmkdZQ5vXWVs", "dNHqC99H"));
        ArrayList arrayListR = fd.b.r(dVar);
        String strT = fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
        FileSearchActivity fileSearchActivity = this.f911a;
        kotlin.jvm.internal.f.f(fileSearchActivity, strT);
        fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
        fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
        alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListR, fileSearchActivity);
        androidx.fragment.app.i supportFragmentManager = fileSearchActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
        iVarA.y0(supportFragmentManager);
        String strT2 = fd.b.t("AmkhZTtkKGxVdChfJ2gldzlmP2wnbRxyZQ==", "3VVj6mcB");
        fd.b.t("G3QLbSxk", "0lx9qZJL");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT2);
        a.m.E(13, 45);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void b(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "0rRY0vqJ"));
        FileSearchActivity fileSearchActivity = this.f911a;
        ProcessFileUtil.o(fileSearchActivity, dVar, fileSearchActivity);
        a.m.E(13, 41);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void c(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("KWkIZTxvE2Vs", "UcOdqwJW"));
        FileSearchActivity.a aVar = FileSearchActivity.f563w;
        FileSearchActivity fileSearchActivity = this.f911a;
        fileSearchActivity.getClass();
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.b.f644n0;
        alldocumentreader.office.viewer.filereader.pages.dialog.b bVarA = alldocumentreader.office.viewer.filereader.pages.dialog.b.a.a(dVar);
        androidx.fragment.app.i supportFragmentManager = fileSearchActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "tUk2POPl"));
        bVarA.y0(supportFragmentManager);
        a.m.E(13, 44);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void d(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("MmkoZRdvFWVs", "HrTDZqbm"));
        ArrayList arrayListR = fd.b.r(dVar);
        FileSearchActivity fileSearchActivity = this.f911a;
        String string = fileSearchActivity.getString(R.string.all_reader_share_text_short_1, fileSearchActivity.getString(R.string.one_read), fd.b.t("DHQ5cBc6Yi9DdGNzPW06bANoM2EudBsuJXQiLzlBG2oddQ==", "w6zkIFLQ"));
        kotlin.jvm.internal.f.e(string, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGEvbBJyi4CWcDxhEWExbwBzEWE0dH5BKFAMRzhfZlJ+KQ==", "i0xerGNQ"));
        ProcessFileUtil.m(fileSearchActivity, arrayListR, string);
        a.m.E(13, 43);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void e(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "sWAaS6eA"));
    }
}
