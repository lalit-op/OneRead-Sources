package androidx.appcompat.widget.wps.wp.control;

import android.graphics.Canvas;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.g;
import m3.j;
import m3.k;
import z0.c;

/* JADX INFO: loaded from: classes.dex */
public class WPPageListItem extends APageListItem {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f2891k;

    public WPPageListItem(APageListView aPageListView, g gVar, int i10, int i11) {
        super(aPageListView, i10, i11);
        this.f2889i = false;
        this.f2890j = true;
        this.f2788g = gVar;
        this.f2891k = (j) aPageListView.getModel();
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void a() {
        postInvalidate();
        APageListView aPageListView = this.f2786e;
        if (aPageListView != null) {
            aPageListView.c(this, null);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void b() {
        this.f2786e = null;
        this.f2788g = null;
        this.f2891k = null;
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void f() {
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void g(int i10, int i11, int i12) {
        super.g(i10, i11, i12);
        if (((int) (this.f2786e.getZoom() * 100.0f)) == 100 || (this.f2890j && i10 == 0)) {
            this.f2786e.c(this, null);
        }
        this.f2890j = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k kVarI = this.f2891k.I(this.f2784b);
        if (kVarI == null && this.f2889i == c.f19624f) {
            return;
        }
        float zoom = this.f2786e.getZoom();
        canvas.drawColor(c.f19624f ? -16777216 : -1);
        if (kVarI != null) {
            canvas.save();
            canvas.translate((-kVarI.f12660b) * zoom, (-kVarI.f12661c) * zoom);
            kVarI.J(0, 0, zoom, canvas);
            canvas.restore();
        }
        this.f2889i = c.f19624f;
    }
}
