package lib.zj.pdfeditor;

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import th.l;

/* JADX INFO: loaded from: classes2.dex */
public class PDFReflowView extends WebView implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ZjPDFCore f14073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Point f14074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14075c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f14077f;

    public class a {
    }

    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            PDFReflowView pDFReflowView = PDFReflowView.this;
            pDFReflowView.setScale(pDFReflowView.d);
        }
    }

    public PDFReflowView(Context context, ZjPDFCore zjPDFCore, Point point) {
        super(context);
        new Handler();
        this.f14073a = zjPDFCore;
        this.f14074b = point;
        this.d = 1.0f;
        this.f14076e = point.y;
        getSettings().setJavaScriptEnabled(true);
        addJavascriptInterface(new a(), "HTMLOUT");
        setWebViewClient(new b());
    }

    @Override // lib.zj.pdfeditor.f
    public final void a() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void b() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void c() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void d() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void e(float f10, float f11, float f12, float f13) {
    }

    @Override // lib.zj.pdfeditor.f
    public final boolean f() {
        return false;
    }

    @Override // lib.zj.pdfeditor.f
    public final LinkInfo g(float f10, float f11) {
        return null;
    }

    @Override // lib.zj.pdfeditor.f
    public int getAcceptModeToPageView() {
        return -1;
    }

    @Override // lib.zj.pdfeditor.f
    public int getPage() {
        return this.f14075c;
    }

    @Override // lib.zj.pdfeditor.f
    public final void h() {
    }

    @Override // lib.zj.pdfeditor.f
    public final boolean i(Annotation.Type type) {
        return false;
    }

    @Override // lib.zj.pdfeditor.f
    public final void j(float f10, float f11) {
    }

    @Override // lib.zj.pdfeditor.f
    public final void k() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void l() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void m() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void n() {
    }

    @Override // lib.zj.pdfeditor.f
    public final Hit o(float f10, float f11) {
        return Hit.Nothing;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.MeasureSpec.getMode(i10) != 0 ? View.MeasureSpec.getSize(i10) : this.f14074b.x, View.MeasureSpec.getMode(i11) != 0 ? View.MeasureSpec.getSize(i11) : this.f14076e);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // lib.zj.pdfeditor.f
    public final void p() {
    }

    @Override // lib.zj.pdfeditor.f
    public final void q() {
    }

    @Override // lib.zj.pdfeditor.f
    public void setAcceptModeToPageView(int i10) {
    }

    @Override // lib.zj.pdfeditor.f
    public void setChangeReporter(Runnable runnable) {
    }

    @Override // lib.zj.pdfeditor.f
    public void setLinkHighlighting(boolean z10) {
    }

    @Override // lib.zj.pdfeditor.f
    public void setScale(float f10) {
        this.d = f10;
        loadUrl("javascript:document.getElementById('content').style.zoom=\"" + ((int) (this.d * 100.0f)) + "%\"");
        loadUrl("javascript:elem=document.getElementById('content');window.HTMLOUT.reportContentHeight(" + this.f14074b.x + "*elem.offsetHeight/elem.offsetWidth)");
    }

    @Override // lib.zj.pdfeditor.f
    public void setSearchBoxes(RectF[] rectFArr) {
    }
}
