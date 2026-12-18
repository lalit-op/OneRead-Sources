package a;

import a5.p;
import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.main.n;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.e0;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle2;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSScrollHandle;
import alldocumentreader.office.viewer.filereader.viewer.wps.scroll.WPSViewerScrollHandleInter;
import android.text.TextPaint;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.exoplayer2.j1;
import com.my.target.common.MyTargetContentProvider;
import com.my.target.d1;
import com.my.target.h7;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f7a = i10;
        this.f8b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f7a;
        int i11 = 0;
        Object obj = this.f8b;
        switch (i10) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                MainActivity.a aVar = MainActivity.L;
                kotlin.jvm.internal.f.f(mainActivity, fd.b.t("EGgkc0Aw", "t83FIboj"));
                if (mainActivity.f11107b) {
                    mainActivity.b0(false);
                    return;
                }
                return;
            case 1:
                n nVar = (n) obj;
                int i12 = n.f489m0;
                kotlin.jvm.internal.f.f(nVar, fd.b.t("EGgkc0Aw", "jdnk4MVf"));
                AppCompatTextView appCompatTextView = nVar.f491h0;
                if (appCompatTextView != null) {
                    TextPaint paint = appCompatTextView.getPaint();
                    int width = (appCompatTextView.getWidth() - appCompatTextView.getPaddingLeft()) - appCompatTextView.getPaddingRight();
                    String string = appCompatTextView.getText().toString();
                    float f10 = width;
                    if (paint.measureText(string) > f10 && width != 0) {
                        try {
                            List<String> listM0 = kotlin.text.j.m0(string, new String[]{" "});
                            StringBuilder sb2 = new StringBuilder();
                            for (String str : listM0) {
                                float fMeasureText = paint.measureText(str);
                                if (i11 + fMeasureText <= f10) {
                                    sb2.append(str);
                                    i11 += (int) fMeasureText;
                                } else {
                                    sb2.append('\n' + str);
                                    i11 = (int) fMeasureText;
                                }
                                sb2.append(" ");
                            }
                            String string2 = sb2.toString();
                            kotlin.jvm.internal.f.e(string2, fd.b.t("CmU6VAF4OS5Ebx50JmkkZ04p", "6Q4lWsF2"));
                            string = kotlin.text.j.q0(kotlin.text.j.r0(string2).toString()).toString();
                        } catch (Throwable th2) {
                            fd.b.P(fd.b.t("F2Ysc3Q=", "vCltPbQW"), th2);
                        }
                        break;
                    }
                    appCompatTextView.setText(string);
                    return;
                }
                return;
            case 2:
                FileListActivity fileListActivity = (FileListActivity) obj;
                FileListActivity.a aVar2 = FileListActivity.O;
                kotlin.jvm.internal.f.f(fileListActivity, fd.b.t("EGgkc0Aw", "lIrEguBN"));
                SwipeRefreshLayout swipeRefreshLayout = fileListActivity.f554r;
                if (swipeRefreshLayout == null) {
                    return;
                }
                swipeRefreshLayout.setRefreshing(false);
                return;
            case 3:
                f8.b bVar = (f8.b) obj;
                String str2 = BaseViewerActivity.f1185g0;
                if (bVar != null) {
                    bVar.u0();
                    return;
                }
                return;
            case 4:
                BaseViewerActivity baseViewerActivity = (BaseViewerActivity) obj;
                String str3 = BaseViewerActivity.f1185g0;
                kotlin.jvm.internal.f.f(baseViewerActivity, fd.b.t("BmgHc0Ew", "lQy51aMY"));
                View view = baseViewerActivity.f1193i;
                if (view != null) {
                    view.setBackgroundColor(baseViewerActivity.getResources().getColor(R.color.bg_file_detail));
                    return;
                }
                return;
            case 5:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) obj;
                e0 e0Var = pDFPreviewActivity.t;
                if (e0Var != null) {
                    e0Var.setDisplayedViewIndex((int) PDFPreviewActivity.r.f1306a);
                    e0 e0Var2 = pDFPreviewActivity.t;
                    if (e0Var2 != null) {
                        e0Var2.setCurrentSearchBoxIdx(pDFPreviewActivity.f1255k0);
                    }
                    pDFPreviewActivity.x0();
                    return;
                }
                return;
            case 6:
                PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                pdfEditActivity.G0(pdfEditActivity.getString(R.string.nothing_to_save));
                return;
            case 7:
                int i13 = ZjScrollHandle2.f1420s;
                ((ZjScrollHandle2) obj).c();
                return;
            case 8:
                WPSScrollHandle wPSScrollHandle = (WPSScrollHandle) obj;
                int i14 = WPSScrollHandle.G;
                ProgressBar progressBar = wPSScrollHandle.f1491g;
                progressBar.clearAnimation();
                progressBar.setVisibility(4);
                wPSScrollHandle.f1490f.setVisibility(0);
                wPSScrollHandle.setScroll((wPSScrollHandle.A * 1.0f) / wPSScrollHandle.x);
                return;
            case 9:
                WPSViewerScrollHandleInter wPSViewerScrollHandleInter = (WPSViewerScrollHandleInter) obj;
                int i15 = WPSViewerScrollHandleInter.t;
                kotlin.jvm.internal.f.f(wPSViewerScrollHandleInter, fd.b.t("BmgHc0Ew", "Fw5XmTxs"));
                wPSViewerScrollHandleInter.f1538i = false;
                return;
            case 10:
                m0.a this$0 = (m0.a) obj;
                int i16 = m0.a.f14253g;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                m0.e.a.g(this$0);
                return;
            case 11:
                ((p) obj).getClass();
                Collections.emptyList();
                throw null;
            case 12:
                p8.k kVar = (p8.k) obj;
                kVar.getClass();
                kVar.d.a(new s6.b(kVar, 3));
                return;
            case 13:
                int i17 = j1.b.f6226b;
                ((j1) obj).c();
                return;
            case 14:
                Set<Integer> set = com.google.android.exoplayer2.source.hls.m.f6602f0;
                ((com.google.android.exoplayer2.source.hls.m) obj).D();
                return;
            case 15:
                ((MyTargetContentProvider) obj).lambda$onCreate$0();
                return;
            case 16:
                ((d1) obj).c();
                return;
            default:
                ((h7) obj).g();
                return;
        }
    }
}
