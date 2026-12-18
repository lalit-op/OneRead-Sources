package androidx.appcompat.widget.wps.pdf;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.wps.fc.pdf.PDFLib;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import g2.g;
import z1.d;
import z1.e;

/* JADX INFO: loaded from: classes.dex */
public class PDFPageListItem extends APageListItem {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f2681v = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2683j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2684k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2685l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f2686m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bitmap f2687n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f2688o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z1.c f2689p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d f2690q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f2691r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f2692s;
    public final PDFLib t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ProgressBar f2693u;

    public class a extends ImageView {
        public a(Context context) {
            super(context);
        }

        @Override // android.widget.ImageView, android.view.View
        public final boolean isOpaque() {
            return true;
        }

        @Override // android.widget.ImageView, android.view.View
        public final void onDraw(Canvas canvas) {
            try {
                super.onDraw(canvas);
            } catch (Exception unused) {
            }
        }
    }

    public class b extends g<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2694a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ APageListItem f2696c;

        public b(int i10, APageListItem aPageListItem) {
            this.f2695b = i10;
            this.f2696c = aPageListItem;
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            PDFPageListItem pDFPageListItem = PDFPageListItem.this;
            try {
                if (pDFPageListItem.f2687n == null) {
                    return null;
                }
                Thread.sleep(pDFPageListItem.f2784b == pDFPageListItem.f2786e.getCurrentPageNumber() + (-1) ? 500L : 1000L);
                if (this.f2694a) {
                    return null;
                }
                PDFLib pDFLib = pDFPageListItem.t;
                Bitmap bitmap = pDFPageListItem.f2687n;
                pDFLib.drawPageSync(bitmap, pDFPageListItem.f2784b, bitmap.getWidth(), pDFPageListItem.f2687n.getHeight(), 0, 0, pDFPageListItem.f2687n.getWidth(), pDFPageListItem.f2687n.getHeight(), 1);
                return pDFPageListItem.f2687n;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            this.f2694a = true;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            ProgressBar progressBar;
            Bitmap bitmap = (Bitmap) obj;
            PDFPageListItem pDFPageListItem = PDFPageListItem.this;
            try {
                int i10 = PDFPageListItem.f2681v;
                pDFPageListItem.f2783a = false;
                pDFPageListItem.f2682i = true;
                if (pDFPageListItem.f2786e != null && (progressBar = pDFPageListItem.f2693u) != null) {
                    progressBar.setVisibility(4);
                }
                pDFPageListItem.f2786e.setDoRequstLayout(false);
                pDFPageListItem.f2686m.setImageBitmap(pDFPageListItem.f2687n);
                pDFPageListItem.f2786e.setDoRequstLayout(true);
                pDFPageListItem.invalidate();
                APageListView aPageListView = pDFPageListItem.f2786e;
                if (aPageListView != null) {
                    int zoom = (int) (aPageListView.getZoom() * 100.0f);
                    int i11 = this.f2695b;
                    if ((zoom == 100 || (pDFPageListItem.f2787f && i11 == 0)) && bitmap != null) {
                        if (pDFPageListItem.f2787f && i11 == 0) {
                            APageListView aPageListView2 = pDFPageListItem.f2786e;
                            aPageListView2.o(aPageListView2.getCurrentPageView());
                        } else {
                            pDFPageListItem.f2786e.c(this.f2696c, pDFPageListItem.f2687n);
                        }
                    }
                    pDFPageListItem.f2787f = false;
                    if (pDFPageListItem.f2683j) {
                        pDFPageListItem.f2788g.h(22, Boolean.TRUE);
                    }
                }
            } catch (NullPointerException unused) {
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            PDFPageListItem pDFPageListItem = PDFPageListItem.this;
            pDFPageListItem.f2686m.setImageBitmap(null);
            ProgressBar progressBar = pDFPageListItem.f2693u;
            if (progressBar != null) {
                progressBar.setVisibility(0);
                return;
            }
            ProgressBar progressBar2 = new ProgressBar(pDFPageListItem.getContext());
            pDFPageListItem.f2693u = progressBar2;
            progressBar2.setIndeterminate(true);
            pDFPageListItem.f2693u.setBackgroundResource(R.drawable.progress_horizontal);
            pDFPageListItem.addView(pDFPageListItem.f2693u);
            pDFPageListItem.f2693u.setVisibility(0);
        }
    }

    public class c extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ APageListItem f2697a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, APageListItem aPageListItem) {
            super(context);
            this.f2697a = aPageListItem;
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int i10 = PDFPageListItem.f2681v;
            PDFPageListItem pDFPageListItem = PDFPageListItem.this;
            z1.b bVar = (z1.b) pDFPageListItem.f2788g.j();
            if (bVar == null || pDFPageListItem.f2783a) {
                return;
            }
            int i11 = bVar.d;
            APageListItem aPageListItem = this.f2697a;
            if (i11 == aPageListItem.getPageIndex()) {
                float width = aPageListItem.getWidth() / aPageListItem.getPageWidth();
                RectF[] rectFArr = bVar.f19643g;
                if (rectFArr == null || rectFArr.length <= 0) {
                    return;
                }
                for (RectF rectF : rectFArr) {
                    float f10 = 0 * width;
                    canvas.drawRect((rectF.left * width) + f10, (rectF.top * width) + f10, (rectF.right * width) + f10, (rectF.bottom * width) + f10, bVar.f19638a);
                }
            }
        }
    }

    public PDFPageListItem(APageListView aPageListView, androidx.appcompat.widget.wps.system.g gVar, int i10, int i11) {
        super(aPageListView, i10, i11);
        this.f2786e = aPageListView;
        this.f2788g = gVar;
        this.t = (PDFLib) aPageListView.getModel();
        this.f2683j = gVar.f();
        setBackgroundColor(-1);
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void a() {
        Rect rect = new Rect(getLeft(), getTop(), getRight(), getBottom());
        if (rect.width() == this.f2785c && rect.height() == this.d && (this.f2687n == null || ((int) this.f2786e.getZoom()) * 100 != 100 || (this.f2687n.getWidth() == this.f2785c && this.f2687n.getHeight() == this.d))) {
            if (this.f2783a || !this.f2682i) {
                return;
            }
            this.f2786e.c(this, this.f2687n);
            return;
        }
        Rect rect2 = new Rect(0, 0, this.f2786e.getWidth(), this.f2786e.getHeight());
        if (rect2.intersect(rect)) {
            rect2.offset(-rect.left, -rect.top);
            if (rect2.equals(this.f2691r) && this.f2685l == rect.width() && this.f2685l == rect.height()) {
                return;
            }
            d dVar = this.f2690q;
            if (dVar != null) {
                dVar.cancel(true);
                this.f2690q = null;
            }
            if (this.f2689p == null) {
                z1.c cVar = new z1.c(this.f2786e.getContext());
                this.f2689p = cVar;
                cVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.f2689p.setImageBitmap(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
            }
            this.f2690q = new d(this, this);
            try {
                this.f2690q.a(new e(Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect.width(), rect.height(), rect2));
            } catch (OutOfMemoryError unused) {
                z1.c cVar2 = this.f2689p;
                if (cVar2 != null) {
                    Drawable drawable = cVar2.getDrawable();
                    if (drawable instanceof BitmapDrawable) {
                        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                        if (bitmapDrawable.getBitmap() != null) {
                            while (!this.t.isDrawPageSyncFinished()) {
                                try {
                                    Thread.sleep(100L);
                                } catch (Exception unused2) {
                                }
                            }
                            bitmapDrawable.getBitmap().recycle();
                        }
                    }
                }
                System.gc();
                try {
                    Thread.sleep(50L);
                    this.f2690q.a(new e(Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect.width(), rect.height(), rect2));
                } catch (Exception | OutOfMemoryError unused3) {
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void b() {
        this.f2786e = null;
        b bVar = this.f2688o;
        if (bVar != null) {
            bVar.cancel(true);
            this.f2688o = null;
        }
        d dVar = this.f2690q;
        if (dVar != null) {
            dVar.cancel(true);
            this.f2690q = null;
        }
        a aVar = this.f2686m;
        PDFLib pDFLib = this.t;
        if (aVar != null) {
            Drawable drawable = aVar.getDrawable();
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap() != null) {
                    while (!pDFLib.isDrawPageSyncFinished()) {
                        try {
                            Thread.sleep(100L);
                        } catch (Exception unused) {
                        }
                    }
                    bitmapDrawable.getBitmap().recycle();
                }
            }
            this.f2686m.setImageBitmap(null);
        }
        z1.c cVar = this.f2689p;
        if (cVar != null) {
            Drawable drawable2 = cVar.getDrawable();
            if (drawable2 instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) drawable2;
                if (bitmapDrawable2.getBitmap() != null) {
                    while (!pDFLib.isDrawPageSyncFinished()) {
                        try {
                            Thread.sleep(100L);
                        } catch (Exception unused2) {
                        }
                    }
                    bitmapDrawable2.getBitmap().recycle();
                }
            }
            this.f2689p.setImageBitmap(null);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void d() {
        super.d();
        this.f2682i = false;
        b bVar = this.f2688o;
        if (bVar != null) {
            bVar.cancel(true);
            this.f2688o = null;
        }
        d dVar = this.f2690q;
        if (dVar != null) {
            dVar.cancel(true);
            this.f2690q = null;
        }
        a aVar = this.f2686m;
        if (aVar != null) {
            aVar.setImageBitmap(null);
        }
        z1.c cVar = this.f2689p;
        if (cVar != null) {
            cVar.setImageBitmap(null);
        }
        this.f2788g.i().getClass();
        ProgressBar progressBar = this.f2693u;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void f() {
        d dVar = this.f2690q;
        if (dVar != null) {
            dVar.cancel(true);
            this.f2690q = null;
        }
        this.f2685l = 0;
        this.f2684k = 0;
        this.f2691r = null;
        z1.c cVar = this.f2689p;
        if (cVar != null) {
            cVar.setImageBitmap(null);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public final void g(int i10, int i11, int i12) {
        super.g(i10, i11, i12);
        this.f2682i = false;
        b bVar = this.f2688o;
        if (bVar != null) {
            bVar.cancel(true);
            this.f2688o = null;
        }
        if (this.f2686m == null) {
            a aVar = new a(this.f2786e.getContext());
            this.f2686m = aVar;
            aVar.setScaleType(ImageView.ScaleType.FIT_XY);
            addView(this.f2686m);
        }
        if (this.f2785c <= 0 || this.d <= 0) {
            return;
        }
        this.f2686m.setImageBitmap(null);
        float fitZoom = this.f2786e.getFitZoom();
        Bitmap bitmap = this.f2687n;
        if (bitmap == null || bitmap.getWidth() != ((int) (this.f2785c * fitZoom)) || this.f2687n.getHeight() != ((int) (this.d * fitZoom))) {
            int i13 = (int) (this.f2785c * fitZoom);
            int i14 = (int) (this.d * fitZoom);
            try {
                APageListView aPageListView = this.f2786e;
                if (!aPageListView.f2795f) {
                    aPageListView.s(fitZoom, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                }
                if (this.f2687n != null) {
                    while (!this.t.isDrawPageSyncFinished()) {
                        try {
                            Thread.sleep(100L);
                        } catch (Exception unused) {
                        }
                    }
                    this.f2687n.recycle();
                }
                this.f2687n = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError unused2) {
                System.gc();
                try {
                    Thread.sleep(50L);
                    this.f2687n = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
                } catch (Exception unused3) {
                    return;
                }
            }
        }
        b bVar2 = new b(i10, this);
        this.f2688o = bVar2;
        bVar2.a(new Void[0]);
        if (this.f2692s == null) {
            c cVar = new c(getContext(), this);
            this.f2692s = cVar;
            addView(cVar, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        a aVar = this.f2686m;
        if (aVar != null) {
            aVar.layout(0, 0, i14, i15);
        }
        c cVar = this.f2692s;
        if (cVar != null) {
            cVar.layout(0, 0, i14, i15);
        }
        if (this.f2684k == i14 && this.f2685l == i15) {
            z1.c cVar2 = this.f2689p;
            if (cVar2 != null) {
                Rect rect = this.f2691r;
                cVar2.layout(rect.left, rect.top, rect.right, rect.bottom);
            }
        } else {
            this.f2685l = 0;
            this.f2684k = 0;
            this.f2691r = null;
            z1.c cVar3 = this.f2689p;
            if (cVar3 != null) {
                cVar3.setImageBitmap(null);
            }
        }
        if (this.f2693u != null) {
            int width = i14 > this.f2786e.getWidth() ? ((this.f2786e.getWidth() - 60) / 2) - i10 : (i14 - 60) / 2;
            int height = i15 > this.f2786e.getHeight() ? ((this.f2786e.getHeight() - 60) / 2) - i11 : (i15 - 60) / 2;
            this.f2693u.layout(width, height, width + 60, height + 60);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem
    public void setLinkHighlighting(boolean z10) {
    }
}
