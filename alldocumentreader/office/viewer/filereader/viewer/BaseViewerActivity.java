package alldocumentreader.office.viewer.filereader.viewer;

import a.g;
import a.h;
import a.i;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity;
import alldocumentreader.office.viewer.filereader.pages.FileListActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.m;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.w;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.utils.o;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import alldocumentreader.office.viewer.filereader.viewer.data.ViewFileType;
import alldocumentreader.office.viewer.filereader.viewer.data.ViewType;
import alldocumentreader.office.viewer.filereader.viewer.dialog.LoadingDialog;
import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import h.j;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.f;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z0;
import s.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseViewerActivity extends BaseSdPermissionActivity2 implements u.a, m, u.a, u.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f1185g0 = fd.b.t("F3MxbANw", "K0Pcz3Z4");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f1186h0 = fd.b.t("AXMSdBRmOHM=", "eERxK6EJ");
    public final Handler A;
    public Uri B;
    public LoadingDialog C;
    public f8.b D;
    public String E;
    public String F;
    public l G;
    public s.d H;
    public boolean I;
    public s.b J;
    public Context K;
    public boolean L;
    public boolean M;
    public boolean N;
    public ViewFileType O;
    public String P;
    public String X;
    public final defpackage.a Y;
    public alldocumentreader.office.viewer.filereader.viewer.d Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f1187a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f1188b0;
    public z c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final defpackage.b f1189d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final h f1190e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final alldocumentreader.office.viewer.filereader.viewer.a f1191f0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f1193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AppCompatTextView f1195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatImageView f1196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AppCompatImageView f1197m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AppCompatTextView f1198n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatImageView f1199o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AppCompatImageView f1200p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f1201q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatImageView f1202r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AppCompatTextView f1203s;
    public final long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ConstraintLayout f1204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public FakeLoadingProgressBar f1205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AppCompatTextView f1206w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1207y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1208z;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1210b;

        static {
            int[] iArr = new int[ViewType.values().length];
            iArr[ViewType.CONTINUOUS.ordinal()] = 1;
            iArr[ViewType.PAGE_BY_PAGE.ordinal()] = 2;
            f1209a = iArr;
            int[] iArr2 = new int[ViewFileType.values().length];
            iArr2[ViewFileType.PPT.ordinal()] = 1;
            iArr2[ViewFileType.PDF.ordinal()] = 2;
            iArr2[ViewFileType.TXT.ordinal()] = 3;
            iArr2[ViewFileType.EXCEL.ordinal()] = 4;
            iArr2[ViewFileType.WORD.ordinal()] = 5;
            iArr2[ViewFileType.RTF.ordinal()] = 6;
            f1210b = iArr2;
        }
    }

    public static final class b implements FakeLoadingProgressBar.a {
        public b() {
        }

        @Override // alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar.a
        public final void a(int i10) {
            if ((80 <= i10 && i10 < 100) || i10 != 100) {
                return;
            }
            BaseViewerActivity baseViewerActivity = BaseViewerActivity.this;
            ConstraintLayout constraintLayout = baseViewerActivity.f1204u;
            if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
                ConstraintLayout constraintLayout2 = baseViewerActivity.f1204u;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
                baseViewerActivity.f0();
            }
        }
    }

    public static final class c implements s.b.InterfaceC0192b {
        public c() {
        }

        @Override // s.b.InterfaceC0192b
        public final void d(int i10) {
            v6.a aVar;
            String strT;
            String str;
            String str2;
            BaseViewerActivity baseViewerActivity = BaseViewerActivity.this;
            if (baseViewerActivity.f1192h) {
                aVar = v6.a.f17007a;
                strT = fd.b.t("MnIgdixldw==", "wqBEEwVY");
                str = "EmkodztwLGdVXylvOmUVbwhlXw==";
                str2 = "koGKp6IF";
            } else {
                aVar = v6.a.f17007a;
                strT = fd.b.t("AnILdgxldw==", "HOXspbaA");
                str = "EmkodztwLGdVXylvOmUVdBFvXw==";
                str2 = "VJjI2yOG";
            }
            i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2).concat(baseViewerActivity.W()));
            baseViewerActivity.n0(i10);
        }

        @Override // s.b.InterfaceC0192b
        public final void i() {
            v6.a aVar;
            String strT;
            String str;
            String str2;
            BaseViewerActivity baseViewerActivity = BaseViewerActivity.this;
            if (baseViewerActivity.f1192h) {
                aVar = v6.a.f17007a;
                strT = fd.b.t("AnILdgxldw==", "yaa1solk");
                str = "EmkodztwLGdVXyhyJm84XwluM18=";
                str2 = "cAohYtgb";
            } else {
                aVar = v6.a.f17007a;
                strT = fd.b.t("BnJSdg5ldw==", "hEv7gMr3");
                str = "BGkLdzpwO2c1Xx1yIW8aX0d3XV8=";
                str2 = "LwSqH8Ar";
            }
            i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2).concat(baseViewerActivity.W()));
        }
    }

    public static final class d implements s.d.b {
        public d() {
        }

        @Override // s.d.b
        public final void a() {
            BaseViewerActivity.this.finish();
        }
    }

    public static final class e implements LoadingDialog.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseViewerActivity f1214a;

        public e(WPSViewerActivity wPSViewerActivity) {
            this.f1214a = wPSViewerActivity;
        }

        @Override // alldocumentreader.office.viewer.filereader.viewer.dialog.LoadingDialog.a
        public final void b() {
            this.f1214a.finish();
        }
    }

    public BaseViewerActivity() {
        new LinkedHashMap();
        this.t = 10000L;
        this.x = true;
        this.A = new Handler(Looper.getMainLooper());
        this.E = "";
        this.F = "";
        this.I = true;
        this.O = ViewFileType.WORD;
        this.P = "";
        this.X = fd.b.t("NnJWbS50MHBVXyV0O2Vy", "DhP9qIi2");
        this.Y = new defpackage.a(this, 4);
        this.f1189d0 = new defpackage.b(this, 4);
        this.f1190e0 = new h(this, 5);
        this.f1191f0 = new alldocumentreader.office.viewer.filereader.viewer.a(this, 0);
    }

    public static final void S(boolean z10, BaseViewerActivity baseViewerActivity) {
        int dimensionPixelSize;
        baseViewerActivity.U();
        try {
            TypedValue typedValue = new TypedValue();
            dimensionPixelSize = baseViewerActivity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, baseViewerActivity.getResources().getDisplayMetrics()) : 0;
            if (dimensionPixelSize == -1 || dimensionPixelSize == 0 || dimensionPixelSize == 1) {
                dimensionPixelSize = baseViewerActivity.getResources().getDimensionPixelSize(R.dimen.cm_dp_50);
            }
        } catch (Throwable th2) {
            try {
                fd.b.P(fd.b.t("AnILdgxlLV83YRpo", "xehKsn0R"), th2);
            } catch (Throwable th3) {
                baseViewerActivity.getResources().getDimensionPixelSize(R.dimen.cm_dp_50);
                throw th3;
            }
        }
        int dimensionPixelSize2 = baseViewerActivity.getResources().getDimensionPixelSize(R.dimen.cm_dp_16) + dimensionPixelSize;
        if (z10) {
            n.l.a(baseViewerActivity, Integer.valueOf(dimensionPixelSize2));
        } else {
            n.l.e(baseViewerActivity, Integer.valueOf(dimensionPixelSize2));
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        fd.b.t("FmkPbApn", "RVab0s1Y");
        f.f(str, fd.b.t("BXYsaQhhL2xVUz1hN2U=", "LzwYs8fZ"));
        f.f(str2, fd.b.t("AGUfdQxyP1MgYRtl", "yIzcc5mC"));
        if (str.length() == 0) {
            return;
        }
        if (str2.length() == 0) {
            return;
        }
        iVar.u0();
        z zVar = this.c0;
        if (zVar != null) {
            zVar.u0();
        }
        int i10 = z.f733o0;
        z zVarA = z.a.a(str, str2);
        this.c0 = zVarA;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "5iIkb8dJ"));
        zVarA.y0(supportFragmentManager);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    @Override // f8.a
    public void J() {
        ViewFileType viewFileType;
        String str;
        String str2;
        String stringExtra = getIntent().getStringExtra(fd.b.t("FHIBbTpwO2c1Xwx5cA==", "8LUun75S"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.P = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(fd.b.t("VXIebTp0CXBl", "LH3qepOg"));
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.X = stringExtra2;
        try {
            a.m.z0(false, this);
            o.i(alldocumentreader.office.viewer.filereader.data.b.x.a(this).g(), this);
            String stringExtra3 = getIntent().getStringExtra(f1185g0);
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            if (stringExtra3.length() > 0) {
                this.F = stringExtra3;
                Uri uriFromFile = Uri.fromFile(new File(stringExtra3));
                f.b(uriFromFile, fd.b.t("J3IHLgNyNW0WaRRle3QAaUAp", "svk5Q5If"));
                this.B = uriFromFile;
                this.I = true;
            } else {
                String stringExtra4 = getIntent().getStringExtra(f1186h0);
                if (stringExtra4 == null) {
                    stringExtra4 = "";
                }
                if (stringExtra4.length() > 0) {
                    this.F = stringExtra4;
                    this.B = Uri.parse(stringExtra4);
                    grantUriPermission(fd.b.t("E2w6ZBdjGm1Vbj5yNmFVZSguGGYWaVVlaHYCZTFlCi4UaTplCmUOZFVy", "7qrVxopk"), this.B, 1);
                    getIntent().setFlags(1);
                    this.I = false;
                }
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("EHYPaWQ=", "Tg8MZ1t5"), th2);
        }
        String strA = com.drojian.pdfscanner.baselib.utils.a.a(this, this.B);
        String str3 = strA != null ? strA : "";
        this.E = str3;
        fd.b.t("FGkCZSthN2U=", "okGBLSki");
        int iC = e0.d.a.c(str3);
        if (iC == 1) {
            viewFileType = ViewFileType.PDF;
        } else if (iC == 2) {
            viewFileType = ViewFileType.WORD;
        } else if (iC == 3) {
            viewFileType = ViewFileType.EXCEL;
        } else if (iC == 4) {
            viewFileType = ViewFileType.PPT;
        } else if (iC == 5) {
            viewFileType = ViewFileType.TXT;
        } else if (iC != 7) {
            viewFileType = ViewFileType.WORD;
        } else {
            viewFileType = ViewFileType.RTF;
        }
        this.O = viewFileType;
        if (!alldocumentreader.office.viewer.filereader.data.a.f373f) {
            alldocumentreader.office.viewer.filereader.data.a.f373f = true;
            String strT = fd.b.t("Wm8iZQ==", "A19PKjem");
            String strT2 = fd.b.t("AmkhZTt2JGVHXw==", "E1ZfdwUT");
            if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
                str = "CmV3";
                str2 = "JZyLgMOY";
            } else {
                str = "HWxk";
                str2 = "sw9L4OSA";
            }
            String strConcat = strT2.concat(fd.b.t(str, str2));
            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
            f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
        }
        o0(false);
    }

    @Override // f8.a
    public void K() {
        this.f1193i = findViewById(R.id.cl_bg);
        this.f1195k = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f1194j = findViewById(R.id.cl_toolbar);
        this.f1198n = (AppCompatTextView) findViewById(R.id.tv_zoom_toast);
        this.f1199o = (AppCompatImageView) findViewById(R.id.iv_play_rotation);
        this.f1196l = (AppCompatImageView) findViewById(R.id.iv_invert_color);
        this.f1197m = (AppCompatImageView) findViewById(R.id.iv_view_mode);
        this.f1200p = (AppCompatImageView) findViewById(R.id.iv_bar_search);
        this.f1201q = findViewById(R.id.ll_toast);
        this.f1202r = (AppCompatImageView) findViewById(R.id.iv_toast);
        this.f1203s = (AppCompatTextView) findViewById(R.id.tv_toast);
        this.f1204u = (ConstraintLayout) findViewById(R.id.cl_loading);
        FakeLoadingProgressBar fakeLoadingProgressBar = (FakeLoadingProgressBar) findViewById(R.id.loading_progress_bar);
        this.f1205v = fakeLoadingProgressBar;
        if (fakeLoadingProgressBar != null) {
            fakeLoadingProgressBar.setStopMaxProgress(80);
        }
        this.f1206w = (AppCompatTextView) findViewById(R.id.tv_loading);
        FakeLoadingProgressBar fakeLoadingProgressBar2 = this.f1205v;
        if (fakeLoadingProgressBar2 != null) {
            fakeLoadingProgressBar2.setOnProgressListener(new b());
        }
        int i10 = 13;
        findViewById(R.id.iv_close).setOnClickListener(new a.e(this, i10));
        View viewFindViewById = findViewById(R.id.iv_share);
        View viewFindViewById2 = findViewById(R.id.iv_more);
        viewFindViewById.setVisibility(0);
        viewFindViewById2.setVisibility(0);
        AppCompatImageView appCompatImageView = this.f1197m;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        a.m.r(viewFindViewById, 600L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$initView$3
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                invoke2(view);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View view) {
                String path;
                String str;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "GJ5QCK4s"), fd.b.t("EmkodztzJWFCZRJjOGkpa18=", "hN6n2cl8").concat(this.this$0.W()));
                BaseViewerActivity baseViewerActivity = this.this$0;
                baseViewerActivity.N = true;
                String string = baseViewerActivity.getString(R.string.all_reader_share_text_short_1, baseViewerActivity.getString(R.string.one_read), fd.b.t("DHQ5cBc6Yi9DdGNzPW06bANoM2EudBsuB3QgLwxBJ2oddQ==", "rmv4kDym"));
                f.e(string, fd.b.t("AGUjU01yPW5XKBguIHRDaTRnWWEcbGlypIDNcAJhDGEkbzlzTWE6dB5BGlAMR2FfD1I7KQ==", "bYgW9TeV"));
                BaseViewerActivity baseViewerActivity2 = this.this$0;
                Uri uri = baseViewerActivity2.B;
                if (uri == null || (path = uri.getPath()) == null) {
                    path = "";
                }
                fd.b.t("E2MaaRNpLnk=", "4Szc0WN8");
                fd.b.t("AmkhZTRhOWg=", "YhZKz6FM");
                fd.b.t("EW8AdABudA==", "oKpT08He");
                try {
                    File file = new File(path);
                    if (file.exists()) {
                        Uri uriForFile = FileProvider.getUriForFile(baseViewerActivity2, baseViewerActivity2.getApplicationInfo().packageName + fd.b.t("XHAcbxNpPmVy", "SBl8BU4b"), file);
                        Intent intent = new Intent();
                        intent.setAction(fd.b.t("E24KcgppPi45bgxlPXRGYVB0W28tLh5FG0Q=", "UK5557lu"));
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
                        intent.putExtra(fd.b.t("E24KcgppPi45bgxlPXRGZUt0QGFtUxlSCEFN", "MfR4Mbs0"), uriForFile);
                        intent.putExtra(fd.b.t("E24KcgppPi45bgxlPXRGZUt0QGFtUxhCK0UWVA==", "aUYzD35Y"), file.getName());
                        intent.putExtra(fd.b.t("BW4pcgtpKS5ZbjllOnRkZR50JGFsVDZYVA==", "jBJbmWeQ"), string);
                        intent.addFlags(1);
                        intent.addFlags(268435456);
                        baseViewerActivity2.startActivity(Intent.createChooser(intent, fd.b.t("N2gscmU=", "Fis4Nked")));
                        l.c.f13678s.a(baseViewerActivity2).d();
                    }
                } catch (Throwable th2) {
                    fd.b.P(fd.b.t("AmYbc2Y=", "FJhkjLB5"), th2);
                }
            }
        });
        a.m.r(viewFindViewById2, 600L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$initView$4
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                invoke2(view);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View view) {
                String path;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "5N8X9Yjb"), fd.b.t("BGkLdzptNXI1XxtsOmMDXw==", "0hKzIPXD").concat(this.this$0.W()));
                BaseViewerActivity baseViewerActivity = this.this$0;
                Uri uri = baseViewerActivity.B;
                if (uri == null || (path = uri.getPath()) == null) {
                    path = "";
                }
                e0.d dVarB = LoadFileDataUtil.b(baseViewerActivity, path);
                if (dVarB == null) {
                    return;
                }
                boolean z10 = baseViewerActivity.a0() > 1 && dVarB.f10471a != 3 && baseViewerActivity.c0();
                boolean z11 = baseViewerActivity.O != ViewFileType.EXCEL && baseViewerActivity.a0() > 1;
                boolean z12 = baseViewerActivity.b0() == ViewType.CONTINUOUS;
                l lVar = baseViewerActivity.G;
                if (lVar == null) {
                    int i11 = l.C;
                    baseViewerActivity.G = l.a.a(baseViewerActivity, z10, false, z11, !z12, dVarB, new c(baseViewerActivity));
                } else {
                    lVar.m(dVarB);
                    l lVar2 = baseViewerActivity.G;
                    if (lVar2 != null) {
                        lVar2.f15931l = z10;
                    }
                    if (lVar2 != null) {
                        lVar2.n(z11, !z12);
                    }
                }
                l lVar3 = baseViewerActivity.G;
                if (lVar3 != null) {
                    lVar3.show();
                }
            }
        });
        AppCompatTextView appCompatTextView = this.f1195k;
        if (appCompatTextView != null) {
            appCompatTextView.setText(this.E);
        }
        String str = this.E;
        boolean z10 = x1.a.f18666a;
        fd.b.t("FnQhUgFnKHg=", "B6rR3NJO");
        x1.a.f18666a = new Regex("[\\u0600-\\u06ff|\\u0750-\\u077f].*").matches(str);
        this.Z = new alldocumentreader.office.viewer.filereader.viewer.d(this);
        AppCompatImageView appCompatImageView2 = this.f1199o;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new a.f(this, 17));
        }
        AppCompatImageView appCompatImageView3 = this.f1196l;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setOnClickListener(new g(this, 16));
        }
        AppCompatImageView appCompatImageView4 = this.f1197m;
        if (appCompatImageView4 != null) {
            appCompatImageView4.setImageResource(b0() == ViewType.CONTINUOUS ? R.drawable.ic_vertical_page : R.drawable.ic_landscape_page);
        }
        AppCompatImageView appCompatImageView5 = this.f1197m;
        if (appCompatImageView5 != null) {
            appCompatImageView5.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, i10));
        }
        q0();
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void M() {
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "UcEzDLz2"), fd.b.t("AmUcbQxzKWk/bidnIWEGdGxjXmkgaw==", "Ylv9axFN"));
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void O() {
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("VW4dcl1vFyABMGpwNnJcaSlzHm8eX0Vk", "A94y4sYP"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "Nlka2GY1"));
        androidx.lifecycle.f fVar = this.D;
        w wVar = fVar instanceof w ? (w) fVar : null;
        if (wVar != null) {
            androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
            f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "DKyvyOw0"));
            wVar.d(supportFragmentManager);
            androidx.lifecycle.f fVar2 = this.D;
            if (fVar2 != null) {
                long j10 = 0;
                if ((fVar2 instanceof w) && ((w) fVar2).h() > 0) {
                    j10 = 1000;
                }
                this.A.postDelayed(new a.d(fVar2, 3), j10);
            }
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void R() {
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "Tn4iFFp8"), fd.b.t("FGU/bQ1zPmlfbhJzMF85aAl3", "irYWuTmO"));
    }

    public final void T(boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AppCompatTextView appCompatTextView;
        if (getResources().getConfiguration().orientation == 2) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView2 = this.f1195k;
            if (appCompatTextView2 == null || (layoutParams = appCompatTextView2.getLayoutParams()) == null) {
                return;
            }
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.cm_dp_36);
            }
            appCompatTextView = this.f1195k;
            if (appCompatTextView == null) {
                return;
            }
        } else {
            AppCompatTextView appCompatTextView3 = this.f1195k;
            if (appCompatTextView3 == null || (layoutParams = appCompatTextView3.getLayoutParams()) == null) {
                return;
            }
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.cm_dp_10);
            }
            appCompatTextView = this.f1195k;
            if (appCompatTextView == null) {
                return;
            }
        }
        appCompatTextView.setLayoutParams(layoutParams);
    }

    public final void U() {
        this.A.removeCallbacks(this.Y);
        AppCompatTextView appCompatTextView = this.f1195k;
        if (appCompatTextView == null) {
            return;
        }
        appCompatTextView.setVisibility(8);
    }

    public final void V() {
        int i10 = 5;
        if (this.O == ViewFileType.EXCEL) {
            LoadingDialog loadingDialog = this.C;
            if (loadingDialog != null) {
                loadingDialog.f1225n0 = true;
                FakeLoadingProgressBar fakeLoadingProgressBar = loadingDialog.f1223l0;
                if (fakeLoadingProgressBar != null) {
                    fakeLoadingProgressBar.f1080c = 100;
                    FakeLoadingProgressBar.a aVar = fakeLoadingProgressBar.f1081e;
                    if (aVar != null) {
                        aVar.a(100);
                    }
                    fakeLoadingProgressBar.invalidate();
                }
                FakeLoadingProgressBar fakeLoadingProgressBar2 = loadingDialog.f1223l0;
                if (fakeLoadingProgressBar2 != null) {
                    fakeLoadingProgressBar2.postDelayed(new defpackage.a(loadingDialog, i10), 200L);
                }
            }
            this.C = null;
            return;
        }
        FakeLoadingProgressBar fakeLoadingProgressBar3 = this.f1205v;
        Integer numValueOf = fakeLoadingProgressBar3 != null ? Integer.valueOf(fakeLoadingProgressBar3.getCurrentProgress()) : null;
        f.c(numValueOf);
        if (numValueOf.intValue() >= 50) {
            FakeLoadingProgressBar fakeLoadingProgressBar4 = this.f1205v;
            if (fakeLoadingProgressBar4 != null) {
                fakeLoadingProgressBar4.f1080c = 100;
                fakeLoadingProgressBar4.invalidate();
                fakeLoadingProgressBar4.postDelayed(new a.c(fakeLoadingProgressBar4, 5), 200L);
                return;
            }
            return;
        }
        FakeLoadingProgressBar fakeLoadingProgressBar5 = this.f1205v;
        if (fakeLoadingProgressBar5 != null) {
            fakeLoadingProgressBar5.b(50);
        }
        FakeLoadingProgressBar fakeLoadingProgressBar6 = this.f1205v;
        if (fakeLoadingProgressBar6 != null) {
            fakeLoadingProgressBar6.postDelayed(new j(this, 4), 200L);
        }
    }

    public final String W() {
        String str;
        String str2;
        switch (a.f1210b[this.O.ordinal()]) {
            case 1:
                str = "AnB0";
                str2 = "Ttu15cck";
                break;
            case 2:
                str = "GGRm";
                str2 = "pQh9cgys";
                break;
            case 3:
                str = "TXh0";
                str2 = "iL9Beu3D";
                break;
            case 4:
                str = "F3gNZWw=";
                str2 = "5o4i9Zf2";
                break;
            case 5:
                str = "E28/ZA==";
                str2 = "NpyhVZZA";
                break;
            case 6:
                str = "AHRm";
                str2 = "L0OZkykV";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return fd.b.t(str, str2);
    }

    public final String X() {
        String str;
        String str2;
        int i10 = a.f1209a[b0().ordinal()];
        if (i10 == 1) {
            str = "HW5l";
            str2 = "aoSRJCZv";
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Bndv";
            str2 = "0WyPQiaE";
        }
        return fd.b.t(str, str2);
    }

    public abstract int Y();

    public final boolean Z() {
        int i10 = a.f1210b[this.O.ordinal()];
        boolean zBooleanValue = false;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        if (i10 == 1) {
            alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            Boolean bool = bVarA.f389k;
            if (bool != null) {
                return bool.booleanValue();
            }
            Boolean boolValueOf = Boolean.valueOf(aVar.a(bVarA.f380a).a(alldocumentreader.office.viewer.filereader.data.b.K, false));
            bVarA.f389k = boolValueOf;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
        } else if (i10 == 2) {
            alldocumentreader.office.viewer.filereader.data.b bVarA2 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            Boolean bool2 = bVarA2.f390l;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Boolean boolValueOf2 = Boolean.valueOf(aVar.a(bVarA2.f380a).a(alldocumentreader.office.viewer.filereader.data.b.L, false));
            bVarA2.f390l = boolValueOf2;
            if (boolValueOf2 != null) {
                zBooleanValue = boolValueOf2.booleanValue();
            }
        } else if (i10 == 3) {
            alldocumentreader.office.viewer.filereader.data.b bVarA3 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            Boolean bool3 = bVarA3.f392n;
            if (bool3 != null) {
                return bool3.booleanValue();
            }
            Boolean boolValueOf3 = Boolean.valueOf(aVar.a(bVarA3.f380a).a(alldocumentreader.office.viewer.filereader.data.b.N, false));
            bVarA3.f392n = boolValueOf3;
            if (boolValueOf3 != null) {
                zBooleanValue = boolValueOf3.booleanValue();
            }
        } else if (i10 != 4) {
            alldocumentreader.office.viewer.filereader.data.b bVarA4 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            Boolean bool4 = bVarA4.f391m;
            if (bool4 != null) {
                return bool4.booleanValue();
            }
            Boolean boolValueOf4 = Boolean.valueOf(aVar.a(bVarA4.f380a).a(alldocumentreader.office.viewer.filereader.data.b.M, false));
            bVarA4.f391m = boolValueOf4;
            if (boolValueOf4 != null) {
                zBooleanValue = boolValueOf4.booleanValue();
            }
        } else {
            alldocumentreader.office.viewer.filereader.data.b bVarA5 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            Boolean bool5 = bVarA5.f393o;
            if (bool5 != null) {
                return bool5.booleanValue();
            }
            Boolean boolValueOf5 = Boolean.valueOf(aVar.a(bVarA5.f380a).a(alldocumentreader.office.viewer.filereader.data.b.O, false));
            bVarA5.f393o = boolValueOf5;
            if (boolValueOf5 != null) {
                zBooleanValue = boolValueOf5.booleanValue();
            }
        }
        return zBooleanValue;
    }

    public abstract int a0();

    @Override // f8.a, b0.g, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        f.f(context, fd.b.t("CmU6QgVzZQ==", "hcOkxeBD"));
        this.K = context;
        super.attachBaseContext(context);
    }

    public final ViewType b0() {
        ViewType viewType;
        int i10 = a.f1210b[this.O.ordinal()];
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        if (i10 == 1) {
            alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            if (bVarA.f385g == null) {
                bVarA.f385g = Integer.valueOf(aVar.a(bVarA.f380a).b(ViewType.PAGE_BY_PAGE.getValue(), alldocumentreader.office.viewer.filereader.data.b.G));
            }
            Integer num = bVarA.f385g;
            int iIntValue = num != null ? num.intValue() : ViewType.PAGE_BY_PAGE.getValue();
            ViewType viewType2 = ViewType.CONTINUOUS;
            if (iIntValue == viewType2.getValue()) {
                return viewType2;
            }
            viewType = ViewType.PAGE_BY_PAGE;
            if (iIntValue != viewType.getValue()) {
                return viewType2;
            }
        } else {
            if (i10 == 2) {
                return alldocumentreader.office.viewer.filereader.data.b.x.a(this).j();
            }
            if (i10 != 3) {
                alldocumentreader.office.viewer.filereader.data.b bVarA2 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
                if (bVarA2.f387i == null) {
                    bVarA2.f387i = Integer.valueOf(aVar.a(bVarA2.f380a).b(ViewType.CONTINUOUS.getValue(), alldocumentreader.office.viewer.filereader.data.b.I));
                }
                Integer num2 = bVarA2.f387i;
                int iIntValue2 = num2 != null ? num2.intValue() : ViewType.CONTINUOUS.getValue();
                ViewType viewType3 = ViewType.CONTINUOUS;
                if (iIntValue2 == viewType3.getValue()) {
                    return viewType3;
                }
                viewType = ViewType.PAGE_BY_PAGE;
                if (iIntValue2 != viewType.getValue()) {
                    return viewType3;
                }
            } else {
                alldocumentreader.office.viewer.filereader.data.b bVarA3 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
                if (bVarA3.f388j == null) {
                    bVarA3.f388j = Integer.valueOf(aVar.a(bVarA3.f380a).b(ViewType.CONTINUOUS.getValue(), alldocumentreader.office.viewer.filereader.data.b.J));
                }
                Integer num3 = bVarA3.f388j;
                int iIntValue3 = num3 != null ? num3.intValue() : ViewType.CONTINUOUS.getValue();
                ViewType viewType4 = ViewType.CONTINUOUS;
                if (iIntValue3 == viewType4.getValue()) {
                    return viewType4;
                }
                viewType = ViewType.PAGE_BY_PAGE;
                if (iIntValue3 != viewType.getValue()) {
                    return viewType4;
                }
            }
        }
        return viewType;
    }

    public abstract boolean c0();

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    public final void d0() {
        if (f.a(fd.b.t("AnIibTt0NHBVXyJ1IHMjZANfN3Bw", "mEGYNvMU"), this.X)) {
            String str = this.E;
            f.f(str, fd.b.t("AmkhZSphIGU=", "yXXjs1hy"));
            int i10 = 1;
            if (str.length() == 0) {
                i10 = 0;
            } else {
                int iC = e0.d.a.c(str);
                if (iC != 1) {
                    if (iC != 2) {
                        i10 = 3;
                        if (iC != 3) {
                            i10 = 4;
                            if (iC != 4) {
                                i10 = 5;
                                if (iC != 5) {
                                    if (iC != 7) {
                                        i10 = 0;
                                    } else {
                                        i10 = 2;
                                    }
                                }
                            }
                        }
                    } else {
                        i10 = 2;
                    }
                }
            }
            if (i10 == 0) {
                DirectoriesActivity.f508p.getClass();
                DirectoriesActivity.a.a(this, 2);
            } else {
                FileListActivity.O.getClass();
                fd.b.t("B28jdAF4dA==", "PrfW2JxW");
                FileListActivity.a.a(this, i10, false);
            }
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        fd.b.t("AGksbAtn", "rNWZOrDs");
        fd.b.t("BWgKYz5QF3Ro", "WofoUvgq");
        this.D = iVar;
        BaseSdPermissionActivity2.f1679g = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$onSdCardPermission$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z11) {
                alldocumentreader.office.viewer.filereader.pages.dialog.i iVar2;
                if (z11) {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "6ZSHZFNG"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "aBxA2p3A"));
                    if (z10) {
                        BaseViewerActivity baseViewerActivity = this;
                        f8.b bVar = baseViewerActivity.D;
                        iVar2 = bVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar : null;
                        if (iVar2 != null) {
                            androidx.fragment.app.i supportFragmentManager = baseViewerActivity.getSupportFragmentManager();
                            f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "A24aR1Kx"));
                            iVar2.F0(supportFragmentManager);
                            return;
                        }
                        return;
                    }
                    BaseViewerActivity baseViewerActivity2 = this;
                    f8.b bVar2 = baseViewerActivity2.D;
                    iVar2 = bVar2 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar2 : null;
                    if (iVar2 != null) {
                        androidx.fragment.app.i supportFragmentManager2 = baseViewerActivity2.getSupportFragmentManager();
                        f.e(supportFragmentManager2, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "tAaxzIzV"));
                        iVar2.E0(supportFragmentManager2);
                    }
                }
            }
        };
        iVar.u0();
        Q(str);
    }

    public void e0(boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        this.L = z10;
        if (!(!z10)) {
            View view = this.f1194j;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        View view2 = this.f1194j;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.f1194j;
        if (view3 == null || (layoutParams = view3.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = o.c(this, getResources().getDimensionPixelSize(R.dimen.actionBarSize));
        View view4 = this.f1194j;
        if (view4 != null) {
            view4.setLayoutParams(layoutParams);
        }
        View view5 = this.f1194j;
        if (view5 == null) {
            return;
        }
        view5.setAlpha(1.0f);
    }

    public abstract void f0();

    public final void g0(boolean z10) {
        try {
            if (this.M) {
                return;
            }
            this.M = true;
            k.a.d.a(this);
            o.p(this, z10, k.a.b(this));
            T(z10);
            eh.d dVar = null;
            if (z10) {
                View view = this.f1194j;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    alldocumentreader.office.viewer.filereader.viewer.common.b.a(viewGroup, o.c(this, getResources().getDimensionPixelSize(R.dimen.actionBarSize)), new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$setFullScreen$1$1
                        {
                            super(0);
                        }

                        @Override // lh.a
                        public /* bridge */ /* synthetic */ eh.d invoke() {
                            invoke2();
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BaseViewerActivity baseViewerActivity = this.this$0;
                            baseViewerActivity.M = false;
                            baseViewerActivity.e0(true);
                        }
                    }, 4);
                    dVar = eh.d.f10775a;
                }
                if (dVar != null) {
                    return;
                }
            } else {
                View view2 = this.f1194j;
                ViewGroup viewGroup2 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup2 != null) {
                    alldocumentreader.office.viewer.filereader.viewer.common.b.b(viewGroup2, o.c(this, getResources().getDimensionPixelSize(R.dimen.actionBarSize)), new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$setFullScreen$3$1
                        {
                            super(0);
                        }

                        @Override // lh.a
                        public /* bridge */ /* synthetic */ eh.d invoke() {
                            invoke2();
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BaseViewerActivity baseViewerActivity = this.this$0;
                            baseViewerActivity.M = false;
                            baseViewerActivity.e0(false);
                        }
                    }, 4);
                    dVar = eh.d.f10775a;
                }
                if (dVar != null) {
                    return;
                }
            }
            this.M = false;
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("BnYscwJz", "ABwjdTFn"), th2);
        }
    }

    public final void h0(int i10) {
        int i11 = s.d.f15912o0;
        s.d dVarA = s.d.a.a(i10, new d());
        this.H = dVarA;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "P5LBcSE4"));
        dVarA.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        f.f(iVar, fd.b.t("AGksbAtn", "v4XPPUnD"));
        f.f(list, fd.b.t("F2UKZQVlP2lcZQdvN2VdTDNzdA==", "IEsfqyIw"));
        fd.b.f11340n = true;
        ProcessFileUtil.c(this, list, true, new lh.l<List<? extends e0.d>, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$onFileDeleteConfirm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(List<? extends e0.d> list2) {
                invoke2((List<e0.d>) list2);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<e0.d> list2) {
                f.f(list2, fd.b.t("DnQ=", "TygZKbqj"));
                iVar.u0();
                if (!this.isDestroyed() && !this.isFinishing()) {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80XylpH2VadBl5", "m9uWsapr"));
                    n.l.b(true, this);
                }
                fd.b.f11340n = false;
                if (!list2.isEmpty()) {
                    BaseViewerActivity baseViewerActivity = this;
                    String str = BaseViewerActivity.f1185g0;
                    baseViewerActivity.d0();
                }
            }
        });
    }

    public final void i0() {
        if (this.O == ViewFileType.EXCEL) {
            LoadingDialog loadingDialog = new LoadingDialog();
            this.C = loadingDialog;
            e eVar = new e((WPSViewerActivity) this);
            fd.b.t("CGk+dAFuKHI=", "hVjbJ8Vo");
            loadingDialog.f1226o0 = eVar;
            LoadingDialog loadingDialog2 = this.C;
            if (loadingDialog2 != null) {
                lh.l<Integer, eh.d> lVar = new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$showLoadingDialog$2
                    {
                        super(1);
                    }

                    @Override // lh.l
                    public /* bridge */ /* synthetic */ eh.d invoke(Integer num) {
                        invoke(num.intValue());
                        return eh.d.f10775a;
                    }

                    public final void invoke(int i10) {
                        if (i10 == 100) {
                            this.this$0.f0();
                        }
                    }
                };
                fd.b.t("TnMLdEg/Pg==", "wTRy5oXq");
                loadingDialog2.f1227p0 = lVar;
            }
            LoadingDialog loadingDialog3 = this.C;
            if (loadingDialog3 != null) {
                androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
                f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "aXJ52Ggq"));
                loadingDialog3.y0(supportFragmentManager);
                return;
            }
            return;
        }
        FakeLoadingProgressBar fakeLoadingProgressBar = this.f1205v;
        if (fakeLoadingProgressBar != null) {
            fakeLoadingProgressBar.b(0);
        }
        FakeLoadingProgressBar fakeLoadingProgressBar2 = this.f1205v;
        if (fakeLoadingProgressBar2 != null) {
            fakeLoadingProgressBar2.setPlanTime(this.t);
        }
        ConstraintLayout constraintLayout = this.f1204u;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        BaseViewerActivity$showLoadingDialog$3 baseViewerActivity$showLoadingDialog$3 = new BaseViewerActivity$showLoadingDialog$3(this, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(emptyCoroutineContext, emptyCoroutineContext, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, baseViewerActivity$showLoadingDialog$3) : new z0(coroutineContextA, true);
        coroutineStart.invoke(baseViewerActivity$showLoadingDialog$3, s0Var, s0Var);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.u.a
    public final void j(f8.b bVar, final e0.d dVar, String str) {
        fd.b.t("FmkPbApn", "H1aLxT57");
        fd.b.t("BGUvYVVlAWlcZQdvN2Vs", "U7vA8GyZ");
        f.f(str, fd.b.t("CmU6TgVtZQ==", "iBbICJye"));
        this.D = bVar;
        fd.b.f11340n = true;
        ProcessFileUtil.e(this, dVar, str, new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$onFileRename$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z10) {
                if (z10) {
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("CW8/ZTtwP2VGaSh3", "MM13XeDW"), fd.b.t("BGkLdwhvKGUPch1uMm0NX1dvXGVf", "Cu0m1yPT").concat(this.this$0.W()));
                    AppCompatTextView appCompatTextView = this.this$0.f1195k;
                    if (appCompatTextView != null) {
                        appCompatTextView.setText(dVar.f10475f);
                    }
                    this.this$0.B = Uri.parse(dVar.f10476g);
                    BaseViewerActivity baseViewerActivity = this.this$0;
                    String str2 = dVar.f10476g;
                    baseViewerActivity.getClass();
                    f.f(str2, fd.b.t("eHMPdEU/Pg==", "YsDjhD9V"));
                    baseViewerActivity.F = str2;
                    BaseViewerActivity baseViewerActivity2 = this.this$0;
                    String str3 = dVar.f10475f;
                    baseViewerActivity2.getClass();
                    f.f(str3, fd.b.t("WHModEk/Pg==", "DsDwmoii"));
                    baseViewerActivity2.E = str3;
                    this.this$0.getIntent().putExtra(fd.b.t("F3MxbANw", "Z1SQvSgF"), dVar.f10476g);
                }
                if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
                    n.l.f(z10, this.this$0);
                }
                fd.b.f11340n = false;
            }
        });
    }

    public final void j0(int i10, String str) {
        U();
        Handler handler = this.A;
        h hVar = this.f1190e0;
        handler.removeCallbacks(hVar);
        AppCompatImageView appCompatImageView = this.f1202r;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        AppCompatImageView appCompatImageView2 = this.f1202r;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(i10);
        }
        AppCompatTextView appCompatTextView = this.f1203s;
        if (appCompatTextView != null) {
            appCompatTextView.setText(str);
        }
        View view = this.f1201q;
        if (view != null) {
            view.setVisibility(0);
        }
        handler.postDelayed(hVar, 1500L);
    }

    @SuppressLint({"SetTextI18n"})
    public final void k0(float f10) {
        Handler handler = this.A;
        defpackage.b bVar = this.f1189d0;
        handler.removeCallbacks(bVar);
        float f11 = f10 * 100;
        if (Float.isNaN(f11)) {
            return;
        }
        if (Float.isNaN(f11)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        int iRound = (Math.round(f11) / 10) * 10;
        AppCompatTextView appCompatTextView = this.f1198n;
        if (appCompatTextView != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iRound);
            sb2.append('%');
            appCompatTextView.setText(sb2.toString());
        }
        AppCompatTextView appCompatTextView2 = this.f1198n;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility(0);
        }
        handler.postDelayed(bVar, 1000L);
    }

    public final void l0() {
        ViewType viewType;
        String string;
        int i10;
        ViewType viewTypeB0 = b0();
        int[] iArr = a.f1209a;
        int i11 = iArr[viewTypeB0.ordinal()];
        if (i11 == 1) {
            viewType = ViewType.PAGE_BY_PAGE;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            viewType = ViewType.CONTINUOUS;
        }
        int i12 = a.f1210b[this.O.ordinal()];
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        if (i12 == 1) {
            alldocumentreader.office.viewer.filereader.data.b bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            f.f(viewType, fd.b.t("BGkLdzF5KmU=", "F0LKxaE1"));
            bVarA.f385g = Integer.valueOf(viewType.getValue());
            aVar.a(bVarA.f380a).f(viewType.getValue(), alldocumentreader.office.viewer.filereader.data.b.G, false);
        } else if (i12 == 2) {
            alldocumentreader.office.viewer.filereader.data.b.x.a(this).o(viewType);
        } else if (i12 != 3) {
            alldocumentreader.office.viewer.filereader.data.b bVarA2 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            f.f(viewType, fd.b.t("EmkodzB5PWU=", "RbLfpXBp"));
            bVarA2.f387i = Integer.valueOf(viewType.getValue());
            aVar.a(bVarA2.f380a).f(viewType.getValue(), alldocumentreader.office.viewer.filereader.data.b.I, false);
        } else {
            alldocumentreader.office.viewer.filereader.data.b bVarA3 = alldocumentreader.office.viewer.filereader.data.b.x.a(this);
            f.f(viewType, fd.b.t("BGkLdzF5KmU=", "KmgWSZfq"));
            bVarA3.f388j = Integer.valueOf(viewType.getValue());
            aVar.a(bVarA3.f380a).f(viewType.getValue(), alldocumentreader.office.viewer.filereader.data.b.J, false);
        }
        r0(viewType);
        U();
        int i13 = iArr[b0().ordinal()];
        if (i13 == 1) {
            string = getString(R.string.view_setting_continuous_pages);
            f.e(string, fd.b.t("UGU3UxtyA25XKBguIHRDaTRnWXYZZUFfNWUfdC9uH19Uby10Bm4fb0VzFXAyZ1RzKQ==", "Ev7CojAD"));
            i10 = R.drawable.ic_vertical_page;
        } else {
            if (i13 != 2) {
                return;
            }
            string = getString(R.string.view_setting_s_by_page);
            f.e(string, fd.b.t("D2VFUwByUG5XKBguIHRDaTRnWXYZZUFfNWUfdC9uH18bX1N5K3BYZ1Up", "C9h1t94P"));
            i10 = R.drawable.ic_landscape_page;
        }
        j0(i10, string);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void m(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        f.f(iVar, fd.b.t("XGkIbBtn", "UB8itEHL"));
        f.f(list, fd.b.t("FmUCZRFlHGk8ZTVvN2UETFpzdA==", "yvGc67aL"));
        fd.b.L(this, null, new BaseViewerActivity$onFileRecycleConfirm$1(this, list, iVar, null), 3);
    }

    public final void m0() {
        if (this.f1208z && this.f1207y) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            this.f1187a0 = jCurrentTimeMillis;
            a0.a.v(fd.b.t("BmkDZUVzLmEidA==", "L7v1RSbB"));
        }
    }

    @Override // u.a
    public final void n(boolean z10) {
        v6.a aVar;
        String strT;
        String str;
        String str2;
        this.f1192h = z10;
        if (a0() > 1) {
            if (this.J == null) {
                int i10 = s.b.f15902v0;
                Y();
                this.J = s.b.a.a(a0(), new c());
            }
            s.b bVar = this.J;
            if (bVar != null) {
                bVar.q0 = a0();
            }
            s.b bVar2 = this.J;
            if (bVar2 != null) {
                bVar2.z0(this.x);
            }
            s.b bVar3 = this.J;
            if (bVar3 != null) {
                androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
                f.e(supportFragmentManager, fd.b.t("QnU2cAtyGkZCYS1tNm5FTTtuFmcVcg==", "ZR1Fdnm7"));
                bVar3.y0(supportFragmentManager);
            }
            if (this.f1192h) {
                aVar = v6.a.f17007a;
                strT = fd.b.t("FHIodg1ldw==", "Ffgzheud");
                str = "Omlcdx5wC2dVXzloPHdubzRlXw==";
                str2 = "iIL9Ajrt";
            } else {
                aVar = v6.a.f17007a;
                strT = fd.b.t("FHIodg1ldw==", "is8Puzxn");
                str = "PWkxdylwCmdVXzloPHdudC1vXw==";
                str2 = "H1KTvkzX";
            }
            i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2).concat(W()));
        }
    }

    public abstract void n0(int i10);

    public boolean o0(boolean z10) {
        String str;
        String str2;
        r6.c.a aVar = r6.c.f15755h;
        if (!aVar.a().i(this)) {
            return false;
        }
        String strT = fd.b.t("OGRz", "4HYv6KsM");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("E2QxZhBsNl8jaBd3Xw==", "AUkSi8mH"));
        if (z10) {
            str = "A3UHdA==";
            str2 = "mQ6ydmS3";
        } else {
            alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
            if (alldocumentreader.office.viewer.filereader.data.a.d) {
                str = "SnBeYSpo";
                str2 = "ku92Yy1L";
            } else {
                str = "G2kndw==";
                str2 = "PMmB3z9F";
            }
        }
        sb2.append(fd.b.t(str, str2));
        String string = sb2.toString();
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
        aVar.a().j(this);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.L) {
            g0(false);
            return;
        }
        if (!f.a(this.P, fd.b.t("AnIibTttLGlu", "ltdDjyde"))) {
            o0(true);
        }
        d0();
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2, b0.g, androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        f.f(configuration, fd.b.t("CmU6QwtuK2ln", "pDluJ4Bv"));
        super.onConfigurationChanged(configuration);
        a0.b.v(this);
        l lVar = this.G;
        if (lVar != null) {
            if (!lVar.isShowing()) {
                this.G = null;
                return;
            }
            l lVar2 = this.G;
            if (lVar2 != null) {
                lVar2.j();
            }
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onDestroy() {
        int i10;
        super.onDestroy();
        Handler handler = this.A;
        handler.removeCallbacks(this.f1189d0);
        handler.removeCallbacks(this.f1191f0);
        handler.removeCallbacks(this.f1190e0);
        String strT = fd.b.t("AnILdgxldw==", "I05OQUKT");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("Emkodzt0JG1VXw==", "rtrABf3s"));
        sb2.append(W());
        sb2.append('_');
        long j10 = this.f1188b0 / ((long) 1000);
        if (j10 < 30) {
            i10 = 0;
        } else if (j10 <= 60) {
            i10 = 1;
        } else {
            long j11 = 60;
            long j12 = j10 % j11;
            long j13 = j10 / j11;
            if (j12 != 0) {
                j13++;
            }
            i10 = (int) j13;
        }
        sb2.append(i10);
        String string = sb2.toString();
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onPause() {
        super.onPause();
        alldocumentreader.office.viewer.filereader.viewer.d dVar = this.Z;
        if (dVar != null) {
            dVar.disable();
        }
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onResume() {
        super.onResume();
        try {
            alldocumentreader.office.viewer.filereader.viewer.d dVar = this.Z;
            if (dVar != null) {
                dVar.enable();
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("BXAdXxVyP3Y5ZXc=", "6W6P4ro5"), th2);
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStart() {
        super.onStart();
        m0();
        String strT = fd.b.t("CHIQdhhldw==", "gtxuqFBr");
        String strConcat = fd.b.t("BGkLdzpzMm8nXw==", "0EiDD8uF").concat(W());
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.f1208z && this.f1207y) {
            long j10 = this.f1188b0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = 1 + j11;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            this.f1188b0 = (jCurrentTimeMillis - this.f1187a0) + j10;
            a0.a.v(fd.b.t("EGkgZURwLHVDZWEgIG8+YQogJWgtdydpI2VrPSA=", "6PgoNKWF") + this.f1188b0);
        }
    }

    public abstract void p0();

    public final void q0() {
        AppCompatImageView appCompatImageView;
        int i10;
        if (Z()) {
            View view = this.f1193i;
            if (view != null) {
                view.postDelayed(new alldocumentreader.office.viewer.filereader.viewer.a(this, 1), 50L);
            }
            appCompatImageView = this.f1196l;
            if (appCompatImageView == null) {
                return;
            } else {
                i10 = R.drawable.ic_invert_color_off;
            }
        } else {
            View view2 = this.f1193i;
            if (view2 != null) {
                view2.postDelayed(new a.d(this, 4), 50L);
            }
            appCompatImageView = this.f1196l;
            if (appCompatImageView == null) {
                return;
            } else {
                i10 = R.drawable.ic_invert_color_on;
            }
        }
        appCompatImageView.setImageResource(i10);
    }

    public abstract void r0(ViewType viewType);

    @Override // u.b
    public final void s() {
        Handler handler = this.A;
        alldocumentreader.office.viewer.filereader.viewer.a aVar = this.f1191f0;
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, 300L);
    }

    public final void setToolbar(View view) {
        this.f1194j = view;
    }

    public final void showKeyboard(View view) {
        f.f(view, fd.b.t("Km8gdStWLGV3", "NfLCXEA7"));
        Object systemService = getSystemService(fd.b.t("G24edRFfN2UkaBdk", "S9sibxP9"));
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }
}
