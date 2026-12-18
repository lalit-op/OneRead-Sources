package alldocumentreader.office.viewer.filereader.viewer;

import a.i;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.FavoriteActivity;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Context;
import android.print.PrintAttributes;
import android.print.PrintManager;
import androidx.appcompat.app.b.DBDataRepo;
import java.util.ArrayList;
import kotlin.jvm.internal.f;
import s.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseViewerActivity f1217a;

    public c(BaseViewerActivity baseViewerActivity) {
        this.f1217a = baseViewerActivity;
    }

    @Override // s.l.b
    public final void a(e0.d dVar) {
        f.f(dVar, fd.b.t("CGkaZSZvEWVs", "qXnvkurH"));
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("H28cZTpwKGUmaR13", "twruSIWb");
        String strT2 = fd.b.t("L2kBd1RvImVvZC9sNnRUXzlsHmMbXw==", "4WYd9PNL");
        BaseViewerActivity baseViewerActivity = this.f1217a;
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, strT2.concat(baseViewerActivity.W()));
        String strT3 = fd.b.t("FGkCZTpkP2w1dB1fIGgHd2x2W2U0bSJyZQ==", "rdlagewS");
        fd.b.t("G3QLbSxk", "0lx9qZJL");
        String strT4 = fd.b.t("AmkhZURsJHN0", "pDzxhV3d");
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        fd.b.t("G3QLbSxk", "LJW00fLs");
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT4, strT3);
        ArrayList arrayListR = fd.b.r(dVar);
        fd.b.t("BWM5aRJpOXk=", "PVxpMrMV");
        fd.b.t("FGkCZShvPmU8TBFzdA==", "0kl7S9q8");
        fd.b.t("DmkqdFJuD3I=", "ItbY7jtu");
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.i.q0;
        alldocumentreader.office.viewer.filereader.pages.dialog.i iVarA = alldocumentreader.office.viewer.filereader.pages.dialog.i.a.a(arrayListR, baseViewerActivity);
        androidx.fragment.app.i supportFragmentManager = baseViewerActivity.getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("E2MaaRNpLnl+cw1wI28adHVyU2cuZSN0eGFcYSBlcg==", "52G891iY"));
        iVarA.y0(supportFragmentManager);
    }

    @Override // s.l.b
    public final void b(e0.d dVar) {
        f.f(dVar, fd.b.t("FGkCZShvPmVs", "upAvoinS"));
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("H28cZTpwKGUmaR13", "GSQIykmA");
        String strT2 = fd.b.t("EmkodwlvP2VvcihuNW0vXwVsP2MpXw==", "3VC6Weye");
        BaseViewerActivity baseViewerActivity = this.f1217a;
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, strT2.concat(baseViewerActivity.W()));
        ProcessFileUtil.o(baseViewerActivity, dVar, baseViewerActivity);
    }

    @Override // s.l.b
    public final void c(e0.d dVar) {
        f.f(dVar, fd.b.t("FGkCZShvPmVs", "LRLlkSDs"));
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("H28cZTpwKGUmaR13", "rdnLfyKa");
        String strT2 = fd.b.t("BGkLdwhvKGUPaRZmPF8LbFpjWV8=", "HSkYEfX7");
        BaseViewerActivity baseViewerActivity = this.f1217a;
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, strT2.concat(baseViewerActivity.W()));
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.b.f644n0;
        alldocumentreader.office.viewer.filereader.pages.dialog.b bVarA = alldocumentreader.office.viewer.filereader.pages.dialog.b.a.a(dVar);
        androidx.fragment.app.i supportFragmentManager = baseViewerActivity.getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("KXUDcFZyPUZCYS1tNm5FTTtuFmcVcg==", "kLZs9IsP"));
        bVarA.y0(supportFragmentManager);
    }

    @Override // s.l.b
    public final void d(e0.d dVar) {
        f.f(dVar, fd.b.t("AmkhZSlvKWVs", "ndi4ZfQR"));
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("H28cZTpwKGUmaR13", "s6oHahTp");
        String strT2 = fd.b.t("BGkLdwhvKGUPcAppPXQ3Y19pUWtf", "ODmacQas");
        BaseViewerActivity baseViewerActivity = this.f1217a;
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, strT2.concat(baseViewerActivity.W()));
        Context context = baseViewerActivity.K;
        if (context != null) {
            String str = dVar.f10476g;
            String str2 = dVar.f10475f;
            fd.b.t("E2MaaRNpLnk=", "PP2lyaLW");
            f.f(str, fd.b.t("FGkCZTVhLmg=", "3iUcVhFa"));
            f.f(str2, fd.b.t("AmkhZSphIGU=", "U4B8Zsi3"));
            try {
                Object systemService = context.getSystemService(fd.b.t("AnIHbnQ=", "xnakbKsX"));
                if (systemService == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uWW59bhRsJyAGeR5lRWE0ZCJvEWR9cBppXXQcUDFpI3R7YT5hBmVy", "6PaKDRE9"));
                }
                PrintAttributes.Builder builder = new PrintAttributes.Builder();
                builder.setColorMode(2);
                ((PrintManager) systemService).print(context.getString(R.string.app_name) + '-' + str2, new q.a(str), builder.build());
            } catch (RuntimeException e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // s.l.b
    public final void e(e0.d dVar) {
        f.f(dVar, fd.b.t("AmkhZSlvKWVs", "hKnenNwA"));
        this.f1217a.n(true);
    }

    @Override // s.l.b
    public final void f(e0.d dVar) {
        f.f(dVar, fd.b.t("FGkCZShvPmVs", "u85iB2uv"));
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        boolean zE = dVar.e();
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        v6.a aVar2 = v6.a.f17007a;
        BaseViewerActivity baseViewerActivity = this.f1217a;
        if (!zE) {
            i.n("AGUrYRFsdA==", "kgPGMxTv", aVar2, fd.b.t("H28cZTpwKGUmaR13", "l8axO7oV"), fd.b.t("BGkLdwhvKGUPZhl2DGMEaVBrXw==", "Dvaz5Pxa").concat(baseViewerActivity.W()));
            BaseViewerActivity.S(true, baseViewerActivity);
            e0.d.g(dVar, true);
            aVar.a(baseViewerActivity).a(dVar);
            return;
        }
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar2, fd.b.t("CW8/ZTtwP2VGaSh3", "DA1ekd1X"), fd.b.t("BGkLdwhvKGUPdRZmMnY3Y19pUWtf", "VJQM5MDL").concat(baseViewerActivity.W()));
        BaseViewerActivity.S(false, baseViewerActivity);
        e0.d.g(dVar, false);
        aVar.a(baseViewerActivity).n(dVar);
        a0.a.f49e0 = true;
        FavoriteActivity.G = dVar;
    }

    @Override // s.l.b
    public final void g(e0.d dVar) {
        f.f(dVar, fd.b.t("AmkhZSlvKWVs", "wkcjs62Z"));
        v6.a aVar = v6.a.f17007a;
        String strT = fd.b.t("AnILdgxldw==", "islQOSjR");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("EmkodzttImRVXy5sPWMhXw==", "4dezyJgQ"));
        BaseViewerActivity baseViewerActivity = this.f1217a;
        sb2.append(baseViewerActivity.X());
        sb2.append('_');
        sb2.append(baseViewerActivity.W());
        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, sb2.toString());
        baseViewerActivity.l0();
    }
}
