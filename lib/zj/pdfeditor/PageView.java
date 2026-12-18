package lib.zj.pdfeditor;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.guide.ConfirmEditGuideLayout;
import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import th.p;
import th.w;
import th.y;
import th.z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PageView extends ViewGroup {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static Point f14079b0 = new Point();
    public boolean A;
    public ProgressBar B;
    public final Handler C;
    public View D;
    public int E;
    public View F;
    public boolean G;
    public sh.c H;
    public final WeakReference<Context> I;
    public long J;
    public PopupWindow K;
    public PopupWindow L;
    public Context M;
    public int N;
    public int O;
    public final StringBuilder P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14080a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public StringBuilder f14081a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f14083c;
    public Point d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f14084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public th.f f14087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f14088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f14089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f14090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f14091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public th.b<Void, Boolean> f14092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Point f14093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f14094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Rect f14095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public th.f f14096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g f14097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RectF[] f14098s;
    public LinkInfo[] t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RectF f14099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z[][] f14100v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RectF f14101w;
    public Annotation.Type x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d f14102y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f14103z;

    public class a implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public StringBuilder f14104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ StringBuilder f14105b;

        public a(StringBuilder sb2) {
            this.f14105b = sb2;
        }

        @Override // th.y
        public final void a() {
            StringBuilder sb2 = this.f14105b;
            if (sb2.length() > 0) {
                sb2.append('\n');
            }
            sb2.append((CharSequence) this.f14104a);
        }

        @Override // th.y
        public final void b(z zVar) {
            if (this.f14104a.length() > 0) {
                this.f14104a.append(' ');
            }
            this.f14104a.append(zVar.f16385a);
        }

        @Override // th.y
        public final void c() {
            this.f14104a = new StringBuilder();
        }
    }

    public class b extends AsyncTask<Void, Void, LinkInfo[]> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ PageView f14106i;

        public b(PDFPageView pDFPageView) {
            this.f14106i = pDFPageView;
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final LinkInfo[] b(Void[] voidArr) {
            return this.f14106i.getLinkInfo();
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void f(LinkInfo[] linkInfoArr) {
            LinkInfo[] linkInfoArr2 = linkInfoArr;
            if (linkInfoArr2 != null) {
                PageView pageView = this.f14106i;
                pageView.t = linkInfoArr2;
                pageView.z();
            }
        }
    }

    public class c extends th.b<Void, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PageView f14107c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar progressBar = c.this.f14107c.B;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PDFPageView pDFPageView, th.c cVar) {
            super(cVar);
            this.f14107c = pDFPageView;
        }

        @Override // th.b
        public final /* bridge */ /* synthetic */ void b(Boolean bool) {
        }

        @Override // th.b
        public final void c(Boolean bool) {
            PageView pageView;
            Bitmap bitmap;
            Boolean bool2 = bool;
            if (bool2 == null || !bool2.booleanValue() || (bitmap = (pageView = this.f14107c).f14088i) == null || bitmap.isRecycled()) {
                return;
            }
            ProgressBar progressBar = pageView.B;
            if (progressBar != null) {
                pageView.removeView(progressBar);
                pageView.B = null;
            }
            pageView.f14087h.setImageBitmap(pageView.f14088i);
            pageView.f14087h.invalidate();
            pageView.setBackgroundColor(0);
        }

        @Override // th.b
        public final void d() {
            Point point = PageView.f14079b0;
            PageView pageView = this.f14107c;
            pageView.D();
            pageView.f14087h.setImageBitmap(null);
            pageView.f14087h.invalidate();
            if (pageView.B == null) {
                ProgressBar progressBar = new ProgressBar(pageView.f14080a);
                pageView.B = progressBar;
                progressBar.setIndeterminate(true);
                pageView.B.setBackgroundColor(0);
                pageView.addView(pageView.B);
                pageView.B.setVisibility(4);
                pageView.C.postDelayed(new a(), 200L);
            }
        }
    }

    public class d extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f14109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RectF f14110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f14111c;
        public final Path d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Paint f14112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f14113f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f14114g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Paint f14115h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ int f14116i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Paint f14117j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ PageView f14118k;

        public class a implements y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Canvas f14119a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f14120b;

            public a(Canvas canvas, float f10) {
                this.f14119a = canvas;
                this.f14120b = f10;
            }

            @Override // th.y
            public final void a() {
                d dVar = d.this;
                if (dVar.f14109a.isEmpty()) {
                    return;
                }
                dVar.f14110b.union(dVar.f14109a);
                Canvas canvas = this.f14119a;
                RectF rectF = dVar.f14109a;
                float f10 = rectF.left;
                float f11 = this.f14120b;
                canvas.drawRect(f10 * f11, rectF.top * f11, rectF.right * f11, rectF.bottom * f11, dVar.f14112e);
            }

            @Override // th.y
            public final void b(z zVar) {
                d.this.f14109a.union(zVar);
            }

            @Override // th.y
            public final void c() {
                d.this.f14109a.setEmpty();
            }
        }

        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d dVar = d.this;
                boolean zF = dVar.f14118k.f();
                PageView pageView = dVar.f14118k;
                sh.c cVar = pageView.H;
                if (cVar != null) {
                    String strT = fd.b.t("F2QHdDpjNXApXxxvPWU=", "YSFLYWYv");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                    ConfirmEditGuideLayout confirmEditGuideLayout = pdfEditActivity.S1;
                    if (confirmEditGuideLayout != null && confirmEditGuideLayout.f1373s) {
                        confirmEditGuideLayout.p();
                    }
                    if (zF) {
                        pdfEditActivity.G0(pdfEditActivity.getString(R.string.already_copy));
                    }
                    pdfEditActivity.R0(false);
                }
                pageView.K.dismiss();
            }
        }

        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d dVar = d.this;
                sh.c cVar = dVar.f14118k.H;
                if (cVar != null) {
                    cVar.getClass();
                }
                dVar.f14118k.u();
                dVar.f14118k.L.dismiss();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PDFPageView pDFPageView, Context context, Paint paint, int i10, int i11, Paint paint2, int i12, Paint paint3) {
            super(context);
            this.f14118k = pDFPageView;
            this.f14112e = paint;
            this.f14113f = i10;
            this.f14114g = i11;
            this.f14115h = paint2;
            this.f14116i = i12;
            this.f14117j = paint3;
            this.f14109a = new RectF();
            this.f14110b = new RectF();
            this.f14111c = new int[2];
            this.d = new Path();
        }

        /* JADX WARN: Code duplicated, block: B:101:0x02ac  */
        /* JADX WARN: Code duplicated, block: B:103:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:105:0x02c8  */
        /* JADX WARN: Code duplicated, block: B:107:0x02cf  */
        /* JADX WARN: Code duplicated, block: B:110:0x030c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:111:0x030e  */
        /* JADX WARN: Code duplicated, block: B:114:0x0313  */
        /* JADX WARN: Code duplicated, block: B:115:0x0315  */
        /* JADX WARN: Code duplicated, block: B:118:0x031a  */
        /* JADX WARN: Code duplicated, block: B:121:0x0323  */
        /* JADX WARN: Code duplicated, block: B:122:0x0330  */
        /* JADX WARN: Code duplicated, block: B:123:0x0337  */
        /* JADX WARN: Code duplicated, block: B:125:0x033f  */
        /* JADX WARN: Code duplicated, block: B:175:0x05df  */
        /* JADX WARN: Code duplicated, block: B:177:0x05e3  */
        /* JADX WARN: Code duplicated, block: B:179:0x05f5  */
        /* JADX WARN: Code duplicated, block: B:181:0x05fc  */
        /* JADX WARN: Code duplicated, block: B:184:0x0639 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:185:0x063b  */
        /* JADX WARN: Code duplicated, block: B:188:0x063f  */
        /* JADX WARN: Code duplicated, block: B:191:0x0644  */
        /* JADX WARN: Code duplicated, block: B:194:0x064d  */
        /* JADX WARN: Code duplicated, block: B:195:0x065a  */
        /* JADX WARN: Code duplicated, block: B:198:0x0664  */
        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            Paint paint;
            Context context;
            d dVar;
            Canvas canvas2;
            sh.c cVar;
            Iterator<vh.a> it;
            int i10;
            int i11;
            int i12;
            int width;
            int height;
            int i13;
            int i14;
            View view;
            int measuredWidth;
            int measuredHeight;
            boolean z10;
            View viewFindViewById;
            View viewFindViewById2;
            PopupWindow popupWindow;
            int i15;
            int i16;
            int width2;
            int height2;
            int i17;
            int i18;
            int i19;
            View view2;
            int measuredWidth2;
            int measuredHeight2;
            boolean z11;
            View viewFindViewById3;
            View viewFindViewById4;
            int i20;
            int i21;
            sh.c cVar2;
            super.onDraw(canvas);
            float f10 = this.f14113f;
            Paint paint2 = this.f14112e;
            paint2.setStrokeWidth(f10);
            PageView pageView = this.f14118k;
            float width3 = (pageView.f14084e * getWidth()) / pageView.f14083c.x;
            RectF[] rectFArr = w.f16379a.get(pageView.f14082b);
            boolean z12 = pageView.f14103z;
            Context context2 = pageView.f14080a;
            if (!z12 && rectFArr != null && rectFArr.length > 0) {
                int length = rectFArr.length;
                paint2.setStyle(Paint.Style.FILL);
                for (int i22 = 0; i22 < length; i22++) {
                    RectF rectF = rectFArr[i22];
                    paint2.setColor(androidx.core.content.a.b(context2, (pageView.f14082b == w.f16380b && pageView.J == ((long) i22)) ? R.color.search_txt_highlight_current : R.color.search_txt_highlight_other));
                    canvas.drawRect(rectF.left * width3, rectF.top * width3, rectF.right * width3, rectF.bottom * width3, this.f14112e);
                }
            }
            if (!pageView.f14103z && pageView.t != null && pageView.A) {
                paint2.setStyle(Paint.Style.FILL);
                paint2.setColor(855676159);
                for (LinkInfo linkInfo : pageView.t) {
                    if (linkInfo.isLinkHighlighting()) {
                        RectF rectF2 = linkInfo.rect;
                        canvas.drawRect(rectF2.left * width3, rectF2.top * width3, rectF2.right * width3, rectF2.bottom * width3, this.f14112e);
                    }
                }
            }
            RectF rectF3 = pageView.f14099u;
            int[] iArr = this.f14111c;
            if (rectF3 == null || pageView.f14100v == null) {
                paint = paint2;
                context = context2;
            } else {
                paint2.setStyle(Paint.Style.FILL);
                paint2.setColor(androidx.core.content.a.b(context2, R.color.selected_area_color));
                RectF rectF4 = this.f14110b;
                rectF4.setEmpty();
                pageView.A(new a(canvas, width3));
                if (!rectF4.isEmpty() && (cVar2 = pageView.H) != null) {
                    int i23 = PdfEditActivity.f1308f2;
                    PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                    pdfEditActivity.R0(true);
                    PdfEditActivity.O0(pdfEditActivity);
                    View view3 = pdfEditActivity.O;
                    if (view3 != null && view3.getVisibility() == 0 && pdfEditActivity.O != null) {
                        Handler handler = pdfEditActivity.f1267q;
                        handler.removeCallbacks(pdfEditActivity.f1258l1);
                        handler.removeCallbacks(pdfEditActivity.f1260m1);
                        pdfEditActivity.O.setVisibility(8);
                    }
                }
                if (1 != pageView.E || pageView.f14099u == null) {
                    paint = paint2;
                    context = context2;
                    popupWindow = pageView.K;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                } else {
                    StringBuilder sb2 = pageView.P;
                    sb2.setLength(0);
                    pageView.A(new p(pageView));
                    if (sb2.length() > 0) {
                        int i24 = Resources.getSystem().getDisplayMetrics().widthPixels;
                        int i25 = Resources.getSystem().getDisplayMetrics().heightPixels;
                        if (pageView.K == null || pageView.D == null) {
                            View viewInflate = LayoutInflater.from(context2).inflate(R.layout.view_copy_txt, (ViewGroup) null);
                            pageView.D = viewInflate;
                            viewInflate.measure(View.MeasureSpec.makeMeasureSpec((int) (i24 * 0.9f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(R.dimen.cm_dp_46), Integer.MIN_VALUE));
                            PopupWindow popupWindow2 = new PopupWindow(pageView.D, -2, -2);
                            pageView.K = popupWindow2;
                            popupWindow2.setContentView(pageView.D);
                            pageView.K.setBackgroundDrawable(androidx.core.content.a.c.b(context2, R.color.no_color));
                            pageView.D.setOnClickListener(new b());
                        }
                        pageView.K.dismiss();
                        getLocationInWindow(iArr);
                        if (getParent() instanceof PageView) {
                            ((PageView) getParent()).getLocationInWindow(iArr);
                            i15 = iArr[0];
                            i16 = iArr[1];
                            if (getParent().getParent() instanceof ReaderView) {
                                ReaderView readerView = (ReaderView) getParent().getParent();
                                readerView.getLocationInWindow(iArr);
                                i17 = iArr[0];
                                i18 = iArr[1];
                                width2 = readerView.getWidth() + i17;
                                height2 = readerView.getHeight() + i18;
                            }
                            if (i15 != Integer.MAX_VALUE || i16 == Integer.MAX_VALUE || i17 < 0 || i18 < 0 || width2 < 0 || height2 < 0) {
                                i19 = i24;
                                paint = paint2;
                                context = context2;
                                view2 = pageView.D;
                                if (view2 != null) {
                                    viewFindViewById3 = view2.findViewById(R.id.arraw_up);
                                    viewFindViewById4 = pageView.D.findViewById(R.id.arraw_down);
                                    if (viewFindViewById3 != null) {
                                        viewFindViewById3.setVisibility(8);
                                    }
                                    if (viewFindViewById4 != null) {
                                        viewFindViewById4.setVisibility(0);
                                    }
                                }
                                RectF rectF5 = pageView.f14099u;
                                measuredWidth2 = ((((int) ((rectF5.left * width3) + (rectF5.right * width3))) / 2) + iArr[0]) - (pageView.D.getMeasuredWidth() / 2);
                                measuredHeight2 = ((((int) (pageView.f14099u.top * width3)) + iArr[1]) - pageView.D.getMeasuredHeight()) - PageView.v(2.0f);
                                z11 = true;
                            } else {
                                context = context2;
                                int i26 = (int) (rectF4.top * width3);
                                int i27 = (i16 - i18) + i26;
                                int i28 = i16 + i26;
                                int i29 = ((int) (rectF4.left * width3)) + i15;
                                int iWidth = ((int) ((rectF4.width() * width3) / 2.0f)) + i29;
                                int iWidth2 = ((int) (rectF4.width() * width3)) + i29;
                                paint = paint2;
                                int iHeight = ((int) (rectF4.height() * width3)) + i27;
                                i19 = i24;
                                measuredWidth2 = iWidth - (pageView.D.getMeasuredWidth() / 2);
                                z11 = i29 <= width2 && i27 <= height2 - i18 && iHeight >= 0 && iWidth2 >= i17;
                                View view4 = pageView.D;
                                if (view4 == null || !z11) {
                                    measuredHeight2 = 0;
                                } else {
                                    View viewFindViewById5 = view4.findViewById(R.id.arraw_up);
                                    View viewFindViewById6 = pageView.D.findViewById(R.id.arraw_down);
                                    int i30 = (int) ((i25 * 2.0f) / 3.0f);
                                    int iHeight2 = (int) (rectF4.height() * width3);
                                    if (iHeight2 >= i30 || i27 >= pageView.D.getMeasuredHeight()) {
                                        int measuredHeight3 = i28 - pageView.D.getMeasuredHeight();
                                        if (viewFindViewById5 != null) {
                                            viewFindViewById5.setVisibility(8);
                                        }
                                        if (viewFindViewById6 != null) {
                                            viewFindViewById6.setVisibility(0);
                                        }
                                        measuredHeight2 = measuredHeight3;
                                    } else {
                                        if (viewFindViewById5 != null) {
                                            viewFindViewById5.setVisibility(0);
                                        }
                                        if (viewFindViewById6 != null) {
                                            viewFindViewById6.setVisibility(8);
                                        }
                                        measuredHeight2 = iHeight2 + i28;
                                    }
                                }
                            }
                            if (z11) {
                                if (measuredWidth2 < 0) {
                                    measuredWidth2 = 0;
                                }
                                i20 = i19;
                                if (measuredWidth2 > i20) {
                                    i21 = i20;
                                } else {
                                    i21 = measuredWidth2;
                                }
                                if (measuredHeight2 >= 0 || measuredHeight2 > i25) {
                                    measuredHeight2 = 0;
                                }
                                if (pageView.getParent() instanceof ReaderView) {
                                    pageView.K.showAtLocation((ReaderView) pageView.getParent(), 0, i21, measuredHeight2);
                                } else {
                                    pageView.K.showAtLocation(pageView, 0, i21, measuredHeight2);
                                }
                            }
                        } else {
                            i15 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                            i16 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                        }
                        width2 = -1;
                        height2 = -1;
                        i17 = -1;
                        i18 = -1;
                        if (i15 != Integer.MAX_VALUE) {
                            i19 = i24;
                            paint = paint2;
                            context = context2;
                            view2 = pageView.D;
                            if (view2 != null) {
                                viewFindViewById3 = view2.findViewById(R.id.arraw_up);
                                viewFindViewById4 = pageView.D.findViewById(R.id.arraw_down);
                                if (viewFindViewById3 != null) {
                                    viewFindViewById3.setVisibility(8);
                                }
                                if (viewFindViewById4 != null) {
                                    viewFindViewById4.setVisibility(0);
                                }
                            }
                            RectF rectF6 = pageView.f14099u;
                            measuredWidth2 = ((((int) ((rectF6.left * width3) + (rectF6.right * width3))) / 2) + iArr[0]) - (pageView.D.getMeasuredWidth() / 2);
                            measuredHeight2 = ((((int) (pageView.f14099u.top * width3)) + iArr[1]) - pageView.D.getMeasuredHeight()) - PageView.v(2.0f);
                            z11 = true;
                        } else {
                            i19 = i24;
                            paint = paint2;
                            context = context2;
                            view2 = pageView.D;
                            if (view2 != null) {
                                viewFindViewById3 = view2.findViewById(R.id.arraw_up);
                                viewFindViewById4 = pageView.D.findViewById(R.id.arraw_down);
                                if (viewFindViewById3 != null) {
                                    viewFindViewById3.setVisibility(8);
                                }
                                if (viewFindViewById4 != null) {
                                    viewFindViewById4.setVisibility(0);
                                }
                            }
                            RectF rectF7 = pageView.f14099u;
                            measuredWidth2 = ((((int) ((rectF7.left * width3) + (rectF7.right * width3))) / 2) + iArr[0]) - (pageView.D.getMeasuredWidth() / 2);
                            measuredHeight2 = ((((int) (pageView.f14099u.top * width3)) + iArr[1]) - pageView.D.getMeasuredHeight()) - PageView.v(2.0f);
                            z11 = true;
                        }
                        if (z11) {
                            if (measuredWidth2 < 0) {
                                measuredWidth2 = 0;
                            }
                            i20 = i19;
                            if (measuredWidth2 > i20) {
                                i21 = i20;
                            } else {
                                i21 = measuredWidth2;
                            }
                            if (measuredHeight2 >= 0) {
                                measuredHeight2 = 0;
                            } else {
                                measuredHeight2 = 0;
                            }
                            if (pageView.getParent() instanceof ReaderView) {
                                pageView.K.showAtLocation((ReaderView) pageView.getParent(), 0, i21, measuredHeight2);
                            } else {
                                pageView.K.showAtLocation(pageView, 0, i21, measuredHeight2);
                            }
                        }
                    } else {
                        paint = paint2;
                        context = context2;
                        popupWindow = pageView.K;
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        }
                    }
                }
            }
            if (pageView.f14101w != null) {
                Log.i("PageView-->", "onDraw: mItemSelectBox != null");
                int i31 = Resources.getSystem().getDisplayMetrics().widthPixels;
                int i32 = Resources.getSystem().getDisplayMetrics().heightPixels;
                Paint paint3 = paint;
                paint3.setStyle(Paint.Style.STROKE);
                dVar = this;
                int i33 = dVar.f14114g;
                float f11 = i33;
                paint3.setStrokeWidth(f11);
                Context context3 = context;
                paint3.setColor(androidx.core.content.a.b(context3, R.color.box_color));
                int iB = androidx.core.content.a.b(context3, R.color.box_color);
                Paint paint4 = dVar.f14115h;
                paint4.setColor(iB);
                paint4.setStyle(Paint.Style.STROKE);
                paint4.setStrokeWidth(f11);
                RectF rectF8 = pageView.f14101w;
                float f12 = rectF8.left * width3;
                float f13 = rectF8.top * width3;
                int i34 = dVar.f14116i;
                float f14 = i34;
                canvas2 = canvas;
                canvas2.drawCircle(f12, f13, f14, paint4);
                RectF rectF9 = pageView.f14101w;
                canvas2.drawCircle(rectF9.right * width3, rectF9.top * width3, f14, paint4);
                RectF rectF10 = pageView.f14101w;
                canvas2.drawCircle(rectF10.left * width3, rectF10.bottom * width3, f14, paint4);
                RectF rectF11 = pageView.f14101w;
                canvas2.drawCircle(rectF11.right * width3, rectF11.bottom * width3, f14, paint4);
                paint4.reset();
                paint4.setStyle(Paint.Style.FILL_AND_STROKE);
                paint4.setColor(-1);
                RectF rectF12 = pageView.f14101w;
                float f15 = i34 - i33;
                canvas2.drawCircle(rectF12.left * width3, rectF12.top * width3, f15, paint4);
                RectF rectF13 = pageView.f14101w;
                canvas2.drawCircle(rectF13.right * width3, rectF13.top * width3, f15, paint4);
                RectF rectF14 = pageView.f14101w;
                canvas2.drawCircle(rectF14.left * width3, rectF14.bottom * width3, f15, paint4);
                RectF rectF15 = pageView.f14101w;
                canvas2.drawCircle(rectF15.right * width3, rectF15.bottom * width3, f15, paint4);
                RectF rectF16 = pageView.f14101w;
                float f16 = rectF16.left * width3;
                float f17 = f16 + f14;
                float f18 = rectF16.top * width3;
                float f19 = rectF16.right * width3;
                float f20 = f19 - f14;
                float f21 = f18 + f14;
                float f22 = rectF16.bottom * width3;
                float f23 = f22 - f14;
                canvas2.drawLines(new float[]{f17, f18, f20, f18, f19, f21, f19, f23, f20, f22, f17, f22, f16, f23, f16, f21}, paint3);
                if (pageView.L == null || pageView.F == null) {
                    View viewInflate2 = LayoutInflater.from(context3).inflate(R.layout.view_copy_txt, (ViewGroup) null);
                    pageView.F = viewInflate2;
                    ((TextView) viewInflate2.findViewById(R.id.tv_action)).setText(context3.getResources().getString(R.string.delete));
                    pageView.F.measure(View.MeasureSpec.makeMeasureSpec((int) (i31 * 0.9f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(R.dimen.cm_dp_46), Integer.MIN_VALUE));
                    PopupWindow popupWindow3 = new PopupWindow(pageView.F, -2, -2);
                    pageView.L = popupWindow3;
                    popupWindow3.setContentView(pageView.F);
                    pageView.L.setBackgroundDrawable(androidx.core.content.a.c.b(context3, R.color.no_color));
                    pageView.F.setOnClickListener(dVar.new c());
                }
                pageView.L.dismiss();
                dVar.getLocationInWindow(iArr);
                if (getParent() instanceof PageView) {
                    ((PageView) getParent()).getLocationInWindow(iArr);
                    i10 = iArr[0];
                    i11 = iArr[1];
                    if (getParent().getParent() instanceof ReaderView) {
                        ReaderView readerView2 = (ReaderView) getParent().getParent();
                        readerView2.getLocationInWindow(iArr);
                        i12 = iArr[0];
                        i14 = iArr[1];
                        width = readerView2.getWidth() + i12;
                        height = readerView2.getHeight() + i14;
                        i13 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    }
                    if (i10 != i13 || i11 == i13 || i12 < 0 || i14 < 0 || width < 0 || height < 0) {
                        view = pageView.F;
                        if (view != null) {
                            viewFindViewById = view.findViewById(R.id.arraw_up);
                            viewFindViewById2 = pageView.F.findViewById(R.id.arraw_down);
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(8);
                            }
                            if (viewFindViewById2 != null) {
                                viewFindViewById2.setVisibility(0);
                            }
                        }
                        RectF rectF17 = pageView.f14101w;
                        measuredWidth = ((((int) ((rectF17.left * width3) + (rectF17.right * width3))) / 2) + iArr[0]) - (pageView.F.getMeasuredWidth() / 2);
                        measuredHeight = ((((int) (pageView.f14101w.top * width3)) + iArr[1]) - pageView.F.getMeasuredHeight()) - PageView.v(5.0f);
                        z10 = true;
                    } else {
                        RectF rectF18 = pageView.f14101w;
                        int i35 = (int) (rectF18.top * width3);
                        int i36 = (i11 - i14) + i35;
                        int i37 = i11 + i35;
                        int i38 = ((int) (rectF18.left * width3)) + i10;
                        measuredWidth = (((int) ((rectF18.width() * width3) / 2.0f)) + i38) - (pageView.F.getMeasuredWidth() / 2);
                        z10 = i38 <= width && i36 <= height - i14 && ((int) (pageView.f14101w.height() * width3)) + i36 >= 0 && ((int) (pageView.f14101w.width() * width3)) + i38 >= i12;
                        View view5 = pageView.F;
                        if (view5 == null || !z10) {
                            measuredHeight = 0;
                        } else {
                            View viewFindViewById7 = view5.findViewById(R.id.arraw_up);
                            View viewFindViewById8 = pageView.F.findViewById(R.id.arraw_down);
                            int i39 = (int) ((i32 * 2.0f) / 3.0f);
                            int iHeight3 = (int) (pageView.f14101w.height() * width3);
                            if (iHeight3 >= i39 || i36 >= pageView.F.getMeasuredHeight()) {
                                measuredHeight = i37 - pageView.F.getMeasuredHeight();
                                if (viewFindViewById7 != null) {
                                    viewFindViewById7.setVisibility(8);
                                }
                                if (viewFindViewById8 != null) {
                                    viewFindViewById8.setVisibility(0);
                                }
                            } else {
                                if (viewFindViewById7 != null) {
                                    viewFindViewById7.setVisibility(0);
                                }
                                if (viewFindViewById8 != null) {
                                    viewFindViewById8.setVisibility(8);
                                }
                                measuredHeight = i37 + iHeight3;
                            }
                        }
                    }
                    if (z10) {
                        if (measuredWidth < 0) {
                            measuredWidth = 0;
                        }
                        if (measuredWidth <= i31) {
                            i31 = measuredWidth;
                        }
                        if (measuredHeight >= 0 || measuredHeight > i32) {
                            measuredHeight = 0;
                        }
                        if (pageView.getParent() instanceof ReaderView) {
                            pageView.L.showAtLocation((ReaderView) pageView.getParent(), 0, i31, measuredHeight);
                        } else {
                            pageView.L.showAtLocation(pageView, 0, i31, measuredHeight);
                        }
                        if (pageView.H != null) {
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("F2QHdDpkP2w1dB1fIGgHdw==", "meNW5nwk"));
                        }
                    }
                } else {
                    i10 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    i11 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                }
                i12 = -1;
                width = -1;
                height = -1;
                i13 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                i14 = -1;
                if (i10 != i13) {
                    view = pageView.F;
                    if (view != null) {
                        viewFindViewById = view.findViewById(R.id.arraw_up);
                        viewFindViewById2 = pageView.F.findViewById(R.id.arraw_down);
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(8);
                        }
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                    }
                    RectF rectF19 = pageView.f14101w;
                    measuredWidth = ((((int) ((rectF19.left * width3) + (rectF19.right * width3))) / 2) + iArr[0]) - (pageView.F.getMeasuredWidth() / 2);
                    measuredHeight = ((((int) (pageView.f14101w.top * width3)) + iArr[1]) - pageView.F.getMeasuredHeight()) - PageView.v(5.0f);
                    z10 = true;
                } else {
                    view = pageView.F;
                    if (view != null) {
                        viewFindViewById = view.findViewById(R.id.arraw_up);
                        viewFindViewById2 = pageView.F.findViewById(R.id.arraw_down);
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(8);
                        }
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                    }
                    RectF rectF110 = pageView.f14101w;
                    measuredWidth = ((((int) ((rectF110.left * width3) + (rectF110.right * width3))) / 2) + iArr[0]) - (pageView.F.getMeasuredWidth() / 2);
                    measuredHeight = ((((int) (pageView.f14101w.top * width3)) + iArr[1]) - pageView.F.getMeasuredHeight()) - PageView.v(5.0f);
                    z10 = true;
                }
                if (z10) {
                    if (measuredWidth < 0) {
                        measuredWidth = 0;
                    }
                    if (measuredWidth <= i31) {
                        i31 = measuredWidth;
                    }
                    if (measuredHeight >= 0) {
                        measuredHeight = 0;
                    } else {
                        measuredHeight = 0;
                    }
                    if (pageView.getParent() instanceof ReaderView) {
                        pageView.L.showAtLocation((ReaderView) pageView.getParent(), 0, i31, measuredHeight);
                    } else {
                        pageView.L.showAtLocation(pageView, 0, i31, measuredHeight);
                    }
                    if (pageView.H != null) {
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("F2QHdDpkP2w1dB1fIGgHdw==", "meNW5nwk"));
                    }
                }
            } else {
                dVar = this;
                canvas2 = canvas;
                PopupWindow popupWindow4 = pageView.L;
                if (popupWindow4 != null) {
                    popupWindow4.dismiss();
                }
            }
            ArrayList<vh.a> arrayListA = th.a.a(pageView.f14082b);
            if (arrayListA != null) {
                ColorFilter colorFilter = pageView.getColorFilter();
                Paint paint5 = dVar.f14117j;
                paint5.setColorFilter(colorFilter);
                Iterator<vh.a> it2 = arrayListA.iterator();
                while (it2.hasNext()) {
                    Log.d("YMT", "0318>>>>>>>>>>>>enter");
                    vh.a next = it2.next();
                    Path path = dVar.d;
                    path.rewind();
                    int size = next.f17304a.size();
                    ArrayList<PointF> arrayList = next.f17304a;
                    if (size >= 2) {
                        Iterator<PointF> it3 = arrayList.iterator();
                        PointF next2 = it3.next();
                        float f24 = next2.x * width3;
                        float f25 = next2.y * width3;
                        path.moveTo(f24, f25);
                        while (it3.hasNext()) {
                            PointF next3 = it3.next();
                            float f26 = next3.x * width3;
                            float f27 = next3.y * width3;
                            path.quadTo(f24, f25, (f26 + f24) / 2.0f, (f27 + f25) / 2.0f);
                            f25 = f27;
                            f24 = f26;
                            it2 = it2;
                        }
                        it = it2;
                        path.lineTo(f24, f25);
                        paint5.setStyle(Paint.Style.STROKE);
                        paint5.setStrokeWidth((next.f17306c / next.f17305b) * pageView.f14085f);
                        paint5.setColor(next.f17307e);
                        canvas2.drawPath(path, paint5);
                    } else {
                        it = it2;
                        Log.d("YMT", "0318>>>>>>>>>>>>enter_2");
                        PointF pointF = arrayList.get(0);
                        float f28 = (next.f17306c / next.f17305b) * pageView.f14085f;
                        paint5.setStyle(Paint.Style.FILL);
                        paint5.setStrokeWidth(f28);
                        paint5.setColor(next.f17307e);
                        canvas2.drawCircle(pointF.x * width3, pointF.y * width3, f28 / 2.0f, paint5);
                    }
                    it2 = it;
                }
                if (arrayListA.size() <= 0 || (cVar = pageView.H) == null) {
                    return;
                }
                int i40 = PdfEditActivity.f1308f2;
                PdfEditActivity pdfEditActivity2 = PdfEditActivity.this;
                pdfEditActivity2.R0(true);
                PdfEditActivity.O0(pdfEditActivity2);
            }
        }
    }

    public class e implements Comparator<RectF> {
        @Override // java.util.Comparator
        public final int compare(RectF rectF, RectF rectF2) {
            RectF rectF3 = rectF;
            RectF rectF4 = rectF2;
            float f10 = rectF4.bottom;
            float f11 = rectF3.bottom;
            if (f10 - f11 > 0.0f) {
                return -1;
            }
            return (f10 != f11 || rectF4.left - rectF3.left <= 0.0f) ? 1 : -1;
        }
    }

    public class f extends AsyncTask<Void, Void, z[][]> {
        public f() {
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final z[][] b(Void[] voidArr) {
            return PageView.this.getText();
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void f(z[][] zVarArr) {
            z[][] zVarArr2 = zVarArr;
            if (zVarArr2 != null) {
                PageView pageView = PageView.this;
                pageView.f14100v = zVarArr2;
                pageView.z();
            }
        }
    }

    public class g extends th.b<Void, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rect f14125c;
        public final /* synthetic */ Point d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f14126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Bitmap f14127f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(th.c cVar, Rect rect, Point point, boolean z10, Bitmap bitmap) {
            super(cVar);
            this.f14125c = rect;
            this.d = point;
            this.f14126e = z10;
            this.f14127f = bitmap;
        }

        @Override // th.b
        public final void c(Boolean bool) {
            PageView pageView;
            Rect rect;
            Boolean bool2 = bool;
            if (bool2 == null || !bool2.booleanValue() || (rect = (pageView = PageView.this).f14095p) == null) {
                return;
            }
            Rect rect2 = this.f14125c;
            if (!rect.equals(rect2) || pageView.f14096q == null) {
                return;
            }
            pageView.f14093n = this.d;
            pageView.f14094o = rect2;
            boolean z10 = this.f14126e;
            Bitmap bitmap = this.f14127f;
            if (z10 || pageView.f14089j == null) {
                pageView.f14089j = bitmap;
            } else {
                new Canvas(pageView.f14089j).drawBitmap(bitmap, 0.0f, 0.0f, new Paint());
            }
            pageView.f14096q.setImageBitmap(pageView.f14089j);
            pageView.f14096q.invalidate();
            th.f fVar = pageView.f14096q;
            Rect rect3 = pageView.f14094o;
            fVar.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
    }

    public class h extends th.b<Void, Boolean> {
        public h(th.c cVar) {
            super(cVar);
        }

        @Override // th.b
        public final void c(Boolean bool) {
            PageView pageView;
            Bitmap bitmap;
            Boolean bool2 = bool;
            if (bool2 == null || !bool2.booleanValue() || (bitmap = (pageView = PageView.this).f14088i) == null || bitmap.isRecycled()) {
                return;
            }
            pageView.f14087h.setImageBitmap(pageView.f14088i);
            pageView.f14087h.invalidate();
            ProgressBar progressBar = pageView.B;
            if (progressBar != null) {
                pageView.removeView(progressBar);
                pageView.B = null;
            }
        }
    }

    public PageView(Context context, Point point) {
        super(context);
        this.f14083c = f14079b0;
        this.f14085f = 1.0f;
        this.f14086g = ReaderView.f14130a0;
        this.f14099u = new RectF();
        this.x = null;
        this.C = new Handler();
        this.E = -1;
        this.J = -1L;
        this.O = 0;
        this.P = new StringBuilder();
        this.f14080a = context;
        this.I = new WeakReference<>(context);
        f14079b0 = point;
        D();
        this.f14088i = F(point.x, point.y);
        new Matrix();
    }

    public static Bitmap F(int i10, int i11) {
        if (i10 <= 0) {
            i10 = 200;
        }
        if (i11 <= 0) {
            i11 = 200;
        }
        return Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ColorFilter getColorFilter() {
        if (this.f14086g) {
            return null;
        }
        return new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
    }

    private Rect getPatchArea() {
        int width = getWidth();
        int height = getHeight();
        int i10 = getLeft() < 0 ? -getLeft() : 0;
        int i11 = getTop() < 0 ? -getTop() : 0;
        if (getRight() > f14079b0.x) {
            width -= getRight() - f14079b0.x;
        }
        if (getBottom() > f14079b0.y) {
            height -= getBottom() - f14079b0.y;
        }
        return new Rect(i10, i11, width, height);
    }

    public static int v(float f10) {
        return (int) ((Resources.getSystem().getDisplayMetrics().density * f10) + 0.5f);
    }

    public final void A(y yVar) {
        float fMin;
        float fMax;
        z[][] zVarArr = this.f14100v;
        RectF rectF = this.f14099u;
        if (zVarArr == null || rectF == null) {
            return;
        }
        ArrayList<z[]> arrayList = new ArrayList();
        for (z[] zVarArr2 : zVarArr) {
            z zVar = zVarArr2[0];
            if (((RectF) zVar).bottom > rectF.top && ((RectF) zVar).top < rectF.bottom) {
                arrayList.add(zVarArr2);
            }
        }
        for (z[] zVarArr3 : arrayList) {
            z zVar2 = zVarArr3[0];
            boolean z10 = ((RectF) zVar2).top < rectF.top;
            boolean z11 = ((RectF) zVar2).bottom > rectF.bottom;
            if (z10 && z11) {
                fMin = Math.min(rectF.left, rectF.right);
                fMax = Math.max(rectF.left, rectF.right);
            } else {
                if (z10) {
                    fMin = rectF.left;
                } else {
                    fMin = Float.NEGATIVE_INFINITY;
                    if (z11) {
                        fMax = rectF.right;
                    }
                }
                fMax = Float.POSITIVE_INFINITY;
            }
            yVar.c();
            for (z zVar3 : zVarArr3) {
                if (((RectF) zVar3).right > fMin && ((RectF) zVar3).left < fMax) {
                    yVar.b(zVar3);
                }
            }
            yVar.a();
        }
    }

    public final void B() {
        th.b<Void, Boolean> bVar = this.f14092m;
        if (bVar != null) {
            bVar.a();
            this.f14092m = null;
        }
        g gVar = this.f14097r;
        if (gVar != null) {
            gVar.a();
            this.f14097r = null;
        }
        b bVar2 = this.f14091l;
        if (bVar2 != null) {
            bVar2.a();
            this.f14091l = null;
        }
        f fVar = this.f14090k;
        if (fVar != null) {
            fVar.a();
            this.f14090k = null;
        }
        this.f14103z = true;
        this.f14082b = 0;
        this.J = -1L;
        if (this.f14083c == null) {
            this.f14083c = f14079b0;
        }
        this.d = null;
        this.G = false;
        th.f fVar2 = this.f14087h;
        if (fVar2 != null) {
            fVar2.setImageBitmap(null);
            this.f14087h.invalidate();
        }
        th.f fVar3 = this.f14096q;
        if (fVar3 != null) {
            fVar3.setImageBitmap(null);
            this.f14096q.invalidate();
        }
        this.f14093n = null;
        this.f14094o = null;
        this.f14095p = null;
        this.f14098s = null;
        this.t = null;
        this.f14100v = null;
        this.f14101w = null;
        this.x = null;
        this.H = null;
    }

    public void C() {
        B();
        ProgressBar progressBar = this.B;
        if (progressBar != null) {
            removeView(progressBar);
            this.B = null;
        }
    }

    public final void D() {
        Log.e("readerView", " dayMode " + this.f14086g + " page " + this.f14082b);
        setBackgroundColor(this.f14086g ? -1 : -16777216);
    }

    public final void E(vh.e eVar) {
        if (eVar == null) {
            return;
        }
        this.E = eVar.f17318a;
        if (this.f14099u == null) {
            this.f14099u = new RectF();
        }
        this.f14099u.set(eVar.f17319b);
        this.f14100v = eVar.f17320c;
        this.f14098s = eVar.d;
        this.J = eVar.f17321e;
        z();
    }

    public void G(int i10, PointF pointF, float f10, boolean z10) {
        th.b<Void, Boolean> bVar = this.f14092m;
        if (bVar != null) {
            bVar.a();
            this.f14092m = null;
        }
        this.f14103z = false;
        z();
        this.f14082b = i10;
        if (this.f14087h == null) {
            th.f fVar = new th.f(this.f14080a);
            this.f14087h = fVar;
            fVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f14087h.setColorFilter(getColorFilter());
            addView(this.f14087h);
        }
        H(new Point((int) pointF.x, (int) pointF.y), f10);
        Point point = this.d;
        this.f14088i = F(point.x, point.y);
        this.f14087h.setImageBitmap(null);
        this.f14087h.invalidate();
        PDFPageView pDFPageView = (PDFPageView) this;
        b bVar2 = new b(pDFPageView);
        this.f14091l = bVar2;
        bVar2.c(new Void[0]);
        Bitmap bitmap = this.f14088i;
        Point point2 = this.d;
        int i11 = point2.x;
        int i12 = point2.y;
        c cVar = new c(pDFPageView, w(bitmap, i11, i12, 0, 0, i11, i12));
        this.f14092m = cVar;
        cVar.f16351a.c(new Void[0]);
        if (this.f14102y == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setDither(true);
            Paint paint3 = new Paint();
            paint3.setAntiAlias(true);
            paint3.setDither(true);
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setStrokeCap(Paint.Cap.ROUND);
            int iV = v(1.5f);
            int iV2 = v(1.0f);
            int iV3 = v(5.0f);
            Log.i("PageView-->", "setPage: new paint");
            d dVar = new d(pDFPageView, this.f14080a, paint, iV2, iV, paint2, iV3, paint3);
            this.f14102y = dVar;
            addView(dVar);
        }
        requestLayout();
        if (this.f14085f == 1.0f || !z10) {
            return;
        }
        post(new h.j(this, 16));
    }

    public final void H(Point point, float f10) {
        this.f14084e = f10;
        Point point2 = new Point(point.x, point.y);
        this.f14083c = point2;
        float f11 = point.x;
        float f12 = point.y;
        Point point3 = f14079b0;
        float f13 = point3.x * point3.y * 2;
        float f14 = f11 * f12;
        if (f14 <= f13 || f14 == 0.0f) {
            this.G = false;
        } else {
            float f15 = f13 / f14;
            this.G = true;
            point2 = new Point((int) (f11 * f15), (int) (f15 * f12));
        }
        this.d = point2;
    }

    public final void I() {
        Point point;
        if (!this.G || (point = this.d) == null) {
            point = this.f14083c;
        }
        Bitmap bitmap = this.f14088i;
        if (bitmap == null || bitmap.getWidth() != point.x || this.f14088i.getHeight() != point.y) {
            this.f14088i = F(point.x, point.y);
        }
        Bitmap bitmap2 = this.f14088i;
        int i10 = point.x;
        int i11 = point.y;
        h hVar = new h(x(bitmap2, i10, i11, i10, i11));
        this.f14092m = hVar;
        hVar.f16351a.c(new Void[0]);
    }

    public final void J(boolean z10, boolean z11) {
        if (f14079b0 == null || this.f14083c == null) {
            return;
        }
        getLeft();
        getTop();
        getRight();
        getBottom();
        int i10 = f14079b0.x;
        if (getRight() < 0 || getLeft() > f14079b0.x || getTop() > f14079b0.y || getBottom() < 0) {
            return;
        }
        Rect rect = new Rect(getLeft(), getTop(), getRight(), getBottom());
        if ((rect.width() == this.f14083c.x || rect.height() == this.f14083c.y || this.f14085f < 1.0f) && !this.G && !z11) {
            th.f fVar = this.f14096q;
            if (fVar != null) {
                fVar.setImageBitmap(null);
                this.f14096q.invalidate();
                return;
            }
            return;
        }
        Point point = new Point(rect.width(), rect.height());
        Rect patchArea = getPatchArea();
        Objects.toString(patchArea);
        if (patchArea.width() <= 0 || patchArea.height() <= 0) {
            return;
        }
        boolean z12 = patchArea.equals(this.f14094o) && point.equals(this.f14093n);
        if (!z12 || z10) {
            boolean z13 = !z12;
            g gVar = this.f14097r;
            if (gVar != null) {
                gVar.a();
                this.f14097r = null;
            }
            if (this.f14096q == null) {
                th.f fVar2 = new th.f(this.f14080a);
                this.f14096q = fVar2;
                fVar2.setScaleType(ImageView.ScaleType.MATRIX);
                this.f14096q.setColorFilter(getColorFilter());
                addView(this.f14096q);
                d dVar = this.f14102y;
                if (dVar != null) {
                    dVar.bringToFront();
                }
            }
            Bitmap bitmapF = F(patchArea.width(), patchArea.height());
            patchArea.width();
            patchArea.height();
            bitmapF.getAllocationByteCount();
            th.c cVarW = (z13 || z11) ? w(bitmapF, point.x, point.y, patchArea.left, patchArea.top, patchArea.width(), patchArea.height()) : y(bitmapF, point.x, point.y, patchArea.left, patchArea.top, patchArea.width(), patchArea.height());
            this.f14095p = patchArea;
            g gVar2 = new g(cVarW, patchArea, point, z13, bitmapF);
            this.f14097r = gVar2;
            gVar2.f16351a.c(new Void[0]);
        }
    }

    public final void a() {
        PopupWindow popupWindow = this.K;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final void b() {
        B();
        Bitmap bitmap = this.f14088i;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f14088i = null;
        Bitmap bitmap2 = this.f14089j;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f14089j = null;
    }

    public final void c() {
        RectF rectF = this.f14099u;
        if (rectF != null) {
            rectF.setEmpty();
        }
        z();
    }

    public final void d() {
        this.f14093n = null;
        this.f14094o = null;
        th.f fVar = this.f14096q;
        if (fVar != null) {
            fVar.setImageBitmap(null);
            this.f14096q.invalidate();
        }
    }

    public final void e(float f10, float f11, float f12, float f13) {
        float width = (this.f14084e * getWidth()) / this.f14083c.x;
        float left = (f10 - getLeft()) / width;
        float top = (f11 - getTop()) / width;
        float left2 = (f12 - getLeft()) / width;
        float top2 = (f13 - getTop()) / width;
        RectF rectF = this.f14099u;
        if (rectF == null) {
            this.f14099u = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (top <= top2) {
            this.f14099u.set(left, top, left2, top2);
        } else {
            this.f14099u.set(left2, top2, left, top);
        }
        z();
        Log.i("PageView-->", "selectText: refresh");
        if (this.f14090k == null) {
            f fVar = new f();
            this.f14090k = fVar;
            fVar.c(new Void[0]);
        }
    }

    @TargetApi(11)
    public final boolean f() {
        StringBuilder sb2 = new StringBuilder();
        A(new a(sb2));
        if (sb2.length() == 0) {
            return false;
        }
        ((ClipboardManager) this.f14080a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("MuPDF", sb2));
        c();
        return true;
    }

    public int getAcceptModeToPageView() {
        return this.E;
    }

    public abstract LinkInfo[] getLinkInfo();

    public int getMode_paint() {
        return this.O;
    }

    public int getPage() {
        return this.f14082b;
    }

    public abstract z[][] getText();

    public final void h() {
        J(false, false);
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        return true;
    }

    public final void j(float f10, float f11) {
        float width = (this.f14084e * getWidth()) / this.f14083c.x;
        float left = (f10 - getLeft()) / width;
        float top = (f11 - getTop()) / width;
        t();
        ArrayList<vh.a> arrayList = th.a.f16348a.get(Integer.valueOf(this.f14082b));
        if (arrayList != null && arrayList.size() > 0) {
            arrayList.get(arrayList.size() - 1).f17304a.add(new PointF(left, top));
        }
        z();
    }

    public final void l() {
        if ((!th.a.f16348a.containsKey(Integer.valueOf(this.f14082b))) || th.a.a(this.f14082b).size() <= this.N) {
            return;
        }
        vh.a aVar = th.a.a(this.f14082b).get(th.a.a(this.f14082b).size() - 1);
        if (aVar.f17304a.size() < 30) {
            th.a.a(this.f14082b).remove(aVar);
            z();
        }
    }

    public final void m() {
        Log.d("YMT", "0318>>>>>>>>>>>>>>>>>upDraw");
    }

    public final void n() {
        z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        th.f fVar = this.f14087h;
        if (fVar != null) {
            fVar.layout(0, 0, i14, i15);
        }
        d dVar = this.f14102y;
        if (dVar != null) {
            dVar.layout(0, 0, i14, i15);
        }
        Point point = this.f14093n;
        if (point != null) {
            if (point.x == i14 && point.y == i15) {
                Rect rect = this.f14094o;
                if (rect != null) {
                    this.f14096q.layout(rect.left, rect.top, rect.right, rect.bottom);
                }
            } else {
                this.f14093n = null;
                this.f14094o = null;
                this.f14095p = null;
                th.f fVar2 = this.f14096q;
                if (fVar2 != null) {
                    fVar2.setImageBitmap(null);
                    this.f14096q.invalidate();
                }
            }
        }
        ProgressBar progressBar = this.B;
        if (progressBar != null) {
            int measuredWidth = progressBar.getMeasuredWidth();
            int measuredHeight = this.B.getMeasuredHeight();
            this.B.layout((i14 - measuredWidth) / 2, (i15 - measuredHeight) / 2, (i14 + measuredWidth) / 2, (i15 + measuredHeight) / 2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.MeasureSpec.getMode(i10) != 0 ? View.MeasureSpec.getSize(i10) : this.f14083c.x, View.MeasureSpec.getMode(i11) != 0 ? View.MeasureSpec.getSize(i11) : this.f14083c.y);
        if (this.B != null) {
            Point point = f14079b0;
            int iMin = (Math.min(point.x, point.y) / 2) | Integer.MIN_VALUE;
            this.B.measure(iMin, iMin);
        }
    }

    public final void p() {
        PopupWindow popupWindow = this.L;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final void q() {
        th.b<Void, Boolean> bVar = this.f14092m;
        if (bVar != null) {
            bVar.a();
            this.f14092m = null;
        }
        I();
        J(true, false);
    }

    public final void s(int i10) {
        B();
        this.f14082b = i10;
        if (this.B == null) {
            ProgressBar progressBar = new ProgressBar(this.f14080a);
            this.B = progressBar;
            progressBar.setIndeterminate(true);
            this.B.setBackgroundColor(0);
            addView(this.B);
        }
        D();
    }

    public void setAcceptModeToPageView(int i10) {
        this.E = i10;
    }

    public void setCurrentSearchBoxIdx(long j10) {
        this.J = j10;
        z();
    }

    public void setDisplayMode(boolean z10) {
        this.f14086g = z10;
        th.f fVar = this.f14087h;
        if (fVar != null) {
            fVar.setColorFilter(getColorFilter());
        }
        th.f fVar2 = this.f14096q;
        if (fVar2 != null) {
            fVar2.setColorFilter(getColorFilter());
        }
    }

    public void setItemSelectBox(RectF rectF) {
        this.f14101w = rectF;
        this.x = null;
        z();
    }

    public void setLinkHighlighting(boolean z10) {
        this.A = z10;
        z();
    }

    public void setMode_paint(int i10) {
        this.O = i10;
    }

    public void setOnPageOperateListener(sh.c cVar) {
        this.H = cVar;
    }

    public void setSearchBoxes(RectF[] rectFArr) {
        if (rectFArr != null && rectFArr.length > 0) {
            Arrays.sort(rectFArr, new e());
            w.f16379a.put(this.f14082b, rectFArr);
        }
        z();
    }

    public void setUnReDoStateListener(sh.e eVar) {
    }

    public final void t() {
        int i10 = this.f14082b;
        HashMap<Integer, ArrayList<vh.a>> map = th.a.f16348a;
        if (!map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(this.f14082b), new ArrayList<>());
        }
        int i11 = this.f14082b;
        HashMap<Integer, ArrayList<vh.a>> map2 = th.a.f16349b;
        if (!map2.containsKey(Integer.valueOf(i11))) {
            map2.put(Integer.valueOf(this.f14082b), new ArrayList<>());
        }
    }

    public abstract void u();

    public abstract lib.zj.pdfeditor.c w(Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, int i15);

    public abstract lib.zj.pdfeditor.d x(Bitmap bitmap, int i10, int i11, int i12, int i13);

    public abstract lib.zj.pdfeditor.e y(Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, int i15);

    public final void z() {
        d dVar = this.f14102y;
        if (dVar != null) {
            dVar.postInvalidate();
        }
    }
}
