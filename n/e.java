package n;

import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import android.os.CountDownTimer;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GuideLayout f14638a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(GuideLayout guideLayout) {
        super(600000L, 100L);
        this.f14638a = guideLayout;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        GuideLayout guideLayout = this.f14638a;
        if (guideLayout.f1095m) {
            View view = guideLayout.d;
            if (view != null && view.getWidth() == guideLayout.f1093k) {
                View view2 = guideLayout.d;
                if (view2 != null && view2.getHeight() == guideLayout.f1094l) {
                    return;
                }
            }
            guideLayout.postInvalidate();
        }
    }
}
