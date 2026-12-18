package alldocumentreader.office.viewer.filereader.pages;

import android.os.Build;
import android.view.View;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileListActivity f751b;

    public /* synthetic */ l(FileListActivity fileListActivity, int i10) {
        this.f750a = i10;
        this.f751b = fileListActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        int i10 = this.f750a;
        boolean z10 = false;
        FileListActivity fileListActivity = this.f751b;
        switch (i10) {
            case 0:
                FileListActivity.a aVar = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("MGhacxUw", "i7D31npz"));
                alldocumentreader.office.viewer.filereader.pages.list.i iVar = fileListActivity.A;
                if (iVar != null && iVar.j()) {
                    z10 = true;
                }
                if (z10) {
                    alldocumentreader.office.viewer.filereader.pages.list.i iVar2 = fileListActivity.A;
                    if (iVar2 != null) {
                        iVar2.e();
                    }
                } else {
                    a.m.F(fileListActivity.f560z, 21);
                    alldocumentreader.office.viewer.filereader.pages.list.i iVar3 = fileListActivity.A;
                    if (iVar3 != null) {
                        iVar3.m();
                    }
                }
                fileListActivity.Y(true);
                break;
            default:
                FileListActivity.a aVar2 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("BmgHc0Ew", "lOa25x3X"));
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 30) {
                    str = "Jmxl";
                    str2 = "QfCTAA9o";
                } else {
                    str = "TWVu";
                    str2 = "Bi9xnGkp";
                }
                String strConcat = fd.b.t("Gm8DZTpuNXQ5Yx1fMGwBY1hf", "u0ymZfDs").concat(fd.b.t(str, str2));
                String strE = a.a.e("G3QLbSxk", "SJnrF1rs", strConcat, "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs");
                v6.a aVar3 = v6.a.f17007a;
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar3, strE, strConcat);
                if (i11 >= 30) {
                    z0 z0Var = fileListActivity.N;
                    if (z0Var != null) {
                        z0Var.N(null);
                    }
                    fileListActivity.N = fd.b.L(fileListActivity, null, new FileListActivity$autoCheckPermission$1(fileListActivity, null), 3);
                    alldocumentreader.office.viewer.filereader.utils.o.l(fileListActivity);
                    break;
                } else {
                    String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                    int iD = com.drojian.pdfscanner.baselib.utils.c.d(fileListActivity, 201, true);
                    if (iD == 1) {
                        alldocumentreader.office.viewer.filereader.data.b.a aVar4 = alldocumentreader.office.viewer.filereader.data.b.x;
                        if (!com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVar4.a(fileListActivity).f380a).a(alldocumentreader.office.viewer.filereader.data.b.U, false)) {
                            String strT = fd.b.t("EW8cZQ==", "qJI42ajP");
                            String strT2 = fd.b.t("PWU6bVtzMWlfbhVzO29GXzxpBXN0", "EdMH2Bg1");
                            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                            fd.b.t("G3QLbSxk", "LJW00fLs");
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar3, strT, strT2);
                            aVar4.a(fileListActivity).l();
                        }
                        break;
                    } else if (iD == 2) {
                        com.drojian.pdfscanner.baselib.utils.c.d(fileListActivity, 201, false);
                        break;
                    } else if (iD == 3) {
                        com.drojian.pdfscanner.baselib.utils.c.e(fileListActivity);
                        break;
                    }
                }
                break;
        }
    }
}
