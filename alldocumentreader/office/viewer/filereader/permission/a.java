package alldocumentreader.office.viewer.filereader.permission;

import a.g;
import a.i;
import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.f;
import android.app.Activity;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f914l = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d8.a f915k;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.permission.a$a, reason: collision with other inner class name */
    public static final class C0010a {
        public static a a(Activity activity, d8.a aVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "6o5vtbCS"));
            fd.b.t("CGk+dAFuKHI=", "OI2BJbXk");
            a aVar2 = new a(activity, aVar);
            aVar2.k();
            return aVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Activity activity, d8.a aVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("M2M8aUVpP3k=", "6xRH3Ksb"));
        fd.b.t("CGk+dAFuKHI=", "2XZyLpOE");
        this.f915k = aVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_manage_all_file_permission_explain;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_content);
        if (appCompatTextView != null) {
            String string = getContext().getString(R.string.allow_x_access_des, getContext().getString(R.string.one_read));
            kotlin.jvm.internal.f.e(string, fd.b.t("NG8adC14DS5XZT5TJ3JYbj0oJS4DdERppIDNdDRpFmd/UlpzPHIQblcuJW42X0NlO2ReKQ==", "tYWtHyBD"));
            m.u0(appCompatTextView, string);
        }
        View viewFindViewById = findViewById(R.id.tv_bt_negative);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.f(this, 15));
        }
        View viewFindViewById2 = findViewById(R.id.tv_bt_positive);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new g(this, 11));
        }
        setCancelable(false);
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f, android.app.Dialog
    public final void show() {
        super.show();
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMW1wMXInaRVzP29u", "MFtQluA1"), fd.b.t("AmUcbQxzKWk/bicxYl8baFx3", "bZYvddj5"));
    }
}
