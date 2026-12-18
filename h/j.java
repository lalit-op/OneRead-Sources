package h;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.splash.DarkBlankActivity;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.my.target.b4;
import com.my.target.common.MyTargetManager;
import java.util.Iterator;
import java.util.Map;
import lib.zj.pdfeditor.PageView;
import u9.v;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11686b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f11685a = i10;
        this.f11686b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11685a;
        Object obj = this.f11686b;
        switch (i10) {
            case 0:
                m mVar = (m) obj;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("BmgHc0Ew", "YaXdZYew"));
                AppCompatImageView appCompatImageView = mVar.x;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
                AppCompatTextView appCompatTextView = mVar.f11703w;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(8);
                    break;
                }
                break;
            case 1:
                alldocumentreader.office.viewer.filereader.pages.list.a aVar = (alldocumentreader.office.viewer.filereader.pages.list.a) obj;
                kotlin.jvm.internal.f.f(aVar, fd.b.t("BmgHc0Ew", "689Hf5wD"));
                aVar.f792g = false;
                break;
            case 2:
                DarkBlankActivity darkBlankActivity = (DarkBlankActivity) obj;
                int i11 = DarkBlankActivity.f927b;
                kotlin.jvm.internal.f.f(darkBlankActivity, fd.b.t("BmgHc0Ew", "5j8dB34g"));
                darkBlankActivity.finish();
                break;
            case 3:
                NaviLastPageView naviLastPageView = (NaviLastPageView) obj;
                int i12 = NaviLastPageView.f1107p;
                kotlin.jvm.internal.f.f(naviLastPageView, fd.b.t("BWgPc1Yw", "D7qfrZqC"));
                if (!naviLastPageView.f1116j) {
                    naviLastPageView.c();
                } else {
                    naviLastPageView.f1117k = true;
                }
                break;
            case 4:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("PGgkcxIw", "LoHM6b8w"));
                FakeLoadingProgressBar fakeLoadingProgressBar = baseViewerActivity.f1205v;
                if (fakeLoadingProgressBar != null) {
                    fakeLoadingProgressBar.f1080c = 100;
                    fakeLoadingProgressBar.invalidate();
                    fakeLoadingProgressBar.postDelayed(new a.c(fakeLoadingProgressBar, 5), 200L);
                }
                break;
            case 5:
                PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                pdfEditActivity.G0(pdfEditActivity.getString(R.string.all_reader1_save_failed_insufficient));
                break;
            case 6:
                int i13 = ZjScrollHandle2.f1420s;
                ((ZjScrollHandle2) obj).c();
                break;
            case 7:
                WPSViewerActivity wPSViewerActivity = (WPSViewerActivity) obj;
                int i14 = WPSViewerActivity.O0;
                kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("EGgkc0Aw", "Q4kVM6Xw"));
                wPSViewerActivity.A0();
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter = wPSViewerActivity.f1452j0;
                if (wPSViewerScrollHandleInter != null) {
                    wPSViewerActivity.D0(wPSViewerScrollHandleInter.getCurrentPageNum());
                }
                break;
            case 8:
                ((WPSScrollHandle) obj).f1490f.requestLayout();
                break;
            case 9:
                m0.b this$0 = (m0.b) obj;
                int i15 = m0.b.f14257l;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                m0.e.a.g(this$0);
                break;
            case 10:
                DefaultDrmSessionManager.d dVar = (DefaultDrmSessionManager.d) obj;
                if (!dVar.f6048c) {
                    DrmSession drmSession = dVar.f6047b;
                    if (drmSession != null) {
                        drmSession.c(dVar.f6046a);
                    }
                    DefaultDrmSessionManager.this.f6034n.remove(dVar);
                    dVar.f6048c = true;
                    break;
                }
                break;
            case 11:
                Map<String, String> map = v.M;
                ((v) obj).z();
                break;
            case 12:
                com.google.android.exoplayer2.source.hls.m mVar2 = (com.google.android.exoplayer2.source.hls.m) obj;
                mVar2.C = true;
                mVar2.D();
                break;
            case 13:
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
                Surface surface = sphericalGLSurfaceView.f6871h;
                if (surface != null) {
                    Iterator<SphericalGLSurfaceView.b> it = sphericalGLSurfaceView.f6865a.iterator();
                    while (it.hasNext()) {
                        it.next().v();
                    }
                }
                SurfaceTexture surfaceTexture = sphericalGLSurfaceView.f6870g;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                sphericalGLSurfaceView.f6870g = null;
                sphericalGLSurfaceView.f6871h = null;
                break;
            case 14:
                ((b4) obj).s();
                break;
            case 15:
                MyTargetManager.lambda$initSdk$0((Context) obj);
                break;
            default:
                Point point = PageView.f14079b0;
                ((PageView) obj).J(true, false);
                break;
        }
    }
}
