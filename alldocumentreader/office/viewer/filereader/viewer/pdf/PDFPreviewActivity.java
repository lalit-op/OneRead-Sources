package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.DbHelper;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;
import alldocumentreader.office.viewer.filereader.viewer.data.ViewType;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.FileProvider;
import com.airbnb.lottie.LottieAnimationView;
import com.drojian.pdfedit.relation.db.PdfPreviewEntity;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lib.zj.pdfeditor.AsyncTask;
import lib.zj.pdfeditor.PDFAlert;
import lib.zj.pdfeditor.PDFPageAdapter;
import lib.zj.pdfeditor.PDFReflowAdapter;
import lib.zj.pdfeditor.PageView;
import lib.zj.pdfeditor.ReaderView;
import lib.zj.pdfeditor.SearchTask;
import lib.zj.pdfeditor.ZjPDFCore;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PDFPreviewActivity extends v.c implements th.d, View.OnClickListener, a8.j.a, a8.a.InterfaceC0001a, alldocumentreader.office.viewer.filereader.pages.dialog.r.a, alldocumentreader.office.viewer.filereader.pages.dialog.m {

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final String f1235q1 = fd.b.t("IUQlUChlFGlVdwtjJ2lHaS55", "DrqcZbIW");
    public ViewGroup A;
    public SparseIntArray A0;
    public RelativeLayout B;
    public ViewGroup C;
    public TextView D;
    public boolean D0;
    public AppCompatImageView E;
    public final String E0;
    public AppCompatImageView F;
    public boolean F0;
    public AppCompatImageView G;
    public boolean G0;
    public AppCompatImageView H;
    public boolean H0;
    public ZjScrollHandle2 I;
    public boolean I0;
    public TextView J;
    public StringBuilder J0;
    public AppCompatImageView K;
    public boolean K0;
    public View L;
    public final DbHelper L0;
    public AppCompatImageView M;
    public boolean M0;
    public AppCompatTextView N;
    public boolean N0;
    public View O;
    public int O0;
    public AppCompatTextView P;
    public boolean P0;
    public String Q0;
    public long R0;
    public AlertDialog.Builder S0;
    public i T0;
    public AlertDialog U0;
    public boolean V0;
    public s.l W0;
    public LinearLayout X;
    public w.b X0;
    public ImageView Y;
    public w.a Y0;
    public AppCompatImageView Z;
    public a8.j<PDFPreviewActivity> Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public View f1236a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public a8.a<PDFPreviewActivity> f1237a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AppCompatImageView f1238b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public q f1239b1;
    public AppCompatImageView c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public s.b f1240c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public EditText f1241d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.viewer.pdf.a f1242d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ViewGroup f1243e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public ValueAnimator f1244e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public AppCompatTextView f1245f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public w f1246f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public LottieAnimationView f1247g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public f8.b f1248g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public AppCompatImageView f1249h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public GuideLayout f1250h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SearchTask f1251i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.pages.dialog.z f1252i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final f f1254j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final k f1256k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final l f1258l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final m f1260m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final n f1262n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final o f1264o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public Runnable f1266p1;
    public PdfPreviewEntity q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f1268r;
    public Bundle r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ViewGroup f1269s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f1270s0;
    public e0 t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Uri f1271t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public FrameLayout f1272u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Space f1273v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public String f1274v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public NaviLastPageView f1275w;
    public ViewGroup x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ZjPDFCore f1277x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f1278y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f1280z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Handler f1267q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1253j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f1255k0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f1257l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f1259m0 = false;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f1261n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f1263o0 = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f1265p0 = false;
    public String u0 = "";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public TopBarMode f1276w0 = TopBarMode.Main;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public String f1279y0 = "";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f1281z0 = 0;
    public boolean B0 = false;
    public boolean C0 = false;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity$12, reason: invalid class name */
    class AnonymousClass12 extends SearchTask {
        public AnonymousClass12(Context context, ZjPDFCore zjPDFCore) {
            super(context, zjPDFCore);
        }

        @Override // lib.zj.pdfeditor.SearchTask
        public final void f(int i10, int i11, boolean z10) {
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            if (pDFPreviewActivity.f1245f0 == null || pDFPreviewActivity.f1243e0 == null || i10 < 0 || i11 <= 0) {
                return;
            }
            if (!z10) {
                i10 = i11 - i10;
            }
            int i12 = (int) (((i10 * 1.0f) / i11) * 100.0f);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i12);
            if (pDFPreviewActivity.Q0 == null) {
                pDFPreviewActivity.Q0 = fd.b.t("JQ==", "xjKHiLqh");
            }
            sb2.append(pDFPreviewActivity.Q0);
            String string = sb2.toString();
            if (pDFPreviewActivity.f1243e0.getVisibility() == 0) {
                pDFPreviewActivity.f1245f0.setText(pDFPreviewActivity.getString(R.string.all_reader1_searching_x, string));
            }
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001b  */
        /* JADX WARN: Code duplicated, block: B:73:0x0106  */
        /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
        @Override // lib.zj.pdfeditor.SearchTask
        public final void g(s2.b bVar, boolean z10) {
            boolean z11;
            String str;
            String str2;
            fd.b.t("A2U5IBdlLHJTaG1yMXM/bHQ=", "4WpfiM36");
            int i10 = 0;
            if (bVar != null) {
                z11 = true;
            } else {
                if (th.w.f16379a.size() == 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            String str3 = PDFPreviewActivity.f1235q1;
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            pDFPreviewActivity.J0(z11, true);
            pDFPreviewActivity.g0(false);
            if (bVar == null) {
                if (z10) {
                    return;
                }
                ViewGroup viewGroup = pDFPreviewActivity.f1243e0;
                if (viewGroup != null && viewGroup.getVisibility() == 0) {
                    long jAbs = Math.abs(System.currentTimeMillis() - pDFPreviewActivity.f1263o0);
                    alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(pDFPreviewActivity);
                    if (jAbs < 500) {
                        alldocumentreader.office.viewer.filereader.viewer.pdf.n nVar = new alldocumentreader.office.viewer.filereader.viewer.pdf.n(this, i10);
                        pDFPreviewActivity.f1266p1 = nVar;
                        Handler handler = pDFPreviewActivity.f1267q;
                        if (handler != null) {
                            handler.postDelayed(nVar, 500 - jAbs);
                            return;
                        }
                        return;
                    }
                }
                pDFPreviewActivity.I0(pDFPreviewActivity.f1257l0 | pDFPreviewActivity.f1259m0);
                return;
            }
            s2.b.f15972e = bVar;
            fd.b.t("AWUPcgZoenI1cw1sJzo=", "SGblLpIt");
            fd.b.t("RC0g", "bvuJwt4v");
            if (!z10) {
                if (!pDFPreviewActivity.f1257l0 && !pDFPreviewActivity.f1259m0) {
                    pDFPreviewActivity.f1255k0 = 0L;
                    pDFPreviewActivity.t.X(bVar.f15974b, 0L);
                }
                long[] jArrA = a8.f.a(pDFPreviewActivity, null);
                int i11 = (jArrA == null || jArrA.length != 3) ? -1 : (int) jArrA[0];
                if (-1 == i11 || i11 != bVar.f15974b) {
                    pDFPreviewActivity.t.setDisplayedViewIndex(bVar.f15974b);
                }
            }
            e0 e0Var = pDFPreviewActivity.t;
            if (e0Var != null) {
                e0Var.E();
            }
            if (!pDFPreviewActivity.f1257l0 || pDFPreviewActivity.f1255k0 != 0 || z10) {
                if (pDFPreviewActivity.f1259m0 && pDFPreviewActivity.f1255k0 >= 0 && !z10) {
                    long[] jArrA2 = a8.f.a(pDFPreviewActivity, null);
                    if (jArrA2 == null || jArrA2.length != 3) {
                        pDFPreviewActivity.f1255k0 = 0L;
                        str = "AW4iZR90Mm9Fbi46c2ZGZHpmHnIDdC0=";
                        str2 = "9lnvgtLJ";
                    } else {
                        str = "C24ZZRx0C29Fbik6dGY9ZEZuOSAsZRZkEnJdYyh2AXIg";
                        str2 = "Yefd28Gd";
                    }
                }
                if (z10) {
                }
                if (!pDFPreviewActivity.f1257l0 || pDFPreviewActivity.f1259m0) {
                    fd.b.t("C25tcwFhP2NYID9lJ3UmdEogNWwnYQEgAGE5aAsgD2kDaG1sDWcldA==", "QeIQcZng");
                    pDFPreviewActivity.b0();
                }
                return;
            }
            long[] jArrA3 = a8.f.a(pDFPreviewActivity, null);
            if (jArrA3 == null || jArrA3.length != 3) {
                pDFPreviewActivity.f1255k0 = ((RectF[]) bVar.d).length - 1;
                str = "C24ZZRx0C29Fbik6dGIrYw0gOmExdC0=";
                str2 = "iF8gjlTz";
            } else {
                str = "C24ZZRx0C29Fbik6dGIrYw0gOG9ibhZlPiA4ZTJvJ2UWIA==";
                str2 = "lnI6ZJQQ";
            }
            fd.b.t(str, str2);
            pDFPreviewActivity.t.X(bVar.f15974b, pDFPreviewActivity.f1255k0);
            if (z10) {
                if (pDFPreviewActivity.f1257l0) {
                }
                fd.b.t("C25tcwFhP2NYID9lJ3UmdEogNWwnYQEgAGE5aAsgD2kDaG1sDWcldA==", "QeIQcZng");
                pDFPreviewActivity.b0();
            }
        }
    }

    public enum TopBarMode {
        Main,
        Search,
        Annot,
        Delete,
        More,
        Accept
    }

    public class a extends a8.e {
        public a() {
        }

        @Override // a8.e
        public final void a() {
            v6.a aVar = v6.a.f17007a;
            String strT = fd.b.t("B3Isdhlldw==", "V7wIp1iL");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fd.b.t("AGktdyxtWHJVXylsOmNaXw==", "IfvHs71H"));
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            sb2.append(pDFPreviewActivity.E0);
            a.i.n("AGUrYRFsdA==", "cOCn1uZv", aVar, strT, sb2.toString());
            PDFPreviewActivity.X(pDFPreviewActivity, pDFPreviewActivity.J.getVisibility() == 0);
        }
    }

    public class b extends a8.e {
        public b() {
        }

        @Override // a8.e
        public final void a() {
            String str;
            v6.a aVar = v6.a.f17007a;
            String strT = fd.b.t("AnILdgxldw==", "I5OZdJGy");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fd.b.t("BGkLdzpzMmEiZSdjP2kLa18=", "kpiSNrJZ"));
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            sb2.append(pDFPreviewActivity.E0);
            a.i.n("FmUIYRBsdA==", "UHS1ZX4e", aVar, strT, sb2.toString());
            String string = pDFPreviewActivity.getString(R.string.all_reader_share_text_short_1, pDFPreviewActivity.getString(R.string.one_read), fd.b.t("GnQacBY6dS8jdFZzOm0YbFZoV2EvdCUuFXQHLzNBMGoLdQ==", "ycFz5Gah"));
            pDFPreviewActivity.P0 = true;
            String path = pDFPreviewActivity.f1270s0 ? pDFPreviewActivity.f1271t0.getPath() : pDFPreviewActivity.q0.getPath();
            fd.b.t("E2MaaRNpLnk=", "MX5W8LUv");
            kotlin.jvm.internal.f.f(path, fd.b.t("EmkGZQphN2g=", "cOtjZCqk"));
            kotlin.jvm.internal.f.f(string, fd.b.t("Um8fdBxudA==", "PT1qyqJ8"));
            try {
                File file = new File(path);
                if (file.exists()) {
                    Uri uriForFile = FileProvider.getUriForFile(pDFPreviewActivity, pDFPreviewActivity.getApplicationInfo().packageName + fd.b.t("SHAzbzFpLmVy", "qEfAGJyx"), file);
                    Intent intent = new Intent();
                    intent.setAction(fd.b.t("E24KcgppPi45bgxlPXRGYVB0W28tLh5FNkQ=", "x9K7BPOa"));
                    switch (e0.d.a.b(file)) {
                        case 1:
                            str = "application/pdf";
                            break;
                        case 2:
                            str = "application/msword";
                            break;
                        case 3:
                            str = "application/vnd.ms-excel";
                            break;
                        case 4:
                            str = "application/vnd.ms-powerpoint";
                            break;
                        case 5:
                            str = "text/plain";
                            break;
                        case 6:
                            str = "image/*";
                            break;
                        case 7:
                            str = "application/rtf";
                            break;
                        default:
                            str = "*/*";
                            break;
                    }
                    intent.setType(str);
                    intent.putExtra(fd.b.t("BW4pcgtpKS5ZbjllOnRkZR50JGFsUydSPEFN", "KlQGyTKM"), uriForFile);
                    intent.putExtra(fd.b.t("E24KcgppPi45bgxlPXRGZUt0QGFtUxhCHkUiVA==", "TawOsZ9s"), file.getName());
                    intent.putExtra(fd.b.t("BW4pcgtpKS5ZbjllOnRkZR50JGFsVDZYVA==", "Czmhvl4l"), string);
                    intent.addFlags(1);
                    intent.addFlags(268435456);
                    pDFPreviewActivity.startActivity(Intent.createChooser(intent, fd.b.t("N2gscmU=", "NTopQhiX")));
                    l.c.f13678s.a(pDFPreviewActivity).d();
                }
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("AmYbc2Y=", "ZfhSJhEQ"), th2);
            }
        }
    }

    public class c implements wh.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1286a = 0;

        public c() {
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1288a;

        public d(int i10) {
            this.f1288a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            PageView pageViewI0 = pDFPreviewActivity.i0();
            if (pageViewI0 == null || (i10 = this.f1288a) < 0) {
                fd.b.t("F3QschBFNXRCYS50AHg+IBZvJXQGZR9hAGUzICd1Omwg", "iOOGyWIV");
                return;
            }
            fd.b.t("K3Q3ciJFCXRCYSl0B3hFICpvBHQ0ZVphP2UPIChvDCA2dTpsIA==", "MTXVVqOG");
            pageViewI0.M = pDFPreviewActivity.getApplicationContext();
            th.a0.f16350a.execute(new th.o(pageViewI0, i10));
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            e0 e0Var = pDFPreviewActivity.t;
            if (e0Var != null) {
                e0Var.setSkipLoad(false);
                pDFPreviewActivity.K0(true);
                if (pDFPreviewActivity.M0) {
                    pDFPreviewActivity.M0 = false;
                    pDFPreviewActivity.h0();
                } else {
                    pDFPreviewActivity.F0();
                    pDFPreviewActivity.f1267q.removeCallbacks(pDFPreviewActivity.f1254j1);
                    pDFPreviewActivity.l0();
                }
            }
            View viewFindViewById = pDFPreviewActivity.findViewById(R.id.pdfViewContainer);
            if (viewFindViewById != null) {
                viewFindViewById.setElevation(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            e0 e0Var = pDFPreviewActivity.t;
            if (e0Var != null) {
                e0Var.setSkipLoad(true);
            }
            ViewGroup viewGroup = pDFPreviewActivity.A;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            pDFPreviewActivity.B0 = false;
            pDFPreviewActivity.I.setIsFullScreen(false);
            try {
                k.a.d.a(pDFPreviewActivity);
                alldocumentreader.office.viewer.filereader.utils.o.p(pDFPreviewActivity, false, k.a.b(pDFPreviewActivity));
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextView textView = PDFPreviewActivity.this.J;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    public class g implements s.b.InterfaceC0192b {
        public g() {
        }

        @Override // s.b.InterfaceC0192b
        public final void d(int i10) {
            v6.a aVar;
            String strT;
            String strConcat;
            String str;
            String str2;
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            e0 e0Var = pDFPreviewActivity.t;
            if (e0Var != null) {
                r.f1307b = true;
                e0Var.setDisplayedViewIndex(i10 - 1);
            }
            if (pDFPreviewActivity.D0) {
                aVar = v6.a.f17007a;
                strT = fd.b.t("M3Jddlpldw==", "Q1C837fe");
                String strT2 = fd.b.t("EmkodztwLGdVXylvOmUVbwhlXw==", "AssloTFA");
                int i11 = c.b.f4816a;
                strConcat = strT2.concat(fd.b.t("AmRm", "5ULfZDsX"));
                str = "XWUwYSJsdA==";
                str2 = "Px9VW9tT";
            } else {
                aVar = v6.a.f17007a;
                strT = fd.b.t("FHIodg1ldw==", "RCYjpc4Q");
                String strT3 = fd.b.t("EmkodztwLGdVXylvOmUVdBFvXw==", "EnzRpMQy");
                int i12 = c.b.f4816a;
                strConcat = strT3.concat(fd.b.t("FGRm", "WfyVVzrp"));
                str = "FmUIYRBsdA==";
                str2 = "52a85CwS";
            }
            a.i.n(str, str2, aVar, strT, strConcat);
        }

        @Override // s.b.InterfaceC0192b
        public final void i() {
            v6.a aVar;
            String strT;
            String strConcat;
            String str;
            String str2;
            if (PDFPreviewActivity.this.D0) {
                aVar = v6.a.f17007a;
                strT = fd.b.t("AnILdgxldw==", "f7YKGaZq");
                String strT2 = fd.b.t("BGkLdzpwO2c1Xx1yIW8aX1xuV18=", "LJrka7Xk");
                int i10 = c.b.f4816a;
                strConcat = strT2.concat(fd.b.t("AmRm", "FaPhlCZi"));
                str = "PmUoYTpsdA==";
                str2 = "94ZNOfBu";
            } else {
                aVar = v6.a.f17007a;
                strT = fd.b.t("InJcdgtldw==", "QxR9bniH");
                String strT3 = fd.b.t("BGkLdzpwO2c1Xx1yIW8aX0d3XV8=", "FFE0PvXQ");
                int i11 = c.b.f4816a;
                strConcat = strT3.concat(fd.b.t("GWRm", "dEi1NlKH"));
                str = "U2UNYTJsdA==";
                str2 = "o47kGki1";
            }
            a.i.n(str, str2, aVar, strT, strConcat);
        }
    }

    public class h implements lh.l<List<e0.d>, eh.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ alldocumentreader.office.viewer.filereader.pages.dialog.i f1293a;

        public h(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar) {
            this.f1293a = iVar;
        }

        @Override // lh.l
        public final eh.d invoke(List<e0.d> list) {
            List<e0.d> list2 = list;
            alldocumentreader.office.viewer.filereader.pages.dialog.i iVar = this.f1293a;
            if (iVar != null) {
                iVar.u0();
            }
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            if (!pDFPreviewActivity.isDestroyed() && !pDFPreviewActivity.isFinishing()) {
                String strT = fd.b.t("AmkhZTtkKGxVdChfMG8kZTlzPm81XxdpOGVRdBh5", "F3rKJ2th");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                n.l.b(true, pDFPreviewActivity);
            }
            fd.b.f11340n = false;
            if (list2.size() <= 0) {
                return null;
            }
            String str = PDFPreviewActivity.f1235q1;
            pDFPreviewActivity.T();
            return null;
        }
    }

    public class i extends AsyncTask<Void, Void, PDFAlert> {
        public i() {
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final PDFAlert b(Void[] voidArr) {
            ZjPDFCore zjPDFCore;
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            if (pDFPreviewActivity.V0 && (zjPDFCore = pDFPreviewActivity.f1277x0) != null) {
                return zjPDFCore.waitForAlert();
            }
            return null;
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void f(PDFAlert pDFAlert) {
            PDFAlert pDFAlert2 = pDFAlert;
            if (pDFAlert2 == null) {
                return;
            }
            PDFAlert.ButtonPressed[] buttonPressedArr = new PDFAlert.ButtonPressed[3];
            for (int i10 = 0; i10 < 3; i10++) {
                buttonPressedArr[i10] = PDFAlert.ButtonPressed.None;
            }
            a0 a0Var = new a0(this, pDFAlert2, buttonPressedArr);
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            AlertDialog alertDialogCreate = pDFPreviewActivity.S0.create();
            pDFPreviewActivity.U0 = alertDialogCreate;
            alertDialogCreate.setTitle(pDFAlert2.d);
            pDFPreviewActivity.U0.setMessage(pDFAlert2.f13999a);
            int i11 = j.f1297b[pDFAlert2.f14001c.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        pDFPreviewActivity.U0.setButton(-3, pDFPreviewActivity.getString(R.string.cancel), a0Var);
                        buttonPressedArr[2] = PDFAlert.ButtonPressed.Cancel;
                    } else if (i11 == 4) {
                    }
                    pDFPreviewActivity.U0.setButton(-1, pDFPreviewActivity.getString(R.string.yes), a0Var);
                    buttonPressedArr[0] = PDFAlert.ButtonPressed.Yes;
                    pDFPreviewActivity.U0.setButton(-2, pDFPreviewActivity.getString(R.string.no), a0Var);
                    buttonPressedArr[1] = PDFAlert.ButtonPressed.No;
                }
                pDFPreviewActivity.U0.setOnCancelListener(new b0(this, pDFAlert2));
                pDFPreviewActivity.U0.show();
            }
            pDFPreviewActivity.U0.setButton(-2, pDFPreviewActivity.getString(R.string.cancel), a0Var);
            buttonPressedArr[1] = PDFAlert.ButtonPressed.Cancel;
            pDFPreviewActivity.U0.setButton(-1, pDFPreviewActivity.getString(R.string.okay), a0Var);
            buttonPressedArr[0] = PDFAlert.ButtonPressed.Ok;
            pDFPreviewActivity.U0.setOnCancelListener(new b0(this, pDFAlert2));
            pDFPreviewActivity.U0.show();
        }
    }

    public static /* synthetic */ class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1297b;

        static {
            int[] iArr = new int[PDFAlert.ButtonGroupType.values().length];
            f1297b = iArr;
            try {
                iArr[PDFAlert.ButtonGroupType.OkCancel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1297b[PDFAlert.ButtonGroupType.Ok.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1297b[PDFAlert.ButtonGroupType.YesNoCancel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1297b[PDFAlert.ButtonGroupType.YesNo.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[TopBarMode.values().length];
            f1296a = iArr2;
            try {
                iArr2[TopBarMode.Annot.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1296a[TopBarMode.Delete.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = PDFPreviewActivity.this.L;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = PDFPreviewActivity.this.O;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = PDFPreviewActivity.this.O;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup viewGroup = PDFPreviewActivity.this.C;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            ViewGroup viewGroup = pDFPreviewActivity.f1243e0;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                pDFPreviewActivity.f1247g0.setAnimation(fd.b.t("GWUucilobHBCby1yNnNCLjBzGG4=", "T9jOJ3Or"));
                pDFPreviewActivity.f1247g0.setRepeatCount(-1);
                pDFPreviewActivity.f1247g0.f();
                pDFPreviewActivity.f1238b0.setEnabled(false);
                pDFPreviewActivity.c0.setEnabled(false);
                pDFPreviewActivity.f1241d0.setEnabled(false);
                pDFPreviewActivity.Y.setEnabled(false);
                pDFPreviewActivity.J.setEnabled(false);
                pDFPreviewActivity.f1263o0 = System.currentTimeMillis();
                a.i.n("A2UuYTdsdA==", "WygHBwUH", v6.a.f17007a, fd.b.t("AnILdgxldw==", "h5BfJqiF"), fd.b.t("EmkodztzKGFCYyVsO2EuXxVoOXc=", "WnNlE6Nb"));
            }
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
            ZjPDFCore zjPDFCore = pDFPreviewActivity.f1277x0;
            if (zjPDFCore != null) {
                zjPDFCore.onDestroy();
                pDFPreviewActivity.f1277x0 = null;
            }
        }
    }

    public class q extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f1304a;

        public q(Handler handler) {
            super(handler);
            try {
                this.f1304a = PDFPreviewActivity.this.getContentResolver();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            super.onChange(z10);
            String str = PDFPreviewActivity.f1235q1;
            PDFPreviewActivity.this.B0();
        }
    }

    public static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static long f1306a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static boolean f1307b;
    }

    public PDFPreviewActivity() {
        int i10 = c.b.f4816a;
        this.E0 = fd.b.t("AmRm", "aaJpRmp2");
        this.G0 = false;
        this.K0 = false;
        this.L0 = new DbHelper(this);
        this.M0 = false;
        this.N0 = true;
        this.O0 = 0;
        this.P0 = false;
        this.R0 = 0L;
        this.V0 = false;
        this.W0 = null;
        this.f1254j1 = new f();
        this.f1256k1 = new k();
        this.f1258l1 = new l();
        this.f1260m1 = new m();
        this.f1262n1 = new n();
        this.f1264o1 = new o();
        this.f1266p1 = null;
    }

    public static void V(PDFPreviewActivity pDFPreviewActivity, boolean z10) {
        ValueAnimator valueAnimator = pDFPreviewActivity.f1244e1;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && pDFPreviewActivity.F0 && pDFPreviewActivity.A != null) {
            pDFPreviewActivity.F0 = false;
            pDFPreviewActivity.j0();
            pDFPreviewActivity.k0(Boolean.FALSE, Boolean.valueOf(!z10));
            pDFPreviewActivity.Z(true);
            alldocumentreader.office.viewer.filereader.data.b.x.a(pDFPreviewActivity).j();
            int measuredHeight = pDFPreviewActivity.A.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = pDFPreviewActivity.A.getLayoutParams();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            pDFPreviewActivity.f1244e1 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(z10 ? 0L : 450L);
            pDFPreviewActivity.f1244e1.addUpdateListener(new r.i(pDFPreviewActivity, layoutParams, measuredHeight));
            pDFPreviewActivity.f1244e1.addListener(new t(pDFPreviewActivity));
            pDFPreviewActivity.f1244e1.start();
        }
    }

    public static void W(PDFPreviewActivity pDFPreviewActivity) {
        int i10;
        Handler handler;
        if (pDFPreviewActivity.f16794i || (i10 = pDFPreviewActivity.O0) == 0 || i10 == 1 || (handler = pDFPreviewActivity.f1267q) == null || pDFPreviewActivity.isDestroyed()) {
            return;
        }
        handler.postDelayed(pDFPreviewActivity.f1262n1, 2000L);
    }

    public static void X(PDFPreviewActivity pDFPreviewActivity, boolean z10) {
        boolean z11;
        int i10;
        e0.d dVarB = LoadFileDataUtil.b(pDFPreviewActivity, pDFPreviewActivity.f1270s0 ? pDFPreviewActivity.f1271t0.getPath() : pDFPreviewActivity.q0.getPath());
        if (dVarB == null) {
            return;
        }
        if (dVarB.f() && (i10 = pDFPreviewActivity.f1281z0) != 0) {
            if (i10 == -1) {
                dVarB.f10478i = -1;
            } else if (i10 == 1) {
                dVarB.f10478i = 1;
            }
        }
        ZjPDFCore zjPDFCore = pDFPreviewActivity.f1277x0;
        if (zjPDFCore != null) {
            z11 = zjPDFCore.countPages() > 1;
        } else {
            z11 = false;
        }
        boolean zEquals = ViewType.CONTINUOUS.equals(alldocumentreader.office.viewer.filereader.data.b.x.a(pDFPreviewActivity).j());
        s.l lVar = pDFPreviewActivity.W0;
        if (lVar == null) {
            int i11 = s.l.C;
            pDFPreviewActivity.W0 = s.l.a.a(pDFPreviewActivity, z10, true, z11, !zEquals, dVarB, new u(pDFPreviewActivity));
        } else {
            lVar.m(dVarB);
            s.l lVar2 = pDFPreviewActivity.W0;
            lVar2.f15931l = z10;
            lVar2.n(z11, !zEquals);
        }
        pDFPreviewActivity.W0.show();
    }

    public static void Y(PDFPreviewActivity pDFPreviewActivity, boolean z10) {
        pDFPreviewActivity.f1267q.removeCallbacks(pDFPreviewActivity.f1262n1);
        pDFPreviewActivity.C.setVisibility(8);
        if (z10) {
            n.l.a(pDFPreviewActivity, Integer.valueOf(pDFPreviewActivity.getResources().getDimensionPixelSize(R.dimen.cm_dp_66)));
        } else {
            n.l.e(pDFPreviewActivity, Integer.valueOf(pDFPreviewActivity.getResources().getDimensionPixelSize(R.dimen.cm_dp_66)));
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void A0(int i10, int i11) {
        TextView textView;
        StringBuilder sb2;
        if (this.J != null) {
            int i12 = Build.VERSION.SDK_INT;
            Configuration configuration = getResources().getConfiguration();
            if (TextUtils.getLayoutDirectionFromLocale(i12 >= 24 ? configuration.getLocales().get(0) : configuration.locale) == 1) {
                textView = this.J;
                sb2 = new StringBuilder(" ");
                sb2.append(i11);
                sb2.append(fd.b.t("Lw==", "R2pg76gV"));
                sb2.append(i10);
            } else {
                textView = this.J;
                sb2 = new StringBuilder(" ");
                sb2.append(i10);
                sb2.append(fd.b.t("Lw==", "oB03Xuca"));
                sb2.append(i11);
            }
            sb2.append(" ");
            textView.setText(sb2.toString());
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void B0() {
        try {
            if (Settings.System.getInt(getContentResolver(), fd.b.t("E2MNZQllKG89ZQxlIV8ab0dhRmksbg==", "ambrhJrC")) == 1) {
                setRequestedOrientation(4);
            } else {
                setRequestedOrientation(1);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void C0(boolean z10) {
        Space space = this.f1273v;
        if (space != null) {
            ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
            layoutParams.height = z10 ? getResources().getDimensionPixelSize(R.dimen.dp_58) : 0;
            this.f1273v.setLayoutParams(layoutParams);
        }
    }

    public final void D0(boolean z10) {
        EditText editText;
        if (this.f1277x0 == null) {
            return;
        }
        alldocumentreader.office.viewer.filereader.data.b.x.a(this).j();
        ValueAnimator valueAnimator = this.f1244e1;
        if ((valueAnimator != null && valueAnimator.isRunning()) || this.F0 || this.A == null) {
            return;
        }
        this.F0 = true;
        if (this.f1276w0 == TopBarMode.Search) {
            this.f1241d0.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(fd.b.t("DW49dRBfIGVEaCJk", "eVdz6xwT"));
            if (inputMethodManager != null && (editText = this.f1241d0) != null) {
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
        k0(Boolean.TRUE, Boolean.valueOf(!z10));
        if (((ViewGroup) findViewById(android.R.id.content)).getChildCount() == 0) {
            return;
        }
        Z(false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.actionBarSize);
        ViewGroup.LayoutParams layoutParams = this.A.getLayoutParams();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1244e1 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(z10 ? 0L : 450L);
        this.f1244e1.addUpdateListener(new r.d(this, layoutParams, dimensionPixelSize));
        this.f1244e1.addListener(new e());
        this.f1244e1.start();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        if (str.isEmpty() || str2.isEmpty()) {
            return;
        }
        alldocumentreader.office.viewer.filereader.pages.dialog.z zVar = this.f1252i1;
        if (zVar != null) {
            zVar.u0();
        }
        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.z.f733o0;
        alldocumentreader.office.viewer.filereader.pages.dialog.z zVarA = alldocumentreader.office.viewer.filereader.pages.dialog.z.a.a(str, str2);
        this.f1252i1 = zVarA;
        zVarA.y0(getSupportFragmentManager());
    }

    public final void E0(Boolean bool) {
        v6.a aVar;
        String strT;
        String strConcat;
        String str;
        String str2;
        this.D0 = bool.booleanValue();
        if (this.f1240c1 == null && this.f1277x0 != null) {
            int i10 = s.b.f15902v0;
            this.t.getDisplayedViewIndex();
            this.f1240c1 = s.b.a.a(this.f1277x0.countPages(), new g());
        }
        ZjPDFCore zjPDFCore = this.f1277x0;
        if (zjPDFCore != null) {
            this.f1240c1.q0 = zjPDFCore.countPages();
            this.f1240c1.y0(getSupportFragmentManager());
        }
        if (this.D0) {
            aVar = v6.a.f17007a;
            strT = fd.b.t("AnILdgxldw==", "25SPQ0M1");
            String strT2 = fd.b.t("EmkodztwLGdVXz5oO3cVbwhlXw==", "jrrdTAlg");
            int i11 = c.b.f4816a;
            strConcat = strT2.concat(fd.b.t("FGRm", "YbXhxwCe"));
            str = "FmUIYRBsdA==";
            str2 = "JBRiaLH3";
        } else {
            aVar = v6.a.f17007a;
            strT = fd.b.t("SXITdj5ldw==", "jL9vWUCu");
            String strT3 = fd.b.t("BGkLdzpwO2c1XwtoPHc3dERvXw==", "rSW3idkO");
            int i12 = c.b.f4816a;
            strConcat = strT3.concat(fd.b.t("AmRm", "8SXFA9we"));
            str = "AGUrYRFsdA==";
            str2 = "iTyJO8XT";
        }
        a.i.n(str, str2, aVar, strT, strConcat);
    }

    @Override // a8.j.a
    public final void F() {
    }

    public final void F0() {
        e0 e0Var = this.t;
        if (e0Var == null || this.I == null) {
            return;
        }
        if (!e0Var.r()) {
            this.I.c();
            return;
        }
        ZjScrollHandle2 zjScrollHandle2 = this.I;
        Handler handler = zjScrollHandle2.f1429j;
        Runnable runnable = zjScrollHandle2.f1430k;
        handler.removeCallbacks(runnable);
        if (!zjScrollHandle2.f1432m) {
            zjScrollHandle2.setVisibility(0);
        }
        if (zjScrollHandle2.getVisibility() == 0) {
            handler.postDelayed(runnable, 2000L);
        }
    }

    public final void G0(String str) {
        if (this.O != null) {
            Handler handler = this.f1267q;
            l lVar = this.f1258l1;
            handler.removeCallbacks(lVar);
            m mVar = this.f1260m1;
            handler.removeCallbacks(mVar);
            this.O.setVisibility(8);
            this.P.setText(str);
            handler.postDelayed(lVar, 100L);
            handler.postDelayed(mVar, 1600L);
        }
    }

    public final void H0(int i10, String str) {
        Handler handler = this.f1267q;
        handler.removeCallbacks(this.f1262n1);
        this.C.setVisibility(8);
        k kVar = this.f1256k1;
        handler.removeCallbacks(kVar);
        this.M.setVisibility(0);
        this.M.setImageResource(i10);
        this.N.setText(str);
        this.L.setVisibility(0);
        handler.postDelayed(kVar, 1500L);
    }

    @Override // com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity
    public final void I() {
        a.i.n("M2UEYQ1sdA==", "BXWbxcqM", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "a62nq6C5"), fd.b.t("FGU/bQ1zPmlfbhJnJmEkdDljOmkhaw==", "jIzACQrm"));
    }

    public final void I0(boolean z10) {
        if (this.f1261n0) {
            L0(getString(z10 ? R.string.no_more_results : R.string.no_results_found));
        }
    }

    public final void J0(boolean z10, boolean z11) {
        boolean z12 = z11 && z10;
        AppCompatImageView appCompatImageView = this.f1238b0;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(z12 ? 0 : 8);
        }
        AppCompatImageView appCompatImageView2 = this.c0;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(z12 ? 0 : 8);
        }
        View view = this.f1236a0;
        if (view != null) {
            view.setVisibility(z12 ? 0 : 8);
        }
    }

    @Override // com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity
    public final void K() {
        a.i.n("FmUIYRBsdA==", "30AZW6FT", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "dV51cFu5"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "0643me4r"));
        androidx.lifecycle.f fVar = this.f1248g1;
        if (fVar == null || !(fVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.w)) {
            return;
        }
        ((alldocumentreader.office.viewer.filereader.pages.dialog.w) fVar).d(getSupportFragmentManager());
    }

    public final void K0(boolean z10) {
        ViewGroup viewGroup = this.A;
        if (viewGroup == null) {
            return;
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.actionBarSize);
        this.A.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.A.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        this.A.setLayoutParams(layoutParams);
        this.A.setAlpha(1.0f);
    }

    public final void L0(String str) {
        Handler handler = this.f1267q;
        handler.removeCallbacks(this.f1262n1);
        this.C.setVisibility(8);
        k kVar = this.f1256k1;
        handler.removeCallbacks(kVar);
        this.M.setVisibility(8);
        this.N.setText(str);
        this.L.setVisibility(0);
        handler.postDelayed(kVar, 1500L);
    }

    public final void M0(int i10) {
        int i11;
        SparseIntArray sparseIntArray = this.A0;
        if (sparseIntArray != null && (i11 = sparseIntArray.get(i10, -1)) >= 0) {
            z0(i11, i10);
            return;
        }
        PageView pageViewI0 = i0();
        if (pageViewI0 == null || i10 < 0) {
            fd.b.t("S3RScjtFSnRCYSl0B3hFIDR1G2wg", "2q83O2dO");
            this.Z0.postDelayed(new d(i10), 150L);
        } else {
            fd.b.t("EWU6IERhAmUg", "7nvN4erh");
            fd.b.t("UnQWdA==", "NoQ5X8i3");
            pageViewI0.M = getApplicationContext();
            th.a0.f16350a.execute(new th.o(pageViewI0, i10));
        }
    }

    public final boolean N0(d0 d0Var) {
        e0 e0Var;
        GuideLayout guideLayout = this.f1250h1;
        if (guideLayout != null && guideLayout.f1095m && (e0Var = this.t) != null && !e0Var.q()) {
            this.f1250h1.b();
        }
        e0 e0Var2 = this.t;
        if (e0Var2 != null && this.J != null && e0Var2.getPageCount() > 1 && this.t.q()) {
            TextView textView = this.J;
            this.t.getClass();
            boolean z10 = ReaderView.O;
            GuideLayout guideLayoutF = a0.a.F(this, textView, d0Var);
            this.f1250h1 = guideLayoutF;
            if (guideLayoutF != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity
    public final void O() {
        boolean z10;
        f8.b bVar;
        a.i.n("AGUrYRFsdA==", "6zmz1iXx", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "tmC3n2bt"), fd.b.t("AmUcbQxzKWk/bidzN18baFx3", "Ygxq58Nf"));
        androidx.appcompat.app.d.b bVar2 = this.f5667e;
        if (bVar2 != null) {
            z10 = bVar2.isShowing();
        }
        if (!z10 || (bVar = this.f1248g1) == null) {
            return;
        }
        bVar.u0();
    }

    public void OnCancelSearchButtonClick(View view) {
        this.f1261n0 = false;
        if (this.f1276w0 == TopBarMode.Search) {
            this.f1276w0 = TopBarMode.Main;
            j0();
            e0 e0Var = this.t;
            if (e0Var != null) {
                s2.b.f15972e = null;
                th.w.f16379a.clear();
                e0Var.E();
            }
            C0(true);
        }
    }

    @Override // v.c
    public final void Q() {
    }

    @Override // v.c
    public final void R() {
    }

    @Override // v.c
    public final void S() {
    }

    public final void Z(boolean z10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Resources resources;
        int i10;
        if (this.C == null || getResources().getConfiguration().orientation == 2) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.C.getLayoutParams();
        if (z10) {
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            resources = getResources();
            i10 = R.dimen.cm_dp_36;
        } else {
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            resources = getResources();
            i10 = R.dimen.cm_dp_10;
        }
        marginLayoutParams.topMargin = resources.getDimensionPixelSize(i10);
        this.C.setLayoutParams(layoutParams);
    }

    public final void a0() {
        v6.a aVar;
        String strT;
        String strT2;
        String str;
        String str2;
        alldocumentreader.office.viewer.filereader.data.b.a aVar2 = alldocumentreader.office.viewer.filereader.data.b.x;
        ViewType viewTypeJ = aVar2.a(this).j();
        ViewType viewType = ViewType.CONTINUOUS;
        boolean zEquals = viewType.equals(viewTypeJ);
        alldocumentreader.office.viewer.filereader.data.b bVarA = aVar2.a(this);
        int i10 = 1;
        if (zEquals) {
            bVarA.o(ViewType.PAGE_BY_PAGE);
            NaviLastPageView naviLastPageView = this.f1275w;
            if (naviLastPageView != null) {
                naviLastPageView.setArrowImage(true);
            }
            AppCompatImageView appCompatImageView = this.H;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.ic_landscape_page);
            }
            H0(R.drawable.ic_landscape_page, getString(R.string.view_setting_s_by_page));
            ReaderView.O = true;
            ReaderView.P = false;
            ReaderView.f14131b0 = false;
            ZjScrollHandle2 zjScrollHandle2 = this.I;
            if (zjScrollHandle2 != null) {
                zjScrollHandle2.setForceHide(true);
            }
            aVar = v6.a.f17007a;
            strT = fd.b.t("FHIodg1ldw==", "RcQp1Gtd");
            strT2 = fd.b.t("BGkLdzptNWQ1XxtsOmMDX0d3XV8zZGY=", "V8Mtxazv");
            str = "FmUwYT1sdA==";
            str2 = "UIrVHQrW";
        } else {
            bVarA.o(viewType);
            NaviLastPageView naviLastPageView2 = this.f1275w;
            if (naviLastPageView2 != null) {
                naviLastPageView2.setArrowImage(false);
            }
            AppCompatImageView appCompatImageView2 = this.H;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_vertical_page);
            }
            H0(R.drawable.ic_vertical_page, getString(R.string.view_setting_continuous_pages));
            ReaderView.O = false;
            ReaderView.P = true;
            ReaderView.f14131b0 = true;
            ZjScrollHandle2 zjScrollHandle3 = this.I;
            if (zjScrollHandle3 != null) {
                zjScrollHandle3.setForceHide(false);
            }
            aVar = v6.a.f17007a;
            strT = fd.b.t("FHIodg1ldw==", "66LZ3k6b");
            strT2 = fd.b.t("EmkodzttImRVXy5sPWMhXwluM18yZGY=", "3RoVg24X");
            str = "K2UVYRFsdA==";
            str2 = "J9Osdiuv";
        }
        String strT3 = fd.b.t(str, str2);
        aVar.getClass();
        v6.a.a(strT, strT2, strT3);
        u0();
        ZjScrollHandle2 zjScrollHandle4 = this.I;
        if (zjScrollHandle4 != null) {
            zjScrollHandle4.f();
        }
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.D();
            this.t.post(new alldocumentreader.office.viewer.filereader.viewer.pdf.n(this, i10));
        }
        N0(null);
    }

    public final void b0() {
        a8.f.a(this, "");
    }

    public final void c0() {
        ViewGroup viewGroup = this.f1243e0;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        this.f1243e0.setVisibility(8);
        this.f1238b0.setEnabled(true);
        this.c0.setEnabled(true);
        this.f1241d0.setEnabled(true);
        this.Y.setEnabled(true);
        this.J.setEnabled(true);
    }

    public final void d0() {
        this.V0 = true;
        i iVar = this.T0;
        if (iVar != null) {
            iVar.a();
            this.T0 = null;
        }
        AlertDialog alertDialog = this.U0;
        if (alertDialog != null) {
            alertDialog.cancel();
            this.U0 = null;
        }
        i iVar2 = new i();
        this.T0 = iVar2;
        iVar2.d(new j0(getApplicationContext()), new Void[0]);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        this.f1248g1 = iVar;
        PdfSdPermissionActivity.f5663g = new lh.l() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.g
            @Override // lh.l
            public final Object invoke(Object obj) {
                String str2 = PDFPreviewActivity.f1235q1;
                PDFPreviewActivity pDFPreviewActivity = this.f1366a;
                pDFPreviewActivity.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                a.i.n("AGUrYRFsdA==", "Bvg8tUE8", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "oSx7Yx04"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "kkkN0gDg"));
                f8.b bVar = pDFPreviewActivity.f1248g1;
                if (!(bVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i)) {
                    return null;
                }
                alldocumentreader.office.viewer.filereader.pages.dialog.i iVar2 = (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar;
                androidx.fragment.app.i supportFragmentManager = pDFPreviewActivity.getSupportFragmentManager();
                if (z10) {
                    iVar2.F0(supportFragmentManager);
                    return null;
                }
                iVar2.E0(supportFragmentManager);
                return null;
            }
        };
        iVar.u0();
        N(str);
    }

    public void e0(Bundle bundle) {
        int i10;
        EditText editText;
        if (this.f1277x0 == null) {
            return;
        }
        int i11 = 1;
        if (!this.f16801p) {
            this.f16801p = true;
            alldocumentreader.office.viewer.filereader.data.b.x.a(this).a();
        }
        this.f16797l = true;
        this.f16793h = true;
        U();
        this.t = new e0(this, this);
        o0();
        this.t.setAdapter(new PDFPageAdapter(this, this, this.f1277x0));
        t0();
        A0(1, this.f1277x0.countPages());
        if (this.f1277x0 != null) {
            this.f1280z.setText(this.f1277x0.countPages() + "");
        }
        this.t.setLinksEnable(true);
        this.f1251i0 = new AnonymousClass12(this, this.f1277x0);
        this.f1241d0.addTextChangedListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.o(this));
        this.f1241d0.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
                PDFPreviewActivity pDFPreviewActivity = this.f1383a;
                if (i12 != 3) {
                    String str = PDFPreviewActivity.f1235q1;
                    pDFPreviewActivity.getClass();
                } else if (TextUtils.isEmpty(pDFPreviewActivity.f1241d0.getText().toString().trim())) {
                    pDFPreviewActivity.I0(false);
                } else {
                    pDFPreviewActivity.f1257l0 = false;
                    pDFPreviewActivity.f1259m0 = false;
                    PDFPreviewActivity.r.f1307b = false;
                    pDFPreviewActivity.b0();
                    long j10 = 0;
                    pDFPreviewActivity.f1255k0 = j10;
                    e0 e0Var = pDFPreviewActivity.t;
                    if (e0Var != null) {
                        e0Var.setCurrentSearchBoxIdx(j10);
                    }
                    fd.b.t("FGUKZTsgNnVCci9uJyBCZTtyFGg=", "rqfyOU78");
                    pDFPreviewActivity.x0();
                    pDFPreviewActivity.f1253j0 = true;
                    Handler handler = pDFPreviewActivity.f1267q;
                    alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(pDFPreviewActivity);
                    handler.postDelayed(pDFPreviewActivity.f1264o1, 200L);
                }
                return false;
            }
        });
        this.Y.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 15));
        this.f1238b0.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 16));
        this.c0.setOnClickListener(new a.e(this, 17));
        this.f1249h0.setOnClickListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.i(this, i11));
        int i12 = 0;
        this.t.setDisplayedViewIndex(0);
        if (bundle == null || !bundle.getBoolean(fd.b.t("MHUadApuKUg5ZBxlbg==", "bf0nURlf"), false)) {
            D0(true);
        }
        if (bundle != null && bundle.getBoolean(fd.b.t("IWUPcgZoF280ZQ==", "7SezYXfC"), false)) {
            this.f1261n0 = true;
            TopBarMode topBarMode = this.f1276w0;
            TopBarMode topBarMode2 = TopBarMode.Search;
            if (topBarMode != topBarMode2) {
                this.f1276w0 = topBarMode2;
                this.f1241d0.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(fd.b.t("DW49dRBfIGVEaCJk", "eVdz6xwT"));
                if (inputMethodManager != null && (editText = this.f1241d0) != null) {
                    inputMethodManager.showSoftInput(editText, 0);
                }
                C0(false);
            }
        }
        if (bundle != null && bundle.getBoolean(fd.b.t("NmUrbAt3AG9UZQ==", "NVj8lmCz"), false)) {
            this.G0 = true;
            e0 e0Var = this.t;
            if (e0Var != null && this.f1277x0 != null) {
                e0Var.setAdapter(new PDFReflowAdapter(this, this.f1277x0));
            }
            e0 e0Var2 = this.t;
            if (e0Var2 != null) {
                e0Var2.setLinksEnabledAndRest(false);
            }
            e0 e0Var3 = this.t;
            if (e0Var3 != null) {
                e0Var3.f14141k = this.G0;
                e0Var3.f14134c = true;
                e0Var3.f14138h = 1.0f;
                e0Var3.f14140j = 0;
                e0Var3.f14139i = 0;
                e0Var3.requestLayout();
            }
        }
        if (bundle == null) {
            try {
                i10 = a8.h.a(this).getInt("view_pdf_count", 0);
            } catch (Exception e4) {
                e4.printStackTrace();
                i10 = -1;
            }
            try {
                a8.h.a(this).edit().putInt("view_pdf_count", i10 + 1).apply();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.f1242d1 = new alldocumentreader.office.viewer.filereader.viewer.pdf.a(this, i11);
        this.I.setOnTouchListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.p(this));
        this.t.t = this.I;
        ((RelativeLayout) this.f1268r.findViewById(R.id.pdfViewContainer)).addView(this.t);
        setContentView(this.f1268r);
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        alldocumentreader.office.viewer.filereader.utils.o.i(aVar.a(this).g(), this);
        ZjPDFCore zjPDFCore = this.f1277x0;
        if (zjPDFCore != null ? fd.b.t("E1AGTwtG", "QDTTDEH6").equals(zjPDFCore.fileFormat()) : false) {
            this.t.setDisplayedViewIndex(getIntent().getIntExtra(fd.b.t("AXQPchFpNGcAYR9l", "gE64TXt5"), 0));
        }
        int i13 = Build.VERSION.SDK_INT;
        Configuration configuration = getResources().getConfiguration();
        boolean z10 = TextUtils.getLayoutDirectionFromLocale(i13 >= 24 ? configuration.getLocales().get(0) : configuration.locale) == 1;
        this.f1275w.setIsPdf(true);
        this.f1275w.setRtl(z10);
        this.f1275w.setBackgroundResource(z10 ? R.drawable.bg_navi_page_rtl : R.drawable.bg_navi_page);
        this.f1275w.setCanShowNaviView(new alldocumentreader.office.viewer.filereader.viewer.pdf.k(this, i12));
        this.f1275w.setOnNavigate(new lh.p() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.l
            @Override // lh.p
            public final Object invoke(Object obj, Object obj2) {
                Integer num = (Integer) obj;
                String str = PDFPreviewActivity.f1235q1;
                PDFPreviewActivity pDFPreviewActivity = this.f1387a;
                pDFPreviewActivity.getClass();
                if (num.intValue() <= 0) {
                    return null;
                }
                int iIntValue = num.intValue();
                e0 e0Var4 = pDFPreviewActivity.t;
                if (e0Var4 == null) {
                    return null;
                }
                e0Var4.setDisplayedViewIndex(iIntValue);
                pDFPreviewActivity.f1267q.postDelayed(new z(pDFPreviewActivity, iIntValue), 300L);
                return null;
            }
        });
        this.f1275w.setMayAutoNavigate(new lh.l() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.m
            @Override // lh.l
            public final Object invoke(Object obj) {
                Integer num = (Integer) obj;
                ZjScrollHandle2 zjScrollHandle2 = this.f1388a.I;
                if (zjScrollHandle2 == null) {
                    return null;
                }
                zjScrollHandle2.setMayNavigateToOtherPage(num.intValue() > 0);
                return null;
            }
        });
        this.f1275w.d(this.u0);
        this.f1275w.setArrowImage(ViewType.PAGE_BY_PAGE.equals(aVar.a(this).j()));
        if (this.f16794i) {
            return;
        }
        this.f1275w.a(this.u0);
    }

    public final void f0() {
        ViewGroup viewGroup = this.x;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        j5.m mVar = new j5.m();
        mVar.H(new j5.d());
        mVar.z(200L);
        j5.l.a(this.x, mVar);
        this.x.setVisibility(4);
    }

    public final void g0(boolean z10) {
        Handler handler = this.f1267q;
        if (handler != null) {
            handler.removeCallbacks(this.f1264o1);
        }
        ViewGroup viewGroup = this.f1243e0;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - this.f1263o0);
        if (!z10) {
            alldocumentreader.office.viewer.filereader.utils.debug.j.a aVar = alldocumentreader.office.viewer.filereader.utils.debug.j.f998e;
            aVar.a(this);
            if (jAbs < 500) {
                alldocumentreader.office.viewer.filereader.viewer.pdf.e eVar = new alldocumentreader.office.viewer.filereader.viewer.pdf.e(this, 0);
                aVar.a(this);
                handler.postDelayed(eVar, 500 - jAbs);
                return;
            }
        }
        c0();
    }

    @Override // th.d
    public final void h() {
    }

    public void h0() {
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        fd.b.f11340n = true;
        ProcessFileUtil.d(this, list, new h(iVar));
    }

    public final PageView i0() {
        e0 e0Var = this.t;
        if (e0Var == null) {
            return null;
        }
        return (PageView) e0Var.getFocusView();
    }

    public final void j0() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(fd.b.t("G24edRFfN2UkaBdk", "mSB8owb9"));
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void k0(Boolean bool, Boolean bool2) {
    }

    public final void l0() {
        TextView textView = this.J;
        if (textView != null) {
            if (this.C0) {
                textView.setVisibility(8);
                return;
            }
            e0 e0Var = this.t;
            if (e0Var == null || !e0Var.q()) {
                this.J.setVisibility(8);
            } else {
                this.J.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [alldocumentreader.office.viewer.filereader.viewer.pdf.f] */
    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void m(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        alldocumentreader.office.viewer.filereader.utils.e.d(this, list, new lh.l() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.f
            @Override // lh.l
            public final Object invoke(Object obj) {
                String str = PDFPreviewActivity.f1235q1;
                PDFPreviewActivity pDFPreviewActivity = this.f1362a;
                pDFPreviewActivity.getClass();
                iVar.u0();
                if (((List) obj).size() <= 0) {
                    n.l.c(pDFPreviewActivity);
                    return null;
                }
                if (fd.b.t("FHIBbTpyP2MpYxRl", "iHCS7o0V").equals(pDFPreviewActivity.f16795j)) {
                    MainActivity.L.getClass();
                    MainActivity.a.a(pDFPreviewActivity);
                } else {
                    pDFPreviewActivity.T();
                    pDFPreviewActivity.finish();
                }
                new Handler(Looper.getMainLooper()).postDelayed(new n.h(2), 300L);
                return null;
            }
        });
    }

    public boolean m0() {
        return false;
    }

    public void n0() {
    }

    public void o0() {
        this.t.setOnPageScrollListener(new c());
        this.t.setZoomChangeListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.h(this, 0));
    }

    @Override // com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity, androidx.fragment.app.e, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        e0 e0Var;
        Toast toast;
        if (i10 != 0) {
            if (i10 == 1 && i11 == 0) {
                String string = getString(R.string.print_failed);
                try {
                    Toast toast2 = a8.k.f192a;
                    if (toast2 == null) {
                        View viewInflate = LayoutInflater.from(this).inflate(R.layout.view_style_toast_txt, (ViewGroup) null);
                        ((TextView) viewInflate.findViewById(R.id.tv)).setText(string);
                        int i12 = Build.VERSION.SDK_INT;
                        if (i12 == 25) {
                            int i13 = yh.b.f19616b;
                            Toast toastMakeText = Toast.makeText(this, "", 0);
                            View view = toastMakeText.getView();
                            yh.a aVar = new yh.a(this, toastMakeText);
                            if (i12 == 25) {
                                try {
                                    Field declaredField = View.class.getDeclaredField("mContext");
                                    declaredField.setAccessible(true);
                                    declaredField.set(view, aVar);
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                            }
                            toast = new yh.b(this, toastMakeText);
                        } else {
                            toast = new Toast(this);
                        }
                        a8.k.f192a = toast;
                        toast.setView(viewInflate);
                        a8.k.f192a.setDuration(0);
                    } else {
                        TextView textView = (TextView) toast2.getView().findViewById(R.id.tv);
                        if (textView != null) {
                            textView.setText(string);
                        }
                    }
                    if (System.currentTimeMillis() - a8.k.f193b > 2000) {
                        a8.k.f192a.setGravity(80, 0, (int) (getResources().getConfiguration().orientation == 2 ? getResources().getDimension(R.dimen.cm_dp_75) : getResources().getDimension(R.dimen.cm_dp_80)));
                        a8.k.f192a.show();
                        a8.k.f193b = System.currentTimeMillis();
                    }
                } catch (Error e4) {
                    e = e4;
                    e.printStackTrace();
                } catch (Exception e10) {
                    e = e10;
                    e.printStackTrace();
                }
            }
        } else if (i11 >= 0 && (e0Var = this.t) != null) {
            e0Var.setDisplayedViewIndex(i11);
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // v.c, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Dialog dialog;
        if (!this.F0) {
            D0(false);
            return;
        }
        r.f1307b = false;
        this.f1253j0 = false;
        b0();
        w.b bVar = this.X0;
        if (bVar == null || (dialog = bVar.f3693g0) == null || !dialog.isShowing()) {
            try {
                View view = this.f1268r;
                if (view != null) {
                    ((RelativeLayout) view.findViewById(R.id.pdfViewContainer)).setVisibility(0);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            if (m0()) {
                return;
            }
            this.f1261n0 = false;
            this.f1257l0 = false;
            this.f1259m0 = false;
            if (this.f1277x0 == null || !this.K0) {
                ViewGroup viewGroup = this.f1243e0;
                if (viewGroup != null && viewGroup.getVisibility() == 0) {
                    SearchTask searchTask = this.f1251i0;
                    if (searchTask != null) {
                        searchTask.h();
                    }
                    g0(true);
                    Runnable runnable = this.f1266p1;
                    if (runnable != null) {
                        this.f1267q.removeCallbacks(runnable);
                        this.f1266p1 = null;
                        return;
                    }
                    return;
                }
                LinearLayout linearLayout = this.X;
                if (linearLayout != null && linearLayout.getVisibility() == 0) {
                    AppCompatImageView appCompatImageView = this.Z;
                    if (appCompatImageView != null) {
                        appCompatImageView.performClick();
                        return;
                    }
                    return;
                }
            }
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z10;
        v6.a aVar;
        String strT;
        String strT2;
        String str;
        EditText editText;
        v.c.P(this);
        switch (view.getId()) {
            case R.id.cancelSearch1 /* 2131296415 */:
                this.f1253j0 = false;
                try {
                    View view2 = this.f1268r;
                    if (view2 != null) {
                        ((RelativeLayout) view2.findViewById(R.id.pdfViewContainer)).setVisibility(0);
                    }
                    break;
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                k0(Boolean.TRUE, Boolean.FALSE);
                this.I.setForceHide(false);
                F0();
                this.X.setVisibility(8);
                this.B.setVisibility(0);
                OnCancelSearchButtonClick(this.Z);
                b0();
                e0 e0Var = this.t;
                if (e0Var != null) {
                    e0Var.X(-1, -1L);
                }
                SearchTask searchTask = this.f1251i0;
                if (searchTask != null) {
                    searchTask.h();
                }
                g0(true);
                Runnable runnable = this.f1266p1;
                if (runnable != null) {
                    this.f1267q.removeCallbacks(runnable);
                    this.f1266p1 = null;
                    return;
                }
                return;
            case R.id.iv_invert_color /* 2131296637 */:
                try {
                    z10 = a8.f.b(getApplicationContext()).getBoolean(fd.b.t("AmQIXxVyP3Y5ZQ9fN2kbcF9hS18ubyll", "8NfStQQI"), true);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    z10 = false;
                }
                boolean z11 = !z10;
                try {
                    a8.f.b(getApplicationContext()).edit().putBoolean(fd.b.t("AmQIXxVyP3Y5ZQ9fN2kbcF9hS18ubyll", "zcPaqX3B"), z11).apply();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                ReaderView.f14130a0 = z11;
                e0 e0Var2 = this.t;
                if (e0Var2 != null) {
                    e0Var2.C();
                }
                if (!z11) {
                    this.t.setBackgroundColor(Color.parseColor(fd.b.t("RzEPMScxRA==", "gsU28jxJ")));
                    this.G.setImageResource(R.drawable.ic_invert_color_off);
                    H0(R.drawable.ic_invert_color_on, getString(R.string.invert_color_on_off_x, getString(R.string.samsung_on)));
                    aVar = v6.a.f17007a;
                    strT = fd.b.t("AnILdgxldw==", "1S4UKeee");
                    strT2 = fd.b.t("BGkLdzppNHY1cgxfMGwBY1hfVmExaxJwKGY=", "L9KAxb5R");
                    str = "OPVWtOpM";
                } else {
                    this.t.setBackgroundColor(getResources().getColor(R.color.bg_file_detail));
                    this.G.setImageResource(R.drawable.ic_invert_color_on);
                    H0(R.drawable.ic_invert_color_off, getString(R.string.invert_color_on_off_x, getString(R.string.samsung_off)));
                    aVar = v6.a.f17007a;
                    strT = fd.b.t("AnILdgxldw==", "5CwfjTpt");
                    strT2 = fd.b.t("EmkodztpI3ZVcjlfN2wjYw1fMmEwayxwLWY=", "WngRIGQl");
                    str = "TfTBksRw";
                }
                break;
            case R.id.iv_play_rotation /* 2131296655 */:
                if (getResources().getConfiguration().orientation == 2) {
                    setRequestedOrientation(1);
                    return;
                }
                if (getResources().getConfiguration().orientation == 1) {
                    v6.a aVar2 = v6.a.f17007a;
                    String strT3 = fd.b.t("FHIodg1ldw==", "MuFzvpYv");
                    String strT4 = fd.b.t("EmkodztoInJZeiJuIGEmXwVsP2MpXw==", "EZmQztMb");
                    int i10 = c.b.f4816a;
                    String strConcat = strT4.concat(fd.b.t("AmRm", "uQfyv0oK"));
                    String strT5 = fd.b.t("FmUIYRBsdA==", "zwJZE5t0");
                    aVar2.getClass();
                    v6.a.a(strT3, strConcat, strT5);
                    setRequestedOrientation(0);
                    return;
                }
                return;
            case R.id.pdf_search_btn /* 2131296863 */:
                ValueAnimator valueAnimator = this.f1244e1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return;
                }
                this.X.setVisibility(0);
                r0();
                this.B.setVisibility(8);
                this.I.setForceHide(true);
                this.I.c();
                this.f1241d0.setText("");
                this.f1261n0 = true;
                TopBarMode topBarMode = this.f1276w0;
                TopBarMode topBarMode2 = TopBarMode.Search;
                if (topBarMode != topBarMode2) {
                    this.f1276w0 = topBarMode2;
                    this.f1241d0.requestFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(fd.b.t("DW49dRBfIGVEaCJk", "eVdz6xwT"));
                    if (inputMethodManager != null && (editText = this.f1241d0) != null) {
                        inputMethodManager.showSoftInput(editText, 0);
                    }
                    C0(false);
                }
                aVar = v6.a.f17007a;
                strT = fd.b.t("O3JSdgZldw==", "nbK7oXLV");
                strT2 = fd.b.t("EmkodztzKGFCYyVfN2wjYw1f", "zCzciohc") + this.E0;
                str = "njTmXyC6";
                break;
            case R.id.pdf_toolbar_preview_back /* 2131296873 */:
                onBackPressed();
                return;
            case R.id.slidePageTvBottom /* 2131296988 */:
                E0(Boolean.FALSE);
                return;
            default:
                return;
        }
        a.i.n("AGUrYRFsdA==", str, aVar, strT, strT2);
    }

    @Override // com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity, b0.g, androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a0.b.v(this);
        s.l lVar = this.W0;
        if (lVar != null) {
            if (lVar.isShowing()) {
                this.W0.j();
            } else {
                this.W0 = null;
            }
        }
        e0 e0Var = this.t;
        if (e0Var != null) {
            e0Var.requestLayout();
            this.t.post(new alldocumentreader.office.viewer.filereader.viewer.pdf.a(this, 0));
        }
    }

    @Override // v.c, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        this.r0 = bundle;
        String stringExtra = getIntent().getStringExtra(fd.b.t("FHIBbQ==", "pnS9m0Lc"));
        if (stringExtra == null) {
            stringExtra = fd.b.t("FHIBbTp0I3A1Xxd0O2Vy", "cdHYFvca");
        }
        this.f16796k = stringExtra;
        r6.c.a aVar = r6.c.f15755h;
        if (aVar.a().i(this)) {
            this.f16794i = true;
            String strT = fd.b.t("KGRz", "bvIzDkHh");
            String strT2 = fd.b.t("E2QxZhBsNl8jaBd3Xw==", "MpntH7VS");
            alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
            if (alldocumentreader.office.viewer.filereader.data.a.d) {
                str = "AXACYRZo";
                str2 = "Fv9aAQjF";
            } else {
                str = "BGkLdw==";
                str2 = "v6caWqvN";
            }
            String strConcat = strT2.concat(fd.b.t(str, str2));
            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
            kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
            this.f1246f1 = new w(this);
            aVar.a().a(this.f1246f1);
            aVar.a().j(this);
        }
        super.onCreate(bundle);
        this.f1239b1 = new q(new Handler(Looper.getMainLooper()));
        v vVar = new v(this, this);
        if (vVar.canDetectOrientation()) {
            try {
                vVar.enable();
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("AmQIcBdlLGk1dw==", "cBszr5Dy"), th2);
            }
        }
        r.f1306a = -1L;
        r.f1307b = false;
        this.Z0 = new a8.j<>(this);
        this.f1237a1 = new a8.a<>(this);
        IntentFilter intentFilter = new IntentFilter(fd.b.t("JUMZSStOEkVoVB9BF1QVVD5UCUUMRA==", "62NThchR"));
        x4.a aVarA = x4.a.a(this);
        a8.a<PDFPreviewActivity> aVar2 = this.f1237a1;
        synchronized (aVarA.f18707b) {
            x4.a.c cVar = new x4.a.c(aVar2, intentFilter);
            ArrayList<x4.a.c> arrayList = aVarA.f18707b.get(aVar2);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                aVarA.f18707b.put(aVar2, arrayList);
            }
            arrayList.add(cVar);
            for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                String action = intentFilter.getAction(i10);
                ArrayList<x4.a.c> arrayList2 = aVarA.f18708c.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    aVarA.f18708c.put(action, arrayList2);
                }
                arrayList2.add(cVar);
            }
        }
        this.S0 = new AlertDialog.Builder(this);
        boolean z10 = z7.a.a(this).f19807a;
        Log.d("YMT", "0315>>>>>>>>>>>>>>>>>keepOn=" + z10);
        Window window = getWindow();
        if (z10) {
            window.addFlags(128);
        } else {
            window.clearFlags(128);
        }
        z7.a.a(this).f19807a = z10;
        z7.a aVarA2 = z7.a.a(this);
        aVarA2.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keep_on", aVarA2.f19807a);
            jSONObject.put("all_sort", a.m.Y(aVarA2.f19810e));
            jSONObject.put("favorite_sort", a.m.Y(aVarA2.f19811f));
            jSONObject.put("paint_th", aVarA2.f19809c);
            jSONObject.put("xp_th", aVarA2.d);
            jSONObject.put("paint_color", aVarA2.f19808b);
            if (a8.i.f189b == null) {
                a8.i.f189b = new a8.i(this);
            }
            a8.i iVar = a8.i.f189b;
            String string = jSONObject.toString();
            SharedPreferences sharedPreferences = iVar.f190a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("user_key", string).commit();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        if (bundle != null && bundle.containsKey(fd.b.t("NGkCZSthN2U=", "P4ajkYEQ"))) {
            this.f1274v0 = bundle.getString(fd.b.t("ImkhZSphIGU=", "cphKcnPU"));
        }
        if (bundle != null) {
            this.q0 = (PdfPreviewEntity) bundle.getSerializable(fd.b.t("AW45aRB5", "ICB6P1LV"));
            this.f1270s0 = bundle.getBoolean(fd.b.t("DXMZaA1yKVVCaQ==", "kdrhXwNK"));
            this.f1271t0 = (Uri) bundle.getParcelable(fd.b.t("AXJp", "7gtP8WUj"));
            String string2 = bundle.getString(fd.b.t("FHIBbQ==", "xwam4EQN"));
            if (string2 == null) {
                string2 = fd.b.t("AnIibTt0NHBVXyJ0PGVy", "olJhkO3J");
            }
            this.f16796k = string2;
            this.f1279y0 = bundle.getString(fd.b.t("FGE+cxNvP2Q=", "GE4pVWnI"), "");
            this.H0 = bundle.getBoolean(fd.b.t("G3MrbhFlKEU0aQxNPGRl", "4XxcgSYI"));
        }
        a8.g.a(getApplicationContext()).f185a.execute(new alldocumentreader.office.viewer.filereader.main.a(2, this, bundle));
    }

    @Override // v.c, b0.g, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        e0 e0Var = this.t;
        if (e0Var != null) {
            for (Map.Entry<vh.d, View> entry : e0Var.d.entrySet()) {
                if (entry.getKey().f17316a) {
                    ((lib.zj.pdfeditor.f) ((View) entry.getValue())).b();
                }
            }
        }
        ValueAnimator valueAnimator = this.f1244e1;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.f1244e1.cancel();
            }
            this.f1244e1.removeAllListeners();
        }
        i iVar = this.T0;
        if (iVar != null) {
            iVar.a();
            this.T0 = null;
        }
        AlertDialog alertDialog = this.U0;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.U0.cancel();
        }
        a8.j<PDFPreviewActivity> jVar = this.Z0;
        if (jVar != null) {
            jVar.removeCallbacksAndMessages(null);
        }
        if (this.f1237a1 != null) {
            x4.a aVarA = x4.a.a(this);
            a8.a<PDFPreviewActivity> aVar = this.f1237a1;
            synchronized (aVarA.f18707b) {
                ArrayList<x4.a.c> arrayListRemove = aVarA.f18707b.remove(aVar);
                if (arrayListRemove != null) {
                    for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                        x4.a.c cVar = arrayListRemove.get(size);
                        cVar.d = true;
                        for (int i10 = 0; i10 < cVar.f18713a.countActions(); i10++) {
                            String action = cVar.f18713a.getAction(i10);
                            ArrayList<x4.a.c> arrayList = aVarA.f18708c.get(action);
                            if (arrayList != null) {
                                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                    x4.a.c cVar2 = arrayList.get(size2);
                                    if (cVar2.f18714b == aVar) {
                                        cVar2.d = true;
                                        arrayList.remove(size2);
                                    }
                                }
                                if (arrayList.size() <= 0) {
                                    aVarA.f18708c.remove(action);
                                }
                            }
                        }
                    }
                }
            }
        }
        Handler handler = this.f1267q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.f1277x0 != null) {
            a8.g.a(getApplicationContext()).f186b.execute(new p());
        }
        GuideLayout guideLayout = this.f1250h1;
        if (guideLayout != null) {
            guideLayout.a();
        }
        this.f1255k0 = 0L;
        this.f1257l0 = false;
        this.f1259m0 = false;
        th.a.f16348a.clear();
        if (this.f1246f1 != null) {
            r6.c.f15755h.a().f(this.f1246f1);
        }
        setResult(-1);
        super.onDestroy();
        r.f1306a = -1L;
        r.f1307b = false;
    }

    @Override // v.c, androidx.fragment.app.e, android.app.Activity
    public final void onPause() {
        ContentResolver contentResolver;
        q qVar = this.f1239b1;
        if (qVar != null && (contentResolver = qVar.f1304a) != null) {
            contentResolver.unregisterContentObserver(qVar);
        }
        super.onPause();
        if (this.f16794i) {
            return;
        }
        v0();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.q0 = (PdfPreviewEntity) bundle.getSerializable(fd.b.t("F24aaRF5", "cgf60EKa"));
    }

    @Override // v.c, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        ContentResolver contentResolver;
        q qVar = this.f1239b1;
        if (qVar != null && (contentResolver = qVar.f1304a) != null) {
            contentResolver.registerContentObserver(Settings.System.getUriFor(fd.b.t("U2MLZVtlIm9dZT5lIV9Dby5hA2kfbg==", "lj2h7PQc")), false, qVar);
        }
        B0();
        super.onResume();
        int color = getResources().getColor(R.color.nav_bar_color);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT < 27) {
            window.setNavigationBarColor(color);
        }
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            bundle.putSerializable(fd.b.t("AW45aRB5", "mcUL2NBA"), this.q0);
            bundle.putBoolean(fd.b.t("JHMRaDxyMVVCaQ==", "17MEUUeu"), this.f1270s0);
            bundle.putBoolean(fd.b.t("UHMEbhllKEVUaT5NPGRl", "zv9AmZe8"), this.H0);
            bundle.putString(fd.b.t("FHIBbQ==", "NI2gSbHb"), this.f16796k);
            bundle.putParcelable(fd.b.t("F3Jp", "rjbHFOBy"), this.f1271t0);
            bundle.putString(fd.b.t("FGE+cxNvP2Q=", "YNFsinir"), this.f1279y0);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        if (this.f1274v0 != null && this.t != null) {
            bundle.putString(fd.b.t("ImkhZSphIGU=", "wyTZt2xl"), this.f1274v0);
            if (!this.f16794i) {
                v0();
            }
        }
        if (this.f1276w0 == TopBarMode.Search) {
            bundle.putBoolean(fd.b.t("MGUScihoPW9UZQ==", "ImcsKpVq"), true);
        }
        if (this.G0) {
            bundle.putBoolean(fd.b.t("NmUrbAt3AG9UZQ==", "vriW1ysT"), true);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // v.c, b0.g, androidx.fragment.app.e, android.app.Activity
    public void onStart() {
        ZjPDFCore zjPDFCore = this.f1277x0;
        if (zjPDFCore != null) {
            zjPDFCore.startAlerts();
            d0();
        }
        if (this.f5665b) {
            this.f5665b = false;
        } else {
            a.i.n("K2UOYUxsdA==", "m9Oh9QJu", v6.a.f17007a, fd.b.t("FHIodg1ldw==", "PhJJRQml"), fd.b.t("EmkodztzJW9HXw==", "svlF4rfw") + this.E0);
        }
        super.onStart();
    }

    @Override // v.c, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStop() {
        if (this.f1277x0 != null) {
            this.V0 = false;
            AlertDialog alertDialog = this.U0;
            if (alertDialog != null) {
                alertDialog.cancel();
                this.U0 = null;
            }
            i iVar = this.T0;
            if (iVar != null) {
                iVar.a();
                this.T0 = null;
            }
            this.f1277x0.stopAlerts();
        }
        super.onStop();
    }

    public void p0() {
    }

    public void q0() {
    }

    public void r0() {
        this.f1267q.removeCallbacks(this.f1262n1);
        this.C.setVisibility(8);
    }

    public final ZjPDFCore s0(String str) {
        this.u0 = str;
        this.f1274v0 = com.drojian.pdfscanner.baselib.utils.a.a(this, str == null ? false : com.drojian.pdfscanner.baselib.utils.a.d(Uri.parse(str)) ? Uri.parse(str) : Uri.fromFile(new File(str)));
        try {
            ZjPDFCore zjPDFCore = new ZjPDFCore(this, str);
            this.f1277x0 = zjPDFCore;
            zjPDFCore.countPages();
            m4.e.f14365c = null;
            return this.f1277x0;
        } catch (Throwable th2) {
            fd.b.P(f1235q1, th2);
            return null;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void t0() {
        boolean z10;
        AppCompatImageView appCompatImageView;
        int i10;
        String str;
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_pdf_view_editor, (ViewGroup) null);
        this.f1268r = viewInflate;
        this.f1269s = (ViewGroup) viewInflate.findViewById(R.id.rl_rootV);
        this.A = (ViewGroup) this.f1268r.findViewById(R.id.pdf_toolbar_container);
        this.f1272u = (FrameLayout) this.f1268r.findViewById(R.id.rl_cover_container);
        this.f1273v = (Space) this.f1268r.findViewById(R.id.space_bottom);
        this.B = (RelativeLayout) this.f1268r.findViewById(R.id.pdf_toolbar_preview);
        ((AppCompatImageView) this.f1268r.findViewById(R.id.pdf_toolbar_preview_back)).setOnClickListener(this);
        this.C = (ViewGroup) this.f1268r.findViewById(R.id.nameLayout);
        TextView textView = (TextView) this.f1268r.findViewById(R.id.pdf_toolbar_name);
        this.D = textView;
        String str2 = this.f1274v0;
        int i11 = 0;
        if (str2 != null) {
            if (str2.endsWith(fd.b.t("SnApZg==", "dm4mc3Ar"))) {
                str = this.f1274v0;
            } else {
                str = this.f1274v0 + fd.b.t("W3AAZg==", "R7udUXF9");
            }
            textView.setText(str);
            this.C.setVisibility(0);
        } else {
            this.C.setVisibility(8);
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) this.f1268r.findViewById(R.id.pdf_search_btn);
        this.E = appCompatImageView2;
        appCompatImageView2.setOnClickListener(this);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) this.f1268r.findViewById(R.id.pdf_toolbar_more);
        this.F = appCompatImageView3;
        appCompatImageView3.setOnClickListener(new a());
        ZjScrollHandle2 zjScrollHandle2 = (ZjScrollHandle2) this.f1268r.findViewById(R.id.scrollHandle);
        this.I = zjScrollHandle2;
        zjScrollHandle2.setOnClickListener(this);
        TextView textView2 = (TextView) this.f1268r.findViewById(R.id.slidePageTvBottom);
        this.J = textView2;
        textView2.setOnClickListener(this);
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) this.f1268r.findViewById(R.id.iv_share);
        appCompatImageView4.setOnClickListener(new b());
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) this.f1268r.findViewById(R.id.iv_invert_color);
        this.G = appCompatImageView5;
        appCompatImageView5.setOnClickListener(this);
        try {
            z10 = a8.f.b(getApplicationContext()).getBoolean(fd.b.t("FGQrXxRyKHZZZTpfMGk5cAphL18vbxdl", "bcPUfRYA"), true);
        } catch (Exception e4) {
            e4.printStackTrace();
            z10 = false;
        }
        ReaderView.f14130a0 = z10;
        if (z10) {
            this.t.setBackgroundColor(getResources().getColor(R.color.bg_file_detail));
            appCompatImageView = this.G;
            i10 = R.drawable.ic_invert_color_on;
        } else {
            this.t.setBackgroundColor(Color.parseColor(fd.b.t("RzEPMScxRA==", "dPEIlvC6")));
            appCompatImageView = this.G;
            i10 = R.drawable.ic_invert_color_off;
        }
        appCompatImageView.setImageResource(i10);
        AppCompatImageView appCompatImageView6 = (AppCompatImageView) this.f1268r.findViewById(R.id.iv_view_mode);
        this.H = appCompatImageView6;
        appCompatImageView6.setOnClickListener(new alldocumentreader.office.viewer.filereader.viewer.pdf.i(this, i11));
        if (ViewType.PAGE_BY_PAGE.equals(alldocumentreader.office.viewer.filereader.data.b.x.a(this).j())) {
            this.I.setForceHide(true);
            this.I.c();
            this.H.setImageResource(R.drawable.ic_landscape_page);
            ReaderView.O = true;
            ReaderView.P = false;
            ReaderView.f14131b0 = false;
        } else {
            this.I.setForceHide(false);
            this.t.post(new alldocumentreader.office.viewer.filereader.viewer.pdf.a(this, 2));
            this.H.setImageResource(R.drawable.ic_vertical_page);
            ReaderView.O = false;
            ReaderView.P = true;
            ReaderView.f14131b0 = true;
        }
        this.F.setVisibility(0);
        appCompatImageView4.setVisibility(0);
        this.H.setVisibility(8);
        this.L = this.f1268r.findViewById(R.id.ll_toast);
        this.M = (AppCompatImageView) this.f1268r.findViewById(R.id.iv_toast);
        this.N = (AppCompatTextView) this.f1268r.findViewById(R.id.tv_toast);
        this.O = this.f1268r.findViewById(R.id.bottomToast);
        this.P = (AppCompatTextView) this.f1268r.findViewById(R.id.bottomToastTv);
        if (1 == this.f1277x0.countPages()) {
            this.J.setVisibility(8);
        }
        ViewGroup viewGroup = (ViewGroup) this.f1268r.findViewById(R.id.center_page_cl);
        this.x = viewGroup;
        viewGroup.setVisibility(4);
        this.f1278y = (TextView) this.f1268r.findViewById(R.id.current_page_tv);
        this.f1280z = (TextView) this.f1268r.findViewById(R.id.total_page_tv);
        LinearLayout linearLayout = (LinearLayout) this.f1268r.findViewById(R.id.pdf_toolbar_search);
        this.X = linearLayout;
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView7 = (AppCompatImageView) this.f1268r.findViewById(R.id.iv_play_rotation);
        this.K = appCompatImageView7;
        appCompatImageView7.setOnClickListener(this);
        this.f1275w = (NaviLastPageView) this.f1268r.findViewById(R.id.layoutNaviPage);
        AppCompatImageView appCompatImageView8 = (AppCompatImageView) this.f1268r.findViewById(R.id.cancelSearch1);
        this.Z = appCompatImageView8;
        appCompatImageView8.setOnClickListener(this);
        this.f1236a0 = this.f1268r.findViewById(R.id.searchLine1);
        this.f1238b0 = (AppCompatImageView) this.f1268r.findViewById(R.id.searchBack1);
        this.c0 = (AppCompatImageView) this.f1268r.findViewById(R.id.searchForward1);
        EditText editText = (EditText) this.f1268r.findViewById(R.id.searchText1);
        this.f1241d0 = editText;
        editText.setImeOptions(268435459);
        this.f1243e0 = (ViewGroup) this.f1268r.findViewById(R.id.searchLoadingLayout);
        this.f1245f0 = (AppCompatTextView) this.f1268r.findViewById(R.id.searchLoadingTv);
        this.f1247g0 = (LottieAnimationView) this.f1268r.findViewById(R.id.searchLoadingView);
        this.f1249h0 = (AppCompatImageView) this.f1268r.findViewById(R.id.searchLoadingCloseIv);
        this.Y = (ImageView) this.f1268r.findViewById(R.id.iv_search_clear);
        J0(false, false);
        u0();
    }

    public final void u0() {
        FrameLayout frameLayout = this.f1272u;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) this.f1272u.findViewById(R.id.slide_container);
            if (viewGroup == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            int i10 = ReaderView.P ? -1 : -2;
            layoutParams.height = i10;
            layoutParams2.height = i10;
            this.f1272u.setLayoutParams(layoutParams);
            viewGroup.setLayoutParams(layoutParams2);
        }
    }

    public final void v0() {
        String str;
        if (this.I == null || (str = this.u0) == null || this.t == null) {
            return;
        }
        boolean zC = this.L0.c(str);
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        if (zC) {
            aVar.a(this).c(this.t.getDisplayedViewIndex(), this.u0);
        } else {
            aVar.a(this).c(this.I.getPageNumber() >= 3 ? this.t.getDisplayedViewIndex() : 0, this.u0);
        }
    }

    @Override // a8.a.InterfaceC0001a
    public final void w(Intent intent, String str) {
        if (fd.b.t("M0M6SSpOBUUIVCpBEFQ3VGtUbUUNRA==", "9av1bdCW").equals(str)) {
            int intExtra = intent.getIntExtra(fd.b.t("BngaUwx6ZQ==", "6Zfg90Gh"), 0);
            fd.b.t("AmEccwAgLmUodFhyNnMdbEc6IA==", "UbsTftSm");
            int intExtra2 = intent.getIntExtra(fd.b.t("FGEqZSp1bQ==", "uFTjGZAJ"), 0);
            if (this.A0 == null) {
                this.A0 = new SparseIntArray();
            }
            this.A0.put(intExtra2, intExtra);
            z0(intExtra, intExtra2);
        }
    }

    public final void w0(int i10, boolean z10) {
        fd.b.t("AWUPcgZo", "e2CbI8P5");
        j0();
        e0 e0Var = this.t;
        if (e0Var == null) {
            return;
        }
        int displayedViewIndex = e0Var.getDisplayedViewIndex();
        s2.b bVar = s2.b.f15972e;
        int i11 = bVar != null ? bVar.f15974b : -1;
        if (bVar != null) {
            fd.b.t("FmkdcAlhI1AxZx06IA==", "fvCiE204");
            fd.b.t("Ui0g", "HfruePGT");
            fd.b.t("RHAsZwFOOG0t", "FTfUPKBr");
        }
        this.f1251i0.e(this.f1241d0.getText().toString(), i10, displayedViewIndex, i11, z10);
    }

    public final void x0() {
        j0();
        e0 e0Var = this.t;
        if (e0Var == null) {
            return;
        }
        int displayedViewIndex = e0Var.getDisplayedViewIndex();
        fd.b.t("AWUPcgZoGXUich1uJ1AJZ1Y6IA==", "3fGVM0wm");
        this.f1251i0.e(this.f1241d0.getText().toString(), 1, displayedViewIndex, -1, false);
    }

    public final void y0(int i10) {
        lib.zj.pdfeditor.f fVar;
        e0 e0Var = this.t;
        if (e0Var == null || (fVar = (lib.zj.pdfeditor.f) e0Var.getDisplayedView()) == null) {
            return;
        }
        fVar.setAcceptModeToPageView(i10);
    }

    public void z0(int i10, int i11) {
        AppCompatImageView appCompatImageView;
        boolean z10;
        AppCompatImageView appCompatImageView2 = this.E;
        if (appCompatImageView2 != null) {
            if (i10 > 0) {
                appCompatImageView2.setColorFilter(androidx.core.content.a.b(this, R.color.text_main_color), PorterDuff.Mode.SRC_IN);
                appCompatImageView = this.E;
                z10 = true;
            } else {
                appCompatImageView2.setColorFilter(androidx.core.content.a.b(this, R.color.search_icon_disable_color), PorterDuff.Mode.SRC_IN);
                appCompatImageView = this.E;
                z10 = false;
            }
            appCompatImageView.setEnabled(z10);
        }
    }
}
