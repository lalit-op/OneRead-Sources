package androidx.appcompat.widget.wps.pg.control;

import android.R;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.widget.ProgressBar;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.g;
import b2.c;
import c2.d;
import c2.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PGPageListItem extends APageListItem {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f2709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ProgressBar f2710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f2711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f2712l;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ProgressBar progressBar;
            if (message.what != 1 || (progressBar = PGPageListItem.this.f2710j) == null) {
                return;
            }
            progressBar.setVisibility(4);
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            PGPageListItem pGPageListItem;
            int i10;
            ArrayList arrayList;
            super.handleMessage(message);
            do {
                pGPageListItem = PGPageListItem.this;
                d dVar = pGPageListItem.f2711k;
                if (dVar == null) {
                    break;
                }
                i10 = pGPageListItem.f2784b;
                arrayList = dVar.f4840b;
            } while (i10 >= (arrayList != null ? arrayList.size() : 0));
            if (pGPageListItem.f2710j != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                pGPageListItem.f2709i.sendMessage(messageObtain);
            }
            pGPageListItem.postInvalidate();
            APageListView aPageListView = pGPageListItem.f2786e;
            if (aPageListView != null) {
                if (pGPageListItem.f2784b == aPageListView.getCurrentPageNumber() - 1) {
                    APageListView aPageListView2 = pGPageListItem.f2786e;
                    aPageListView2.c(aPageListView2.getCurrentPageView(), null);
                }
                pGPageListItem.f2787f = false;
            }
        }
    }

    public PGPageListItem(APageListView aPageListView, g gVar, c cVar, int i10, int i11) {
        super(aPageListView, i10, i11);
        this.f2788g = gVar;
        this.f2711k = (d) aPageListView.getModel();
        this.f2712l = cVar;
        this.f2709i = new a(Looper.getMainLooper());
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void a() {
        postInvalidate();
        this.f2786e.c(this, null);
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void b() {
        this.f2786e = null;
        this.f2788g = null;
        this.f2711k = null;
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void d() {
        super.d();
        e2.a aVarG = e2.a.g();
        f fVarB = this.f2711k.b(this.f2784b);
        aVarG.getClass();
        e2.a.a(fVarB);
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void f() {
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void g(int i10, int i11, int i12) {
        super.g(i10, i11, i12);
        int i13 = this.f2784b;
        ArrayList arrayList = this.f2711k.f4840b;
        if (i13 < (arrayList != null ? arrayList.size() : 0)) {
            if (((int) (this.f2786e.getZoom() * 100.0f)) == 100 || (this.f2787f && i10 == 0)) {
                this.f2786e.c(this, null);
            }
            this.f2787f = false;
            ProgressBar progressBar = this.f2710j;
            if (progressBar != null) {
                progressBar.setVisibility(4);
                return;
            }
            return;
        }
        ProgressBar progressBar2 = this.f2710j;
        if (progressBar2 == null) {
            ProgressBar progressBar3 = new ProgressBar(getContext());
            this.f2710j = progressBar3;
            progressBar3.setIndeterminate(true);
            this.f2710j.setBackgroundResource(R.drawable.progress_horizontal);
            addView(this.f2710j);
            progressBar2 = this.f2710j;
        }
        progressBar2.setVisibility(0);
        HandlerThread handlerThread = new HandlerThread("PageIndex");
        handlerThread.start();
        new b(handlerThread.getLooper()).sendEmptyMessage(0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        f fVarB = this.f2711k.b(this.f2784b);
        if (fVarB != null) {
            e2.a.g().d(canvas, this.f2711k, this.f2712l, fVarB, this.f2786e.getZoom());
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (this.f2710j != null) {
            int width = i14 > this.f2786e.getWidth() ? ((this.f2786e.getWidth() - 60) / 2) - i10 : (i14 - 60) / 2;
            int height = i15 > this.f2786e.getHeight() ? ((this.f2786e.getHeight() - 60) / 2) - i11 : (i15 - 60) / 2;
            this.f2710j.layout(width, height, width + 60, height + 60);
        }
    }
}
