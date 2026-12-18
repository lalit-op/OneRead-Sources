package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.pages.list.r;
import alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f445c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f443a = i10;
        this.f444b = obj;
        this.f445c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        MainActivity mainActivity;
        int i10 = this.f443a;
        Object obj = this.f445c;
        Object obj2 = this.f444b;
        switch (i10) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) obj2;
                Context context = (Context) obj;
                kotlin.jvm.internal.f.f(homeFragment, fd.b.t("JWhac2ww", "lBQ3HjK7"));
                kotlin.jvm.internal.f.f(context, fd.b.t("QGMibhBlNXQ=", "QDuEjiux"));
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 30) {
                    str = "IWxl";
                    str2 = "wvDXELql";
                } else {
                    str = "EGVu";
                    str2 = "GvsPlYyi";
                }
                String strConcat = fd.b.t("Gm8DZTpuNXQ5Yx1fMGwBY1hf", "FaxJiJvn").concat(fd.b.t(str, str2));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "SJnrF1rs", strConcat, "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
                if (i11 >= 30) {
                    a0.a.f71p0 = true;
                    androidx.fragment.app.e eVarA = homeFragment.A();
                    mainActivity = eVarA instanceof MainActivity ? (MainActivity) eVarA : null;
                    if (mainActivity != null) {
                        mainActivity.F = true;
                    }
                    androidx.fragment.app.e eVarA2 = homeFragment.A();
                    if (eVarA2 != null) {
                        fd.b.U(eVarA2);
                    }
                    alldocumentreader.office.viewer.filereader.utils.o.l(context);
                    break;
                } else {
                    androidx.fragment.app.e eVarA3 = homeFragment.A();
                    mainActivity = eVarA3 instanceof MainActivity ? (MainActivity) eVarA3 : null;
                    if (mainActivity != null) {
                        String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                        int iD = com.drojian.pdfscanner.baselib.utils.c.d(mainActivity, 1346, true);
                        if (iD == 1) {
                            mainActivity.U();
                            break;
                        } else if (iD == 2) {
                            com.drojian.pdfscanner.baselib.utils.c.d(mainActivity, 1346, false);
                            break;
                        } else if (iD == 3) {
                            a0.a.f71p0 = true;
                            mainActivity.F = true;
                            fd.b.U(mainActivity);
                            com.drojian.pdfscanner.baselib.utils.c.e(mainActivity);
                            break;
                        }
                    }
                }
                break;
            case 1:
                alldocumentreader.office.viewer.filereader.pages.list.e eVar = (alldocumentreader.office.viewer.filereader.pages.list.e) obj2;
                i.g gVar = (i.g) obj;
                String str3 = alldocumentreader.office.viewer.filereader.pages.list.e.f806k;
                kotlin.jvm.internal.f.f(eVar, fd.b.t("EGgkc0Aw", "GnZRNvue"));
                kotlin.jvm.internal.f.f(gVar, fd.b.t("VmkaZW0=", "uoiSEFLZ"));
                lh.l<? super String, eh.d> lVar = eVar.f808h;
                if (lVar != null) {
                    lVar.invoke(gVar.d);
                }
                break;
            case 2:
                r rVar = (r) obj2;
                e0.d dVar = (e0.d) obj;
                kotlin.jvm.internal.f.f(rVar, fd.b.t("EGgkc0Aw", "reYl4Gjo"));
                kotlin.jvm.internal.f.f(dVar, fd.b.t("VmQPdGE=", "Y03PGsdo"));
                rVar.f898l.a(dVar);
                break;
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj2;
                TestDialogActivity testDialogActivity = (TestDialogActivity) obj;
                int i12 = TestDialogActivity.f972i;
                kotlin.jvm.internal.f.f(ref$IntRef, fd.b.t("QHIoYwt2KHJ2YSRsF2wjY2s=", "AdIzoUJc"));
                kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "2ZgqxXSU"));
                int i13 = ref$IntRef.element + 1;
                ref$IntRef.element = i13;
                int i14 = i13 % 3;
                if (i14 == 1) {
                    n.l.c(testDialogActivity);
                } else if (i14 == 2) {
                    n.l.b(false, testDialogActivity);
                } else {
                    n.l.f(false, testDialogActivity);
                }
                break;
        }
    }
}
