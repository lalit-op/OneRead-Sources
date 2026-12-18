package alldocumentreader.office.viewer.filereader.utils.debug;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f8.a f983b;

    public /* synthetic */ c(f8.a aVar, int i10) {
        this.f982a = i10;
        this.f983b = aVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        int i10 = this.f982a;
        f8.a aVar = this.f983b;
        switch (i10) {
            case 0:
                DebugActivity debugActivity = (DebugActivity) aVar;
                int i11 = DebugActivity.f959c;
                kotlin.jvm.internal.f.f(debugActivity, fd.b.t("EGgkc0Aw", "nvwDEDmn"));
                j jVarA = j.f998e.a(debugActivity);
                jVarA.f1008b = Boolean.valueOf(z10);
                com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(jVarA.f1007a), j.f1000g, z10);
                break;
            default:
                DebugBusinessActivity debugBusinessActivity = (DebugBusinessActivity) aVar;
                int i12 = DebugBusinessActivity.f960k;
                kotlin.jvm.internal.f.f(debugBusinessActivity, fd.b.t("BmgHc0Ew", "5Dotno09"));
                debugBusinessActivity.M();
                break;
        }
    }
}
