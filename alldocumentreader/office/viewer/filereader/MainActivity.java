package alldocumentreader.office.viewer.filereader;

import a.g;
import a.h;
import a.i;
import a.k;
import a.l;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.main.HomeFragment;
import alldocumentreader.office.viewer.filereader.main.RecentFragment;
import alldocumentreader.office.viewer.filereader.main.n;
import alldocumentreader.office.viewer.filereader.pages.dialog.w;
import alldocumentreader.office.viewer.filereader.permission.ReadPermissionChecker$startPermissionChecker$1;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import alldocumentreader.office.viewer.filereader.utils.o;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import h.m;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Timer;
import kotlin.random.XorWowRandom;
import kotlin.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends BaseSdPermissionActivity2 {
    public static final a L;
    public static final String M = fd.b.t("D18+dA==", "duKxvdBJ");
    public boolean A;
    public boolean B;
    public boolean C;
    public long D;
    public boolean E;
    public boolean F;
    public String G;
    public boolean H;
    public alldocumentreader.office.viewer.filereader.main.home.d I;
    public final Handler J;
    public l K;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HomeFragment f300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecentFragment f301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LottieAnimationView f306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatTextView f307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LottieAnimationView f308p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AppCompatTextView f309q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LottieAnimationView f310r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AppCompatTextView f311s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f312u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public BottomTabType f313v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.permission.a f314w;
    public alldocumentreader.office.viewer.filereader.permission.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.permission.c f315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f316z;

    public enum BottomTabType {
        TAB_HOME,
        TAB_RECENT,
        TAB_SETTINGS
    }

    public static final class a {
        public static void a(Activity activity) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("EW8AdAB4dA==", "tofathSf"));
            activity.startActivity(new Intent(activity, (Class<?>) MainActivity.class));
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f318a;

        static {
            int[] iArr = new int[BottomTabType.values().length];
            iArr[BottomTabType.TAB_HOME.ordinal()] = 1;
            iArr[BottomTabType.TAB_RECENT.ordinal()] = 2;
            iArr[BottomTabType.TAB_SETTINGS.ordinal()] = 3;
            f318a = iArr;
        }
    }

    public static final class c implements m.b {

        public static final class a implements h.f.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MainActivity f320a;

            public a(MainActivity mainActivity) {
                this.f320a = mainActivity;
            }

            @Override // h.f.b
            public final void a() {
                this.f320a.onBackPressed();
            }
        }

        public c() {
        }

        @Override // h.m.b
        public final void a(int i10) {
            String str;
            String str2;
            String strT = fd.b.t("AmVYdE1yZQ==", "grd98TXk");
            String strT2 = fd.b.t("FGUPdBByP18kaBluOHM3c1tvRV8=", "SmlJgVt7");
            if (i10 == 1) {
                str = "A3UHdA==";
                str2 = "fkVdhAac";
            } else {
                str = "C2V0";
                str2 = "TzxJyR7h";
            }
            String strConcat = strT2.concat(fd.b.t(str, str2));
            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
            kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
            int i11 = h.f.f11673l;
            MainActivity mainActivity = MainActivity.this;
            h.f.a.a(mainActivity, new a(mainActivity)).show();
        }

        @Override // h.m.b
        public final void b() {
            MainActivity.this.onBackPressed();
        }
    }

    public static final class d implements h.f.b {
        public d() {
        }

        @Override // h.f.b
        public final void a() {
            Integer num = a0.a.f63l0;
            if (num != null && num.intValue() == 1) {
                MainActivity.this.onBackPressed();
            }
        }
    }

    public static final class e implements d8.a {
        public e() {
        }

        @Override // d8.a
        public final void a() {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            com.drojian.pdfscanner.baselib.utils.c.d(MainActivity.this, 1345, false);
        }

        @Override // d8.a
        public final void q() {
            MainActivity.this.finish();
        }
    }

    public static final class f implements d8.a {
        public f() {
        }

        @Override // d8.a
        public final void a() {
            a0.a.f71p0 = true;
            MainActivity mainActivity = MainActivity.this;
            fd.b.U(mainActivity);
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            com.drojian.pdfscanner.baselib.utils.c.e(mainActivity);
        }

        @Override // d8.a
        public final void q() {
            MainActivity.this.finish();
        }
    }

    static {
        fd.b.t("XXMIbwJ1", "f38WdVNq");
        L = new a();
    }

    public MainActivity() {
        new LinkedHashMap();
        this.t = Color.parseColor(fd.b.t("F0Z7NHIzMQ==", "od4OJ62q"));
        this.f312u = Color.parseColor(fd.b.t("dzhAOQI5Qw==", "sqTy2b3L"));
        this.f313v = BottomTabType.TAB_HOME;
        this.C = true;
        this.J = new Handler(Looper.getMainLooper());
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_main;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0105  */
    @Override // f8.a
    public final void J() {
        boolean zB;
        String str;
        String str2;
        long longVersionCode;
        MainActivity mainActivity;
        long j10;
        alldocumentreader.office.viewer.filereader.data.b bVarA;
        String strT;
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar.a(this);
        Integer num = bVarA2.f395q;
        int i10 = 1;
        bVarA2.f395q = Integer.valueOf((num != null ? num.intValue() : 0) + 1);
        com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        com.drojian.pdfscanner.baselib.utils.d dVarA = aVar2.a(bVarA2.f380a);
        Integer num2 = bVarA2.f395q;
        dVarA.f(num2 != null ? num2.intValue() : 0, alldocumentreader.office.viewer.filereader.data.b.R, false);
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        this.f316z = zB;
        getIntent();
        Y();
        String strT2 = fd.b.t("EW8cZQ==", "0O5LsiVv");
        String strT3 = fd.b.t("Lmk0ZSthA3BvbzplPV8=", "w4HXtsTb");
        if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
            str = "HGV3";
            str2 = "kYxkCSmR";
        } else {
            str = "HWxk";
            str2 = "7wGVJSpL";
        }
        String strConcat = strT3.concat(fd.b.t(str, str2));
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT2, strConcat);
        long jB = aVar.a(this).b();
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            longVersionCode = i11 >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Throwable th2) {
            th2.printStackTrace();
            longVersionCode = 0;
        }
        if (jB == longVersionCode) {
            fd.b.t("EW8AdAB4dA==", "wfJ9HKna");
            try {
                String strD = aVar2.a(aVar.a(this).f380a).d(alldocumentreader.office.viewer.filereader.data.b.P, "");
                if (!(strD.length() == 0)) {
                    if (kotlin.jvm.internal.f.a(strD, fd.b.t("STE=", "AbLGzhVm"))) {
                        mainActivity = this;
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j11 = rb.a.f15849z;
                        if (jCurrentTimeMillis <= j11) {
                            jCurrentTimeMillis = j11 + 1;
                        }
                        rb.a.f15849z = jCurrentTimeMillis;
                        aVar.a(this).k(strD + ',' + jCurrentTimeMillis);
                        List listM0 = j.m0(strD, new String[]{fd.b.t("LA==", "x66TGU8R")});
                        ArrayList arrayList = new ArrayList(listM0.size() + 1);
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
                        }
                        arrayList.add(Long.valueOf(jCurrentTimeMillis));
                        if (arrayList.size() > 1) {
                            long jLongValue = ((Number) fh.f.a0(arrayList)).longValue() + 86400000;
                            int size = arrayList.size();
                            int i12 = 1;
                            while (i12 < size) {
                                Object obj = arrayList.get(i12);
                                kotlin.jvm.internal.f.e(obj, fd.b.t("BmkDZSlpKXQLaV0=", "Cgthavdz"));
                                if (((Number) obj).longValue() >= jLongValue) {
                                    if (i12 != arrayList.size() - i10) {
                                        break;
                                    }
                                    String strT4 = fd.b.t("B28/ZQ==", "onvCjmFt");
                                    String str3 = fd.b.t("BXA9XwtwKG5vbih3Xw==", "cPTe6sRc") + i12;
                                    fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                                    kotlin.jvm.internal.f.f(str3, fd.b.t("G3QLbSxk", "LJW00fLs"));
                                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT4, str3);
                                }
                                i12++;
                                i10 = 1;
                            }
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(((Number) fh.f.a0(arrayList)).longValue());
                            calendar.set(11, 0);
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.add(6, 1);
                            long timeInMillis = calendar.getTimeInMillis();
                            calendar.add(6, 6);
                            long timeInMillis2 = calendar.getTimeInMillis();
                            calendar.add(6, 7);
                            long timeInMillis3 = calendar.getTimeInMillis();
                            int size2 = arrayList.size();
                            int i13 = 1;
                            while (true) {
                                if (i13 >= size2) {
                                    j10 = timeInMillis3;
                                    break;
                                }
                                int i14 = size2;
                                try {
                                    Object obj2 = arrayList.get(i13);
                                    j10 = timeInMillis3;
                                    kotlin.jvm.internal.f.e(obj2, fd.b.t("EGkgZShpPnRraV0=", "ir2sokFw"));
                                    if (((Number) obj2).longValue() >= timeInMillis) {
                                        if (i13 != arrayList.size() - 1) {
                                            break;
                                        }
                                        String strT5 = fd.b.t("IG9DZQ==", "pnC1QxXq");
                                        String str4 = fd.b.t("E3AeXwpwP24PMV8=", "sS5wGUwi") + i13;
                                        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                                        kotlin.jvm.internal.f.f(str4, fd.b.t("G3QLbSxk", "LJW00fLs"));
                                        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT5, str4);
                                        break;
                                    }
                                    i13++;
                                    size2 = i14;
                                    timeInMillis3 = j10;
                                } catch (Throwable th3) {
                                    th = th3;
                                    mainActivity = this;
                                    fd.b.P(fd.b.t("FGQ/YQV0", "LLnfbxRi"), th);
                                }
                            }
                            int size3 = arrayList.size();
                            for (int i15 = 1; i15 < size3; i15++) {
                                Object obj3 = arrayList.get(i15);
                                kotlin.jvm.internal.f.e(obj3, fd.b.t("BmkDZSlpKXQLaV0=", "gcDSxcfk"));
                                if (((Number) obj3).longValue() >= timeInMillis2) {
                                    if (i15 != arrayList.size() - 1) {
                                        break;
                                    }
                                    String strT6 = fd.b.t("EW8cZQ==", "pT0g22s7");
                                    String str5 = fd.b.t("InABXx9wNG5vN18=", "frCqpQEg") + i15;
                                    fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                                    kotlin.jvm.internal.f.f(str5, fd.b.t("G3QLbSxk", "LJW00fLs"));
                                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT6, str5);
                                    break;
                                }
                            }
                            int size4 = arrayList.size();
                            int i16 = 1;
                            while (true) {
                                if (i16 >= size4) {
                                    mainActivity = this;
                                    break;
                                }
                                Object obj4 = arrayList.get(i16);
                                kotlin.jvm.internal.f.e(obj4, fd.b.t("BmkDZSlpKXQLaV0=", "pSg0yx6h"));
                                if (((Number) obj4).longValue() >= j10) {
                                    if (i16 == arrayList.size() - 1) {
                                        String strT7 = fd.b.t("EW8cZQ==", "RuCygBdS");
                                        String str6 = fd.b.t("BXA9XwtwKG5vMXlf", "6INO8UDo") + i16;
                                        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                                        kotlin.jvm.internal.f.f(str6, fd.b.t("G3QLbSxk", "LJW00fLs"));
                                        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT7, str6);
                                    }
                                    mainActivity = this;
                                    try {
                                        bVarA = alldocumentreader.office.viewer.filereader.data.b.x.a(mainActivity);
                                        strT = fd.b.t("XzE=", "Nx62KMSn");
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fd.b.P(fd.b.t("FGQ/YQV0", "LLnfbxRi"), th);
                                    }
                                } else {
                                    i16++;
                                }
                            }
                        } else {
                            mainActivity = this;
                        }
                    }
                    alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(mainActivity);
                }
                bVarA = aVar.a(this);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j12 = rb.a.f15849z;
                if (jCurrentTimeMillis2 <= j12) {
                    jCurrentTimeMillis2 = j12 + 1;
                }
                rb.a.f15849z = jCurrentTimeMillis2;
                strT = String.valueOf(jCurrentTimeMillis2);
                mainActivity = this;
                bVarA.k(strT);
                break;
            } catch (Throwable th5) {
                th = th5;
                mainActivity = this;
            }
            alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(mainActivity);
        }
    }

    @Override // f8.a
    public final void K() {
        char c4;
        char c10;
        this.f303k = findViewById(R.id.ll_tab_home);
        this.f304l = findViewById(R.id.ll_tab_recent);
        this.f305m = findViewById(R.id.ll_tab_settings);
        this.f306n = (LottieAnimationView) findViewById(R.id.iv_tab_home);
        this.f307o = (AppCompatTextView) findViewById(R.id.tv_tab_home);
        this.f308p = (LottieAnimationView) findViewById(R.id.iv_tab_recent);
        this.f309q = (AppCompatTextView) findViewById(R.id.tv_tab_recent);
        this.f310r = (LottieAnimationView) findViewById(R.id.iv_tab_settings);
        this.f311s = (AppCompatTextView) findViewById(R.id.tv_tab_settings);
        View view = this.f303k;
        int i10 = 0;
        if (view != null) {
            view.setOnClickListener(new a.e(this, i10));
        }
        View view2 = this.f304l;
        if (view2 != null) {
            view2.setOnClickListener(new a.f(this, i10));
        }
        View view3 = this.f305m;
        if (view3 != null) {
            view3.setOnClickListener(new g(this, i10));
        }
        View view4 = this.f303k;
        if (view4 != null) {
            view4.post(new h(this, i10));
        }
        a.m.z0(false, this);
        c0();
        try {
            String strSubstring = mf.a.b(this).substring(780, 811);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "595aa67a5743cc7cf3a87fc24864b52".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j10 = 2;
            if (System.currentTimeMillis() % j10 == 0) {
                int iNextInt = mf.a.f14562a.nextInt(0, bytes.length / 2);
                int i11 = 0;
                while (true) {
                    if (i11 > iNextInt) {
                        c10 = 0;
                        break;
                    } else {
                        if (bytes[i11] != bytes2[i11]) {
                            c10 = 16;
                            break;
                        }
                        i11++;
                    }
                }
                if ((c10 ^ 0) != 0) {
                    mf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                mf.a.a();
                throw null;
            }
            XorWowRandom xorWowRandom = hg.a.f12243a;
            try {
                String strSubstring2 = hg.a.b(this).substring(532, 563);
                kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring2.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "060355040a130b476f6f676c6520496".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j10 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    hg.a.a();
                    throw null;
                }
                int i12 = 0;
                int iNextInt2 = hg.a.f12243a.nextInt(0, bytes3.length / 2);
                while (true) {
                    if (i12 > iNextInt2) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes3[i12] != bytes4[i12]) {
                            c4 = 16;
                            break;
                        }
                        i12++;
                    }
                }
                if ((c4 ^ 0) == 0) {
                    return;
                }
                hg.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                hg.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            mf.a.a();
            throw null;
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void M() {
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("WG5ScjtvECABMGpwNnJcaSlzHm8eX0Vk", "Eq96Rtto"), fd.b.t("FGU/bQ1zPmlfbhJnJmEkdDljOmkhaw==", "uwFs838Y"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void O() {
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "01oOLjuU"), fd.b.t("FGU/bQ1zPmlfbhJzMF8ubwhl", "eMtLriTI"));
        RecentFragment recentFragment = this.f301i;
        if (recentFragment != null) {
            androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("RXUIcFhyIkZCYS1tNm5FTTtuFmcVcg==", "2e6x7V7s"));
            fd.b.t("AnIsZwllI3R9YSNhM2Vy", "vGEnZupF");
            androidx.lifecycle.f fVar = recentFragment.f435l0;
            w wVar = fVar instanceof w ? (w) fVar : null;
            if (wVar != null) {
                wVar.d(supportFragmentManager);
                f8.b bVar = recentFragment.f435l0;
                if (bVar != 0) {
                    long j10 = 0;
                    if ((bVar instanceof w) && ((w) bVar).h() > 0) {
                        j10 = 1000;
                    }
                    ((Handler) recentFragment.f436m0.getValue()).postDelayed(new alldocumentreader.office.viewer.filereader.main.g(bVar, 0), j10);
                }
            }
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void R() {
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("GG4VcltvKiABMGpwNnJcaSlzHm8eX0Vk", "xqyq2Nde"), fd.b.t("AmUcbQxzKWk/bidzN18baFx3", "eQ85srcU"));
    }

    public final void S() {
        alldocumentreader.office.viewer.filereader.main.home.d dVar = this.I;
        if (dVar != null) {
            FakeLoadingProgressBar fakeLoadingProgressBar = dVar.f473l0;
            int i10 = 0;
            if ((fakeLoadingProgressBar != null ? fakeLoadingProgressBar.getCurrentProgress() : 0) >= 50) {
                dVar.z0();
                this.I = null;
                a.m.f23f = false;
            } else {
                FakeLoadingProgressBar fakeLoadingProgressBar2 = dVar.f473l0;
                if (fakeLoadingProgressBar2 != null) {
                    fakeLoadingProgressBar2.b(50);
                }
                this.J.postDelayed(new a.b(i10, dVar, this), 600L);
            }
        }
    }

    public final void T() {
        alldocumentreader.office.viewer.filereader.permission.a aVar = this.f314w;
        if (aVar != null && aVar.isShowing()) {
            alldocumentreader.office.viewer.filereader.permission.a aVar2 = this.f314w;
            kotlin.jvm.internal.f.c(aVar2);
            aVar2.dismiss();
        }
        alldocumentreader.office.viewer.filereader.permission.b bVar = this.x;
        if (bVar != null && bVar.isShowing()) {
            alldocumentreader.office.viewer.filereader.permission.b bVar2 = this.x;
            kotlin.jvm.internal.f.c(bVar2);
            bVar2.dismiss();
        }
        alldocumentreader.office.viewer.filereader.permission.c cVar = this.f315y;
        if (cVar != null && cVar.isShowing()) {
            alldocumentreader.office.viewer.filereader.permission.c cVar2 = this.f315y;
            kotlin.jvm.internal.f.c(cVar2);
            cVar2.dismiss();
        }
    }

    public final void U() {
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        if (com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVar.a(this).f380a).a(alldocumentreader.office.viewer.filereader.data.b.U, false)) {
            return;
        }
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("B28/ZQ==", "fg83AcuA"), i.j("AmUcbQxzKWk/bidzO28fX1VpQHN0", "BAzH0RUF", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
        aVar.a(this).l();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    public final void V() {
        String str;
        String str2;
        String str3;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        boolean z13;
        int i11;
        boolean z14;
        if (a.m.f23f) {
            this.B = true;
            return;
        }
        boolean z15 = false;
        if (!this.A) {
            fd.b.t("BWM5aRJpOXk=", "rzzyIWZw");
            if (a0.b.N) {
                sg.g gVarA = sg.g.a();
                gVarA.getClass();
                Context applicationContext = getApplicationContext();
                try {
                    if (gVarA.f16092b != null) {
                        sg.a aVar = gVarA.f16093c;
                        if (aVar != null) {
                            aVar.a();
                        }
                        gVarA.f16092b.show(this, new sg.f(gVarA, applicationContext));
                    } else {
                        sg.a aVar2 = gVarA.f16093c;
                        if (aVar2 != null) {
                            aVar2.c();
                        }
                    }
                } catch (Throwable th2) {
                    fd.b.C().getClass();
                    fd.b.Q(th2);
                    sg.a aVar3 = gVarA.f16093c;
                    if (aVar3 != null) {
                        th2.getMessage();
                        aVar3.c();
                    }
                }
                z14 = true;
            } else {
                z14 = false;
            }
            this.A = z14;
        }
        if (!this.A) {
            l.c cVarA = l.c.f13678s.a(this);
            fd.b.t("VmMzaSZpJXk=", "PX7GPQmy");
            if (cVarA.m(2)) {
                i10 = 2;
            } else if (cVarA.m(128)) {
                i10 = 128;
            } else {
                i10 = cVarA.m(64) ? 64 : -1;
            }
            if (i10 != -1) {
                if (i10 == 2) {
                    i11 = 1;
                } else if (i10 != 64) {
                    i11 = i10 != 128 ? 0 : 2;
                } else {
                    i11 = 3;
                }
                int i12 = l.b.f13673o;
                l.b.a.a(this, i11, new l.d(cVarA)).show();
                alldocumentreader.office.viewer.filereader.utils.debug.j.a aVar4 = alldocumentreader.office.viewer.filereader.utils.debug.j.f998e;
                Context context = cVarA.f13684a;
                aVar4.a(context);
                int iJ = cVarA.j() + 1;
                cVarA.f13686c = Integer.valueOf(iJ);
                com.drojian.pdfscanner.baselib.utils.d.a aVar5 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
                aVar5.a(context).f(iJ, l.c.f13680v, false);
                int iG = i10 | cVarA.g();
                cVarA.f13692j = Integer.valueOf(iG);
                aVar5.a(context).f(iG, l.c.x, false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = rb.a.f15849z;
                if (jCurrentTimeMillis <= j10) {
                    jCurrentTimeMillis = 1 + j10;
                }
                rb.a.f15849z = jCurrentTimeMillis;
                cVarA.f13685b = Long.valueOf(jCurrentTimeMillis);
                com.drojian.pdfscanner.baselib.utils.d.g(aVar5.a(context), l.c.f13679u, jCurrentTimeMillis);
                z13 = true;
            } else {
                z13 = false;
            }
            this.A = z13;
        }
        String str4 = "LJW00fLs";
        String str5 = "VNAPRLEl";
        String str6 = "B28jdAFuOVRJcGU=";
        if (a.m.f23f) {
            str = "G3QLbSxk";
            str6 = "B28jdAFuOVRJcGU=";
            str5 = "VNAPRLEl";
            str4 = "LJW00fLs";
        } else {
            a.m.f23f = false;
            if (this.A) {
                str = "G3QLbSxk";
                str6 = "B28jdAFuOVRJcGU=";
                str5 = "VNAPRLEl";
                str4 = "LJW00fLs";
            } else {
                l.c cVarA2 = l.c.f13678s.a(this);
                fd.b.t("A2M8aTBpGnk=", "XdbHFnXl");
                if (cVarA2.n(1)) {
                    cVarA2.f13698p = 3;
                    str = "G3QLbSxk";
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", "B28jdAFuOVRJcGU=", "VNAPRLEl", str, "LJW00fLs"), fd.b.t("AGEaZTpzMm8nXwxoIWVl", "R0y35iwy"));
                    cVarA2.v(this, 3);
                    cVarA2.w(1);
                    z15 = true;
                } else {
                    str = "G3QLbSxk";
                }
                this.A = z15;
            }
        }
        if (!this.A) {
            l.c cVarA3 = l.c.f13678s.a(this);
            fd.b.t("E2MaaRNpLnk=", "h5sNALwZ");
            if (cVarA3.n(2)) {
                cVarA3.f13698p = 1;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i(str, "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", str6, str5, str, str4), fd.b.t("PmEiZRVzX29HXyVuZQ==", "kqLVJ7hh"));
                cVarA3.v(this, 3);
                cVarA3.w(2);
                z12 = true;
            } else {
                z12 = false;
            }
            this.A = z12;
        }
        if (!this.A) {
            l.c cVarA4 = l.c.f13678s.a(this);
            fd.b.t("E2MaaRNpLnk=", "mPySeKb2");
            if (cVarA4.n(4)) {
                cVarA4.f13698p = 2;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i(str, "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", str6, str5, str, str4), fd.b.t("AGEaZTpzMm8nXwx3bw==", "4IbAS0Jv"));
                cVarA4.v(this, 3);
                cVarA4.w(4);
                z11 = true;
            } else {
                z11 = false;
            }
            this.A = z11;
        }
        if (!this.A) {
            l.c cVarA5 = l.c.f13678s.a(this);
            fd.b.t("BWM5aRJpOXk=", "NeWpBxAC");
            if (cVarA5.n(8)) {
                cVarA5.f13698p = 4;
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i(str, "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", str6, str5, str, str4), fd.b.t("HGERZWxzJm9HXyxvJnI=", "2Bne3NHr"));
                cVarA5.v(this, 3);
                cVarA5.w(8);
                z10 = true;
            } else {
                z10 = false;
            }
            this.A = z10;
        }
        if (!this.A && a0.a.f57i0) {
            int i13 = l.e.f13705k;
            fd.b.t("G2MEaRNpAXk=", "bwzpeu7I");
            l.e eVar = new l.e(this);
            eVar.k();
            eVar.show();
        }
        if (!this.A && a0.a.f59j0) {
            if (a0.a.f63l0 != null) {
                String strT = fd.b.t("AmUsdBFyZQ==", "GjsTUofV");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fd.b.t("IGVXdB1yPV9EaCtuOHNuczJvAF8=", "LRF6hXy9"));
                Integer num = a0.a.f63l0;
                if (num != null && num.intValue() == 1) {
                    str2 = "FXUkdA==";
                    str3 = "iQv2yF8g";
                } else {
                    str2 = "AWV0";
                    str3 = "o2aCsOol";
                }
                sb2.append(fd.b.t(str2, str3));
                String string = sb2.toString();
                fd.b.t(str6, str5);
                kotlin.jvm.internal.f.f(string, fd.b.t(str, str4));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
            }
            int i14 = h.f.f11673l;
            h.f.a.a(this, new d()).show();
        }
        a0.a.f57i0 = false;
        a0.a.f59j0 = false;
        if (this.A) {
            return;
        }
        this.A = k.a.d.a(this).c(this);
    }

    public final void W() {
        Intent intent = new Intent(fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLjRFPV8vTyFUMk5U", "tUuxilow"));
        intent.setType(fd.b.t("WC8q", "xKWj7gSj"));
        intent.addCategory(fd.b.t("E24KcgppPi45bgxlPXRGY1J0V2cscjQuFVBwTg9CBUU=", "Z5NIGs7h"));
        o.n(this, intent);
    }

    public final void X(LottieAnimationView lottieAnimationView, String str, String str2, int i10) {
        try {
            k.a.d.a(this);
            if (k.a.b(this)) {
                str = str2;
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation(str);
                lottieAnimationView.f();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageResource(i10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    public final void Y() {
        byte b10;
        boolean z10;
        boolean zB;
        Uri uri;
        if (this.K == null) {
            this.K = new l();
        }
        r6.c.a aVar = r6.c.f15755h;
        r6.c cVarA = aVar.a();
        l lVar = this.K;
        kotlin.jvm.internal.f.c(lVar);
        cVarA.a(lVar);
        alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
        boolean z11 = false;
        if (!alldocumentreader.office.viewer.filereader.data.a.f370b) {
            l.c cVarA2 = l.c.f13678s.a(this);
            if (cVarA2.m(2)) {
                b10 = 2;
            } else {
                b10 = 128;
                if (!cVarA2.m(128)) {
                    b10 = 64;
                    if (!cVarA2.m(64)) {
                        b10 = -1;
                    }
                }
            }
            if ((b10 != -1 || cVarA2.n(1) || cVarA2.n(2) || cVarA2.n(4) || cVarA2.n(8)) || a0.a.f71p0 || !aVar.a().i(this)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            this.D = jCurrentTimeMillis;
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BWRz", "jIvgnWWd"), i.j("BWQSZhFsIV9DaCJ3C3M6bAdzaA==", "JTtxVRcZ", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
            aVar.a().h(this);
            return;
        }
        alldocumentreader.office.viewer.filereader.data.a.f370b = false;
        String fileUri = a.m.f24g;
        a0.a.v(fd.b.t("O3ILYxVzREledC9uJy0cLS5oHnIUUFdyMkYCbCNVCmkYdBZpHmcKPQ==", "ZHKdp7Um") + fileUri);
        if (fileUri == null) {
            z10 = false;
        } else {
            if (fileUri.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            if (!((fileUri == null || (uri = Uri.parse(fileUri)) == null || !kotlin.text.i.W(uri.getScheme(), "content", false)) ? false : true)) {
                fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
                if (Build.VERSION.SDK_INT >= 30) {
                    zB = Environment.isExternalStorageManager();
                } else {
                    String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                    zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
                }
                if (!zB) {
                    kotlin.jvm.internal.f.f(fileUri, "fileUri");
                    try {
                        if (kotlin.text.i.b0(fileUri, "file://" + getFilesDir())) {
                            z11 = true;
                        } else {
                            if (kotlin.text.i.b0(fileUri, "file://" + getExternalFilesDir(null))) {
                                z11 = true;
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    if (!z11) {
                        this.G = fileUri;
                        return;
                    }
                }
            }
            this.H = true;
            ProcessFileUtil processFileUtil = ProcessFileUtil.f922a;
            String strT = fd.b.t("FHIBbTp0I3A1Xxd1J3MBZFZfU3Bw", "GavTFRh7");
            Uri uri2 = Uri.parse(fileUri);
            kotlin.jvm.internal.f.e(uri2, fd.b.t("AmEccwAoLmg5chxQMnIcRlpsV1UxaR50E2kJZyk=", "agioKvqn"));
            processFileUtil.i(this, strT, uri2, a.m.f25h);
        }
    }

    public final void Z(BottomTabType bottomTabType, boolean z10) {
        AppCompatTextView appCompatTextView;
        if (this.f313v != bottomTabType || z10) {
            this.f313v = bottomTabType;
            try {
                androidx.fragment.app.a aVarA = getSupportFragmentManager().a();
                kotlin.jvm.internal.f.e(aVarA, fd.b.t("NXU/cC1yNUZCYS1tNm5FTTtuFmcVchhiI2cCbhJyGW41YSx0K28vKCk=", "txFOBA2q"));
                if (this.f300h == null) {
                    Fragment fragmentB = getSupportFragmentManager().b(BottomTabType.TAB_HOME.name());
                    if (fragmentB instanceof HomeFragment) {
                        this.f300h = (HomeFragment) fragmentB;
                    }
                }
                if (this.f301i == null) {
                    Fragment fragmentB2 = getSupportFragmentManager().b(BottomTabType.TAB_RECENT.name());
                    if (fragmentB2 instanceof RecentFragment) {
                        this.f301i = (RecentFragment) fragmentB2;
                    }
                }
                if (this.f302j == null) {
                    Fragment fragmentB3 = getSupportFragmentManager().b(BottomTabType.TAB_SETTINGS.name());
                    if (fragmentB3 instanceof n) {
                        this.f302j = (n) fragmentB3;
                    }
                }
                HomeFragment homeFragment = this.f300h;
                if (homeFragment != null) {
                    aVarA.j(homeFragment);
                }
                RecentFragment recentFragment = this.f301i;
                if (recentFragment != null) {
                    aVarA.j(recentFragment);
                }
                n nVar = this.f302j;
                if (nVar != null) {
                    aVarA.j(nVar);
                }
                int i10 = b.f318a[bottomTabType.ordinal()];
                if (i10 == 1) {
                    HomeFragment homeFragment2 = this.f300h;
                    if (homeFragment2 == null) {
                        HomeFragment homeFragment3 = new HomeFragment();
                        this.f300h = homeFragment3;
                        aVarA.f(R.id.fl_container, homeFragment3, BottomTabType.TAB_HOME.name());
                    } else {
                        aVarA.n(homeFragment2);
                    }
                    HomeFragment homeFragment4 = this.f300h;
                    if (homeFragment4 != null) {
                        homeFragment4.B0();
                    }
                } else if (i10 == 2) {
                    RecentFragment recentFragment2 = this.f301i;
                    if (recentFragment2 == null) {
                        RecentFragment recentFragment3 = new RecentFragment();
                        this.f301i = recentFragment3;
                        aVarA.f(R.id.fl_container, recentFragment3, BottomTabType.TAB_RECENT.name());
                    } else {
                        aVarA.n(recentFragment2);
                    }
                } else if (i10 == 3) {
                    n nVar2 = this.f302j;
                    if (nVar2 == null) {
                        n nVar3 = new n();
                        this.f302j = nVar3;
                        aVarA.f(R.id.fl_container, nVar3, BottomTabType.TAB_SETTINGS.name());
                    } else {
                        aVarA.n(nVar2);
                    }
                    n nVar4 = this.f302j;
                    if (nVar4 != null) {
                        nVar4.x0();
                    }
                }
                aVarA.d();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            int i11 = b.f318a[bottomTabType.ordinal()];
            int i12 = this.t;
            int i13 = this.f312u;
            if (i11 == 1) {
                if (z10) {
                    LottieAnimationView lottieAnimationView = this.f306n;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setImageResource(R.drawable.ic_home_sel);
                    }
                } else {
                    X(this.f306n, fd.b.t("Gm8DZUtqKW9u", "wIdwZxSs"), fd.b.t("Gm8DZTpkO3I7LhJzPG4=", "5bLDDkiv"), R.drawable.ic_home_sel);
                }
                AppCompatTextView appCompatTextView2 = this.f307o;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextColor(i12);
                }
                AppCompatTextView appCompatTextView3 = this.f307o;
                if (appCompatTextView3 != null) {
                    p4.g.e(appCompatTextView3, R.style.FontBold);
                }
                LottieAnimationView lottieAnimationView2 = this.f308p;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setImageResource(R.drawable.ic_recent);
                }
                AppCompatTextView appCompatTextView4 = this.f309q;
                if (appCompatTextView4 != null) {
                    appCompatTextView4.setTextColor(i13);
                }
                AppCompatTextView appCompatTextView5 = this.f309q;
                if (appCompatTextView5 != null) {
                    p4.g.e(appCompatTextView5, R.style.FontMedium);
                }
                LottieAnimationView lottieAnimationView3 = this.f310r;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setImageResource(R.drawable.ic_settings);
                }
                AppCompatTextView appCompatTextView6 = this.f311s;
                if (appCompatTextView6 != null) {
                    appCompatTextView6.setTextColor(i13);
                }
                appCompatTextView = this.f311s;
                if (appCompatTextView == null) {
                    return;
                }
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return;
                    }
                    LottieAnimationView lottieAnimationView4 = this.f306n;
                    if (lottieAnimationView4 != null) {
                        lottieAnimationView4.setImageResource(R.drawable.ic_home);
                    }
                    AppCompatTextView appCompatTextView7 = this.f307o;
                    if (appCompatTextView7 != null) {
                        appCompatTextView7.setTextColor(i13);
                    }
                    AppCompatTextView appCompatTextView8 = this.f307o;
                    if (appCompatTextView8 != null) {
                        p4.g.e(appCompatTextView8, R.style.FontMedium);
                    }
                    LottieAnimationView lottieAnimationView5 = this.f308p;
                    if (lottieAnimationView5 != null) {
                        lottieAnimationView5.setImageResource(R.drawable.ic_recent);
                    }
                    AppCompatTextView appCompatTextView9 = this.f309q;
                    if (appCompatTextView9 != null) {
                        appCompatTextView9.setTextColor(i13);
                    }
                    AppCompatTextView appCompatTextView10 = this.f309q;
                    if (appCompatTextView10 != null) {
                        p4.g.e(appCompatTextView10, R.style.FontMedium);
                    }
                    if (z10) {
                        LottieAnimationView lottieAnimationView6 = this.f310r;
                        if (lottieAnimationView6 != null) {
                            lottieAnimationView6.setImageResource(R.drawable.ic_settings_sel);
                        }
                    } else {
                        X(this.f310r, fd.b.t("EWU8dAxuXnMeajlvbg==", "jmbHe9YY"), fd.b.t("F2U5dA1uKnNvZCxyPy4gcwlu", "TF1b8V2i"), R.drawable.ic_settings_sel);
                    }
                    AppCompatTextView appCompatTextView11 = this.f311s;
                    if (appCompatTextView11 != null) {
                        appCompatTextView11.setTextColor(i12);
                    }
                    AppCompatTextView appCompatTextView12 = this.f311s;
                    if (appCompatTextView12 != null) {
                        p4.g.e(appCompatTextView12, R.style.FontBold);
                        return;
                    }
                    return;
                }
                LottieAnimationView lottieAnimationView7 = this.f306n;
                if (lottieAnimationView7 != null) {
                    lottieAnimationView7.setImageResource(R.drawable.ic_home);
                }
                AppCompatTextView appCompatTextView13 = this.f307o;
                if (appCompatTextView13 != null) {
                    appCompatTextView13.setTextColor(i13);
                }
                AppCompatTextView appCompatTextView14 = this.f307o;
                if (appCompatTextView14 != null) {
                    p4.g.e(appCompatTextView14, R.style.FontMedium);
                }
                if (z10) {
                    LottieAnimationView lottieAnimationView8 = this.f308p;
                    if (lottieAnimationView8 != null) {
                        lottieAnimationView8.setImageResource(R.drawable.ic_recent_sel);
                    }
                } else {
                    X(this.f308p, fd.b.t("FmUuZQp0Y2pDb24=", "mABMWFfw"), fd.b.t("FmUuZQp0EmRRciYuPnMlbg==", "WOXnvWIB"), R.drawable.ic_recent_sel);
                }
                AppCompatTextView appCompatTextView15 = this.f309q;
                if (appCompatTextView15 != null) {
                    appCompatTextView15.setTextColor(i12);
                }
                AppCompatTextView appCompatTextView16 = this.f309q;
                if (appCompatTextView16 != null) {
                    p4.g.e(appCompatTextView16, R.style.FontBold);
                }
                LottieAnimationView lottieAnimationView9 = this.f310r;
                if (lottieAnimationView9 != null) {
                    lottieAnimationView9.setImageResource(R.drawable.ic_settings);
                }
                AppCompatTextView appCompatTextView17 = this.f311s;
                if (appCompatTextView17 != null) {
                    appCompatTextView17.setTextColor(i13);
                }
                appCompatTextView = this.f311s;
                if (appCompatTextView == null) {
                    return;
                }
            }
            p4.g.e(appCompatTextView, R.style.FontMedium);
        }
    }

    public final void a0(boolean z10) {
        if (this.x == null) {
            int i10 = alldocumentreader.office.viewer.filereader.permission.b.f916m;
            this.x = alldocumentreader.office.viewer.filereader.permission.b.a.a(this, new e());
        }
        if (!z10) {
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("GG5dcg1vDiABMGpwNnJcaSlzHm8eXzE=", "mFy9djjx"), fd.b.t("AmUcbQxzKWk/bklfYjA3c1tvdw==", "8Eg0WkBR"));
        }
        alldocumentreader.office.viewer.filereader.permission.b bVar = this.x;
        if (bVar != null) {
            bVar.show();
        }
    }

    public final void b0(boolean z10) {
        if (this.f315y == null) {
            int i10 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
            this.f315y = alldocumentreader.office.viewer.filereader.permission.c.a.a(this, new f());
        }
        if (!z10) {
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXzI=", "UNOTM4b5"), fd.b.t("NWUYbV1zMGlfbnhfYjBuczJvdw==", "blEj4Cp7"));
        }
        alldocumentreader.office.viewer.filereader.permission.c cVar = this.f315y;
        if (cVar != null) {
            cVar.show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065 A[PHI: r1
  0x0065: PHI (r1v5 java.lang.Boolean) = (r1v4 java.lang.Boolean), (r1v9 java.lang.Boolean) binds: [B:22:0x004c, B:25:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    public final void c0() {
        long longVersionCode;
        boolean z10;
        boolean zBooleanValue;
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        long jB = aVar.a(this).b();
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Throwable th2) {
            th2.printStackTrace();
            longVersionCode = 0;
        }
        boolean z11 = jB == longVersionCode || jB == 0;
        View viewFindViewById = findViewById(R.id.iv_tab_settings_remind_spot);
        if (viewFindViewById == null) {
            return;
        }
        if (!z11) {
            alldocumentreader.office.viewer.filereader.data.b bVarA = aVar.a(this);
            Boolean boolValueOf = bVarA.f398u;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                boolValueOf = Boolean.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(bVarA.f380a).a(alldocumentreader.office.viewer.filereader.data.b.Z, false));
                bVarA.f398u = boolValueOf;
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            }
            z10 = zBooleanValue ? false : true;
        }
        viewFindViewById.setVisibility(z10 ? 0 : 8);
    }

    public final void d0() {
        this.f316z = true;
        HomeFragment homeFragment = this.f300h;
        if (homeFragment != null) {
            homeFragment.y0();
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2, androidx.fragment.app.e, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        Uri data;
        super.onActivityResult(i10, i11, intent);
        if (a0.b.p(this, i10, i11)) {
            return;
        }
        if (i11 == -1 && i10 == 101) {
            if (intent == null || (data = intent.getData()) == null) {
                return;
            } else {
                ProcessFileUtil.f922a.i(this, fd.b.t("FHIBbTp0I3A1Xx5pP2U3bVJuU2cmcg==", "DafBIoDt"), data, data);
            }
        }
        if (i10 == 1000 && r6.c.f15755h.a().i(this)) {
            this.E = true;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String str;
        String str2;
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        int iE = aVar.a(this).e();
        com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        if (iE >= 3) {
            int i10 = m.L;
            c cVar = new c();
            fd.b.t("WGMiaU5pHnk=", "sM9V8j22");
            m mVar = new m(this, 1, cVar, null);
            mVar.k();
            mVar.show();
            alldocumentreader.office.viewer.filereader.data.b bVarA = aVar.a(this);
            bVarA.f397s = -1;
            aVar2.a(bVarA.f380a).f(-1, alldocumentreader.office.viewer.filereader.data.b.X, false);
            return;
        }
        super.onBackPressed();
        int iD = aVar.a(this).d();
        if (iD < 0) {
            iD = 0;
        }
        String strT = fd.b.t("EW8cZQ==", "8frRSOUZ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("OmkMdzZmBWxVXw==", "roLiilt7"));
        if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
            str = "GGV3";
            str2 = "OnvB3HvD";
        } else {
            str = "C2xk";
            str2 = "cugDKbgG";
        }
        sb2.append(fd.b.t(str, str2));
        sb2.append('_');
        sb2.append(iD);
        String string = sb2.toString();
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        kotlin.jvm.internal.f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
        alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar.a(this);
        bVarA2.f394p = -1;
        aVar2.a(bVarA2.f380a).f(-1, alldocumentreader.office.viewer.filereader.data.b.Q, false);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        alldocumentreader.office.viewer.filereader.data.a.f371c = false;
        alldocumentreader.office.viewer.filereader.data.a.f373f = false;
        alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
        alldocumentreader.office.viewer.filereader.data.a.f372e = false;
        alldocumentreader.office.viewer.filereader.data.a.f375h = false;
        super.onDestroy();
        Timer timer = fd.b.f11328a;
        if (timer != null) {
            timer.cancel();
            fd.b.f11328a = null;
        }
        ReadPermissionChecker$startPermissionChecker$1 readPermissionChecker$startPermissionChecker$1 = fd.b.f11329b;
        if (readPermissionChecker$startPermissionChecker$1 != null) {
            readPermissionChecker$startPermissionChecker$1.cancel();
            fd.b.f11329b = null;
        }
        this.J.removeCallbacksAndMessages(null);
        l lVar = this.K;
        if (lVar != null) {
            r6.c.f15755h.a().f(lVar);
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Y();
        a.m.f24g = null;
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.A = false;
        j.a.f12640j.a().c(this);
        androidx.appcompat.app.up.d.a aVar = androidx.appcompat.app.up.d.f1709a;
        if (androidx.appcompat.app.up.d.f1710b == null) {
            synchronized (aVar) {
                if (androidx.appcompat.app.up.d.f1710b == null) {
                    androidx.appcompat.app.up.d.f1710b = new androidx.appcompat.app.up.d();
                }
            }
        }
        String str = j.a.f12640j.a().f12651b;
        kotlin.jvm.internal.f.f(str, "<set-?>");
        fd.b.f11330c = str;
        String str2 = j.a.f12640j.a().f12652c;
        kotlin.jvm.internal.f.f(str2, "<set-?>");
        fd.b.d = str2;
    }

    @Override // androidx.fragment.app.e, android.app.Activity, d4.c.a
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.f.f(strArr, fd.b.t("FGU/bQ1zPmlfbnM=", "dAeFXCbY"));
        kotlin.jvm.internal.f.f(iArr, fd.b.t("A3IsbhBSKHNFbDlz", "didBRlJw"));
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 1345) {
            String[] strArr2 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            if (!com.drojian.pdfscanner.baselib.utils.c.a(this, strArr, iArr)) {
                String[] strArr3 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                int length = strArr3.length;
                boolean z10 = false;
                int i11 = 0;
                while (i11 < length) {
                    String str = strArr3[i11];
                    i11++;
                    int i12 = d4.c.f10169b;
                    if (Build.VERSION.SDK_INT >= 23 ? shouldShowRequestPermissionRationale(str) : false) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    a0(true);
                    return;
                } else {
                    b0(true);
                    return;
                }
            }
        } else {
            if (i10 != 1346) {
                return;
            }
            String[] strArr4 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            if (!com.drojian.pdfscanner.baselib.utils.c.a(this, strArr, iArr)) {
                return;
            }
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "SJnrF1rs", "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("DG8gZTtuInRZYyhfMG8kZTl0M24=", "PYp8vgiF"));
        }
        d0();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        BottomTabType bottomTabType;
        kotlin.jvm.internal.f.f(bundle, fd.b.t("ImEFZSVJNnNEYSRjNlNFYS5l", "BgQsAXH3"));
        super.onRestoreInstanceState(bundle);
        String string = bundle.getString(M);
        if (string == null) {
            return;
        }
        BottomTabType bottomTabTypeValueOf = BottomTabType.TAB_HOME;
        try {
            bottomTabTypeValueOf = BottomTabType.valueOf(string);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("H2EBcgxz", "zShQ1lo6"), th2);
        }
        if (bottomTabTypeValueOf != this.f313v) {
            int i10 = b.f318a[bottomTabTypeValueOf.ordinal()];
            if (i10 == 1) {
                bottomTabType = BottomTabType.TAB_HOME;
            } else if (i10 == 2) {
                bottomTabType = BottomTabType.TAB_RECENT;
            } else if (i10 != 3) {
                return;
            } else {
                bottomTabType = BottomTabType.TAB_SETTINGS;
            }
            Z(bottomTabType, false);
        }
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        boolean zB;
        String str;
        boolean z10;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z11;
        Runnable dVar;
        boolean zB2;
        super.onResume();
        if (this.G != null) {
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB2 = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB2 = com.drojian.pdfscanner.baselib.utils.c.b(this);
            }
            if (zB2) {
                ProcessFileUtil processFileUtil = ProcessFileUtil.f922a;
                String strT = fd.b.t("AnIibTt0NHBVXyJ1IHMjZANfN3Bw", "3TT8VjGr");
                Uri uri = Uri.parse(this.G);
                kotlin.jvm.internal.f.e(uri, fd.b.t("RmEfc1coPGVVZAVwNm5laDNyE1ARckJGL2wOUCd0ECk=", "fe6m2RiH"));
                processFileUtil.i(this, strT, uri, a.m.f25h);
                this.G = null;
                return;
            }
        }
        if (this.H) {
            this.H = false;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        if (Math.abs(jCurrentTimeMillis - this.D) < 1000) {
            this.D = 0L;
            return;
        }
        if (a0.a.f71p0) {
            Timer timer = fd.b.f11328a;
            if (timer != null) {
                timer.cancel();
                fd.b.f11328a = null;
            }
            ReadPermissionChecker$startPermissionChecker$1 readPermissionChecker$startPermissionChecker$1 = fd.b.f11329b;
            if (readPermissionChecker$startPermissionChecker$1 != null) {
                readPermissionChecker$startPermissionChecker$1.cancel();
                fd.b.f11329b = null;
            }
            a0.a.f71p0 = false;
        }
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr2 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        String str9 = "F2xl";
        if (zB) {
            T();
            alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
            alldocumentreader.office.viewer.filereader.data.b bVarA = aVar.a(this);
            com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
            com.drojian.pdfscanner.baselib.utils.d dVarA = aVar2.a(bVarA.f380a);
            String str10 = alldocumentreader.office.viewer.filereader.data.b.S;
            if (dVarA.a(str10, false)) {
                str = "LJW00fLs";
            } else {
                com.drojian.pdfscanner.baselib.utils.d.e(aVar2.a(aVar.a(this).f380a), str10, true);
                str = "LJW00fLs";
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("IW8HZQ==", "qpBuF3Xs"), i.j("AmUcbQxzKWk/bidkPG5l", "8leqNdC5", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", str));
            }
            if (a.m.f19a) {
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcgtpKSABMW1uOyA6ZRRtP3MxaRxu", "eDMCWCoF"), i.j("I28uZTsxY19UbyRl", "GCKCdReH", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", str));
                a.m.f19a = false;
            }
            if (a.m.f20b) {
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("N248cidvCCABMWpwNnJcaSlzHm9u", "MmVXNlHf"), fd.b.t("AmUcbQxzKWk/bicxYl8Mb11l", "S7Bm5uxk"));
                a.m.f20b = false;
            }
            if (a.m.f21c) {
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXzE=", "jMESCQQW"), fd.b.t("FGU/bQ1zPmlfbnxfZTAVZAluZQ==", "lARejIYB"));
                a.m.f21c = false;
            }
            if (a.m.d) {
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXzI=", "ACwbpfvo"), fd.b.t("AmUcbQxzKWk/bkpfYjA3ZFxuZQ==", "Yi5GxprX"));
                z10 = false;
                a.m.d = false;
            } else {
                z10 = false;
            }
            if (this.F) {
                this.F = z10;
                if (i10 >= 30) {
                    str4 = "37TShSmF";
                } else {
                    str9 = "BmVu";
                    str4 = "IZ5rNJDU";
                }
                String strConcat = fd.b.t("Am89ZQVuVnRZYy9fN29fZV8=", "9IjPZ9Ou").concat(fd.b.t(str9, str4));
                str2 = "B28jdAFuOVRJcGU=";
                str3 = "G3QLbSxk";
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "SJnrF1rs", strConcat, "FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X", str2, "VNAPRLEl", str3, str), strConcat);
            } else {
                str2 = "B28jdAFuOVRJcGU=";
                str3 = "G3QLbSxk";
            }
            if (!this.f316z) {
                d0();
            }
        } else {
            this.f316z = false;
            String strT2 = fd.b.t("EW8cZQ==", "993TX6Ea");
            String strT3 = fd.b.t("NmU/bT1zHGlfbhVoPG1UXzVuFHIVYUJlXw==", "7TFMToul");
            if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
                str6 = "J2V3";
                str7 = "K7IBxOub";
            } else {
                str6 = "C2xk";
                str7 = "MCweeoeB";
            }
            String strConcat2 = strT3.concat(fd.b.t(str6, str7));
            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
            kotlin.jvm.internal.f.f(strConcat2, fd.b.t("G3QLbSxk", "LJW00fLs"));
            v6.a aVar3 = v6.a.f17007a;
            i.n("AGUrYRFsdA==", "kgPGMxTv", aVar3, strT2, strConcat2);
            if (LoadFileRepo.f404m.a(this).l() || alldocumentreader.office.viewer.filereader.data.b.x.a(this).f() > 0) {
                T();
            } else {
                if (i10 >= 30) {
                    alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
                    if (alldocumentreader.office.viewer.filereader.data.a.f374g) {
                        HomeFragment homeFragment = this.f300h;
                        if (homeFragment != null) {
                            homeFragment.A0();
                        }
                    } else {
                        if (this.f314w == null) {
                            int i11 = alldocumentreader.office.viewer.filereader.permission.a.f914l;
                            this.f314w = alldocumentreader.office.viewer.filereader.permission.a.C0010a.a(this, new k(this));
                        }
                        alldocumentreader.office.viewer.filereader.permission.a aVar4 = this.f314w;
                        if (aVar4 != null) {
                            aVar4.show();
                        }
                        U();
                    }
                    z11 = !alldocumentreader.office.viewer.filereader.data.a.f374g;
                } else {
                    int iD = com.drojian.pdfscanner.baselib.utils.c.d(this, 1345, true);
                    if (iD == 1) {
                        alldocumentreader.office.viewer.filereader.permission.b bVar = this.x;
                        if (bVar != null) {
                            bVar.dismiss();
                        }
                        alldocumentreader.office.viewer.filereader.permission.c cVar = this.f315y;
                        if (cVar != null) {
                            cVar.dismiss();
                        }
                        U();
                    } else if (iD == 2) {
                        int i12 = 0;
                        View view = this.f303k;
                        if (view != null) {
                            a.c cVar2 = new a.c(this, i12);
                            View view2 = view;
                            dVar = cVar2;
                            view2.postDelayed(dVar, 300L);
                        }
                    } else if (iD == 3 && (view2 = this.f303k) != null) {
                        dVar = new a.d(this, 0);
                        view2.postDelayed(dVar, 300L);
                    }
                    z11 = true;
                }
                this.A = z11;
            }
            HomeFragment homeFragment2 = this.f300h;
            if (homeFragment2 != null) {
                View view3 = homeFragment2.f420n0;
                if (view3 != null && view3.getVisibility() == 0) {
                    alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
                    if (!alldocumentreader.office.viewer.filereader.data.a.f375h) {
                        alldocumentreader.office.viewer.filereader.data.a.f375h = true;
                        if (i10 >= 30) {
                            str8 = "srrkS8kL";
                        } else {
                            str9 = "EGVu";
                            str8 = "MsKZeB8G";
                        }
                        String strConcat3 = fd.b.t("DG8gZTtuInRZYyhfJ2gld18=", "h6vMsEso").concat(fd.b.t(str9, str8));
                        kotlin.jvm.internal.f.f(strConcat3, fd.b.t("G3QLbSxk", "SJnrF1rs"));
                        String strT4 = fd.b.t("FGU/bQ1zPmlfbm1uO3QjY2U=", "YRbfcY4X");
                        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                        fd.b.t("G3QLbSxk", "LJW00fLs");
                        i.n("AGUrYRFsdA==", "kgPGMxTv", aVar3, strT4, strConcat3);
                    }
                }
            }
            str2 = "B28jdAFuOVRJcGU=";
            str3 = "G3QLbSxk";
            str = "LJW00fLs";
            str5 = "VNAPRLEl";
        }
        V();
        if (!this.E || this.A) {
            return;
        }
        this.E = false;
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E2Rz", "CP5gmzod"), i.j("BWQSZhFsIV9DaCJ3C3E/aXQ=", "e6vMjemF", str2, str5, str3, str));
        r6.c.f15755h.a().j(this);
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        kotlin.jvm.internal.f.f(bundle, fd.b.t("C3U5UxBhOWU=", "gTPEg3lh"));
        super.onSaveInstanceState(bundle);
        bundle.putString(M, this.f313v.name());
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStart() {
        n nVar;
        super.onStart();
        if (this.C) {
            this.C = false;
            return;
        }
        int i10 = b.f318a[this.f313v.ordinal()];
        if (i10 == 1) {
            HomeFragment homeFragment = this.f300h;
            if (homeFragment != null) {
                homeFragment.B0();
                return;
            }
            return;
        }
        if (i10 == 2 || i10 != 3 || (nVar = this.f302j) == null) {
            return;
        }
        nVar.x0();
    }
}
