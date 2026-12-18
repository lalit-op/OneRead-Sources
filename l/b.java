package l;

import a.g;
import a.i;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.l;
import alldocumentreader.office.viewer.filereader.utils.f;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f13673o = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f13674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final InterfaceC0154b f13676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13677n;

    public static final class a {
        public static b a(Activity activity, int i10, InterfaceC0154b interfaceC0154b) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "6FyaLvtN"));
            fd.b.t("CGk+dAFuKHI=", "vRbXyYfw");
            b bVar = new b(activity, i10, interfaceC0154b);
            bVar.k();
            return bVar;
        }
    }

    /* JADX INFO: renamed from: l.b$b, reason: collision with other inner class name */
    public interface InterfaceC0154b {
        void e(Activity activity);

        void f(Activity activity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, int i10, InterfaceC0154b interfaceC0154b) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("WGM+aUVpEXk=", "u39J3egZ"));
        fd.b.t("CGk+dAFuKHI=", "eiYFnUut");
        this.f13674k = activity;
        this.f13675l = i10;
        this.f13676m = interfaceC0154b;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_invate_rate_us;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
        setOnDismissListener(new l.a(this, 0));
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    @SuppressLint({"StringFormatInvalid"})
    public final void i() {
        setCanceledOnTouchOutside(false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_content);
        if (appCompatTextView != null) {
            appCompatTextView.setText(getContext().getString(R.string.ask_like_app, getContext().getString(R.string.one_read)));
        }
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new g(this, 12));
        }
        View viewFindViewById2 = findViewById(R.id.tv_bt_positive);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 10));
        }
        View viewFindViewById3 = findViewById(R.id.tv_bt_negative);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new l(this, 8));
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f, android.app.Dialog
    public final void show() {
        super.show();
        String str = fd.b.t("E3MFXxZoNXdf", "ucU3MkW5") + this.f13675l;
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "rct0rpJO", str, "LW48dQ1yNCBAbz11cA==", "NWxYUX6D", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), str);
        if (Build.VERSION.SDK_INT < 27) {
            Window window = getWindow();
            kotlin.jvm.internal.f.c(window);
            window.setNavigationBarColor(this.f13674k.getResources().getColor(R.color.nav_bar_color));
        }
    }
}
