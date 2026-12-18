package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.base.AllReaderException;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.view.CustomProgressBar;
import alldocumentreader.office.viewer.filereader.viewer.pdf.guide.ConfirmEditGuideLayout;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import lib.zj.pdfeditor.Annotation;
import lib.zj.pdfeditor.PDFPageView;
import lib.zj.pdfeditor.PDFReaderView;
import lib.zj.pdfeditor.PageView;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public class PdfEditActivity extends PDFPreviewActivity implements sh.e, sh.a {

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final /* synthetic */ int f1308f2 = 0;
    public RelativeLayout A1;
    public RelativeLayout B1;
    public RelativeLayout C1;
    public RelativeLayout D1;
    public AppCompatImageView E1;
    public ViewGroup F1;
    public View G1;
    public AppCompatImageView H1;
    public AppCompatImageView I1;
    public AppCompatImageView J1;
    public LinearLayout K1;
    public ViewGroup L1;
    public View M1;
    public HorizontalScrollView N1;
    public CustomProgressBar O1;
    public TextView P1;
    public w.f Q1;
    public w.e R1;
    public ConfirmEditGuideLayout S1;
    public HashMap<Integer, Pair<Integer, Integer>> U1;
    public boolean X1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public boolean f1310b2;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public a8.d f1312d2;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public ViewGroup f1314r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public AppCompatImageView f1315s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public Space f1316t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public ImageView f1317u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public ImageView f1318v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public ImageView f1319w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public ImageView f1320x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public RelativeLayout f1321y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public RelativeLayout f1322z1;
    public AcceptMode T1 = AcceptMode.None;
    public int V1 = Color.parseColor(fd.b.t("R0YIMFQwMA==", "hXPllPof"));
    public int W1 = 7;
    public final Object Y1 = new Object();
    public boolean Z1 = false;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public final AtomicBoolean f1309a2 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public boolean f1311c2 = false;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public final g f1313e2 = new g();

    public enum AcceptMode {
        None,
        Highlight,
        Underline,
        StrikeOut,
        Ink,
        CopyText
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            ZjPDFCore zjPDFCore = pdfEditActivity.f1277x0;
            if (zjPDFCore != null) {
                boolean z10 = false;
                for (Map.Entry<Integer, ArrayList<vh.a>> entry : th.a.f16348a.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    ArrayList<vh.a> value = entry.getValue();
                    int size = value.size();
                    PointF[][] pointFArr = new PointF[size][];
                    int[] iArr = new int[size];
                    float[] fArr = new float[size];
                    pdfEditActivity.getResources().getDisplayMetrics();
                    int i10 = 0;
                    while (i10 < size) {
                        vh.a aVar = value.get(i10);
                        int i11 = aVar.f17307e;
                        float f10 = ((aVar.f17306c / aVar.d) / aVar.f17305b) / 2.0f;
                        pointFArr[i10] = (PointF[]) new ArrayList(aVar.f17304a).toArray(new PointF[0]);
                        iArr[i10] = i11;
                        fArr[i10] = f10;
                        i10++;
                        z10 = true;
                    }
                    try {
                        lib.zj.pdfeditor.h pdfEditManager = zjPDFCore.getPdfEditManager();
                        PointF pageSize = zjPDFCore.getPageSize(iIntValue);
                        pdfEditManager.getClass();
                        try {
                            ArrayList<vh.b> arrayListB = vh.b.b(iIntValue, pointFArr, iArr, fArr, pageSize);
                            pdfEditManager.f14231a.addAll(arrayListB);
                            arrayListB.size();
                        } catch (Throwable th2) {
                            fd.b.P("addInk", th2);
                        }
                        zjPDFCore.addInkAnnotation(iIntValue, pointFArr, iArr, fArr);
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                th.a.f16348a.clear();
                th.a.f16349b.clear();
                pdfEditActivity.f1267q.post(z10 ? new a.c(this, 8) : new a.d(this, 6));
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f1325a;

        public b(LinearLayout linearLayout) {
            this.f1325a = linearLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            LinearLayout linearLayout = this.f1325a;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.height = iIntValue;
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f1326a;

        public c(LinearLayout linearLayout) {
            this.f1326a = linearLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            LinearLayout linearLayout = this.f1326a;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.height = iIntValue;
            linearLayout.setLayoutParams(layoutParams);
            if (iIntValue == 0) {
                linearLayout.setVisibility(8);
            }
        }
    }

    public class d implements w.f.a {
        public d() {
        }

        @Override // w.f.a
        public final void a(boolean z10) {
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            if (z10) {
                int i10 = PdfEditActivity.f1308f2;
                pdfEditActivity.U0();
            }
            pdfEditActivity.Q1 = null;
        }
    }

    public class e implements w.f.a {
        public e() {
        }

        @Override // w.f.a
        public final void a(boolean z10) {
            PdfEditActivity.this.Q1 = null;
        }
    }

    public static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1329a;

        static {
            int[] iArr = new int[AcceptMode.values().length];
            f1329a = iArr;
            try {
                iArr[AcceptMode.CopyText.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1329a[AcceptMode.Highlight.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1329a[AcceptMode.Underline.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1329a[AcceptMode.StrikeOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1329a[AcceptMode.Ink.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            ViewGroup viewGroup = pdfEditActivity.f1314r1;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            pdfEditActivity.f1311c2 = false;
        }
    }

    public class h implements sh.d {
        public h() {
        }

        public final void a() {
            int i10 = PdfEditActivity.f1308f2;
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            pdfEditActivity.Q0();
            if (((PageView) pdfEditActivity.t.getDisplayedView()) != null) {
                uh.a aVar = uh.a.C0207a.f16784a;
                aVar.f16782a = pdfEditActivity.V1;
                aVar.f16783b = pdfEditActivity.W1;
            }
        }

        public final void b() {
            PageView pageView;
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            e0 e0Var = pdfEditActivity.t;
            if (e0Var == null || (pageView = (PageView) e0Var.getDisplayedView()) == null) {
                return;
            }
            if (pdfEditActivity.T1 == AcceptMode.CopyText) {
                pageView.a();
            } else {
                pageView.p();
            }
        }
    }

    public class i implements sh.c {
        public i() {
        }

        public final void a() {
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            pdfEditActivity.K0 = true;
            pdfEditActivity.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
            String strT = fd.b.t("F2QHdDpkP2w1dB1fN28GZQ==", "ncHE0FTi");
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PdfEditActivity.this.f1315s1.performClick();
        }
    }

    public class k implements CustomProgressBar.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1334a;

        public k(int i10) {
            this.f1334a = i10;
        }
    }

    public class l implements v.a.InterfaceC0208a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean[] f1336a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity$l$a$a, reason: collision with other inner class name */
            public class RunnableC0011a implements Runnable {
                public RunnableC0011a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                    pdfEditActivity.K0 = false;
                    w.f fVar = pdfEditActivity.Q1;
                    if (fVar != null) {
                        fVar.dismiss();
                    }
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Handler handler;
                RunnableC0011a runnableC0011a;
                l lVar = l.this;
                try {
                    ZjPDFCore zjPDFCore = PdfEditActivity.this.f1277x0;
                    PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                    if (zjPDFCore != null && zjPDFCore.hasChanges()) {
                        pdfEditActivity.f1277x0.onDestroy();
                        pdfEditActivity.f1277x0 = null;
                        ZjPDFCore zjPDFCoreS0 = pdfEditActivity.s0(pdfEditActivity.u0);
                        if (zjPDFCoreS0 != null) {
                            if (zjPDFCoreS0.needsPassword() && !TextUtils.isEmpty(pdfEditActivity.f1279y0)) {
                                zjPDFCoreS0.authenticatePassword(pdfEditActivity.f1279y0);
                            }
                            pdfEditActivity.f1277x0 = zjPDFCoreS0;
                            pdfEditActivity.f1267q.post(new s(pdfEditActivity, zjPDFCoreS0));
                        } else {
                            fd.b.P(fd.b.t("AmQIRQFpdA==", "igMV4F0q"), new AllReaderException(fd.b.t("HGUZIAZvKGVwZhlpbA==", "t5rPPvbG")));
                        }
                    }
                    handler = pdfEditActivity.f1267q;
                    runnableC0011a = new RunnableC0011a();
                } catch (Throwable th2) {
                    try {
                        fd.b.P(fd.b.t("B2EjYwFsEnNRdihfN2grbgFl", "4CAu14uf"), th2);
                        handler = PdfEditActivity.this.f1267q;
                        runnableC0011a = new RunnableC0011a();
                    } catch (Throwable th3) {
                        PdfEditActivity.this.f1267q.post(new RunnableC0011a());
                        throw th3;
                    }
                }
                handler.post(runnableC0011a);
            }
        }

        public class b implements Runnable {

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                    pdfEditActivity.K0 = false;
                    fd.b.f11340n = false;
                    w.f fVar = pdfEditActivity.Q1;
                    if (fVar != null) {
                        fVar.dismiss();
                    }
                }
            }

            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Handler handler;
                a aVar;
                e0.d dVarE;
                File fileI;
                Handler handler2;
                a aVar2;
                l lVar = l.this;
                try {
                    ZjPDFCore zjPDFCore = PdfEditActivity.this.f1277x0;
                    PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                    if (zjPDFCore != null && zjPDFCore.hasChanges() && !TextUtils.isEmpty(pdfEditActivity.u0)) {
                        a.m.f22e = true;
                        a0.a.f51f0 = true;
                        a0.a.f47d0 = true;
                        a0.a.f49e0 = true;
                        a0.a.f69o0 = true;
                        a0.a.f53g0 = true;
                        if (pdfEditActivity.f1312d2 == null) {
                            pdfEditActivity.f1312d2 = new a8.d();
                        }
                        pdfEditActivity.f1312d2.getClass();
                        long jA = a8.d.a();
                        File file = new File(pdfEditActivity.u0);
                        if (file.exists()) {
                            long length = (long) (file.length() * 2 * 1.1d);
                            a0.a.v(fd.b.t("FHILZUU9IA==", "SVSI3zsO") + a.m.U(pdfEditActivity, jA) + fd.b.t("XiAAZQBkej0g", "k0YiPLty") + a.m.U(pdfEditActivity, length));
                            if (jA < length) {
                                lVar.f1336a[0] = false;
                                pdfEditActivity.f1267q.post(new h.j(this, 5));
                                handler2 = pdfEditActivity.f1267q;
                                aVar2 = new a();
                            } else {
                                int i10 = Build.VERSION.SDK_INT;
                                LoadFileRepo.a aVar3 = LoadFileRepo.f404m;
                                if (i10 < 30) {
                                    StringBuilder sb2 = new StringBuilder();
                                    f.a aVarD = f.a.d();
                                    Context applicationContext = pdfEditActivity.getApplicationContext();
                                    aVarD.getClass();
                                    sb2.append(f.a.b(applicationContext));
                                    sb2.append(pdfEditActivity.q0.getName());
                                    String string = sb2.toString();
                                    if (pdfEditActivity.f1277x0.save(string)) {
                                        String str = pdfEditActivity.q0.getPath() + fd.b.t("MQ==", "XssjMqKv");
                                        f.a aVarD2 = f.a.d();
                                        Context applicationContext2 = pdfEditActivity.getApplicationContext();
                                        aVarD2.getClass();
                                        if (f.a.a(applicationContext2, string, str)) {
                                            a0.a.t(pdfEditActivity.getApplicationContext(), new File(pdfEditActivity.q0.getPath()));
                                            a0.a.N(pdfEditActivity.getApplicationContext(), pdfEditActivity.q0.getName(), new File(str));
                                            a0.a.t(pdfEditActivity.getApplicationContext(), new File(string));
                                            dVarE = aVar3.a(pdfEditActivity).E(pdfEditActivity.u0);
                                            if (dVarE != null) {
                                                dVarE.f10474e = System.currentTimeMillis();
                                                fileI = dVarE.i();
                                                dVarE.f10477h = fileI.length();
                                            }
                                        }
                                    } else {
                                        a0.a.v(fd.b.t("AWEYZUVwPmZwZQpyPHI=", "98SqBKaw"));
                                    }
                                } else {
                                    pdfEditActivity.f1277x0.save();
                                    dVarE = aVar3.a(pdfEditActivity).E(pdfEditActivity.u0);
                                    if (dVarE != null) {
                                        dVarE.f10474e = System.currentTimeMillis();
                                        fileI = dVarE.i();
                                        dVarE.f10477h = fileI.length();
                                    }
                                }
                                if (pdfEditActivity.f1277x0 != null && !TextUtils.isEmpty(pdfEditActivity.u0)) {
                                    pdfEditActivity.f1277x0.onDestroy();
                                    pdfEditActivity.f1277x0 = null;
                                    ZjPDFCore zjPDFCoreS0 = pdfEditActivity.s0(pdfEditActivity.u0);
                                    if (zjPDFCoreS0 != null) {
                                        if (zjPDFCoreS0.needsPassword() && !TextUtils.isEmpty(pdfEditActivity.f1279y0)) {
                                            zjPDFCoreS0.authenticatePassword(pdfEditActivity.f1279y0);
                                        }
                                        pdfEditActivity.f1277x0 = zjPDFCoreS0;
                                        pdfEditActivity.f1267q.post(new s(pdfEditActivity, zjPDFCoreS0));
                                    } else {
                                        fd.b.P(fd.b.t("A2QVRQhpdA==", "P9sslTUj"), new AllReaderException(fd.b.t("L2UNIA1vN2UQZitpbA==", "FHAznEeB")));
                                    }
                                    l.c.f13678s.a(pdfEditActivity).a();
                                }
                            }
                        } else {
                            handler2 = pdfEditActivity.f1267q;
                            aVar2 = new a();
                        }
                        handler2.post(aVar2);
                        return;
                    }
                    handler = pdfEditActivity.f1267q;
                    aVar = new a();
                } catch (Throwable th2) {
                    try {
                        fd.b.P(fd.b.t("F2E7ZTtwKWZvZSlpdA==", "FAjr3JAZ"), th2);
                        handler = PdfEditActivity.this.f1267q;
                        aVar = new a();
                    } catch (Throwable th3) {
                        PdfEditActivity.this.f1267q.post(new a());
                        throw th3;
                    }
                }
                handler.post(aVar);
            }
        }

        public l(boolean[] zArr) {
            this.f1336a = zArr;
        }

        @Override // v.a.InterfaceC0208a
        public final void a() {
            this.f1336a[0] = true;
            fd.b.f11340n = true;
            a8.g.a(PdfEditActivity.this.getApplicationContext()).f186b.execute(new b());
            String strT = fd.b.t("AWQhdBVzBnZVXylsOmNr", "33dHJgfd");
            fd.b.t("DXQobS1k", "poEBPQXd");
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
        }

        @Override // v.a.InterfaceC0208a
        public final void cancel() {
            this.f1336a[0] = true;
            String strT = fd.b.t("C2QQdGZ1LHNRdi9fMGxYY2s=", "9Bny9BDn");
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
            a8.g.a(PdfEditActivity.this.getApplicationContext()).f186b.execute(new a());
        }
    }

    public class m implements v.a.InterfaceC0208a {
        public m() {
        }

        @Override // v.a.InterfaceC0208a
        public final void a() {
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            if (pdfEditActivity.f1312d2 == null) {
                pdfEditActivity.f1312d2 = new a8.d();
            }
            pdfEditActivity.f1312d2.getClass();
            long jA = a8.d.a();
            File file = new File(pdfEditActivity.u0);
            if (file.exists()) {
                long length = (long) (file.length() * 1.1d);
                a0.a.v(fd.b.t("BXIHZVM9IA==", "6Icbs7Ym") + a.m.U(pdfEditActivity, jA) + fd.b.t("XiAAZQBkej0g", "xVaHszvu") + a.m.U(pdfEditActivity, length));
                if (jA < length) {
                    pdfEditActivity.G0(pdfEditActivity.getString(R.string.all_reader1_save_failed_insufficient));
                    return;
                }
            }
            if (pdfEditActivity.Y0 == null) {
                w.a aVar = new w.a(pdfEditActivity);
                pdfEditActivity.Y0 = aVar;
                if (aVar.f17326c != null && aVar.getContext() != null) {
                    aVar.f17326c.setText(aVar.getContext().getString(R.string.loading));
                }
            }
            if (!pdfEditActivity.Y0.isShowing()) {
                pdfEditActivity.Y0.show();
            }
            fd.b.f11340n = true;
            a8.g.a(pdfEditActivity.getApplicationContext()).f185a.execute(new i0(pdfEditActivity));
        }

        @Override // v.a.InterfaceC0208a
        public final void cancel() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030 A[PHI: r2
  0x0030: PHI (r2v1 java.lang.Boolean) = (r2v0 java.lang.Boolean), (r2v6 java.lang.Boolean) binds: [B:10:0x0019, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    public static void O0(PdfEditActivity pdfEditActivity) {
        boolean zBooleanValue;
        ConfirmEditGuideLayout confirmEditGuideLayout = pdfEditActivity.S1;
        if ((confirmEditGuideLayout == null || !confirmEditGuideLayout.f1373s) && pdfEditActivity.J1 != null) {
            alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
            alldocumentreader.office.viewer.filereader.data.b bVarA = aVar.a(pdfEditActivity);
            Boolean boolValueOf = bVarA.f396r;
            com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
            int i10 = 0;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                boolValueOf = Boolean.valueOf(aVar2.a(bVarA.f380a).a(alldocumentreader.office.viewer.filereader.data.b.V, false));
                bVarA.f396r = boolValueOf;
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                return;
            }
            alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar.a(pdfEditActivity);
            bVarA2.f396r = Boolean.TRUE;
            com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(bVarA2.f380a), alldocumentreader.office.viewer.filereader.data.b.V, true);
            ConfirmEditGuideLayout confirmEditGuideLayout2 = new ConfirmEditGuideLayout(pdfEditActivity);
            pdfEditActivity.S1 = confirmEditGuideLayout2;
            confirmEditGuideLayout2.setHighLight(pdfEditActivity.J1);
            pdfEditActivity.S1.setOnEditConfirmClickListener(new g0(pdfEditActivity, i10));
            ConfirmEditGuideLayout confirmEditGuideLayout3 = pdfEditActivity.S1;
            confirmEditGuideLayout3.getClass();
            try {
                ViewParent parent = confirmEditGuideLayout3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(confirmEditGuideLayout3);
                }
                confirmEditGuideLayout3.setVisibility(0);
                FrameLayout frameLayout = (FrameLayout) confirmEditGuideLayout3.f1371q.findViewById(android.R.id.content);
                if (frameLayout != null) {
                    frameLayout.addView(confirmEditGuideLayout3, new ConstraintLayout.b(-1, -1));
                }
                confirmEditGuideLayout3.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(confirmEditGuideLayout3, 17));
                confirmEditGuideLayout3.f1373s = true;
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("HmYJbHM=", "l0a8iLfI"), th2);
            }
        }
    }

    @Override // sh.a
    public final void A(int i10, int i11) {
        if (this.f1314r1 == null) {
            return;
        }
        if (i11 == 1 || i11 == 2) {
            Handler handler = this.f1267q;
            g gVar = this.f1313e2;
            if (i10 == 0 || i10 == 2) {
                if (this.f1311c2) {
                    return;
                }
                this.f1311c2 = true;
                handler.postDelayed(gVar, 100L);
                return;
            }
            if (this.f1311c2) {
                this.f1311c2 = false;
                handler.removeCallbacks(gVar);
            }
            this.f1314r1.setVisibility(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[PHI: r3
  0x0075: PHI (r3v5 boolean) = (r3v3 boolean), (r3v6 boolean), (r3v8 boolean) binds: [B:30:0x0073, B:25:0x0064, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    public void OnAcceptButtonClick(View view) {
        e0 e0Var = this.t;
        if (e0Var == null) {
            return;
        }
        lib.zj.pdfeditor.f fVar = (lib.zj.pdfeditor.f) e0Var.getDisplayedView();
        int i10 = f.f1329a[this.T1.ordinal()];
        boolean zF = false;
        if (i10 != 1) {
            if (i10 == 2) {
                zF = fVar != null ? fVar.i(Annotation.Type.HIGHLIGHT) : false;
                this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
                if (!zF) {
                    G0(getString(R.string.no_text_selected));
                }
            } else if (i10 == 3) {
                zF = fVar != null ? fVar.i(Annotation.Type.UNDERLINE) : false;
                this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
                if (!zF) {
                    G0(getString(R.string.no_text_selected));
                }
            } else if (i10 == 4) {
                zF = fVar != null ? fVar.i(Annotation.Type.STRIKEOUT) : false;
                this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
                if (!zF) {
                    G0(getString(R.string.no_text_selected));
                }
            } else if (i10 == 5) {
                zF = !th.a.f16348a.isEmpty();
                a8.g.a(getApplicationContext()).f186b.execute(new a());
                this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
            }
        } else if (fVar != null) {
            zF = fVar.f();
            this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
            G0(zF ? getString(R.string.already_copy) : getString(R.string.no_text_selected));
            fVar.a();
        }
        if (zF && !this.K0) {
            this.K0 = true;
        }
        e0 e0Var2 = this.t;
        if (e0Var2 != null) {
            e0Var2.setMode(PDFReaderView.Mode.Viewing);
            this.t.setCanSelectDelete(true);
        }
    }

    public void OnCancelAcceptButtonClick(View view) {
        PageView pageViewI0 = i0();
        if (pageViewI0 != null) {
            pageViewI0.a();
            pageViewI0.c();
            V0();
        }
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setMode(PDFReaderView.Mode.Viewing);
        }
        P0();
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
        try {
            e0 e0Var2 = this.t;
            if (e0Var2 != null) {
                e0Var2.setMode(PDFReaderView.Mode.Viewing);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void OnCancelAnnotButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Main;
        y0(-1);
    }

    public void OnCancelDeleteButtonClick(View view) {
        lib.zj.pdfeditor.f fVar;
        e0 e0Var = this.t;
        if (e0Var != null && (fVar = (lib.zj.pdfeditor.f) e0Var.getDisplayedView()) != null) {
            fVar.k();
        }
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
    }

    public void OnCopyTextButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Accept;
        this.T1 = AcceptMode.CopyText;
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setMode(PDFReaderView.Mode.Selecting);
            lib.zj.pdfeditor.f fVar = (lib.zj.pdfeditor.f) this.t.getDisplayedView();
            if (fVar != null) {
                fVar.a();
            }
        }
        y0(1);
        G0(getString(R.string.select_text));
    }

    public void OnEditAnnotButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
    }

    public void OnHighlightButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Accept;
        this.T1 = AcceptMode.Highlight;
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setMode(PDFReaderView.Mode.Selecting);
        }
        y0(-1);
        G0(getString(R.string.select_text));
    }

    public void OnInkButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Accept;
        this.T1 = AcceptMode.Ink;
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setMode(PDFReaderView.Mode.Drawing);
        }
        y0(-1);
    }

    public void OnStrikeOutButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Accept;
        this.T1 = AcceptMode.StrikeOut;
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setMode(PDFReaderView.Mode.Selecting);
        }
        y0(-1);
        G0(getString(R.string.select_text));
    }

    public void OnUnderlineButtonClick(View view) {
        this.f1276w0 = PDFPreviewActivity.TopBarMode.Accept;
        this.T1 = AcceptMode.Underline;
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setMode(PDFReaderView.Mode.Selecting);
        }
        y0(-1);
        G0(getString(R.string.select_text));
    }

    public final void P0() {
        Iterator<Map.Entry<Integer, ArrayList<vh.a>>> it = th.a.f16348a.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            e0 e0Var = this.t;
            if (e0Var != null) {
                ((PDFPageView) e0Var.i(iIntValue)).z();
            }
        }
        th.a.f16348a.clear();
        th.a.f16349b.clear();
        e0 e0Var2 = this.t;
        if (e0Var2 != null) {
            e0Var2.setMode(PDFReaderView.Mode.Viewing);
        }
    }

    public final void Q0() {
        int i10;
        if (this.f1314r1 != null) {
            int i11 = getResources().getConfiguration().orientation;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f1314r1.getLayoutParams();
            if (i11 != 2) {
                if (i11 == 1) {
                    i10 = 0;
                    layoutParams.setMarginStart(0);
                }
                this.f1314r1.setLayoutParams(layoutParams);
            }
            layoutParams.setMarginStart((int) ((getResources().getDisplayMetrics().density * 102.0f) + 0.5f));
            i10 = (int) ((getResources().getDisplayMetrics().density * 102.0f) + 0.5f);
            layoutParams.setMarginEnd(i10);
            this.f1314r1.setLayoutParams(layoutParams);
        }
    }

    public final void R0(boolean z10) {
        this.J1.setEnabled(z10);
        this.J1.setAlpha(z10 ? 1.0f : 0.8f);
        this.J1.setImageResource(z10 ? R.drawable.ic_yes : R.drawable.ic_yes_disable);
    }

    public final void S0(int i10) {
        Object obj;
        Object obj2;
        HashMap<Integer, Pair<Integer, Integer>> map = this.U1;
        if (map == null || map.size() <= 0 || this.f1268r == null) {
            return;
        }
        j5.m mVar = new j5.m();
        mVar.z(200L);
        mVar.H(new j5.b());
        for (Pair<Integer, Integer> pair : this.U1.values()) {
            if (pair != null && (obj2 = pair.first) != null) {
                this.f1268r.findViewById(((Integer) obj2).intValue()).setVisibility(8);
            }
        }
        Pair<Integer, Integer> pair2 = this.U1.get(Integer.valueOf(i10));
        if (pair2 == null || (obj = pair2.first) == null) {
            return;
        }
        this.f1268r.findViewById(((Integer) obj).intValue()).setVisibility(0);
        j5.l.a(this.N1, mVar);
        Integer num = (Integer) pair2.second;
        if (num != null) {
            uh.a.C0207a.f16784a.f16782a = num.intValue();
            this.V1 = num.intValue();
        }
    }

    public final void T0(boolean z10, boolean z11, boolean z12) {
        View view = this.G1;
        if (view != null) {
            view.setBackgroundResource((z10 || z11) ? R.drawable.shape_line_r1 : R.drawable.shape_line_divider);
        }
        AppCompatImageView appCompatImageView = this.I1;
        if (appCompatImageView != null) {
            appCompatImageView.setEnabled(z10);
            this.I1.setImageResource(z10 ? R.drawable.ic_more_redo_enable : R.drawable.ic_more_redo_disable);
        }
        AppCompatImageView appCompatImageView2 = this.H1;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setEnabled(z11);
            this.H1.setImageResource(z11 ? R.drawable.ic_more_undo_enable : R.drawable.ic_more_undo_disable);
        }
        ViewGroup viewGroup = this.F1;
        if (viewGroup != null) {
            viewGroup.setVisibility(z12 ? 0 : 8);
        }
    }

    public final void U0() {
        this.C0 = false;
        this.B.setVisibility(0);
        this.f1315s1.setVisibility(0);
        this.K.setVisibility(0);
        this.D1.setVisibility(8);
        this.f1314r1.setVisibility(8);
        OnCancelAnnotButtonClick(this.E1);
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setCanSelectDelete(false);
            this.t.setLinksEnable(true);
        }
        this.I.setForceHide(false);
        e0 e0Var2 = this.t;
        if (e0Var2 != null) {
            e0Var2.post(new n(this, 3));
        }
    }

    public final void V0() {
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.setCanSelectDelete(false);
            lib.zj.pdfeditor.f fVar = (lib.zj.pdfeditor.f) this.t.getDisplayedView();
            if (fVar != null) {
                fVar.k();
                fVar.c();
            }
        }
    }

    public final void W0() {
        lib.zj.pdfeditor.f fVar;
        e0 e0Var = this.t;
        if (e0Var == null || (fVar = (lib.zj.pdfeditor.f) e0Var.getDisplayedView()) == null) {
            return;
        }
        fVar.a();
    }

    public final void X0() {
        e0 e0Var = this.t;
        if (e0Var != null) {
            for (Map.Entry<vh.d, View> entry : e0Var.d.entrySet()) {
                if (entry.getKey().f17316a) {
                    KeyEvent.Callback callback = (View) entry.getValue();
                    if (callback instanceof lib.zj.pdfeditor.f) {
                        lib.zj.pdfeditor.f fVar = (lib.zj.pdfeditor.f) callback;
                        fVar.p();
                        fVar.k();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void Y0(boolean z10) {
        String str;
        String str2;
        String str3;
        String str4;
        String strConcat;
        if (z10) {
            str = "AWRbdG5jC25TZSZfMGxYY2s=";
            str2 = "WYd21j7B";
        } else {
            str = "F2QHdDpkNW41XxtsOmNr";
            str2 = "lGm3fvu5";
        }
        String strT = fd.b.t(str, str2);
        int i10 = f.f1329a[this.T1.ordinal()];
        if (i10 == 1) {
            str3 = "O2MicHk=";
            str4 = "Zz6RNuej";
        } else if (i10 == 2) {
            str3 = "D2g9ZwRsBWdYdA==";
            str4 = "w9PTllgE";
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    str3 = "G3M8cixrDnRYciV1NGg=";
                    str4 = "AQDHEkDM";
                } else if (i10 == 5) {
                    strConcat = strT.concat(fd.b.t("LWccYQNmM3Rp", "xp51wjVX"));
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "poEBPQXd", strConcat, "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
                }
                if (this.T1 != AcceptMode.None) {
                    String strConcat2 = strT.concat(fd.b.t("O3QidAVs", "MmhLiLhX"));
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "poEBPQXd", strConcat2, "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat2);
                }
            }
            str3 = "O3UjZAFyIWleZQ==";
            str4 = "mBllooNw";
        }
        strConcat = strT.concat(fd.b.t(str3, str4));
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "poEBPQXd", strConcat, "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
        if (this.T1 != AcceptMode.None) {
            String strConcat3 = strT.concat(fd.b.t("O3QidAVs", "MmhLiLhX"));
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "poEBPQXd", strConcat3, "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat3);
        }
    }

    public final void Z0() {
        if (this.R1 == null) {
            w.e eVar = new w.e(this);
            this.R1 = eVar;
            eVar.f16790g = new m();
        }
        if (this.R1.isShowing()) {
            return;
        }
        this.R1.show();
    }

    public final void a1(final w.f.a aVar) {
        final boolean[] zArr = {false};
        if (this.Q1 == null) {
            v.c.P(this);
            w.f fVar = new w.f(this);
            this.Q1 = fVar;
            fVar.f17340j = new l(zArr);
        }
        if (this.Q1.isShowing()) {
            return;
        }
        this.Q1.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.f0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i10 = PdfEditActivity.f1308f2;
                w.f.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(zArr[0]);
                }
            }
        });
        this.Q1.show();
        String strT = fd.b.t("MWQDdBRzU3ZVcCVwJnBuczJvdw==", "AKTjK2qi");
        fd.b.t("DXQobS1k", "poEBPQXd");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
    }

    public final void b1(LinearLayout linearLayout, boolean z10) {
        ValueAnimator valueAnimatorOfInt;
        ValueAnimator.AnimatorUpdateListener cVar;
        if (linearLayout != null) {
            if (linearLayout.getVisibility() == 8 && z10) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cm_dp_102);
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                layoutParams.height = 0;
                linearLayout.setLayoutParams(layoutParams);
                linearLayout.setVisibility(0);
                valueAnimatorOfInt = ValueAnimator.ofInt(0, dimensionPixelSize);
                valueAnimatorOfInt.setDuration(350L);
                cVar = new b(linearLayout);
            } else {
                if (linearLayout.getVisibility() != 0) {
                    return;
                }
                valueAnimatorOfInt = ValueAnimator.ofInt(linearLayout.getHeight(), 0);
                valueAnimatorOfInt.setDuration(350L);
                cVar = new c(linearLayout);
            }
            valueAnimatorOfInt.addUpdateListener(cVar);
            valueAnimatorOfInt.start();
        }
    }

    public final void c1(boolean z10, boolean z11) {
        if (this.f1276w0 == PDFPreviewActivity.TopBarMode.Accept && this.T1 == AcceptMode.Ink) {
            T0(z11, z10, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void e0(Bundle bundle) {
        boolean z10;
        super.e0(bundle);
        v.c.P(this);
        if (Build.VERSION.SDK_INT < 30) {
            z10 = alldocumentreader.office.viewer.filereader.utils.a.c(this, new File(this.u0));
            if (this.Z0 == null) {
                this.Z0 = new a8.j<>(this);
            }
        }
        this.X1 = z10;
        if (this.Z0 == null) {
            this.Z0 = new a8.j<>(this);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void h0() {
        AppCompatImageView appCompatImageView = this.f1315s1;
        if (appCompatImageView == null) {
            return;
        }
        appCompatImageView.performClick();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void k0(Boolean bool, Boolean bool2) {
        if (this.f1315s1 == null || this.f1316t1 == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        if (!bool2.booleanValue()) {
            this.f1315s1.setVisibility(zBooleanValue ? 0 : 8);
            this.f1316t1.setVisibility(zBooleanValue ? 0 : 8);
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cm_dp_74);
        if (bool.booleanValue()) {
            alldocumentreader.office.viewer.filereader.viewer.common.a.b(dimensionPixelSize, this.f1315s1);
        } else {
            alldocumentreader.office.viewer.filereader.viewer.common.a.a(dimensionPixelSize, this.f1315s1);
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.cm_dp_80);
        if (bool.booleanValue()) {
            alldocumentreader.office.viewer.filereader.viewer.common.a.b(dimensionPixelSize2, this.f1316t1);
        } else {
            alldocumentreader.office.viewer.filereader.viewer.common.a.a(dimensionPixelSize2, this.f1316t1);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final boolean m0() {
        ConfirmEditGuideLayout confirmEditGuideLayout = this.S1;
        if (confirmEditGuideLayout != null && confirmEditGuideLayout.f1373s) {
            confirmEditGuideLayout.p();
        }
        V0();
        W0();
        ZjPDFCore zjPDFCore = this.f1277x0;
        if (zjPDFCore != null) {
            ArrayList<vh.b> arrayList = zjPDFCore.getPdfEditManager().f14231a;
            arrayList.size();
            if (!arrayList.isEmpty()) {
                PDFPreviewActivity.TopBarMode topBarMode = this.f1276w0;
                if (topBarMode != PDFPreviewActivity.TopBarMode.Annot && topBarMode != PDFPreviewActivity.TopBarMode.Accept && topBarMode != PDFPreviewActivity.TopBarMode.Delete) {
                    a1(new e());
                    return true;
                }
                AppCompatImageView appCompatImageView = this.E1;
                if (appCompatImageView != null) {
                    appCompatImageView.performClick();
                }
                return true;
            }
        }
        RelativeLayout relativeLayout = this.D1;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return false;
        }
        AppCompatImageView appCompatImageView2 = this.E1;
        if (appCompatImageView2 != null) {
            appCompatImageView2.performClick();
        }
        return true;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void n0() {
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void o0() {
        super.o0();
        this.t.setUnReDoStateListener(this);
        this.t.setOnPageOrientationChangeListener(new h());
        this.t.setOnPageOperateListener(new i());
    }

    /* JADX WARN: Code duplicated, block: B:99:0x034f  */
    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity, android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        String str;
        String str2;
        Object obj;
        super.onClick(view);
        int id2 = view.getId();
        if (id2 != R.id.btn_edit_pdf) {
            switch (id2) {
                case R.id.color_1 /* 2131296471 */:
                case R.id.color_10 /* 2131296472 */:
                case R.id.color_11 /* 2131296473 */:
                case R.id.color_12 /* 2131296474 */:
                case R.id.color_13 /* 2131296475 */:
                case R.id.color_14 /* 2131296476 */:
                case R.id.color_15 /* 2131296477 */:
                case R.id.color_2 /* 2131296478 */:
                case R.id.color_3 /* 2131296479 */:
                case R.id.color_4 /* 2131296480 */:
                case R.id.color_5 /* 2131296481 */:
                case R.id.color_6 /* 2131296482 */:
                case R.id.color_7 /* 2131296483 */:
                case R.id.color_8 /* 2131296484 */:
                case R.id.color_9 /* 2131296485 */:
                    S0(view.getId());
                    return;
                default:
                    switch (id2) {
                        case R.id.pdf_bottom_1_edit_copy /* 2131296855 */:
                            if (this.Z1) {
                                G0(getString(R.string.no_recognizable_text));
                            } else {
                                P0();
                                V0();
                                RelativeLayout relativeLayout = this.f1321y1;
                                Object obj2 = androidx.core.content.a.f3557a;
                                relativeLayout.setBackground(androidx.core.content.a.c.b(this, R.drawable.bg_view_edit_select));
                                this.f1322z1.setBackground(null);
                                this.A1.setBackground(null);
                                this.B1.setBackground(null);
                                this.C1.setBackground(null);
                                b1(this.K1, false);
                                T0(false, false, false);
                                R0(false);
                                OnCopyTextButtonClick(this.f1321y1);
                            }
                            str = "F2QHdDpjNXApXxtsOmNr";
                            str2 = "dzF2yp08";
                            break;
                        case R.id.pdf_bottom_1_edit_draw /* 2131296856 */:
                            if (this.X1) {
                                Z0();
                            } else {
                                PageView pageViewI0 = i0();
                                if (pageViewI0 != null) {
                                    pageViewI0.a();
                                    pageViewI0.c();
                                    V0();
                                }
                                e0 e0Var = this.t;
                                if (e0Var != null) {
                                    e0Var.setMode(PDFReaderView.Mode.Viewing);
                                }
                                V0();
                                if (this.C1.getBackground() == null) {
                                    uh.a aVar = uh.a.C0207a.f16784a;
                                    aVar.f16782a = this.V1;
                                    aVar.f16783b = this.W1;
                                    HashMap<Integer, Pair<Integer, Integer>> map = this.U1;
                                    if (map != null && map.size() > 0) {
                                        for (Map.Entry<Integer, Pair<Integer, Integer>> entry : this.U1.entrySet()) {
                                            Pair<Integer, Integer> value = entry.getValue();
                                            if (value != null && (obj = value.second) != null && ((Integer) obj).intValue() == this.V1) {
                                                S0(entry.getKey().intValue());
                                            }
                                        }
                                    }
                                    this.f1322z1.setBackground(null);
                                    this.f1321y1.setBackground(null);
                                    W0();
                                    this.A1.setBackground(null);
                                    this.B1.setBackground(null);
                                    RelativeLayout relativeLayout2 = this.C1;
                                    Object obj3 = androidx.core.content.a.f3557a;
                                    relativeLayout2.setBackground(androidx.core.content.a.c.b(this, R.drawable.bg_view_edit_select));
                                    b1(this.K1, true);
                                    T0(false, false, true);
                                    R0(false);
                                    OnInkButtonClick(this.C1);
                                    this.N1.setVisibility(0);
                                    PageView pageViewI1 = i0();
                                    if (pageViewI1 != null) {
                                        pageViewI1.setMode_paint(0);
                                    }
                                    this.t.setUnReDoStateListener(this);
                                } else {
                                    LinearLayout linearLayout = this.K1;
                                    b1(linearLayout, linearLayout.getVisibility() != 0);
                                    OnInkButtonClick(this.C1);
                                }
                            }
                            str = "IWQHdDxnGWFWZiN0Ol9SbDNjaw==";
                            str2 = "FMDnckqV";
                            break;
                        case R.id.pdf_bottom_1_edit_highlight /* 2131296857 */:
                            if (this.X1) {
                                Z0();
                            } else if (this.Z1) {
                                G0(getString(R.string.no_recognizable_text));
                            } else {
                                P0();
                                V0();
                                this.f1322z1.setBackground(null);
                                this.f1321y1.setBackground(null);
                                W0();
                                this.A1.setBackground(null);
                                RelativeLayout relativeLayout3 = this.B1;
                                Object obj4 = androidx.core.content.a.f3557a;
                                relativeLayout3.setBackground(androidx.core.content.a.c.b(this, R.drawable.bg_view_edit_select));
                                this.C1.setBackground(null);
                                b1(this.K1, false);
                                T0(false, false, false);
                                R0(false);
                                OnHighlightButtonClick(this.B1);
                            }
                            str = "F2QHdDpoM2c4bBFnO3Q3Y19pUWs=";
                            str2 = "YEDt0cCH";
                            break;
                        case R.id.pdf_bottom_1_edit_middle /* 2131296858 */:
                            if (this.X1) {
                                Z0();
                            } else if (this.Z1) {
                                G0(getString(R.string.no_recognizable_text));
                            } else {
                                P0();
                                V0();
                                this.f1322z1.setBackground(null);
                                this.f1321y1.setBackground(null);
                                W0();
                                RelativeLayout relativeLayout4 = this.A1;
                                Object obj5 = androidx.core.content.a.f3557a;
                                relativeLayout4.setBackground(androidx.core.content.a.c.b(this, R.drawable.bg_view_edit_select));
                                this.B1.setBackground(null);
                                this.C1.setBackground(null);
                                b1(this.K1, false);
                                T0(false, false, false);
                                R0(false);
                                OnStrikeOutButtonClick(this.A1);
                            }
                            str = "AWQkdDtzOXJZayh0PHIldQFoCWMuaRBr";
                            str2 = "PKnCyrkR";
                            break;
                        case R.id.pdf_bottom_1_edit_under /* 2131296859 */:
                            if (this.X1) {
                                Z0();
                            } else if (this.Z1) {
                                G0(getString(R.string.no_recognizable_text));
                            } else {
                                P0();
                                V0();
                                RelativeLayout relativeLayout5 = this.f1322z1;
                                Object obj6 = androidx.core.content.a.f3557a;
                                relativeLayout5.setBackground(androidx.core.content.a.c.b(this, R.drawable.bg_view_edit_select));
                                this.f1321y1.setBackground(null);
                                W0();
                                this.A1.setBackground(null);
                                this.B1.setBackground(null);
                                this.C1.setBackground(null);
                                b1(this.K1, false);
                                T0(false, false, false);
                                R0(false);
                                OnUnderlineButtonClick(this.f1322z1);
                            }
                            str = "AWQkdDt1I2RVciFpOmUVYwppNWs=";
                            str2 = "FsJDkOfX";
                            break;
                        default:
                            switch (id2) {
                                case R.id.pdf_toolbar_edit_back /* 2131296866 */:
                                    if (this.f1276w0 != PDFPreviewActivity.TopBarMode.Annot) {
                                        e0 e0Var2 = this.t;
                                        if (e0Var2 != null) {
                                            if (e0Var2.q0 != null) {
                                                e0Var2.q0 = null;
                                            }
                                            if (e0Var2.getmMode() == PDFReaderView.Mode.Drawing) {
                                                b1(this.K1, false);
                                            }
                                        }
                                        OnCancelAcceptButtonClick(this.E1);
                                        this.f1321y1.setBackground(null);
                                        W0();
                                        this.f1322z1.setBackground(null);
                                        this.A1.setBackground(null);
                                        this.B1.setBackground(null);
                                        this.C1.setBackground(null);
                                        T0(false, false, false);
                                        R0(false);
                                        e0 e0Var3 = this.t;
                                        if (e0Var3 != null) {
                                            e0Var3.setCanSelectDelete(true);
                                        }
                                        Y0(true);
                                        return;
                                    }
                                    fd.b.t("HW4tbAxjMTpwYhljOO/UjFBsXXMmIDlvDmw0YSfv1owBaAF3RW01cmU=", "aVUjc7wM");
                                    ZjPDFCore zjPDFCore = this.f1277x0;
                                    if (zjPDFCore != null) {
                                        ArrayList<vh.b> arrayList = zjPDFCore.getPdfEditManager().f14231a;
                                        arrayList.size();
                                        if (!arrayList.isEmpty()) {
                                            a1(new d());
                                        } else {
                                            U0();
                                        }
                                    } else {
                                        U0();
                                    }
                                    str = "AWQkdDtlNWlEXy5sPWNr";
                                    str2 = "J4DVos88";
                                    break;
                                    break;
                                case R.id.pdf_toolbar_edit_ok /* 2131296867 */:
                                    this.f1321y1.setBackground(null);
                                    this.f1322z1.setBackground(null);
                                    this.A1.setBackground(null);
                                    this.B1.setBackground(null);
                                    this.C1.setBackground(null);
                                    W0();
                                    T0(false, false, false);
                                    R0(false);
                                    b1(this.K1, false);
                                    OnAcceptButtonClick(this.J1);
                                    Y0(false);
                                    return;
                                case R.id.pdf_toolbar_edit_redo /* 2131296868 */:
                                    PageView pageViewI2 = i0();
                                    if (pageViewI2 != null) {
                                        try {
                                            if (th.a.b(pageViewI2.f14082b).size() > 0) {
                                                int size = th.a.b(pageViewI2.f14082b).size() - 1;
                                                th.a.a(pageViewI2.f14082b).add(th.a.b(pageViewI2.f14082b).get(size));
                                                th.a.b(pageViewI2.f14082b).remove(size);
                                                pageViewI2.z();
                                            }
                                        } catch (Exception e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                    this.t.W();
                                    str = "EmQgdClyUmNfdi9yDGNdaTlr";
                                    str2 = "fLwIv7s7";
                                    break;
                                case R.id.pdf_toolbar_edit_undo /* 2131296869 */:
                                    PageView pageViewI3 = i0();
                                    if (pageViewI3 != null && th.a.a(pageViewI3.f14082b) != null && th.a.a(pageViewI3.f14082b).size() > 0) {
                                        int size2 = th.a.a(pageViewI3.f14082b).size() - 1;
                                        th.a.b(pageViewI3.f14082b).add(th.a.a(pageViewI3.f14082b).get(size2));
                                        th.a.a(pageViewI3.f14082b).remove(size2);
                                        pageViewI3.z();
                                    }
                                    this.t.W();
                                    str = "AWQkdDtyKHZfYyx0PW8kXwVsP2Nr";
                                    str2 = "NLkoEmmn";
                                    break;
                                default:
                                    return;
                            }
                            break;
                    }
                    break;
            }
        } else {
            fd.b.t("J24MbF1jXToQZSR0NnIRZT5pAyAAZGY=", "RPHO46g9");
            this.H0 = true;
            this.C0 = true;
            this.f1309a2.set(true);
            e0 e0Var4 = this.t;
            if (e0Var4 != null) {
                M0(e0Var4.getDisplayedViewIndex());
            }
            K0(true);
            this.f1314r1.setVisibility(0);
            this.f1315s1.setVisibility(8);
            this.K.setVisibility(8);
            this.I.setForceHide(true);
            this.I.c();
            l0();
            this.D1.setVisibility(0);
            this.B.setVisibility(8);
            this.X.setVisibility(8);
            R0(false);
            this.K1.setVisibility(8);
            this.f1276w0 = PDFPreviewActivity.TopBarMode.Annot;
            e0 e0Var5 = this.t;
            if (e0Var5 != null) {
                e0Var5.setCanSelectDelete(true);
                this.t.setLinksEnable(false);
            }
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("EGQRdC5zMW93", "4YuxqYrk"));
            if (this.f1310b2) {
                return;
            }
            str = "FGQkdCtuVnRVeD5fMGxYY2s=";
            str2 = "HxqMt9FQ";
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "poEBPQXd", "F2QHdA==", "2Z6jy02U", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t(str, str2));
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity, com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity, b0.g, androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w.f fVar = this.Q1;
        if (fVar == null || !fVar.isShowing()) {
            return;
        }
        this.Q1.f(this);
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity, v.c, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        char c4;
        super.onCreate(bundle);
        f.a aVarD = f.a.d();
        Context applicationContext = getApplicationContext();
        aVarD.getClass();
        try {
            File file = new File(f.a.b(applicationContext));
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(f.a.c());
            if (!file2.exists()) {
                file2.mkdirs();
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("Nm8NdQhlNHQCZQtNMm4JZ1Zy", "aHjjz6ea"), th2);
        }
        alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(this);
        p000if.a.c(this);
        try {
            String strSubstring = jg.a.b(this).substring(1689, 1720);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "041e124d61a6af8a41cd6d6b9491f0c".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                jg.a.a();
                throw null;
            }
            int i10 = 0;
            int iNextInt = jg.a.f13180a.nextInt(0, bytes.length / 2);
            while (true) {
                if (i10 > iNextInt) {
                    c4 = 0;
                    break;
                } else {
                    if (bytes[i10] != bytes2[i10]) {
                        c4 = 16;
                        break;
                    }
                    i10++;
                }
            }
            if ((c4 ^ 0) == 0) {
                return;
            }
            jg.a.a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            jg.a.a();
            throw null;
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity, v.c, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        w.f fVar = this.Q1;
        if (fVar != null && fVar.isShowing()) {
            this.Q1.cancel();
        }
        CustomProgressBar customProgressBar = this.O1;
        if (customProgressBar != null) {
            customProgressBar.setProgressChangeListener(null);
        }
        w.e eVar = this.R1;
        if (eVar == null || !eVar.isShowing()) {
            return;
        }
        this.R1.cancel();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity, v.c, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStart() {
        super.onStart();
        Q0();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void p0() {
        X0();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void q0() {
        X0();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void r0() {
        super.r0();
        this.D1.setVisibility(8);
        this.f1315s1.setVisibility(8);
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void t0() {
        super.t0();
        ViewGroup viewGroup = (ViewGroup) this.f1268r.findViewById(R.id.pdf_bottom_edit_root);
        this.f1314r1 = viewGroup;
        if (this.I0) {
            viewGroup.postDelayed(new j(), 150L);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.f1268r.findViewById(R.id.btn_edit_pdf);
        this.f1315s1 = appCompatImageView;
        appCompatImageView.setOnClickListener(this);
        this.f1316t1 = (Space) this.f1268r.findViewById(R.id.placeholderView);
        this.D1 = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_toolbar_edit);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) this.f1268r.findViewById(R.id.pdf_toolbar_edit_back);
        this.E1 = appCompatImageView2;
        appCompatImageView2.setOnClickListener(this);
        this.F1 = (ViewGroup) this.f1268r.findViewById(R.id.redoUndoLayout);
        this.G1 = this.f1268r.findViewById(R.id.line);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) this.f1268r.findViewById(R.id.pdf_toolbar_edit_undo);
        this.H1 = appCompatImageView3;
        appCompatImageView3.setOnClickListener(this);
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) this.f1268r.findViewById(R.id.pdf_toolbar_edit_redo);
        this.I1 = appCompatImageView4;
        appCompatImageView4.setOnClickListener(this);
        T0(false, false, false);
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) this.f1268r.findViewById(R.id.pdf_toolbar_edit_ok);
        this.J1 = appCompatImageView5;
        appCompatImageView5.setOnClickListener(this);
        RelativeLayout relativeLayout = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_bottom_1_edit_copy);
        this.f1321y1 = relativeLayout;
        relativeLayout.setOnClickListener(this);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_bottom_1_edit_under);
        this.f1322z1 = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        RelativeLayout relativeLayout3 = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_bottom_1_edit_middle);
        this.A1 = relativeLayout3;
        relativeLayout3.setOnClickListener(this);
        RelativeLayout relativeLayout4 = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_bottom_1_edit_highlight);
        this.B1 = relativeLayout4;
        relativeLayout4.setOnClickListener(this);
        RelativeLayout relativeLayout5 = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_bottom_1_edit_draw);
        this.C1 = relativeLayout5;
        relativeLayout5.setOnClickListener(this);
        this.f1317u1 = (ImageView) this.f1268r.findViewById(R.id.iv_copy);
        this.f1318v1 = (ImageView) this.f1268r.findViewById(R.id.iv_underline);
        this.f1319w1 = (ImageView) this.f1268r.findViewById(R.id.iv_deleteline);
        this.f1320x1 = (ImageView) this.f1268r.findViewById(R.id.iv_highlight);
        this.K1 = (LinearLayout) this.f1268r.findViewById(R.id.pdf_bottom_draw);
        this.L1 = (ViewGroup) this.f1268r.findViewById(R.id.paint_size_container);
        this.M1 = this.f1268r.findViewById(R.id.paint_size);
        this.N1 = (HorizontalScrollView) this.f1268r.findViewById(R.id.pdf_bottom_draw_p_color);
        this.O1 = (CustomProgressBar) this.f1268r.findViewById(R.id.paint_seekBar);
        this.P1 = (TextView) this.f1268r.findViewById(R.id.sizeTv);
        this.f1268r.findViewById(R.id.color_1).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_2).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_3).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_4).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_5).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_6).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_7).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_8).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_9).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_10).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_11).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_12).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_13).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_14).setOnClickListener(this);
        this.f1268r.findViewById(R.id.color_15).setOnClickListener(this);
        HashMap<Integer, Pair<Integer, Integer>> map = new HashMap<>(16);
        this.U1 = map;
        map.put(Integer.valueOf(R.id.color_1), new Pair<>(Integer.valueOf(R.id.choose_color_iv1), Integer.valueOf(Color.parseColor(fd.b.t("cjBnMFYwMA==", "4nQWflU9")))));
        this.U1.put(Integer.valueOf(R.id.color_2), new Pair<>(Integer.valueOf(R.id.choose_color_iv2), Integer.valueOf(Color.parseColor(fd.b.t("bmZeZitmZg==", "q7M8MjTZ")))));
        this.U1.put(Integer.valueOf(R.id.color_3), new Pair<>(Integer.valueOf(R.id.choose_color_iv3), Integer.valueOf(Color.parseColor(fd.b.t("UjgLOEk4OA==", "BZq3qMHK")))));
        this.U1.put(Integer.valueOf(R.id.color_4), new Pair<>(Integer.valueOf(R.id.choose_color_iv4), Integer.valueOf(Color.parseColor(fd.b.t("UUYrMFUwMA==", "unGb0qZ9")))));
        this.U1.put(Integer.valueOf(R.id.color_5), new Pair<>(Integer.valueOf(R.id.choose_color_iv5), Integer.valueOf(Color.parseColor(fd.b.t("FzBBRm4wMg==", "vz4qZlDx")))));
        this.U1.put(Integer.valueOf(R.id.color_6), new Pair<>(Integer.valueOf(R.id.choose_color_iv6), Integer.valueOf(Color.parseColor(fd.b.t("UTEoMlVGQg==", "S7zH9VUS")))));
        this.U1.put(Integer.valueOf(R.id.color_7), new Pair<>(Integer.valueOf(R.id.choose_color_iv7), Integer.valueOf(Color.parseColor(fd.b.t("UUYoMFVBQQ==", "70keETrd")))));
        this.U1.put(Integer.valueOf(R.id.color_8), new Pair<>(Integer.valueOf(R.id.choose_color_iv8), Integer.valueOf(Color.parseColor(fd.b.t("UTBeRSNGRQ==", "aRNeb5iV")))));
        this.U1.put(Integer.valueOf(R.id.color_9), new Pair<>(Integer.valueOf(R.id.choose_color_iv9), Integer.valueOf(Color.parseColor(fd.b.t("R0YLNScwMg==", "vrm8mkBE")))));
        this.U1.put(Integer.valueOf(R.id.color_10), new Pair<>(Integer.valueOf(R.id.choose_color_iv10), Integer.valueOf(Color.parseColor(fd.b.t("UUYoQ1E0RQ==", "4GhzfhSL")))));
        this.U1.put(Integer.valueOf(R.id.color_11), new Pair<>(Integer.valueOf(R.id.choose_color_iv11), Integer.valueOf(Color.parseColor(fd.b.t("azkQRic0Rg==", "9uHTblwD")))));
        this.U1.put(Integer.valueOf(R.id.color_12), new Pair<>(Integer.valueOf(R.id.choose_color_iv12), Integer.valueOf(Color.parseColor(fd.b.t("UTQsRiNCNA==", "aRqwN708")))));
        this.U1.put(Integer.valueOf(R.id.color_13), new Pair<>(Integer.valueOf(R.id.choose_color_iv13), Integer.valueOf(Color.parseColor(fd.b.t("UTQsQiBGRg==", "pe50WR0R")))));
        this.U1.put(Integer.valueOf(R.id.color_14), new Pair<>(Integer.valueOf(R.id.choose_color_iv14), Integer.valueOf(Color.parseColor(fd.b.t("RzgOMFZGRg==", "plGNXvCP")))));
        this.U1.put(Integer.valueOf(R.id.color_15), new Pair<>(Integer.valueOf(R.id.choose_color_iv15), Integer.valueOf(Color.parseColor(fd.b.t("R0YONlM3NA==", "W61wTRMs")))));
        this.O1.setVisibility(0);
        this.O1.setMaxProgress(100);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cm_dp_40) - getResources().getDimensionPixelSize(R.dimen.cm_dp_4);
        this.O1.setProgressChangeListener(new k(dimensionPixelSize));
        this.O1.setProgress(20);
        this.W1 = (int) a.a.a(20, 1.0f, 100.0f, dimensionPixelSize);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.M1.getWidth(), this.M1.getHeight());
        int i10 = this.W1;
        layoutParams.width = i10;
        layoutParams.height = i10;
        layoutParams.gravity = 17;
        this.M1.setLayoutParams(layoutParams);
        Q0();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity
    public final void z0(int i10, int i11) {
        super.z0(i10, i11);
        e0 e0Var = this.t;
        if (e0Var != null && i11 == e0Var.getDisplayedViewIndex()) {
            if (i10 > 0) {
                this.f1310b2 = true;
                ImageView imageView = this.f1317u1;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.ic_preview_copy);
                }
                ImageView imageView2 = this.f1318v1;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.ic_preview_underscore);
                }
                ImageView imageView3 = this.f1319w1;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.ic_preview_strikethrough);
                }
                ImageView imageView4 = this.f1320x1;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.ic_preview_highlight);
                }
                this.Z1 = false;
            } else {
                this.f1310b2 = false;
                W0();
                ImageView imageView5 = this.f1317u1;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.ic_preview_copy_gray);
                }
                ImageView imageView6 = this.f1318v1;
                if (imageView6 != null) {
                    imageView6.setImageResource(R.drawable.ic_preview_underscore_gray);
                }
                ImageView imageView7 = this.f1319w1;
                if (imageView7 != null) {
                    imageView7.setImageResource(R.drawable.ic_preview_strikethrough_gray);
                }
                ImageView imageView8 = this.f1320x1;
                if (imageView8 != null) {
                    imageView8.setImageResource(R.drawable.ic_preview_highlight_gray);
                }
                this.Z1 = true;
            }
        }
        synchronized (this.Y1) {
            if (this.H0) {
                AtomicBoolean atomicBoolean = this.f1309a2;
                if (atomicBoolean.get()) {
                    atomicBoolean.set(false);
                }
            }
        }
    }
}
