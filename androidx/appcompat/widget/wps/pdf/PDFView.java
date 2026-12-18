package androidx.appcompat.widget.wps.pdf;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.AsyncTask;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.wps.fc.pdf.PDFLib;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.system.r;
import z1.b;
import z2.c;

/* JADX INFO: loaded from: classes.dex */
public class PDFView extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f2700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f2701c;
    public PDFLib d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final APageListView f2702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect[] f2703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f2704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f2705h;

    public class a extends AsyncTask<Void, Object, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bitmap f2707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ APageListItem f2708c;

        public a(Bitmap bitmap, APageListItem aPageListItem) {
            this.f2707b = bitmap;
            this.f2708c = aPageListItem;
        }

        @Override // android.os.AsyncTask
        public final Bitmap doInBackground(Void[] voidArr) {
            int iMin;
            int iMin2;
            Bitmap bitmapB;
            int iMin3;
            int iMin4;
            Matrix matrix;
            Paint paint;
            int i10;
            y2.a aVarB;
            int iMin5;
            int iMin6;
            Bitmap bitmap = this.f2707b;
            APageListItem aPageListItem = this.f2708c;
            PDFView pDFView = PDFView.this;
            g gVar = pDFView.f2700b;
            if (gVar != null && pDFView.d != null) {
                try {
                    b1.b bVarB = gVar.b();
                    if (bVarB != null && (bitmapB = ((z0.a) bVarB).b((iMin = Math.min(pDFView.getWidth(), bitmap.getWidth())), (iMin2 = Math.min(pDFView.getHeight(), bitmap.getHeight())))) != null) {
                        Canvas canvas = new Canvas(bitmapB);
                        int left = aPageListItem.getLeft();
                        int top = aPageListItem.getTop();
                        int width = bitmapB.getWidth();
                        Paint paint2 = pDFView.f2704g;
                        if (width == iMin && bitmapB.getHeight() == iMin2) {
                            if (bitmap.getWidth() == iMin && bitmap.getHeight() == iMin2) {
                                iMin5 = 0;
                                iMin6 = 0;
                            } else {
                                iMin5 = Math.min(0, aPageListItem.getLeft());
                                iMin6 = Math.min(0, aPageListItem.getTop());
                            }
                            canvas.drawBitmap(bitmap, iMin5, iMin6, paint2);
                            canvas.translate(-(Math.max(left, 0) - left), -(Math.max(top, 0) - top));
                            aVarB = pDFView.f2700b.c().b();
                        } else {
                            Matrix matrix2 = new Matrix();
                            float width2 = bitmapB.getWidth() / iMin;
                            float height = bitmapB.getHeight() / iMin2;
                            matrix2.postScale(width2, height);
                            if (((int) (pDFView.getZoom() * 1000000.0f)) == 1000000) {
                                matrix2.postTranslate(Math.min(aPageListItem.getLeft(), 0), Math.min(aPageListItem.getTop(), 0));
                                iMin4 = Math.min(0, (int) (aPageListItem.getLeft() * width2));
                                iMin3 = Math.min(0, (int) (aPageListItem.getTop() * height));
                            } else {
                                iMin3 = 0;
                                iMin4 = 0;
                            }
                            try {
                                int i11 = iMin4;
                                matrix = matrix2;
                                i10 = 0;
                                try {
                                    paint = paint2;
                                    try {
                                        canvas.drawBitmap(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true), i11, iMin3, paint);
                                    } catch (OutOfMemoryError unused) {
                                        canvas.drawBitmap(bitmap, matrix, paint);
                                    }
                                } catch (OutOfMemoryError unused2) {
                                    paint = paint2;
                                }
                            } catch (OutOfMemoryError unused3) {
                                matrix = matrix2;
                                paint = paint2;
                                i10 = 0;
                            }
                            canvas.translate(-(Math.max(left, i10) - left), -(Math.max(top, i10) - top));
                            aVarB = pDFView.f2700b.c().b();
                        }
                        aVarB.a(canvas, aPageListItem.getPageIndex(), pDFView.getZoom());
                        return bitmapB;
                    }
                } catch (Exception unused4) {
                }
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            this.f2706a = true;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            b1.b bVarB;
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                try {
                    g gVar = PDFView.this.f2700b;
                    if (gVar == null || this.f2706a || (bVarB = gVar.b()) == null) {
                        return;
                    }
                    ((z0.a) bVarB).a(bitmap2);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
        }
    }

    public PDFView(Context context) {
        super(context);
        this.f2699a = -1;
    }

    public PDFView(Context context, PDFLib pDFLib, g gVar) {
        super(context);
        this.f2699a = -1;
        this.f2700b = gVar;
        this.d = pDFLib;
        APageListView aPageListView = new APageListView(context, this);
        this.f2702e = aPageListView;
        addView(aPageListView, new FrameLayout.LayoutParams(-1, -1));
        this.f2701c = new b(this);
        Paint paint = new Paint();
        this.f2704g = paint;
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.SANS_SERIF);
        paint.setTextSize(24.0f);
        if (pDFLib.hasPasswordSync()) {
            return;
        }
        this.f2703f = pDFLib.getAllPagesSize();
    }

    @Override // z2.c
    public final boolean a(MotionEvent motionEvent, byte b10) {
        this.f2700b.i().getClass();
        return false;
    }

    @Override // z2.c
    public final void b(APageListItem aPageListItem) {
        if (this.f2701c != null) {
            int pageIndex = aPageListItem.getPageIndex();
            b bVar = this.f2701c;
            if (pageIndex != bVar.d) {
                bVar.f19643g = null;
            }
        }
    }

    @Override // z2.c
    public final APageListItem c(int i10) {
        Rect rectK = k(i10);
        return new PDFPageListItem(this.f2702e, this.f2700b, rectK.width(), rectK.height());
    }

    @Override // z2.c
    public final void d() {
        this.f2700b.i().getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f2700b.i().getClass();
        StringBuilder sb2 = new StringBuilder();
        APageListView aPageListView = this.f2702e;
        sb2.append(aPageListView.getCurrentPageNumber());
        sb2.append(" / ");
        sb2.append(this.d.getPageCountSync());
        String strValueOf = String.valueOf(sb2.toString());
        Paint paint = this.f2704g;
        int iMeasureText = (int) paint.measureText(strValueOf);
        int iDescent = (int) (paint.descent() - paint.ascent());
        int width = (getWidth() - iMeasureText) / 2;
        int height = (getHeight() - iDescent) - 20;
        ShapeDrawable shapeDrawableF = r.f();
        shapeDrawableF.setBounds(width - 10, height - 10, iMeasureText + width + 10, iDescent + height + 10);
        shapeDrawableF.draw(canvas);
        canvas.drawText(strValueOf, width, (int) (height - paint.ascent()), paint);
        if (!aPageListView.f2794e || this.f2699a == aPageListView.getCurrentPageNumber()) {
            return;
        }
        this.f2700b.i().getClass();
        this.f2699a = aPageListView.getCurrentPageNumber();
    }

    @Override // z2.c
    public final boolean e() {
        return !this.d.hasPasswordSync();
    }

    @Override // z2.c
    public final void f() {
        this.f2700b.i().getClass();
    }

    @Override // z2.c
    public final void g(APageListItem aPageListItem, Bitmap bitmap) {
        if (getControl() == null || bitmap == null) {
            return;
        }
        b bVar = this.f2701c;
        if (bVar.f19640c) {
            bVar.f19640c = false;
            RectF[] rectFArr = bVar.f19643g;
            if (rectFArr != null && rectFArr.length > 0) {
                RectF rectF = rectFArr[0];
                int i10 = (int) rectF.left;
                int i11 = (int) rectF.top;
                APageListView aPageListView = this.f2702e;
                if (!aPageListView.k(i10, i11)) {
                    RectF rectF2 = rectFArr[0];
                    aPageListView.q((int) rectF2.left, (int) rectF2.top);
                    return;
                }
            }
        }
        a aVar = this.f2705h;
        if (aVar != null) {
            aVar.cancel(true);
            this.f2705h = null;
        }
        this.f2705h = new a(bitmap, aPageListItem);
    }

    public g getControl() {
        return this.f2700b;
    }

    public int getCurrentPageNumber() {
        return this.f2702e.getCurrentPageNumber();
    }

    public i getFind() {
        return this.f2701c;
    }

    public int getFitSizeState() {
        return this.f2702e.getFitSizeState();
    }

    public float getFitZoom() {
        return this.f2702e.getFitZoom();
    }

    public APageListView getListView() {
        return this.f2702e;
    }

    @Override // z2.c
    public Object getModel() {
        return this.d;
    }

    public PDFLib getPDFLib() {
        return this.d;
    }

    @Override // z2.c
    public int getPageCount() {
        return this.d.getPageCountSync();
    }

    @Override // z2.c
    public byte getPageListViewMovingPosition() {
        return ((z0.c) this.f2700b.i()).f19628e;
    }

    @Override // z2.c
    public int getSavedPageCount() {
        return this.f2700b.i().getSavedPageCount();
    }

    public float getZoom() {
        return this.f2702e.getZoom();
    }

    @Override // z2.c
    public final void h(float f10) {
        ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f2700b.i()).i(f10);
    }

    @Override // z2.c
    public final void i() {
        this.f2700b.i().getClass();
    }

    @Override // z2.c
    public final void j() {
        this.f2700b.h(20, null);
    }

    @Override // z2.c
    public final Rect k(int i10) {
        if (i10 < 0) {
            return null;
        }
        Rect[] rectArr = this.f2703f;
        if (i10 >= rectArr.length) {
            return null;
        }
        return rectArr[i10];
    }

    @Override // z2.c
    public final void l() {
        this.f2700b.i().getClass();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        APageListView aPageListView = this.f2702e;
        if (aPageListView != null) {
            aPageListView.setBackgroundColor(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        APageListView aPageListView = this.f2702e;
        if (aPageListView != null) {
            aPageListView.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        APageListView aPageListView = this.f2702e;
        if (aPageListView != null) {
            aPageListView.setBackgroundResource(i10);
        }
    }

    @Override // z2.c
    public void setDrawPictrue(boolean z10) {
    }

    public void setFitSize(int i10) {
        this.f2702e.setFitSize(i10);
    }
}
