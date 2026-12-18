package alldocumentreader.office.viewer.filereader.viewer.wps;

import alldocumentreader.office.viewer.filereader.utils.debug.i;
import alldocumentreader.office.viewer.filereader.view.GoToPageView;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WPSViewerActivity f1476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1477b;

    public d(WPSViewerActivity wPSViewerActivity, int i10) {
        this.f1476a = wPSViewerActivity;
        this.f1477b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WPSViewerActivity wPSViewerActivity = this.f1476a;
        int iA0 = wPSViewerActivity.a0();
        int i10 = this.f1477b;
        if (i10 > iA0) {
            if (wPSViewerActivity.J0 == null) {
                GoToPageView goToPageView = new GoToPageView(wPSViewerActivity, null, 6, 0);
                View viewFindViewById = wPSViewerActivity.findViewById(R.id.content);
                kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("FGkAZDNpP3cSeTFke2EGZEFvW2RtUmNpJS4Tb190PG4GKQ==", "Ap1YCS5R"));
                fd.b.t("AmEcZQt0", "dR5t7YZo");
                goToPageView.f1082a.setText(goToPageView.getContext().getString(alldocumentreader.office.viewer.filereader.R.string.all_reader1_going_to_page_x, String.valueOf(i10)));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                ((FrameLayout) viewFindViewById).addView(goToPageView, layoutParams);
                wPSViewerActivity.J0 = goToPageView;
            }
            wPSViewerActivity.A.postDelayed(this, 100L);
            return;
        }
        GoToPageView goToPageView2 = wPSViewerActivity.J0;
        if (goToPageView2 != null) {
            ViewParent parent = goToPageView2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(goToPageView2);
            }
        }
        wPSViewerActivity.J0 = null;
        wPSViewerActivity.n0(i10);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        long j11 = jCurrentTimeMillis - wPSViewerActivity.B0;
        i iVar = i.f997a;
        String str = fd.b.t("P1QkbQEgPnRRdCRzIGkpXQVsP2MpIB1hOmkFYT1ldm8KbDQgWSA=", "xFTrLbIV") + j11;
        iVar.getClass();
        i.a(wPSViewerActivity, str);
    }
}
