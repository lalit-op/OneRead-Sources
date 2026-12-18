package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity;
import android.content.Context;
import android.view.View;
import com.my.target.common.menu.MenuAction;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f452c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f450a = i10;
        this.f451b = obj;
        this.f452c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f450a;
        Object obj = this.f452c;
        Object obj2 = this.f451b;
        switch (i10) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) obj2;
                androidx.fragment.app.e eVar = (androidx.fragment.app.e) obj;
                kotlin.jvm.internal.f.f(homeFragment, fd.b.t("BmgHc0Ew", "dSsw9OFU"));
                kotlin.jvm.internal.f.f(eVar, fd.b.t("ZmM/bhtlQXQ=", "cfBPo9gy"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("Vm4ocjdpCCABMWpuPCBBZShtHnMDaVlu", "YQ7LXllL"), fd.b.t("DG8gZVUxEmNcbz5lC2MmaQVr", "BEdiGy8m"));
                View view2 = homeFragment.f418l0;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(alldocumentreader.office.viewer.filereader.data.b.x.a(eVar).f380a), alldocumentreader.office.viewer.filereader.data.b.A, true);
                break;
            case 1:
                n nVar = (n) obj2;
                Context context = (Context) obj;
                int i11 = n.f489m0;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("BmgHc0Ew", "9srdP5qt"));
                kotlin.jvm.internal.f.f(context, fd.b.t("QGMibhBlNXQ=", "wNcbtArP"));
                v6.a aVar = v6.a.f17007a;
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, fd.b.t("AWV0", "6SaaQCLD"), fd.b.t("AWUadAxuPXMPchl0Nl8LbFpjaw==", "RkRvN1o0"));
                androidx.fragment.app.e eVarA = nVar.A();
                if (eVarA != null) {
                    l.c cVarA = l.c.f13678s.a(context);
                    fd.b.t("BWM5aRJpOXk=", "8dOd8wl3");
                    cVarA.f13698p = 5;
                    String strT = fd.b.t("AGEaZTpzMm8nXx5pJWU=", "Yq03npLb");
                    fd.b.t("G3QLbSxk", "li5N9qb3");
                    String strT2 = fd.b.t("AGEaZQ==", "r2lAKlJ5");
                    fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                    fd.b.t("G3QLbSxk", "LJW00fLs");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT2, strT);
                    cVarA.v(eVarA, 1);
                    break;
                }
                break;
            case 2:
                TestDialogActivity testDialogActivity = (TestDialogActivity) obj2;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                int i12 = TestDialogActivity.f972i;
                kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "VM6ikyiJ"));
                kotlin.jvm.internal.f.f(ref$IntRef, fd.b.t("QGQobQVuKXNzbCRjaw==", "CRxzpybO"));
                int i13 = h.m.L;
                Integer numValueOf = Integer.valueOf(ref$IntRef.element % 3);
                fd.b.t("WGMiaU5pHnk=", "sM9V8j22");
                h.m mVar = new h.m(testDialogActivity, 2, null, numValueOf);
                mVar.k();
                mVar.show();
                ref$IntRef.element++;
                break;
            case 3:
                h0.a this$0 = (h0.a) obj2;
                h0.a.b this$1 = (h0.a.b) obj;
                int i14 = h0.a.b.f11723f;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                kotlin.jvm.internal.f.f(this$1, "this$1");
                this$0.f11720h.l(this$1.getAdapterPosition());
                break;
            default:
                ((com.my.target.g) obj2).a((MenuAction) obj, view);
                break;
        }
    }
}
