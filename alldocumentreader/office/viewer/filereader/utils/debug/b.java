package alldocumentreader.office.viewer.filereader.utils.debug;

import android.widget.CompoundButton;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f8.a f981b;

    public /* synthetic */ b(f8.a aVar, int i10) {
        this.f980a = i10;
        this.f981b = aVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        int i10 = this.f980a;
        f8.a aVar = this.f981b;
        switch (i10) {
            case 0:
                DebugActivity debugActivity = (DebugActivity) aVar;
                int i11 = DebugActivity.f959c;
                kotlin.jvm.internal.f.f(debugActivity, fd.b.t("EGgkc0Aw", "3GeOyphg"));
                j.f998e.a(debugActivity).f1009c = z10;
                break;
            default:
                DebugBusinessActivity debugBusinessActivity = (DebugBusinessActivity) aVar;
                int i12 = DebugBusinessActivity.f960k;
                kotlin.jvm.internal.f.f(debugBusinessActivity, fd.b.t("BmgHc0Ew", "T0DUukIt"));
                LinearLayout linearLayout = debugBusinessActivity.f962e;
                if (linearLayout != null) {
                    linearLayout.setVisibility(z10 ? 0 : 8);
                }
                debugBusinessActivity.M();
                break;
        }
    }
}
