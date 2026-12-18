package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import java.util.Arrays;
import lib.zj.pdfeditor.Hit;
import lib.zj.pdfeditor.PDFReaderView;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends PDFReaderView {
    public static final /* synthetic */ int B0 = 0;
    public final /* synthetic */ PDFPreviewActivity A0;

    public class a implements View.OnSystemUiVisibilityChangeListener {
        public a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public final void onSystemUiVisibilityChange(int i10) {
            PDFPreviewActivity pDFPreviewActivity = e0.this.A0;
            if (pDFPreviewActivity.P0) {
                pDFPreviewActivity.P0 = false;
            } else if ((i10 & 4) == 0) {
                pDFPreviewActivity.D0(true);
            } else {
                PDFPreviewActivity.V(pDFPreviewActivity, true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(PDFPreviewActivity pDFPreviewActivity, Context context) {
        super(context);
        this.A0 = pDFPreviewActivity;
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void P() {
        PDFPreviewActivity.r.f1307b = true;
        this.A0.q0();
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void Q() {
        PDFPreviewActivity pDFPreviewActivity = this.A0;
        if (!pDFPreviewActivity.F0) {
            pDFPreviewActivity.D0(false);
        } else if (pDFPreviewActivity.f1276w0 == PDFPreviewActivity.TopBarMode.Main) {
            PDFPreviewActivity.V(pDFPreviewActivity, false);
        }
        pDFPreviewActivity.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new a());
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void R(Hit hit) {
        PDFPreviewActivity.TopBarMode topBarMode;
        int[] iArr = PDFPreviewActivity.j.f1296a;
        PDFPreviewActivity pDFPreviewActivity = this.A0;
        int i10 = iArr[pDFPreviewActivity.f1276w0.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            } else {
                topBarMode = PDFPreviewActivity.TopBarMode.Annot;
            }
        } else {
            if (hit != Hit.Annotation) {
                return;
            }
            pDFPreviewActivity.D0(true);
            topBarMode = PDFPreviewActivity.TopBarMode.Delete;
        }
        pDFPreviewActivity.f1276w0 = topBarMode;
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void S() {
        PDFPreviewActivity pDFPreviewActivity = this.A0;
        if (pDFPreviewActivity.f1276w0 == PDFPreviewActivity.TopBarMode.Main) {
            if (pDFPreviewActivity.F0) {
                pDFPreviewActivity.h0();
            } else {
                pDFPreviewActivity.M0 = true;
                Q();
            }
        }
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void T() {
        if (this.A0.f1276w0 == PDFPreviewActivity.TopBarMode.Main) {
            Q();
        }
        PDFPreviewActivity.r.f1307b = true;
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void U() {
        Log.i(fd.b.t("NURxUBhlR2lVdwtjJ2lHaS55", "gee7j1Pk"), fd.b.t("WG4hYTJNFGleRCVjEnJUYWAgSj1NPQs9ez1WPQ==", "hN7uBuyo"));
    }

    @Override // lib.zj.pdfeditor.PDFReaderView
    public final void V() {
        PDFPreviewActivity.r.f1307b = true;
        fd.b.t("C24ZbxFjJUZcaSNn", "QQZrpn6F");
        PDFPreviewActivity pDFPreviewActivity = this.A0;
        pDFPreviewActivity.getClass();
        pDFPreviewActivity.p0();
    }

    @Override // lib.zj.pdfeditor.ReaderView
    public final void u(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PDFPreviewActivity pDFPreviewActivity = this.A0;
        if (pDFPreviewActivity.isFinishing() || pDFPreviewActivity.isDestroyed()) {
            return;
        }
        String strT = a0.b.t(str);
        int i10 = s.j.f15924o0;
        s.j.a.a(strT, new s.j.b() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.c0
            @Override // s.j.b
            public final void a() {
                e0 e0Var = this.f1354a;
                e0Var.getClass();
                String strT2 = fd.b.t("B28jdAF4dA==", "DmDmObAO");
                PDFPreviewActivity pDFPreviewActivity2 = e0Var.A0;
                kotlin.jvm.internal.f.f(pDFPreviewActivity2, strT2);
                String strT3 = fd.b.t("DHJs", "FlyZv91U");
                String str2 = str;
                kotlin.jvm.internal.f.f(str2, strT3);
                try {
                    pDFPreviewActivity2.startActivity(new Intent(fd.b.t("Bm4Mcl1pCi5Zbj5lPXQfYTl0Hm8eLmBJA1c=", "NKgh2nqr"), Uri.parse(str2)));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    n.l.g(pDFPreviewActivity2, pDFPreviewActivity2.getString(R.string.pdf_reader1_open_link_failed));
                }
            }
        }).y0(pDFPreviewActivity.getSupportFragmentManager());
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0170  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0192  */
    @Override // lib.zj.pdfeditor.PDFReaderView, lib.zj.pdfeditor.ReaderView
    public final void w(int i10) {
        e0 e0Var;
        EditText editText;
        int i11;
        int i12;
        long j10;
        e0 e0Var2;
        RectF[] rectFArr;
        PDFPreviewActivity pDFPreviewActivity = this.A0;
        if (pDFPreviewActivity.f1277x0 == null) {
            return;
        }
        pDFPreviewActivity.n0();
        int i13 = i10 + 1;
        pDFPreviewActivity.I.setPageNum(i13);
        e0 e0Var3 = pDFPreviewActivity.t;
        if (e0Var3 != null) {
            e0Var3.post(new defpackage.b(this, 5));
        }
        pDFPreviewActivity.J.post(new a.h(this, 6));
        if (pDFPreviewActivity.B0) {
            Handler handler = pDFPreviewActivity.f1267q;
            PDFPreviewActivity.f fVar = pDFPreviewActivity.f1254j1;
            handler.removeCallbacks(fVar);
            handler.postDelayed(fVar, 2000L);
        }
        pDFPreviewActivity.f1278y.setText(String.valueOf(i13));
        pDFPreviewActivity.A0(i13, pDFPreviewActivity.f1277x0.countPages());
        if (pDFPreviewActivity.N0) {
            pDFPreviewActivity.J.post(new a.c(this, 7));
            pDFPreviewActivity.N0 = false;
        }
        s2.b bVar = s2.b.f15972e;
        long length = (bVar == null || (rectFArr = (RectF[]) bVar.d) == null) ? 0L : rectFArr.length;
        super.w(i10);
        fd.b.t("HW4jbxNlDm8TaBFsNyAg", "tE25WW7i");
        pDFPreviewActivity.R0 = System.currentTimeMillis();
        pDFPreviewActivity.M0(i10);
        LinearLayout linearLayout = pDFPreviewActivity.X;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && pDFPreviewActivity.f1253j0 && (e0Var = pDFPreviewActivity.t) != null && !e0Var.f14137g && PDFPreviewActivity.r.f1307b && (editText = pDFPreviewActivity.f1241d0) != null && !TextUtils.isEmpty(editText.getText().toString())) {
            fd.b.t("VGlaZyRyTW1fdi8gJGhUbnpzEmECY14gNGUYdSp0", "kX24Am77");
            long[] jArrA = a8.f.a(pDFPreviewActivity, null);
            fd.b.t("DGk3ZzxyT21fdi8gIGVQcjloV3IVc0NsMixLdidsDWVQIA==", "qejYYo9Y");
            if (jArrA != null) {
                Arrays.toString(jArrA);
            } else {
                fd.b.t("PHUPbA==", "rWRcHAEH");
            }
            if (jArrA == null) {
                if (pDFPreviewActivity.J0 == null) {
                    pDFPreviewActivity.J0 = new StringBuilder();
                }
                pDFPreviewActivity.J0.setLength(0);
                fd.b.t("F20edBwgLGE8dR0sc3AddAkg", "caRwDzPp");
                fd.b.t("RC0g", "1ijMoBfV");
                long j11 = pDFPreviewActivity.f1255k0;
                long j12 = PDFPreviewActivity.r.f1306a;
                if (j12 > -1 && j11 > -1) {
                    StringBuilder sb2 = pDFPreviewActivity.J0;
                    sb2.append(j12);
                    sb2.append(fd.b.t("LA==", "EN00xKB0"));
                    sb2.append(pDFPreviewActivity.f1255k0);
                    sb2.append(fd.b.t("LA==", "M9owTtjN"));
                    sb2.append(length);
                    fd.b.t("FGkAZwByem0/dh0gIGUJclBoEnImczhsNywSYRdlcCA=", "CaaJ7Gat");
                    pDFPreviewActivity.J0.getClass();
                }
                long[] jArrA2 = a8.f.a(pDFPreviewActivity, pDFPreviewActivity.J0.toString());
                if (jArrA2 != null) {
                    fd.b.t("FGkAZwByem0/dh0gIGUJclBoEnImczhsFSxAYUJlVHIXcxtsETog", "a34t9iWj");
                    Arrays.toString(jArrA2);
                }
            } else {
                if (jArrA.length == 3) {
                    fd.b.t("GmEdIBNhNnVl", "ahp6Ctog");
                    i11 = (int) jArrA[0];
                    i12 = (int) jArrA[1];
                }
                if (-1 == i11 && i11 == i10 && -1 != i12) {
                    fd.b.t("C2VUb0RlRCBYaS1oc2xYZzJ0", "yxy726Tt");
                    long j13 = i12;
                    pDFPreviewActivity.f1255k0 = j13;
                    e0 e0Var4 = pDFPreviewActivity.t;
                    if (e0Var4 != null) {
                        e0Var4.setCurrentSearchBoxIdx(j13);
                    }
                    s2.b.f15972e = null;
                    pDFPreviewActivity.w0(1, true);
                } else {
                    fd.b.t("HG9OaAxnMiA8aR9odA==", "h5VIUjBD");
                    j10 = -1;
                    pDFPreviewActivity.f1255k0 = j10;
                    e0Var2 = pDFPreviewActivity.t;
                    if (e0Var2 != null) {
                        e0Var2.setCurrentSearchBoxIdx(j10);
                    }
                    fd.b.t("EWULZUdTBmFCYyJUK3R/bxJpEGgcaVFodA==", "qicx3cmc");
                    s2.b.f15972e = null;
                    pDFPreviewActivity.w0(PDFPreviewActivity.r.f1306a <= ((long) i10) ? 1 : -1, true);
                }
            }
            i12 = -1;
            i11 = -1;
            if (-1 == i11) {
                fd.b.t("HG9OaAxnMiA8aR9odA==", "h5VIUjBD");
                j10 = -1;
                pDFPreviewActivity.f1255k0 = j10;
                e0Var2 = pDFPreviewActivity.t;
                if (e0Var2 != null) {
                    e0Var2.setCurrentSearchBoxIdx(j10);
                }
                fd.b.t("EWULZUdTBmFCYyJUK3R/bxJpEGgcaVFodA==", "qicx3cmc");
                s2.b.f15972e = null;
                pDFPreviewActivity.w0(PDFPreviewActivity.r.f1306a <= ((long) i10) ? 1 : -1, true);
            } else {
                fd.b.t("HG9OaAxnMiA8aR9odA==", "h5VIUjBD");
                j10 = -1;
                pDFPreviewActivity.f1255k0 = j10;
                e0Var2 = pDFPreviewActivity.t;
                if (e0Var2 != null) {
                    e0Var2.setCurrentSearchBoxIdx(j10);
                }
                fd.b.t("EWULZUdTBmFCYyJUK3R/bxJpEGgcaVFodA==", "qicx3cmc");
                s2.b.f15972e = null;
                pDFPreviewActivity.w0(PDFPreviewActivity.r.f1306a <= ((long) i10) ? 1 : -1, true);
            }
        }
        PDFPreviewActivity.r.f1306a = i10;
    }
}
