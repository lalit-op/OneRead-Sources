package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements FileMoreBottomDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileListActivity f907a;

    public m(FileListActivity fileListActivity) {
        this.f907a = fileListActivity;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void a(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "weDcH0lY"));
        FileListActivity fileListActivity = this.f907a;
        a.m.E(fileListActivity.f560z, 45);
        String strT = fd.b.t("FGkCZTpkP2w1dB1fIGgHd2xmW2wmbSJyZQ==", "A05U2P7c");
        fd.b.t("G3QLbSxk", "0lx9qZJL");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
        ArrayList arrayListR = fd.b.r(dVar);
        fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
        fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
        fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
        alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListR, fileListActivity);
        androidx.fragment.app.i supportFragmentManager = fileListActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
        iVarA.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void b(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AWkeZXRvAWVs", "vvgr9eVW"));
        FileListActivity fileListActivity = this.f907a;
        a.m.E(fileListActivity.f560z, 41);
        ProcessFileUtil.o(fileListActivity, dVar, fileListActivity);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void c(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AmkhZSlvKWVs", "6bxf6nT2"));
        FileListActivity fileListActivity = this.f907a;
        a.m.E(fileListActivity.f560z, 44);
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.b.f644n0;
        alldocumentreader.office.viewer.filereader.pages.dialog.b bVarA = alldocumentreader.office.viewer.filereader.pages.dialog.b.a.a(dVar);
        androidx.fragment.app.i supportFragmentManager = fileListActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "5Yx4TK3v"));
        bVarA.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void d(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AmkhZSlvKWVs", "hskdByxl"));
        FileListActivity fileListActivity = this.f907a;
        a.m.E(fileListActivity.f560z, 43);
        ArrayList arrayListR = fd.b.r(dVar);
        String string = fileListActivity.getString(R.string.all_reader_share_text_short_1, fileListActivity.getString(R.string.one_read), fd.b.t("UHRCcEo6SC9DdGRzOm1BbD9oEmEcdF4uKnQPLzNBMmpBdQ==", "At869ghF"));
        kotlin.jvm.internal.f.e(string, fd.b.t("H2U9UxNyJG5XKBguIHRDaTRnWWEcbGlypIDNcAJhDGE7bydzE2EjdB5BGlAMR2FfD1I7KQ==", "NHxIgM1Z"));
        ProcessFileUtil.m(fileListActivity, arrayListR, string);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void e(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("LmkjZS5vLmVs", "ENHOcJgl"));
    }
}
