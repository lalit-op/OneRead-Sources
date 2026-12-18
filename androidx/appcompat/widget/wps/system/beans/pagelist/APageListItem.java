package androidx.appcompat.widget.wps.system.beans.pagelist;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.system.beans.CalloutView.CalloutView;
import androidx.appcompat.widget.wps.system.g;
import y2.c;

/* JADX INFO: loaded from: classes.dex */
public class APageListItem extends ViewGroup implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2785c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public APageListView f2786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f2788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CalloutView f2789h;

    public APageListItem(APageListView aPageListView, int i10, int i11) {
        super(aPageListView.getContext());
        this.f2787f = true;
        this.f2786e = aPageListView;
        this.f2785c = i10;
        this.d = i11;
        setBackgroundColor(-1);
    }

    public void a() {
    }

    public void b() {
        this.f2786e = null;
    }

    public final void c() {
        if (this.f2789h == null) {
            this.f2789h = new CalloutView(this.f2786e.getContext(), this.f2788g, this);
        }
    }

    public void d() {
        this.f2783a = true;
        this.f2784b = 0;
        if (this.f2785c == 0 || this.d == 0) {
            this.f2785c = this.f2786e.getWidth();
            this.d = this.f2786e.getHeight();
        }
    }

    @Override // y2.c
    public final void e() {
        APageListView aPageListView = this.f2786e;
        aPageListView.o(aPageListView.getCurrentPageView());
    }

    public void f() {
    }

    public void g(int i10, int i11, int i12) {
        this.f2783a = false;
        this.f2784b = i10;
        this.f2785c = i11;
        this.d = i12;
        CalloutView calloutView = this.f2789h;
        if (calloutView != null) {
            calloutView.setIndex(i10);
            return;
        }
        if (this.f2788g.c().b().f18839c.get(Integer.valueOf(i10)) == null) {
            return;
        }
        c();
    }

    public g getControl() {
        return this.f2788g;
    }

    public int getPageHeight() {
        return this.d;
    }

    public int getPageIndex() {
        return this.f2784b;
    }

    public int getPageWidth() {
        return this.f2785c;
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        CalloutView calloutView = this.f2789h;
        if (calloutView != null) {
            calloutView.setZoom(this.f2786e.getZoom());
            this.f2789h.layout(0, 0, i12 - i10, i13 - i11);
            this.f2789h.bringToFront();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.MeasureSpec.getMode(i10) == 0 ? this.f2785c : View.MeasureSpec.getSize(i10), View.MeasureSpec.getMode(i11) == 0 ? this.d : View.MeasureSpec.getSize(i11));
    }

    public void setLinkHighlighting(boolean z10) {
    }
}
