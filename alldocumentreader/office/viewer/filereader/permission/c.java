package alldocumentreader.office.viewer.filereader.permission;

import a.e;
import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.f;
import android.app.Activity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f919m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d8.a f921l;

    public static final class a {
        public static c a(Activity activity, d8.a aVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "mmX8cl0O"));
            fd.b.t("CGk+dAFuKHI=", "uMrczTmP");
            c cVar = new c(activity, aVar);
            cVar.k();
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Activity activity, d8.a aVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("M2NGaRVpOnk=", "LTR2cNqw"));
        fd.b.t("PmlAdAtuLnI=", "4dR3nK9c");
        this.f920k = activity;
        this.f921l = aVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_storage_permission_to_setting_explain;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_content);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.tv_bt_negative);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.tv_bt_positive);
        if (appCompatTextView != null) {
            Activity activity = this.f920k;
            String string = activity.getString(R.string.allow_x_access_des, activity.getString(R.string.one_read));
            kotlin.jvm.internal.f.e(string, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczly0oDAdARpPGdaUkBzEXIzbjcuF242XxplUmQbKQ==", "0fvRjp1C"));
            m.u0(appCompatTextView, string);
        }
        int i10 = 11;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, i10));
        }
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new e(this, i10));
        }
        setCancelable(false);
    }
}
