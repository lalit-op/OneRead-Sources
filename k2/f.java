package k2;

import androidx.appcompat.widget.wps.ss.control.Spreadsheet;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Spreadsheet f13217a;

    public f(Spreadsheet spreadsheet) {
        this.f13217a = spreadsheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Spreadsheet spreadsheet = this.f13217a;
        n2.d dVarK = spreadsheet.f2744j.k(spreadsheet.f2740f);
        spreadsheet.f2743i.h(1073741824, spreadsheet.f2742h + " : " + dVarK.f14686m);
        spreadsheet.f2743i.h(26, Boolean.FALSE);
        spreadsheet.f2743i.h(536870922, null);
        spreadsheet.postInvalidate();
    }
}
