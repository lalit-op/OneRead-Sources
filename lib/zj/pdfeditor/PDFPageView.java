package lib.zj.pdfeditor;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import th.a0;
import th.k;
import th.q;
import th.r;
import th.s;
import th.y;
import th.z;

/* JADX INFO: loaded from: classes2.dex */
public class PDFPageView extends PageView implements lib.zj.pdfeditor.f {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f14014n0 = 0;
    public final WeakReference<th.d> c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ZjPDFCore f14015d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public RectF[] f14016e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Annotation[] f14017f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f14018g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final WeakReference<AlertDialog> f14019h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final EditText f14020i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final WeakReference<EditText> f14021j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public AsyncTask<String, Void, Void> f14022k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Runnable f14023l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Context f14024m0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f14025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f14026b;

        /* JADX INFO: renamed from: lib.zj.pdfeditor.PDFPageView$a$a, reason: collision with other inner class name */
        public class RunnableC0158a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ q f14028a;

            /* JADX INFO: renamed from: lib.zj.pdfeditor.PDFPageView$a$a$a, reason: collision with other inner class name */
            public class C0159a extends androidx.appcompat.widget.wps.system.b {
                public C0159a() {
                }

                public final void G(r rVar) {
                    PDFPageView pDFPageView = PDFPageView.this;
                    String[] strArr = rVar.f16372b;
                    int i10 = PDFPageView.f14014n0;
                    if (pDFPageView.N()) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(pDFPageView.f14024m0);
                        builder.setTitle(pDFPageView.getContext().getString(R.string.choose_value));
                        builder.setItems(strArr, new th.h(pDFPageView, strArr));
                        builder.create().show();
                    }
                }

                public final void H(lib.zj.pdfeditor.g gVar) {
                    int i10 = f.f14044b[gVar.f14230b.ordinal()];
                    RunnableC0158a runnableC0158a = RunnableC0158a.this;
                    if (i10 == 1) {
                        PDFPageView pDFPageView = PDFPageView.this;
                        int i11 = PDFPageView.f14014n0;
                        if (pDFPageView.N()) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(pDFPageView.f14024m0);
                            builder.setTitle("Signature checked");
                            builder.setPositiveButton(R.string.okay, new th.g());
                            AlertDialog alertDialogCreate = builder.create();
                            alertDialogCreate.setTitle("App built with no signature support");
                            alertDialogCreate.show();
                            return;
                        }
                        return;
                    }
                    if (i10 == 2) {
                        PDFPageView pDFPageView2 = PDFPageView.this;
                        int i12 = PDFPageView.f14014n0;
                        if (pDFPageView2.N()) {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(pDFPageView2.f14024m0);
                            builder2.setTitle("Select certificate and sign?");
                            builder2.setNegativeButton(R.string.cancel, new th.j());
                            builder2.setPositiveButton(R.string.okay, new k(pDFPageView2));
                            return;
                        }
                        return;
                    }
                    if (i10 != 3) {
                        return;
                    }
                    PDFPageView pDFPageView3 = PDFPageView.this;
                    int i13 = PDFPageView.f14014n0;
                    if (pDFPageView3.N()) {
                        th.i iVar = new th.i(pDFPageView3);
                        pDFPageView3.getClass();
                        iVar.c(new Void[0]);
                    }
                }

                public final void I(s sVar) {
                    PDFPageView.M(PDFPageView.this, sVar.f16373b);
                }
            }

            public RunnableC0158a(q qVar) {
                this.f14028a = qVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                q qVar = this.f14028a;
                if (qVar.f16371a) {
                    PDFPageView.this.f14023l0.run();
                }
                qVar.a(new C0159a());
            }
        }

        public a(float f10, float f11) {
            this.f14025a = f10;
            this.f14026b = f11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            q qVarPassClickEvent;
            PDFPageView pDFPageView = PDFPageView.this;
            try {
                qVarPassClickEvent = pDFPageView.f14015d0.passClickEvent(pDFPageView.f14082b, this.f14025a, this.f14026b);
            } catch (Exception e4) {
                e4.printStackTrace();
                qVarPassClickEvent = null;
            }
            if (pDFPageView.getActivity() == null || qVarPassClickEvent == null) {
                return;
            }
            pDFPageView.getActivity().runOnUiThread(new RunnableC0158a(qVarPassClickEvent));
        }
    }

    public class b implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f14031a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RectF f14032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArrayList f14033c;

        public b(RectF rectF, ArrayList arrayList) {
            this.f14032b = rectF;
            this.f14033c = arrayList;
        }

        @Override // th.y
        public final void a() {
            RectF rectF = this.f14031a;
            if (rectF.isEmpty()) {
                return;
            }
            PointF pointF = new PointF(rectF.left, rectF.bottom);
            ArrayList arrayList = this.f14033c;
            arrayList.add(pointF);
            arrayList.add(new PointF(rectF.right, rectF.bottom));
            arrayList.add(new PointF(rectF.right, rectF.top));
            arrayList.add(new PointF(rectF.left, rectF.top));
        }

        @Override // th.y
        public final void b(z zVar) {
            this.f14031a.union(zVar);
            this.f14032b.union(zVar);
        }

        @Override // th.y
        public final void c() {
            this.f14031a.setEmpty();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f14034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Annotation.Type f14035b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                PDFPageView.this.q();
            }
        }

        public c(ArrayList arrayList, Annotation.Type type) {
            this.f14034a = arrayList;
            this.f14035b = type;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PDFPageView pDFPageView = PDFPageView.this;
            try {
                ArrayList arrayList = this.f14034a;
                pDFPageView.f14015d0.addMarkupAnnotation(pDFPageView.f14082b, (PointF[]) arrayList.toArray(new PointF[arrayList.size()]), this.f14035b);
                if (pDFPageView.getActivity() != null) {
                    pDFPageView.getActivity().runOnUiThread(new a());
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14038a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                PDFPageView.this.q();
            }
        }

        public d(int i10) {
            this.f14038a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PDFPageView pDFPageView = PDFPageView.this;
            int i10 = this.f14038a;
            if (i10 != -1) {
                pDFPageView.f14015d0.deleteAnnotation(pDFPageView.f14082b, i10);
            }
            if (pDFPageView.getActivity() != null) {
                pDFPageView.getActivity().runOnUiThread(new a());
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14041a;

        public e(int i10) {
            this.f14041a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PDFPageView pDFPageView = PDFPageView.this;
            try {
                pDFPageView.f14016e0 = pDFPageView.f14015d0.getWidgetAreas(this.f14041a);
                PDFPageView.L(pDFPageView);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f14044b;

        static {
            int[] iArr = new int[SignatureState.values().length];
            f14044b = iArr;
            try {
                iArr[SignatureState.NoSupport.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14044b[SignatureState.Unsigned.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14044b[SignatureState.Signed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Annotation.Type.values().length];
            f14043a = iArr2;
            try {
                iArr2[Annotation.Type.HIGHLIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14043a[Annotation.Type.UNDERLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14043a[Annotation.Type.SQUIGGLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14043a[Annotation.Type.STRIKEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14043a[Annotation.Type.INK.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public class g implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    public class h implements DialogInterface.OnClickListener {

        public class a implements Runnable {

            /* JADX INFO: renamed from: lib.zj.pdfeditor.PDFPageView$h$a$a, reason: collision with other inner class name */
            public class RunnableC0160a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ EditText f14047a;

                public RunnableC0160a(EditText editText) {
                    this.f14047a = editText;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PDFPageView.M(PDFPageView.this, this.f14047a.getText().toString());
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                h hVar = h.this;
                try {
                    WeakReference<EditText> weakReference = PDFPageView.this.f14021j0;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    EditText editText = PDFPageView.this.f14021j0.get();
                    PDFPageView pDFPageView = PDFPageView.this;
                    boolean focusedWidgetText = pDFPageView.f14015d0.setFocusedWidgetText(pDFPageView.f14082b, editText.getText().toString());
                    WeakReference<Context> weakReference2 = PDFPageView.this.I;
                    if (weakReference2 == null) {
                        return;
                    }
                    Context context = weakReference2.get();
                    if (focusedWidgetText || !(context instanceof Activity)) {
                        return;
                    }
                    ((Activity) context).runOnUiThread(new RunnableC0160a(editText));
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }

        public h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            a0.f16350a.execute(new a());
        }
    }

    public class i implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    public PDFPageView(Context context, th.d dVar, ZjPDFCore zjPDFCore, Point point) {
        super(context, point);
        this.f14018g0 = -1;
        this.f14024m0 = context;
        Log.i("testt", "PDFPageView: " + (context instanceof Activity));
        this.c0 = new WeakReference<>(dVar);
        this.f14015d0 = zjPDFCore;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getContext().getString(R.string.fill_out_text_field));
        EditText editText = (EditText) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.textentry, (ViewGroup) null);
        this.f14020i0 = editText;
        builder.setView(editText);
        builder.setNegativeButton(R.string.cancel, new g());
        this.f14021j0 = new WeakReference<>(editText);
        builder.setPositiveButton(R.string.okay, new h());
        this.f14019h0 = new WeakReference<>(builder.create());
        EditText editText2 = new EditText(context);
        editText2.setInputType(128);
        editText2.setTransformationMethod(new PasswordTransformationMethod());
        new WeakReference(editText2);
        AlertDialog.Builder builder2 = new AlertDialog.Builder(context);
        builder2.setTitle(R.string.enter_password);
        builder2.setView(editText2);
        builder2.setNegativeButton(R.string.cancel, new i());
        new WeakReference(builder2.create());
    }

    public static void L(PDFPageView pDFPageView) {
        pDFPageView.f14017f0 = null;
        try {
            pDFPageView.f14017f0 = pDFPageView.f14015d0.getAnnotations(pDFPageView.f14082b);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static void M(PDFPageView pDFPageView, String str) {
        if (pDFPageView.N()) {
            pDFPageView.f14020i0.setText(str);
            WeakReference<AlertDialog> weakReference = pDFPageView.f14019h0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            weakReference.get().getWindow().setSoftInputMode(5);
            weakReference.get().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity getActivity() {
        Context context = this.f14024m0;
        Activity activity = (context == null || !(context instanceof Activity)) ? null : (Activity) context;
        StringBuilder sb2 = new StringBuilder("getActivity: ");
        sb2.append(activity == null);
        Log.i("testt", sb2.toString());
        return activity;
    }

    @Override // lib.zj.pdfeditor.PageView
    public final void C() {
        AsyncTask<String, Void, Void> asyncTask = this.f14022k0;
        if (asyncTask != null) {
            asyncTask.a();
            this.f14022k0 = null;
        }
        super.C();
    }

    @Override // lib.zj.pdfeditor.PageView
    public final void G(int i10, PointF pointF, float f10, boolean z10) {
        a0.f16350a.execute(new e(i10));
        super.G(i10, pointF, f10, z10);
    }

    public final boolean N() {
        Activity activity = getActivity();
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    @Override // lib.zj.pdfeditor.f
    public final LinkInfo g(float f10, float f11) {
        float width = (this.f14084e * getWidth()) / this.f14083c.x;
        float left = (f10 - getLeft()) / width;
        float top = (f11 - getTop()) / width;
        LinkInfo[] linkInfoArr = this.t;
        if (linkInfoArr == null) {
            return null;
        }
        for (LinkInfo linkInfo : linkInfoArr) {
            if (linkInfo.hitArea.contains(left, top)) {
                return linkInfo;
            }
        }
        return null;
    }

    @Override // lib.zj.pdfeditor.PageView
    public LinkInfo[] getLinkInfo() {
        return this.f14015d0.getPageLinks(this.f14082b);
    }

    @Override // lib.zj.pdfeditor.PageView
    public z[][] getText() {
        try {
            return this.f14015d0.textLines(this.f14082b);
        } catch (Throwable unused) {
            return new z[0][];
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:8:0x0028, B:17:0x0046, B:19:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0068, B:26:0x006e, B:28:0x0079, B:14:0x0040, B:16:0x0044), top: B:34:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0079 A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:8:0x0028, B:17:0x0046, B:19:0x0054, B:20:0x0058, B:22:0x005e, B:24:0x0068, B:26:0x006e, B:28:0x0079, B:14:0x0040, B:16:0x0044), top: B:34:0x0028 }] */
    @Override // lib.zj.pdfeditor.f
    public final boolean i(Annotation.Type type) {
        int i10;
        ArrayList<vh.b> arrayList;
        Iterator<vh.b> it;
        vh.b next;
        ArrayList arrayList2 = new ArrayList();
        RectF rectF = new RectF();
        A(new b(rectF, arrayList2));
        boolean z10 = false;
        if (arrayList2.size() == 0) {
            return false;
        }
        ZjPDFCore zjPDFCore = this.f14015d0;
        if (zjPDFCore != null) {
            lib.zj.pdfeditor.h pdfEditManager = zjPDFCore.getPdfEditManager();
            int i11 = this.f14082b;
            pdfEditManager.getClass();
            try {
                vh.b bVar = new vh.b();
                bVar.f17308a = i11;
                int i12 = vh.b.a.f17311a[type.ordinal()];
                if (i12 != 1) {
                    i10 = 3;
                    if (i12 != 2) {
                        if (i12 == 3) {
                            bVar.f17309b = 2;
                        }
                    }
                    Rect rect = new Rect();
                    bVar.f17310c = rect;
                    rectF.round(rect);
                    bVar.d = 0;
                    arrayList = pdfEditManager.f14231a;
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (next.d != 1 && bVar.a(next)) {
                            it.remove();
                            Objects.toString(bVar.f17310c);
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10) {
                        arrayList.add(bVar);
                        Objects.toString(bVar.f17310c);
                    }
                } else {
                    i10 = 1;
                }
                bVar.f17309b = i10;
                Rect rect2 = new Rect();
                bVar.f17310c = rect2;
                rectF.round(rect2);
                bVar.d = 0;
                arrayList = pdfEditManager.f14231a;
                it = arrayList.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.d != 1) {
                    }
                }
                if (!z10) {
                    arrayList.add(bVar);
                    Objects.toString(bVar.f17310c);
                }
            } catch (Throwable th2) {
                fd.b.P("addNormalAnno", th2);
            }
        }
        a0.f16350a.execute(new c(arrayList2, type));
        c();
        return true;
    }

    @Override // lib.zj.pdfeditor.f
    public final void k() {
        this.f14018g0 = -1;
        setItemSelectBox(null);
    }

    @Override // lib.zj.pdfeditor.f
    public final Hit o(float f10, float f11) {
        boolean z10;
        float width = (this.f14084e * getWidth()) / this.f14083c.x;
        float left = (f10 - getLeft()) / width;
        float top = (f11 - getTop()) / width;
        int i10 = 0;
        if (this.f14017f0 != null) {
            int i11 = 0;
            z10 = false;
            while (true) {
                Annotation[] annotationArr = this.f14017f0;
                if (i11 >= annotationArr.length) {
                    break;
                }
                if (annotationArr[i11].contains(left, top)) {
                    int i12 = f.f14043a[this.f14017f0[i11].type.ordinal()];
                    if (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5) {
                        this.f14018g0 = i11;
                        Annotation annotation = this.f14017f0[i11];
                        Annotation.Type type = annotation.type;
                        this.f14101w = annotation;
                        this.x = type;
                        z();
                        return Hit.Annotation;
                    }
                    z10 = true;
                }
                i11++;
            }
        } else {
            z10 = false;
        }
        this.f14018g0 = -1;
        setItemSelectBox(null);
        if (!this.f14015d0.javascriptSupported()) {
            return Hit.Nothing;
        }
        if (this.f14016e0 != null) {
            while (true) {
                RectF[] rectFArr = this.f14016e0;
                if (i10 >= rectFArr.length || z10) {
                    break;
                }
                if (rectFArr[i10].contains(left, top)) {
                    z10 = true;
                }
                i10++;
            }
        }
        if (!z10) {
            return Hit.Nothing;
        }
        a0.f16350a.execute(new a(left, top));
        return Hit.Widget;
    }

    @Override // lib.zj.pdfeditor.f
    public void setChangeReporter(Runnable runnable) {
        this.f14023l0 = runnable;
    }

    public void setNewCore(ZjPDFCore zjPDFCore) {
        this.f14015d0 = zjPDFCore;
    }

    @Override // lib.zj.pdfeditor.f
    public void setScale(float f10) {
        this.f14085f = f10;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047 A[Catch: all -> 0x0089, PHI: r6
  0x0047: PHI (r6v2 int) = (r6v1 int), (r6v3 int) binds: [B:14:0x003c, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0089, blocks: (B:11:0x0028, B:22:0x004c, B:24:0x005a, B:25:0x005e, B:27:0x0064, B:29:0x006e, B:31:0x0074, B:34:0x0080, B:19:0x0044, B:20:0x0047, B:21:0x004a), top: B:42:0x0028 }] */
    @Override // lib.zj.pdfeditor.PageView
    public final void u() {
        int i10 = this.f14018g0;
        if (i10 != -1) {
            a0.f16350a.execute(new d(i10));
            ZjPDFCore zjPDFCore = this.f14015d0;
            if (zjPDFCore != null && this.f14101w != null && this.x != null) {
                lib.zj.pdfeditor.h pdfEditManager = zjPDFCore.getPdfEditManager();
                int i11 = this.f14082b;
                RectF rectF = this.f14101w;
                Annotation.Type type = this.x;
                pdfEditManager.getClass();
                try {
                    vh.b bVar = new vh.b();
                    bVar.f17308a = i11;
                    int i12 = vh.b.a.f17311a[type.ordinal()];
                    boolean z10 = true;
                    if (i12 != 1) {
                        int i13 = 3;
                        if (i12 == 2) {
                            bVar.f17309b = i13;
                        } else if (i12 != 3) {
                            i13 = 4;
                            if (i12 == 4) {
                                bVar.f17309b = i13;
                            }
                        } else {
                            bVar.f17309b = 2;
                        }
                    } else {
                        bVar.f17309b = 1;
                    }
                    Rect rect = new Rect();
                    bVar.f17310c = rect;
                    rectF.round(rect);
                    bVar.d = 1;
                    ArrayList<vh.b> arrayList = pdfEditManager.f14231a;
                    Iterator<vh.b> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = false;
                            break;
                        }
                        vh.b next = it.next();
                        if (next.d == 0 && bVar.a(next)) {
                            it.remove();
                            Objects.toString(bVar.f17310c);
                            break;
                        }
                    }
                    if (!z10) {
                        arrayList.add(bVar);
                        Objects.toString(bVar.f17310c);
                    }
                } catch (Throwable th2) {
                    fd.b.P("deleteAnno", th2);
                }
            }
            this.f14018g0 = -1;
            Log.i("testt", "deleteSelectedAnnotation: ");
            setItemSelectBox(null);
            sh.c cVar = this.H;
            if (cVar != null) {
                ((PdfEditActivity.i) cVar).a();
            }
        }
    }

    @Override // lib.zj.pdfeditor.PageView
    public final lib.zj.pdfeditor.c w(Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, int i15) {
        return new lib.zj.pdfeditor.c(this, this.f14015d0, bitmap, i10, i11, i12, i13, i14, i15);
    }

    @Override // lib.zj.pdfeditor.PageView
    public final lib.zj.pdfeditor.d x(Bitmap bitmap, int i10, int i11, int i12, int i13) {
        return new lib.zj.pdfeditor.d(this, this.f14015d0, bitmap, i10, i11, i12, i13);
    }

    @Override // lib.zj.pdfeditor.PageView
    public final lib.zj.pdfeditor.e y(Bitmap bitmap, int i10, int i11, int i12, int i13, int i14, int i15) {
        return new lib.zj.pdfeditor.e(this, this.f14015d0, bitmap, i10, i11, i12, i13, i14, i15);
    }
}
