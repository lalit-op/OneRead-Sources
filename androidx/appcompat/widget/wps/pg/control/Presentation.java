package androidx.appcompat.widget.wps.pg.control;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.i;
import b2.d;
import g2.f;
import java.util.ArrayList;
import y2.c;

/* JADX INFO: loaded from: classes.dex */
public class Presentation extends FrameLayout implements i, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2727c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2.c f2728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f2729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f2730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c2.d f2731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PGPrintMode f2732i;

    public Presentation(WPSViewerActivity wPSViewerActivity, c2.d dVar, g gVar) {
        super(wPSViewerActivity);
        this.f2726b = -1;
        this.f2730g = gVar;
        this.f2731h = dVar;
        this.f2729f = new d(this);
        b2.c cVar = new b2.c(this);
        this.f2728e = cVar;
        this.f2732i = new PGPrintMode(wPSViewerActivity, gVar, dVar, cVar);
    }

    public Presentation(Context context) {
        super(context);
        this.f2726b = -1;
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void a() {
        f fVar = this.f2728e.f4698b;
        if (fVar != null) {
            fVar.c();
        }
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void b() {
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean c(String str) {
        return this.f2729f.c(str);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean d() {
        return this.f2729f.d();
    }

    @Override // y2.c
    public final void e() {
        PGPrintMode pGPrintMode = this.f2732i;
        pGPrintMode.g(pGPrintMode.getListView().getCurrentPageView(), null);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean f() {
        return this.f2729f.f();
    }

    public final void g() {
        synchronized (this) {
        }
    }

    public g getControl() {
        return this.f2730g;
    }

    public int getCurrentIndex() {
        return this.f2732i.getCurrentPageNumber() - 1;
    }

    public c2.f getCurrentSlide() {
        return this.f2732i.getCurrentPGSlide();
    }

    public b2.c getEditor() {
        return this.f2728e;
    }

    public d getFind() {
        return this.f2729f;
    }

    public int getFitSizeState() {
        return this.f2732i.getFitSizeState();
    }

    public float getFitZoom() {
        return this.f2732i.getFitZoom();
    }

    public c2.d getPGModel() {
        return this.f2731h;
    }

    public int getPageIndex() {
        return -1;
    }

    public Dimension getPageSize() {
        return this.f2731h.f4841c;
    }

    public int getRealSlideCount() {
        ArrayList arrayList = this.f2731h.f4840b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public i2.f getRenderersDoc() {
        return this.f2731h.f4839a;
    }

    public int getSlideCount() {
        return this.f2731h.f4842e;
    }

    public PGPrintMode getView() {
        return this.f2732i;
    }

    public float getZoom() {
        return this.f2732i.getZoom();
    }

    public int getmHeight() {
        return this.d;
    }

    public int getmWidth() {
        return this.f2727c;
    }

    public final boolean h() {
        synchronized (this) {
        }
        return false;
    }

    public final void i(int i10, boolean z10) {
        if (!z10) {
            this.f2730g.i().getClass();
        }
        if (i10 >= this.f2731h.f4842e) {
            return;
        }
        this.f2726b = i10;
        if (i10 < getRealSlideCount()) {
            this.f2732i.d.t(i10);
        } else {
            setViewVisible(false);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2725a = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f2727c = i10;
        this.d = i11;
        boolean z10 = this.f2725a;
        if (z10) {
            if (z10) {
                this.f2725a = false;
            }
            getFitZoom();
        }
    }

    public void setAnimationDuration(int i10) {
    }

    public void setFitSize(int i10) {
        this.f2732i.setFitSize(i10);
    }

    public void setViewVisible(boolean z10) {
        this.f2732i.setVisible(z10);
    }

    public void setmHeight(int i10) {
        this.d = i10;
    }

    public void setmWidth(int i10) {
        this.f2727c = i10;
    }
}
