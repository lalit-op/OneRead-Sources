package alldocumentreader.office.viewer.filereader.pages;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FavoriteActivity f744b;

    public /* synthetic */ h(FavoriteActivity favoriteActivity, int i10) {
        this.f743a = i10;
        this.f744b = favoriteActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f743a;
        FavoriteActivity favoriteActivity = this.f744b;
        switch (i10) {
            case 0:
                e0.d dVar = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("BmgHc0Ew", "hxy02etI"));
                a.m.F(11, 22);
                alldocumentreader.office.viewer.filereader.pages.list.f fVar = favoriteActivity.x;
                if (fVar != null) {
                    ArrayList<e0.d> arrayListH = fVar.h();
                    String strT = fd.b.t("AmkhZTtkKGxVdChfJ2gldzljPm8tc2U=", "XcFmiUVV");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
                    fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
                    fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
                    int i11 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
                    alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListH, favoriteActivity);
                    androidx.fragment.app.i supportFragmentManager = favoriteActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
                    iVarA.y0(supportFragmentManager);
                }
                break;
            default:
                e0.d dVar2 = FavoriteActivity.G;
                kotlin.jvm.internal.f.f(favoriteActivity, fd.b.t("EGgkc0Aw", "Lh3PUD6s"));
                FileSearchActivity.a.b(FileSearchActivity.f563w, favoriteActivity);
                a.m.D(11, 5, new e0.d());
                break;
        }
    }
}
