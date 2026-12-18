package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements FileMoreBottomDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavoriteActivity f745a;

    public i(FavoriteActivity favoriteActivity) {
        this.f745a = favoriteActivity;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void a(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "hOZqntA0"));
        a.m.E(11, 45);
        String strT = fd.b.t("FGkCZTpkP2w1dB1fIGgHd2xmW2wmbSJyZQ==", "brrKwiE0");
        fd.b.t("G3QLbSxk", "0lx9qZJL");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
        ArrayList arrayListR = fd.b.r(dVar);
        String strT2 = fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
        FavoriteActivity favoriteActivity = this.f745a;
        kotlin.jvm.internal.f.f(favoriteActivity, strT2);
        fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
        fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
        alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListR, favoriteActivity);
        androidx.fragment.app.i supportFragmentManager = favoriteActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
        iVarA.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void b(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AmkhZSlvKWVs", "R33FZmue"));
        a.m.E(11, 41);
        FavoriteActivity favoriteActivity = this.f745a;
        ProcessFileUtil.o(favoriteActivity, dVar, favoriteActivity);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void c(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "no5RLXqr"));
        a.m.E(11, 44);
        e0.d dVar2 = FavoriteActivity.G;
        FavoriteActivity favoriteActivity = this.f745a;
        favoriteActivity.getClass();
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.b.f644n0;
        alldocumentreader.office.viewer.filereader.pages.dialog.b bVarA = alldocumentreader.office.viewer.filereader.pages.dialog.b.a.a(dVar);
        androidx.fragment.app.i supportFragmentManager = favoriteActivity.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "z07xW97d"));
        bVarA.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void d(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "LmM5DTcP"));
        a.m.E(11, 43);
        ArrayList arrayListR = fd.b.r(dVar);
        FavoriteActivity favoriteActivity = this.f745a;
        String string = favoriteActivity.getString(R.string.all_reader_share_text_short_1, favoriteActivity.getString(R.string.one_read), fd.b.t("GnQacBY6dS8jdFZzOm0YbFZoV2EvdCUuWHRRLz9Bc2oLdQ==", "45J9wBmG"));
        kotlin.jvm.internal.f.e(string, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGEvbBJyuIDEcDBhJWExbwBzEWE0dH5BKFAMRzhfZlJ+KQ==", "ZbtQSf0L"));
        ProcessFileUtil.m(favoriteActivity, arrayListR, string);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void e(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AmkhZSlvKWVs", "ERXn6Chr"));
    }
}
