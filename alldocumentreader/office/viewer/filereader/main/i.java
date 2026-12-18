package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements FileMoreBottomDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f8.a f478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecentFragment f479b;

    public i(f8.a aVar, RecentFragment recentFragment) {
        this.f478a = aVar;
        this.f479b = recentFragment;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void a(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "pgzWwz0Z"));
        a.m.E(10, 45);
        String strT = fd.b.t("LmkOZWdkIGxVdC9fIGhedwVmHmwVbVlyZQ==", "3uHb8E8x");
        fd.b.t("G3QLbSxk", "0lx9qZJL");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
        ArrayList arrayListR = fd.b.r(dVar);
        String strT2 = fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
        f8.a aVar = this.f478a;
        kotlin.jvm.internal.f.f(aVar, strT2);
        fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
        String strT3 = fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
        RecentFragment recentFragment = this.f479b;
        kotlin.jvm.internal.f.f(recentFragment, strT3);
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
        alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListR, recentFragment);
        androidx.fragment.app.i supportFragmentManager = aVar.getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
        iVarA.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void b(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "TKHWUzS7"));
        a.m.E(10, 41);
        ProcessFileUtil.o(this.f478a, dVar, this.f479b);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void c(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AmkhZSlvKWVs", "QrdLkX1c"));
        a.m.E(10, 44);
        RecentFragment recentFragment = this.f479b;
        recentFragment.getClass();
        fd.b.t("Lmk4ZT1vAmVs", "qZHTpfjX");
        alldocumentreader.office.viewer.filereader.pages.dialog.b bVar = new alldocumentreader.office.viewer.filereader.pages.dialog.b();
        bVar.f645l0 = dVar;
        androidx.fragment.app.j jVarJ = recentFragment.J();
        kotlin.jvm.internal.f.e(jVarJ, fd.b.t("IGg8bBxGFWFXbS9uJ01QbjtnEnI=", "hgCUxgUq"));
        bVar.y0(jVarJ);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void d(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("HGlaZQRvUGVs", "G7z6I4wI"));
        a.m.E(10, 43);
        ArrayList arrayListR = fd.b.r(dVar);
        RecentFragment recentFragment = this.f479b;
        String strM = recentFragment.M(R.string.all_reader_share_text_short_1, recentFragment.L(R.string.one_read), fd.b.t("B3Q8cD46Zy9DdGRzOm1BbD9oEmEcdF4uKnQPLzNBMmoWdQ==", "zKoHMHdB"));
        kotlin.jvm.internal.f.e(strM, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGEvbBJytoDqcHJhB2ExbwBzEWE0dH5BKFAMRzhfZlJ+KQ==", "TL6sG5bb"));
        ProcessFileUtil.m(this.f478a, arrayListR, strM);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog.b
    public final void e(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("Lmk4ZXtvHmVs", "mRHT6zpX"));
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("H28cZTpmM2xl", "hTvSt5C0"), fd.b.t("FGkCZQhvKGUPch1tPHYNX1BsW2Nr", "BqvdeS0K"));
        ProcessFileUtil.n(this.f478a, fd.b.r(dVar), this.f479b);
    }
}
