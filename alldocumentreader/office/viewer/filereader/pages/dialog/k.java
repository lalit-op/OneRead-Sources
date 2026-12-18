package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k extends f8.b {
    public static final /* synthetic */ int r0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public List<e0.d> f672l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public f8.a f673m0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f675o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public l f676p0;
    public final LinkedHashMap q0 = new LinkedHashMap();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final Handler f674n0 = new Handler(Looper.getMainLooper());

    public static final class a {
        public static k a(List list, RecycleBinActivity recycleBinActivity, l lVar) {
            fd.b.t("AmkhZSlvKWVcTCRzdA==", "fQ8tjZkN");
            kotlin.jvm.internal.f.f(recycleBinActivity, fd.b.t("WWMyaSNpHnk=", "rj8FUjH8"));
            fd.b.t("NmlCdCJuFHI=", "37Z1Gqg3");
            k kVar = new k();
            kVar.f672l0 = list;
            kVar.f673m0 = recycleBinActivity;
            kVar.f676p0 = lVar;
            return kVar;
        }
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.q0.clear();
    }

    @Override // f8.b, androidx.fragment.app.c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kotlin.jvm.internal.f.f(dialogInterface, fd.b.t("FmkPbApn", "0FVs0btr"));
        super.onDismiss(dialogInterface);
        l lVar = this.f676p0;
        if (lVar != null) {
            lVar.a();
        }
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_file_recycle_delete_confirm;
    }

    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        fd.b.t("AG8BdA==", "9ncQFSYq");
        fd.b.t("B28jdAF4dA==", "6UDy6V11");
        View viewFindViewById = view.findViewById(R.id.tv_bt_positive);
        View viewFindViewById2 = view.findViewById(R.id.tv_bt_negative);
        Group group = (Group) view.findViewById(R.id.group_loading);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new j(0, this, group));
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 5));
        }
    }

    public final void z0(lh.a<eh.d> aVar) {
        if (this.f675o0 <= 0) {
            return;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - this.f675o0);
        if (jAbs < 500) {
            this.f674n0.postDelayed(new alldocumentreader.office.viewer.filereader.main.a(1, this, aVar), ((long) 500) - jAbs);
        } else {
            u0();
            aVar.invoke();
        }
    }
}
