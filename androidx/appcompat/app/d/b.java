package androidx.appcompat.app.d;

import a.e;
import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.f;
import android.app.Activity;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1689m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f1690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC0012b f1691l;

    public static final class a {
        public static b a(Activity activity, InterfaceC0012b interfaceC0012b) {
            kotlin.jvm.internal.f.f(activity, "activity");
            b bVar = new b(activity, interfaceC0012b);
            bVar.k();
            return bVar;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.d.b$b, reason: collision with other inner class name */
    public interface InterfaceC0012b {
        void onClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, InterfaceC0012b interfaceC0012b) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, "activity");
        this.f1690k = activity;
        this.f1691l = interfaceC0012b;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.dialog_sd_permission;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_tip_one);
        Activity activity = this.f1690k;
        if (appCompatTextView != null) {
            String string = activity.getString(R.string.sd_card_access_step_1_format);
            kotlin.jvm.internal.f.e(string, "activity.getString(R.string.sd_card_access_step_1_format)");
            m.u0(appCompatTextView, string);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.tv_tip_two);
        if (appCompatTextView2 != null) {
            String string2 = activity.getString(R.string.sd_card_access_step_2_format);
            kotlin.jvm.internal.f.e(string2, "activity.getString(R.string.sd_card_access_step_2_format)");
            m.u0(appCompatTextView2, string2);
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) findViewById(R.id.tv_grant_access);
        if (appCompatTextView3 == null) {
            return;
        }
        appCompatTextView3.setOnClickListener(new e(this, 20));
    }
}
