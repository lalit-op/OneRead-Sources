package androidx.appcompat.widget.wps.wp.control;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.r;
import g2.d;
import i2.f;
import j3.e;
import m3.h;
import m3.j;
import m3.k;

/* JADX INFO: loaded from: classes.dex */
public class Word extends LinearLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2894c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f2900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f2901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j3.a f2902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g2.a f2903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j3.d f2904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j3.c f2905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f2906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f2907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PrintWord f2908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Paint f2909s;
    public e t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Rectangle f2910u;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Word.this.f2900j.h(536870922, null);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Word word = Word.this;
            word.f2908r.getClass();
            word.f2908r.postInvalidate();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Word word = Word.this;
            word.scrollTo(0, word.getScrollY());
            word.postInvalidate();
        }
    }

    public Word(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2892a = -1;
        this.f2893b = -1;
        this.f2898h = 1.0f;
        this.f2899i = 1.0f;
    }

    public Word(Context context, f fVar, g gVar) {
        super(context);
        this.f2892a = -1;
        this.f2893b = -1;
        this.f2898h = 1.0f;
        this.f2899i = 1.0f;
        this.f2900j = gVar;
        this.f2901k = fVar;
        gVar.i().getClass();
        setCurrentRootType(2);
        this.f2906p = new j(this);
        this.f2908r = new PrintWord(context, gVar, this.f2906p);
        this.f2905o = new j3.c(gVar);
        Paint paint = new Paint();
        this.f2909s = paint;
        paint.setAntiAlias(true);
        this.f2909s.setTypeface(Typeface.SANS_SERIF);
        this.f2909s.setTextSize(24.0f);
        this.f2910u = new Rectangle();
        j3.d dVar = new j3.d(this, this.f2900j);
        this.f2904n = dVar;
        setOnTouchListener(dVar);
        setLongClickable(true);
        this.t = new e(this);
        this.f2902l = new j3.a();
        this.f2903m = new g2.a(this);
        setOnClickListener(null);
    }

    @Override // g2.d
    public final /* bridge */ /* synthetic */ a2.b a(int i10) {
        return null;
    }

    @Override // g2.d
    public final Rectangle b(long j10, Rectangle rectangle) {
        if (getCurrentRootType() == 0) {
            this.f2906p.z(j10, rectangle, false);
            return rectangle;
        }
        if (getCurrentRootType() == 1) {
            this.f2907q.z(j10, rectangle, false);
            return rectangle;
        }
        if (getCurrentRootType() == 2) {
            PrintWord printWord = this.f2908r;
            int currentPageNumber = printWord.f2881f.getCurrentPageNumber() - 1;
            if (currentPageNumber >= 0 && currentPageNumber < printWord.getPageCount()) {
                printWord.f2883h.z(j10, rectangle, false);
            }
        }
        return rectangle;
    }

    public final void c(Canvas canvas) {
        int currentPageNumber = getCurrentPageNumber();
        this.f2900j.i().getClass();
        if (this.f2906p != null) {
            Rect clipBounds = canvas.getClipBounds();
            if (clipBounds.width() != getWidth() || clipBounds.height() != getHeight()) {
                return;
            }
            String str = String.valueOf(currentPageNumber) + " / " + String.valueOf(this.f2906p.H());
            int iMeasureText = (int) this.f2909s.measureText(str);
            int iDescent = (int) (this.f2909s.descent() - this.f2909s.ascent());
            int scrollX = ((getScrollX() + clipBounds.right) - iMeasureText) / 2;
            int i10 = (clipBounds.bottom - iDescent) - 20;
            ShapeDrawable shapeDrawableF = r.f();
            shapeDrawableF.setBounds(scrollX - 10, i10 - 10, iMeasureText + scrollX + 10, iDescent + i10 + 10);
            shapeDrawableF.draw(canvas);
            canvas.drawText(str, scrollX, (int) (i10 - this.f2909s.ascent()), this.f2909s);
        }
        if (this.f2892a == currentPageNumber && this.f2893b == getPageCount()) {
            return;
        }
        this.f2900j.i().getClass();
        this.f2892a = currentPageNumber;
        this.f2893b = getPageCount();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (getCurrentRootType() == 2) {
            return;
        }
        this.f2904n.c();
    }

    public final void d(int i10, int i11) {
        if (i10 < 0 || i10 >= getPageCount() || getCurrentRootType() == 1) {
            return;
        }
        if (getCurrentRootType() != 2) {
            k kVarI = this.f2906p.I(i10);
            if (kVarI != null) {
                scrollTo(getScrollX(), (int) (kVarI.f12661c * this.f2898h));
                return;
            }
            return;
        }
        if (i11 == 536870925) {
            this.f2908r.f2881f.p();
        } else if (i11 == 536870926) {
            this.f2908r.f2881f.n();
        } else {
            this.f2908r.f2881f.t(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[PHI: r5
  0x0055: PHI (r5v20 androidx.appcompat.widget.wps.wp.control.PrintWord) = (r5v18 androidx.appcompat.widget.wps.wp.control.PrintWord), (r5v24 androidx.appcompat.widget.wps.wp.control.PrintWord) binds: [B:20:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    public final void e(int i10) {
        PrintWord printWord;
        if (i10 == getCurrentRootType()) {
            return;
        }
        this.f2904n.e();
        setCurrentRootType(i10);
        u1.c.f16393c.f16396b = true;
        if (getCurrentRootType() == 1) {
            if (this.f2907q == null) {
                h hVar = new h(this);
                this.f2907q = hVar;
                hVar.G();
            }
            setOnTouchListener(this.f2904n);
            printWord = this.f2908r;
            if (printWord != null) {
                printWord.setVisibility(4);
            }
        } else if (getCurrentRootType() == 0) {
            j jVar = this.f2906p;
            if (jVar == null) {
                j jVar2 = new j(this);
                this.f2906p = jVar2;
                jVar2.G();
            } else {
                rb.a.P(jVar, this.f2898h);
            }
            setOnTouchListener(this.f2904n);
            printWord = this.f2908r;
            if (printWord != null) {
                printWord.setVisibility(4);
            }
        } else if (getCurrentRootType() == 2) {
            if (this.f2906p == null) {
                j jVar3 = new j(this);
                this.f2906p = jVar3;
                jVar3.G();
            }
            PrintWord printWord2 = this.f2908r;
            if (printWord2 == null) {
                this.f2908r = new PrintWord(getContext(), this.f2900j, this.f2906p);
                Integer num = ((z0.c) this.f2900j.i()).f19627c;
                if (num != null) {
                    this.f2908r.setBackgroundColor(num.intValue());
                }
                post(new b());
            } else {
                printWord2.setVisibility(0);
            }
            scrollTo(0, 0);
            setOnClickListener(null);
            return;
        }
        post(new c());
    }

    public final long f(int i10, int i11) {
        if (getCurrentRootType() == 0) {
            return this.f2906p.C(i10, i11, false);
        }
        if (getCurrentRootType() == 1) {
            return this.f2907q.C(i10, i11, false);
        }
        if (getCurrentRootType() == 2) {
            PrintWord printWord = this.f2908r;
            int currentPageNumber = printWord.f2881f.getCurrentPageNumber() - 1;
            if (currentPageNumber >= 0 && currentPageNumber < printWord.getPageCount()) {
                return printWord.f2883h.C(i10, i11, false);
            }
        }
        return 0L;
    }

    @Override // g2.d
    public g getControl() {
        return this.f2900j;
    }

    public int getCurrentPageNumber() {
        if (this.f2895e == 1 || this.f2906p == null) {
            return 1;
        }
        if (getCurrentRootType() == 2) {
            return this.f2908r.getCurrentPageNumber();
        }
        j jVar = this.f2906p;
        getScrollX();
        int height = (getHeight() / 3) + ((int) (getScrollY() / this.f2898h));
        k kVar = null;
        if (jVar != null) {
            j2.e eVarX = jVar.x();
            while (eVarX != null) {
                if (height > eVarX.getY()) {
                    if (height < eVarX.getHeight() + eVarX.getY() + 5) {
                        break;
                    }
                }
                eVarX = eVarX.l();
            }
            if (eVarX == null) {
                eVarX = jVar.x();
            }
            if (eVarX != null) {
                kVar = (k) eVarX;
            }
        }
        if (kVar == null) {
            return 1;
        }
        return kVar.f14326q;
    }

    public int getCurrentRootType() {
        return this.f2895e;
    }

    public androidx.appcompat.widget.wps.system.h getDialogAction() {
        return this.f2905o;
    }

    @Override // g2.d
    public f getDocument() {
        return this.f2901k;
    }

    @Override // g2.d
    public byte getEditType() {
        return (byte) 2;
    }

    public j3.d getEventManage() {
        return this.f2904n;
    }

    public String getFilePath() {
        return null;
    }

    public e getFind() {
        return this.t;
    }

    public int getFitSizeState() {
        if (this.f2895e == 2) {
            return this.f2908r.getFitSizeState();
        }
        return 0;
    }

    public float getFitZoom() {
        float f10;
        int i10 = this.f2895e;
        if (i10 == 1) {
            return 0.5f;
        }
        j jVar = this.f2906p;
        if (jVar == null) {
            return 1.0f;
        }
        if (i10 == 2) {
            return this.f2908r.getFitZoom();
        }
        if (i10 == 0) {
            j2.e eVar = jVar.f12670m;
            int width = eVar == null ? 0 : eVar.getWidth();
            if (width == 0) {
                int iB = ((i2.b) ((i2.a) this.f2901k.j()).f12266c).b((short) 8192, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = 1000;
                }
                width = (int) (iB * x1.a.f18672h);
            }
            int width2 = getWidth();
            if (width2 == 0) {
                width2 = ((View) getParent()).getWidth();
            }
            f10 = (width2 - 5) / width;
        } else {
            f10 = 1.0f;
        }
        return Math.min(f10, 1.0f);
    }

    @Override // g2.d
    public g2.c getHighlight() {
        return this.f2903m;
    }

    public int getPageCount() {
        j jVar;
        if (this.f2895e == 1 || (jVar = this.f2906p) == null) {
            return 1;
        }
        return jVar.H();
    }

    public PrintWord getPrintWord() {
        return this.f2908r;
    }

    public j3.a getStatus() {
        return this.f2902l;
    }

    @Override // g2.d
    public w1.g getTextBox() {
        return null;
    }

    public Rectangle getVisibleRect() {
        this.f2910u.x = getScrollX();
        this.f2910u.f2535y = getScrollY();
        this.f2910u.width = getWidth();
        this.f2910u.height = getHeight();
        return this.f2910u;
    }

    public int getWordHeight() {
        if (getCurrentRootType() == 0) {
            return this.f2897g;
        }
        return getCurrentRootType() == 1 ? this.f2907q.f12662e : getHeight();
    }

    public int getWordWidth() {
        if (getCurrentRootType() == 0) {
            return this.f2896f;
        }
        return getCurrentRootType() == 1 ? this.f2907q.d : getWidth();
    }

    public float getZoom() {
        PrintWord printWord;
        int i10 = this.f2895e;
        if (i10 == 1) {
            return this.f2899i;
        }
        if (i10 != 0 && i10 == 2 && (printWord = this.f2908r) != null) {
            return printWord.getZoom();
        }
        return this.f2898h;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.d || this.f2895e == 2) {
            return;
        }
        try {
            if (getCurrentRootType() == 0) {
                this.f2906p.s(0, 0, this.f2898h, canvas);
                c(canvas);
            } else if (getCurrentRootType() == 1) {
                this.f2907q.s(0, 0, this.f2899i, canvas);
            }
            this.f2900j.b();
        } catch (Exception e4) {
            this.f2900j.c().c().a(false, e4);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.d) {
            this.f2904n.e();
            rb.a.P(this.f2906p, this.f2898h);
            if (this.f2895e == 0) {
                Rectangle visibleRect = getVisibleRect();
                int i14 = visibleRect.x;
                int i15 = visibleRect.f2535y;
                int wordWidth = (int) (getWordWidth() * this.f2898h);
                int wordHeight = (int) (getWordHeight() * this.f2898h);
                int i16 = visibleRect.x;
                int i17 = visibleRect.width;
                if (i16 + i17 > wordWidth) {
                    i14 = wordWidth - i17;
                }
                int i18 = visibleRect.f2535y;
                int i19 = visibleRect.height;
                if (i18 + i19 > wordHeight) {
                    i15 = wordHeight - i19;
                }
                if (i14 != i16 || i15 != i18) {
                    scrollTo(Math.max(0, i14), Math.max(0, i15));
                }
            }
            if (i10 != i12) {
                this.f2900j.i().getClass();
                h hVar = this.f2907q;
                if (hVar != null) {
                    hVar.A = false;
                    hVar.f14305p = false;
                    post(new j3.g(this));
                }
                setExportImageAfterZoom(true);
            }
            post(new a());
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        super.scrollTo(Math.max(Math.min(Math.max(i10, 0), (int) ((getZoom() * getWordWidth()) - getWidth())), 0), Math.max(Math.min(Math.max(i11, 0), (int) ((getZoom() * getWordHeight()) - getHeight())), 0));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        PrintWord printWord = this.f2908r;
        if (printWord != null) {
            printWord.setBackgroundColor(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        PrintWord printWord = this.f2908r;
        if (printWord != null) {
            printWord.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        PrintWord printWord = this.f2908r;
        if (printWord != null) {
            printWord.setBackgroundResource(i10);
        }
    }

    public void setCurrentRootType(int i10) {
        this.f2895e = i10;
    }

    public void setExportImageAfterZoom(boolean z10) {
        this.f2894c = z10;
    }

    public void setFitSize(int i10) {
        if (this.f2895e == 2) {
            this.f2908r.setFitSize(i10);
        }
    }

    public void setWordHeight(int i10) {
        this.f2897g = i10;
    }

    public void setWordWidth(int i10) {
        this.f2896f = i10;
    }
}
