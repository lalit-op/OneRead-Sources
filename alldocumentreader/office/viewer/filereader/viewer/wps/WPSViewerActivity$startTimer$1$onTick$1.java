package alldocumentreader.office.viewer.filereader.viewer.wps;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.app.Dialog;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$startTimer$1$onTick$1", f = "WPSViewerActivity.kt", l = {}, m = "invokeSuspend")
public final class WPSViewerActivity$startTimer$1$onTick$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ WPSViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPSViewerActivity$startTimer$1$onTick$1(WPSViewerActivity wPSViewerActivity, kotlin.coroutines.c<? super WPSViewerActivity$startTimer$1$onTick$1> cVar) {
        super(2, cVar);
        this.this$0 = wPSViewerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new WPSViewerActivity$startTimer$1$onTick$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((WPSViewerActivity$startTimer$1$onTick$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2Yscigga2kndl5rIidSdwd0DSA5byJvDXQ6bmU=", "LI1GPSEd"));
        }
        rb.a.n0(obj);
        int iA0 = this.this$0.a0();
        WPSViewerActivity wPSViewerActivity = this.this$0;
        if (iA0 == wPSViewerActivity.q0) {
            long j10 = wPSViewerActivity.f1459s0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = j11 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            if (Math.abs(j10 - jCurrentTimeMillis) > 2000) {
                WPSViewerActivity wPSViewerActivity2 = this.this$0;
                wPSViewerActivity2.x = true;
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity2.f1452j0;
                if (wPSViewerScrollHandleInter != null) {
                    wPSViewerScrollHandleInter.f1533c = true;
                    WPSScrollHandle2 wPSScrollHandle2 = wPSViewerScrollHandleInter.f1532b;
                    if (wPSScrollHandle2 != null) {
                        wPSScrollHandle2.f1529v = true;
                    }
                }
                s.b bVar = wPSViewerActivity2.J;
                if (bVar != null) {
                    bVar.z0(true);
                }
                this.this$0.C0();
            }
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j12) {
                jCurrentTimeMillis2 = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            wPSViewerActivity.f1459s0 = jCurrentTimeMillis2;
            WPSViewerActivity wPSViewerActivity3 = this.this$0;
            wPSViewerActivity3.x = false;
            WPSViewerScrollHandleInter wPSViewerScrollHandleInter2 = wPSViewerActivity3.f1452j0;
            if (wPSViewerScrollHandleInter2 != null) {
                wPSViewerScrollHandleInter2.f1533c = false;
                WPSScrollHandle2 wPSScrollHandle3 = wPSViewerScrollHandleInter2.f1532b;
                if (wPSScrollHandle3 != null) {
                    wPSScrollHandle3.f1529v = false;
                }
            }
            wPSViewerActivity3.q0 = wPSViewerActivity3.a0();
            WPSViewerActivity wPSViewerActivity4 = this.this$0;
            s.b bVar2 = wPSViewerActivity4.J;
            if (bVar2 != null) {
                int i10 = wPSViewerActivity4.q0;
                Dialog dialog = bVar2.f3693g0;
                if (dialog != null && dialog.isShowing()) {
                    bVar2.q0 = i10;
                    AppCompatEditText appCompatEditText = bVar2.f15903l0;
                    if (appCompatEditText != null) {
                        appCompatEditText.setHint(bVar2.M(R.string.enter_page_num, fd.b.t("MQ==", "mV87PwVY"), String.valueOf(i10)));
                    }
                }
            }
        }
        WPSViewerActivity wPSViewerActivity5 = this.this$0;
        WPSViewerScrollHandleInter wPSViewerScrollHandleInter3 = wPSViewerActivity5.f1452j0;
        if (wPSViewerScrollHandleInter3 != null) {
            wPSViewerScrollHandleInter3.setPageCount(wPSViewerActivity5.q0);
        }
        WPSViewerActivity.t0(this.this$0);
        return eh.d.f10775a;
    }
}
