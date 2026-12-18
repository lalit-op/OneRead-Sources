package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FavoriteActivity f742b;

    public /* synthetic */ g(FavoriteActivity favoriteActivity, int i10) {
        this.f741a = i10;
        this.f742b = favoriteActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f741a;
        FavoriteActivity favoriteActivity = this.f742b;
        switch (i10) {
            case 0:
                e0.d dVar = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("Q2goc3ww", "Vr7AX3mM"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("KHU9dFBwWmUQYyJvOmNl", "HCeQ96TO"), fd.b.t("B2gibxdlEnJVbSJ2MV8pbA9jaw==", "uscARMMf"));
                alldocumentreader.office.viewer.filereader.pages.list.f fVar = favoriteActivity.x;
                if (fVar != null) {
                    ArrayList<e0.d> arrayListH = fVar.h();
                    fd.b.t("E2MaaRNpLnk=", "J2k0IHIB");
                    fd.b.t("FGkCZShvPmU8TBFzdA==", "rkS9FplX");
                    fd.b.t("CGk+dAFuKHI=", "BNKGWB3t");
                    int i11 = alldocumentreader.office.viewer.filereader.pages.dialog.o.f677o0;
                    fd.b.t("FGkCZShvPmU8TBFzdA==", "zxfwERua");
                    fd.b.t("CGk+dAFuKHI=", "1mBhesF2");
                    alldocumentreader.office.viewer.filereader.pages.dialog.o oVar = new alldocumentreader.office.viewer.filereader.pages.dialog.o();
                    oVar.f678l0 = arrayListH;
                    oVar.f679m0 = favoriteActivity;
                    androidx.fragment.app.i supportFragmentManager = favoriteActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("B2NNaS9pG3kecz9wI29DdBxyFmcdZVh0C2EFYSFlcg==", "LQf9Yodi"));
                    oVar.y0(supportFragmentManager);
                }
                break;
            default:
                e0.d dVar2 = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("EGgkc0Aw", "y2cc6rDM"));
                a.m.D(11, 4, new e0.d());
                int i12 = y.F;
                y.a.a(favoriteActivity, new j(favoriteActivity, favoriteActivity)).show();
                break;
        }
    }
}
