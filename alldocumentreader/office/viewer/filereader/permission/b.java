package alldocumentreader.office.viewer.filereader.permission;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.d;
import alldocumentreader.office.viewer.filereader.main.l;
import alldocumentreader.office.viewer.filereader.utils.f;
import android.app.Activity;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f916m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d8.a f918l;

    public static final class a {
        public static b a(Activity activity, d8.a aVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "EU3LxBUw"));
            fd.b.t("CGk+dAFuKHI=", "kFjmtFCI");
            b bVar = new b(activity, aVar);
            bVar.k();
            return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, d8.a aVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "U6IlLCtj"));
        fd.b.t("HmkddABuP3I=", "UgG4cbMS");
        this.f917k = activity;
        this.f918l = aVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_storage_permission_explain;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_content);
        if (appCompatTextView != null) {
            Activity activity = this.f917k;
            String string = activity.getString(R.string.allow_x_access_des, activity.getString(R.string.one_read));
            kotlin.jvm.internal.f.e(string, fd.b.t("BWM5aRJpOXkeZyh0B3Q4aQhnflJscwdygYCXdDNpN2dMUmNzEHIkblcuIm4xXzhlB2R/KQ==", "AVRAc1AY"));
            m.u0(appCompatTextView, string);
        }
        View viewFindViewById = findViewById(R.id.tv_bt_negative);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new d(this, 9));
        }
        View viewFindViewById2 = findViewById(R.id.tv_bt_positive);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new l(this, 7));
        }
        setCancelable(false);
    }
}
