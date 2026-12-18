package s;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class a extends alldocumentreader.office.viewer.filereader.utils.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f15898n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f15899k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatTextView f15900l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AppCompatTextView f15901m;

    /* JADX INFO: renamed from: s.a$a, reason: collision with other inner class name */
    public static final class C0191a {
        public static a a(Activity activity, b bVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "COWXBNF2"));
            fd.b.t("D2k5dFNuXHI=", "ICcJ699m");
            a aVar = new a(activity, bVar);
            aVar.k();
            return aVar;
        }
    }

    public interface b {
        void b();

        void onCancel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Activity activity, b bVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "GuhFIlOT"));
        fd.b.t("DmkAdANuKXI=", "MsbsfL7Q");
        this.f15899k = bVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_dark;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        this.f15900l = (AppCompatTextView) findViewById(R.id.tv_bt_try);
        this.f15901m = (AppCompatTextView) findViewById(R.id.tv_bt_later);
        AppCompatTextView appCompatTextView = this.f15900l;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new a.f(this, 18));
        }
        AppCompatTextView appCompatTextView2 = this.f15901m;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new a.g(this, 17));
        }
    }

    @Override // com.google.android.material.bottomsheet.a, b0.p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setNavigationBarColor(Color.parseColor(fd.b.t("UTJZMl0yRA==", "60Yy4fsG")));
    }
}
