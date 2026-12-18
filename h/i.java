package h;

import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f11684b;

    public /* synthetic */ i(m mVar, int i10) {
        this.f11683a = i10;
        this.f11684b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11683a;
        m mVar = this.f11684b;
        switch (i10) {
            case 0:
                kotlin.jvm.internal.f.f(mVar, fd.b.t("BmgHc0Ew", "5nmusovj"));
                mVar.m();
                break;
            default:
                kotlin.jvm.internal.f.f(mVar, fd.b.t("BmgHc0Ew", "WuO0Rg1H"));
                AppCompatTextView appCompatTextView = mVar.f11703w;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
