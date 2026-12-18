package alldocumentreader.office.viewer.filereader.splash;

import a.i;
import a.m;
import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.utils.debug.j;
import alldocumentreader.office.viewer.filereader.utils.o;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.ads.ADRequestList;
import com.google.android.gms.ads.nonagon.signalgeneration.e;
import com.google.android.gms.internal.consent_sdk.zzd;
import com.google.android.gms.internal.consent_sdk.zzk;
import eh.d;
import gh.c;
import industries.deepthought.decode.Decoder;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z0;
import lh.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.g;

/* JADX INFO: loaded from: classes.dex */
public final class SplashActivity extends q6.a {
    public static final /* synthetic */ int D = 0;
    public long A;
    public String B;
    public boolean C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatImageView f929c;
    public AppCompatTextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatTextView f930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LottieAnimationView f931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Uri f934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AnimatorSet f935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f938m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z0 f939n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f944s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f945u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f946v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f947w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f948y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f949z;

    public static final class a extends u6.b {
        public a() {
        }

        @Override // u6.b, u6.a
        public final void c() {
            int i10 = SplashActivity.D;
            SplashActivity.this.a0();
        }

        @Override // u6.b, u6.a
        public final void d() {
            SplashActivity splashActivity = SplashActivity.this;
            if (splashActivity.B.length() == 0) {
                splashActivity.B = fd.b.t("AmEkbA==", "bPMCRzKx");
            }
            splashActivity.a0();
        }
    }

    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SplashActivity splashActivity = SplashActivity.this;
            splashActivity.x = true;
            splashActivity.Q();
        }
    }

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.splash.SplashActivity$onResume$1, reason: invalid class name */
    @c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity$onResume$1", f = "SplashActivity.kt", l = {472, 473}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
        int label;

        public AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return SplashActivity.this.new AnonymousClass1(cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    rb.a.n0(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgTGkedl1rEydEdyR0DCAub0JvOHQ9bmU=", "fWYdkp2v"));
                    }
                    rb.a.n0(obj);
                }
                SplashActivity splashActivity = SplashActivity.this;
                splashActivity.f947w = true;
                splashActivity.Q();
                return d.f10775a;
            }
            rb.a.n0(obj);
            z0 z0Var = SplashActivity.this.f939n;
            if (z0Var != null) {
                this.label = 1;
                if (z0Var.m(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            this.label = 2;
            if (rb.a.v(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            SplashActivity splashActivity2 = SplashActivity.this;
            splashActivity2.f947w = true;
            splashActivity2.Q();
            return d.f10775a;
        }
    }

    public SplashActivity() {
        new LinkedHashMap();
        this.f933h = new Handler(Looper.getMainLooper());
        this.f937l = 1000L;
        this.f938m = 1500L;
        this.f946v = new b();
        this.x = true;
        this.B = "";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object P(SplashActivity splashActivity, kotlin.coroutines.c cVar) {
        SplashActivity$tryToNextPage$1 splashActivity$tryToNextPage$1;
        splashActivity.getClass();
        if (cVar instanceof SplashActivity$tryToNextPage$1) {
            splashActivity$tryToNextPage$1 = (SplashActivity$tryToNextPage$1) cVar;
            int i10 = splashActivity$tryToNextPage$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                splashActivity$tryToNextPage$1.label = i10 - Integer.MIN_VALUE;
            } else {
                splashActivity$tryToNextPage$1 = new SplashActivity$tryToNextPage$1(splashActivity, cVar);
            }
        } else {
            splashActivity$tryToNextPage$1 = new SplashActivity$tryToNextPage$1(splashActivity, cVar);
        }
        Object obj = splashActivity$tryToNextPage$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = splashActivity$tryToNextPage$1.label;
        if (i11 == 0) {
            rb.a.n0(obj);
            if (!splashActivity.f940o) {
                splashActivity.f940o = true;
                splashActivity$tryToNextPage$1.L$0 = splashActivity;
                splashActivity$tryToNextPage$1.label = 1;
                if (splashActivity.Z(splashActivity$tryToNextPage$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return d.f10775a;
        }
        if (i11 != 1) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggdGk6dgJrKCdSdwd0DSA5byJvDXQ6bmU=", "STmM5T5R"));
        }
        splashActivity = (SplashActivity) splashActivity$tryToNextPage$1.L$0;
        rb.a.n0(obj);
        splashActivity.f947w = true;
        splashActivity.Q();
        return d.f10775a;
    }

    public static long S() {
        j.a aVarA = j.a.f12640j.a();
        try {
            j.f998e.getClass();
            if (!(aVarA.f12653e.length() == 0)) {
                return Long.parseLong(aVarA.f12653e);
            }
        } catch (Exception unused) {
        }
        return 11000L;
    }

    public static long T() {
        j.a aVarA = j.a.f12640j.a();
        try {
            j.f998e.getClass();
            if (!(aVarA.d.length() == 0)) {
                return Long.parseLong(aVarA.d);
            }
        } catch (Exception unused) {
        }
        return 1500L;
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_splash;
    }

    @Override // f8.a
    public final void J() {
    }

    @Override // f8.a
    public final void K() {
    }

    @Override // b.a
    public final void M() {
    }

    @Override // b.a
    public final String N() {
        String string = getString(R.string.fb_feedback_email_title, getString(R.string.app_name));
        f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGYgXxVlt4DAdBZpKGdMUmNzEHIkblcuLHAkXyRhC2V/KQ==", "zk3VUfdF"));
        return string;
    }

    @Override // q6.a
    public final void O() {
        j.f998e.a(this);
    }

    public final void Q() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (this.f947w && this.x) {
            if (!this.f11107b) {
                this.f941p = true;
                return;
            }
            j.a aVar = j.f998e;
            if (aVar.a(this).d) {
                return;
            }
            this.f944s = true;
            if (this.f949z == 0) {
                str = "Tg==";
                str2 = "wtcrPhkj";
            } else {
                str = "WQ==";
                str2 = "2eSivx88";
            }
            String strT = fd.b.t(str, str2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = j10 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            long j11 = (jCurrentTimeMillis - this.A) + this.f949z;
            String str10 = "Qg==";
            if (j11 < 5000) {
                str4 = "ObVUeMqP";
                str3 = "QQ==";
            } else if (j11 < 10000) {
                str4 = "JfXMEeqV";
                str3 = "Qg==";
            } else {
                str3 = "Qw==";
                str4 = "jsbUvKxj";
            }
            String strT2 = fd.b.t(str3, str4);
            aVar.a(this);
            String strT3 = fd.b.t("BWRz", "Ar8GeE43");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fd.b.t("F3AhYRdoEmFUXw==", "QXxU4fe3"));
            if (this.f934i == null) {
                str5 = "JqWHKU3X";
            } else {
                str5 = "iTiPbDUd";
                str10 = "QQ==";
            }
            sb2.append(fd.b.t(str10, str5));
            sb2.append('_');
            sb2.append(strT);
            sb2.append('_');
            sb2.append(R());
            sb2.append('_');
            sb2.append(strT2);
            rb.a.R(strT3, sb2.toString());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j12) {
                jCurrentTimeMillis2 = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            long j13 = (jCurrentTimeMillis2 - this.f948y) - j11;
            rb.a.R(fd.b.t("BWRz", "LcbNCCCc"), fd.b.t("HHAnYTJoEGJRYyFf", "9xoKAOuw") + (j13 / ((long) 1000)) + 's');
            if (this.f934i != null) {
                try {
                    grantUriPermission(fd.b.t("BWwhZAtjOG1VbjlyMWEuZRQuOWYkaRBlQXYcZSFlOy4CaSFlFmUsZFVy", "XJB2ouVI"), this.f934i, 1);
                } catch (Throwable th2) {
                    fd.b.P(fd.b.t("RWEzbnA=", "ty6GHK9H"), th2);
                }
                alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
                alldocumentreader.office.viewer.filereader.data.a.f370b = true;
                alldocumentreader.office.viewer.filereader.data.a.d = true;
                Intent intent = new Intent(this, (Class<?>) MainActivity.class);
                a0.a.v(fd.b.t("GWksdz9pOmVlUgM9bj09", "nioIyVj7") + this.f934i);
                m.f24g = String.valueOf(this.f934i);
                intent.addFlags(1);
                fd.b.t("TnQGaRY+", "3TmSX681");
                fd.b.t("DW45ZQp0", "BTDbJYjZ");
                try {
                    startActivity(intent);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                String strT4 = fd.b.t("AXACYRZo", "5Pnc8R4u");
                String strT5 = fd.b.t("F3AhYRdoEnBCZTtpMXdf", "RWVx6cjM");
                if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
                    str6 = "CmV3";
                    str7 = "lOk3GwmZ";
                } else {
                    str6 = "C2xk";
                    str7 = "13t2eXT3";
                }
                String strConcat = strT5.concat(fd.b.t(str6, str7));
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT4, strConcat);
            } else {
                alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
                alldocumentreader.office.viewer.filereader.data.a.d = false;
                MainActivity.L.getClass();
                MainActivity.a.a(this);
                String strT6 = fd.b.t("RHAnYT1o", "Ow7KNObX");
                String strT7 = fd.b.t("AXACYRZoBWg/bR1f", "QS2lGb6q");
                if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
                    str8 = "BGV3";
                    str9 = "iAjqh6iz";
                } else {
                    str8 = "Pmxk";
                    str9 = "bTQ1UcZH";
                }
                rb.a.R(strT6, strT7.concat(fd.b.t(str8, str9)));
            }
            finish();
        }
    }

    public final String R() {
        String strT;
        String str;
        String str2;
        rg.c cVar;
        boolean zE = false;
        if (this.B.length() == 0) {
            r6.c.a aVar = r6.c.f15755h;
            if (aVar.a().f16011a) {
                pg.b bVar = aVar.a().f16019g;
                if (bVar != null && (cVar = bVar.f15367e) != null) {
                    zE = cVar.e();
                }
                if (zE) {
                    str = "OXUuYxVzcw==";
                    str2 = "MqJMpgZQ";
                } else {
                    if (aVar.a().f16014e) {
                        str = "CG8sZA1uZw==";
                        str2 = "JoNOMhVW";
                    } else {
                        strT = "";
                    }
                    this.B = strT;
                }
            } else {
                str = "EWwBc2U=";
                str2 = "5bw18JpV";
            }
            strT = fd.b.t(str, str2);
            this.B = strT;
        }
        return this.B;
    }

    public final void U() {
        String str;
        String str2;
        if (this.f943r) {
            String strT = fd.b.t("F3A+YTFo", "RCdRBgHj");
            String strConcat = fd.b.t("AXACYRZoBXM4bw9fNWkac0df", "IBPnxB65").concat(!this.t ? fd.b.t("Qg==", "3NUZ3S9z") : fd.b.t("QQ==", "lZ1eNcCU"));
            fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
            f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
        }
        String strT2 = fd.b.t("AXACYRZo", "v81XkFay");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("AXACYRZoBXM4bw9f", "hHCgazww"));
        if (alldocumentreader.office.viewer.filereader.data.a.f371c) {
            str = "HGV3";
            str2 = "xExSIWB4";
        } else {
            str = "NWxk";
            str2 = "9GZyWJBK";
        }
        sb2.append(fd.b.t(str, str2));
        sb2.append('_');
        sb2.append(!this.t ? fd.b.t("Qg==", "6GQx3p5u") : fd.b.t("QQ==", "NEwdIT4X"));
        String string = sb2.toString();
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT2, string);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x033e  */
    /* JADX WARN: Code duplicated, block: B:166:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:169:0x0402  */
    /* JADX WARN: Code duplicated, block: B:171:0x0405  */
    /* JADX WARN: Code duplicated, block: B:175:0x0439 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0446 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0450  */
    /* JADX WARN: Code duplicated, block: B:180:0x0456 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:181:0x046b A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0475 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:185:0x047f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0481 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0492 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0498 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:191:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a3 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:193:0x04b3 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:195:0x04b9 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:197:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c4 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:199:0x04d4 A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:201:0x04dc A[Catch: JSONException -> 0x0503, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:203:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:204:0x04e7 A[Catch: JSONException -> 0x0503, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0503, blocks: (B:173:0x042d, B:175:0x0439, B:177:0x0446, B:180:0x0456, B:181:0x046b, B:183:0x0475, B:186:0x0481, B:187:0x0492, B:189:0x0498, B:192:0x04a3, B:193:0x04b3, B:195:0x04b9, B:198:0x04c4, B:199:0x04d4, B:201:0x04dc, B:204:0x04e7), top: B:356:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:206:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:213:0x0515 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0528  */
    /* JADX WARN: Code duplicated, block: B:216:0x0538 A[Catch: JSONException -> 0x078b, TRY_LEAVE, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0544 A[Catch: JSONException -> 0x078b, TRY_ENTER, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x054e  */
    /* JADX WARN: Code duplicated, block: B:222:0x055a A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x056f A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0579  */
    /* JADX WARN: Code duplicated, block: B:227:0x0592 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x05a2 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:232:0x05ad A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x05be A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x05d4 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x05dc A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x05ee A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x05ff A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0611 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x061b A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x062c A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0636 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x0640  */
    /* JADX WARN: Code duplicated, block: B:257:0x0645 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0656 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x066a A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0674 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x067e  */
    /* JADX WARN: Code duplicated, block: B:266:0x067f A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0690 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x06a3 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x06ab A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:276:0x06bf A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x06d4 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x06ed A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x06f9 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x0709  */
    /* JADX WARN: Code duplicated, block: B:285:0x070b A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x071c A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:289:0x0731 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0739 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x0749  */
    /* JADX WARN: Code duplicated, block: B:294:0x074b A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x075c A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x076d A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0775 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x078e A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x0798 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:310:0x07a9 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x07ba A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x07ca A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:317:0x07d2 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:320:0x07e3 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:322:0x07f4 A[Catch: JSONException -> 0x078b, TryCatch #12 {JSONException -> 0x078b, blocks: (B:211:0x0509, B:213:0x0515, B:216:0x0538, B:219:0x0544, B:222:0x055a, B:224:0x056f, B:226:0x057d, B:227:0x0592, B:229:0x05a2, B:232:0x05ad, B:234:0x05be, B:235:0x05c3, B:237:0x05d4, B:239:0x05dc, B:244:0x05ee, B:246:0x05ff, B:247:0x0604, B:298:0x0768, B:248:0x0611, B:250:0x061b, B:302:0x0786, B:252:0x062c, B:254:0x0636, B:257:0x0645, B:259:0x0656, B:260:0x065b, B:314:0x07c6, B:261:0x066a, B:263:0x0674, B:266:0x067f, B:268:0x0690, B:269:0x0695, B:271:0x06a3, B:273:0x06ab, B:276:0x06bf, B:278:0x06d4, B:279:0x06d9, B:280:0x06ed, B:282:0x06f9, B:285:0x070b, B:287:0x071c, B:288:0x0721, B:289:0x0731, B:291:0x0739, B:294:0x074b, B:296:0x075c, B:297:0x0761, B:299:0x076d, B:301:0x0775, B:305:0x078e, B:307:0x0798, B:310:0x07a9, B:312:0x07ba, B:313:0x07bf, B:315:0x07ca, B:317:0x07d2, B:320:0x07e3, B:322:0x07f4, B:323:0x07f9), top: B:377:0x0509 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x083f  */
    /* JADX WARN: Code duplicated, block: B:335:0x0841  */
    /* JADX WARN: Code duplicated, block: B:337:0x0844  */
    /* JADX WARN: Code duplicated, block: B:339:0x084b  */
    /* JADX WARN: Code duplicated, block: B:343:0x085c A[Catch: Exception -> 0x0866, TRY_LEAVE, TryCatch #11 {Exception -> 0x0866, blocks: (B:340:0x0850, B:341:0x0856, B:343:0x085c), top: B:375:0x0850 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x0870  */
    /* JADX WARN: Code duplicated, block: B:365:0x0820 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x0803 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0198  */
    public final void V() {
        boolean zIsAvailable;
        SplashActivity splashActivity;
        String str;
        String str2;
        String str3;
        String str4;
        long j10;
        String strB;
        e eVar;
        String string;
        JSONArray jSONArray;
        String str5;
        String serverOrder;
        String str6;
        long integer;
        boolean z10;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        int i10;
        JSONArray jSONArray4;
        int length;
        int i11;
        String string2;
        String str7;
        String str8;
        JSONArray jSONArray5;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int i12;
        e eVar2;
        String strF;
        Bundle bundle;
        xg.a aVar;
        String strF2;
        Bundle bundle2;
        xg.a aVar2;
        og.c cVar;
        w2.e eVar3;
        String strF3;
        Bundle bundle3;
        xg.a aVar3;
        og.c cVar2;
        String strF4;
        Bundle bundle4;
        xg.a aVar4;
        String strF5;
        Bundle bundle5;
        xg.a aVar5;
        String strA0;
        Bundle bundle6;
        xg.a aVar6;
        String strA1;
        Bundle bundle7;
        xg.a aVar7;
        String strA2;
        Bundle bundle8;
        xg.a aVar8;
        String strA3;
        Bundle bundle9;
        xg.a aVar9;
        String strA4;
        Bundle bundle10;
        xg.a aVar10;
        JSONArray jSONArray6;
        int length2;
        int i13;
        String order;
        JSONArray jSONArray7;
        int i14;
        String str15;
        String strA5;
        String strA6;
        String strA7;
        String strA8;
        String strA9;
        rg.c cVar3;
        boolean z11;
        String str16 = "vk-v-";
        String str17 = "admob-nb-";
        String str18 = "admob-n-";
        try {
            Object systemService = getSystemService(fd.b.t("B28jbgFjOWlGaTl5", "LJOrnL4h"));
            if (systemService == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuB25KbjxsGSAQeT1lRGEjZEJvJGR6bi90SEM5bixlEHQBdg50ME0UbgVnKHI=", "ECrXhgIu"));
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            zIsAvailable = activeNetworkInfo != null ? activeNetworkInfo.isAvailable() : false;
            r6.c.a aVar11 = r6.c.f15755h;
            if (!zIsAvailable) {
                if (this.B.length() == 0) {
                    this.B = fd.b.t("Cm8jZXQ=", "3rEQO8OA");
                }
                a0.a.v(aVar11.a().b().concat(fd.b.t("SCAgb0VuP2U0IAxvc2wHYVchElMqbi5lZ25WIAxlFXcdcms=", "G9baxG1L")));
                a0();
                this.f942q = true;
                return;
            }
            if (!aVar11.a().f16011a) {
                a0.a.v(aVar11.a().b().concat(fd.b.t("XiADb0RuKGVUIDlvdGwlYQIhdlMrbhBlamERICNzFm4LdG1vFGVu", "XygmJuJ6")));
                a0();
                this.f942q = true;
                return;
            }
            r6.a.C0186a c0186a = r6.a.f15750c;
            if (c0186a.a().b(this)) {
                if (this.B.length() == 0) {
                    this.B = fd.b.t("A2Fw", "XCQR1vb4");
                }
                a0.a.v(aVar11.a().b() + fd.b.t("SCAgb0VuP2U0IAxvc2wHYVchYWktYyggJGEXdEtzDm8FOg==", "HdkfBEJ0") + c0186a.a().a(this) + fd.b.t("aEMLblVpADo=", "CBHd3gnm") + j.a.f12640j.a().b());
                a0();
                this.f942q = true;
                return;
            }
            a aVar12 = new a();
            this.f945u = aVar12;
            aVar11.a().a(aVar12);
            r6.c cVarA = aVar11.a();
            fd.b.t("E2MaaRNpLnk=", "Icz9V3aY");
            if (cVarA.f16011a && !c0186a.a().b(this)) {
                cVarA.f16015f = new WeakReference<>(this);
                if (cVarA.f16014e) {
                    fd.b.t("EW8AdAB4dA==", "OZNzbS98");
                    str = "admob-o-";
                    str2 = "admob-v-";
                    j10 = 0;
                    if (cVarA.f16012b != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j11 = rb.a.f15849z;
                        if (jCurrentTimeMillis <= j11) {
                            jCurrentTimeMillis = j11 + 1;
                        }
                        rb.a.f15849z = jCurrentTimeMillis;
                        str3 = "admob-i-";
                        str4 = "admob-b-";
                        long jAbs = Math.abs(jCurrentTimeMillis - cVarA.f16012b);
                        c0186a.a();
                        fd.b.t("EW8AdAB4dA==", "NsSBnDcH");
                        z11 = jAbs > 600000;
                        if (z11) {
                            a0.a.v(cVarA.b().concat(fd.b.t("dGwBYRAgGGldZSV1JyE=", "9bTntlpt")));
                            cVarA.g(this);
                        }
                    } else {
                        str3 = "admob-i-";
                        str4 = "admob-b-";
                    }
                    if (z11) {
                        a0.a.v(cVarA.b().concat(fd.b.t("dGwBYRAgGGldZSV1JyE=", "9bTntlpt")));
                        cVarA.g(this);
                    }
                } else {
                    str = "admob-o-";
                    str2 = "admob-v-";
                    str3 = "admob-i-";
                    str4 = "admob-b-";
                    j10 = 0;
                }
                if (cVarA.c(this)) {
                    a0.a.v(cVarA.b().concat(fd.b.t("VXMgbxMgDGldZSV1JyE=", "pVuHdxUZ")));
                    cVarA.g(this);
                }
                pg.b bVar = cVarA.f16019g;
                if ((bVar == null || (cVar3 = bVar.f15367e) == null) ? false : cVar3.e()) {
                    a0.a.v(cVarA.b().concat(fd.b.t("UmwBYQEgKXQxdB06c2wHYVdlViE=", "zuranYJb")));
                    Iterator<u6.a> it = cVarA.d.iterator();
                    while (it.hasNext()) {
                        it.next().c();
                    }
                } else if (cVarA.f16014e) {
                    a0.a.v(cVarA.b().concat(fd.b.t("RGwiYQAgPnRRdCg6dGwlYQJpOGch", "ut4flOuN")));
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j12 = rb.a.f15849z;
                    if (jCurrentTimeMillis2 <= j12) {
                        jCurrentTimeMillis2 = j12 + 1;
                    }
                    rb.a.f15849z = jCurrentTimeMillis2;
                    cVarA.f16012b = jCurrentTimeMillis2;
                    ADRequestList aDRequestList = new ADRequestList(new s6.c(cVarA));
                    fd.b.t("BWM5aRJpOXk=", "4g8fJVgv");
                    t6.a.f16262c.a(this);
                    t6.a.a();
                    e eVar4 = new e(null);
                    xg.a aVar13 = new xg.a();
                    String str19 = "order";
                    yg.a aVar14 = new yg.a();
                    aVar14.f19611a = aVar13;
                    ArrayList arrayList = new ArrayList();
                    String str20 = str;
                    String str21 = "skip_init";
                    if (!TextUtils.isEmpty("ca-app-pub-5809232752104409/1389455636")) {
                        og.a aVar15 = new og.a("ca-app-pub-5809232752104409/1389455636");
                        Bundle bundle11 = aVar15.f15087b;
                        bundle11.putString("adh_id", "ca-app-pub-5809232752104409/1389455636");
                        bundle11.putString("ads_id", "ca-app-pub-5809232752104409/1389455636");
                        bundle11.putString("ad_position_key", eVar4.f7135a);
                        xg.a aVar16 = aVar14.f19611a;
                        if (aVar16 != null) {
                            bundle11.putBoolean("skip_init", aVar16.f18812a);
                        }
                        arrayList.add(new og.c(mg.a.d, ADRequestList.ORDER_H, aVar15));
                    }
                    if (!TextUtils.isEmpty("ca-app-pub-5809232752104409/8194537133")) {
                        og.a aVar17 = new og.a("ca-app-pub-5809232752104409/8194537133");
                        Bundle bundle12 = aVar17.f15087b;
                        bundle12.putString("adh_id", "ca-app-pub-5809232752104409/8194537133");
                        bundle12.putString("ads_id", "ca-app-pub-5809232752104409/8194537133");
                        bundle12.putString("ad_position_key", eVar4.f7135a);
                        xg.a aVar18 = aVar14.f19611a;
                        if (aVar18 != null) {
                            bundle12.putBoolean("skip_init", aVar18.f18812a);
                        }
                        arrayList.add(new og.c(mg.a.d, ADRequestList.ORDER_M, aVar17));
                    }
                    if (!TextUtils.isEmpty("ca-app-pub-5809232752104409/6450210626")) {
                        og.a aVar19 = new og.a("ca-app-pub-5809232752104409/6450210626");
                        Bundle bundle13 = aVar19.f15087b;
                        bundle13.putString("adh_id", "ca-app-pub-5809232752104409/6450210626");
                        bundle13.putString("ads_id", "ca-app-pub-5809232752104409/6450210626");
                        bundle13.putString("ad_position_key", eVar4.f7135a);
                        xg.a aVar20 = aVar14.f19611a;
                        if (aVar20 != null) {
                            bundle13.putBoolean("skip_init", aVar20.f18812a);
                        }
                        arrayList.add(new og.c(mg.a.d, ADRequestList.ORDER_R, aVar19));
                    }
                    String str22 = eVar4.f7135a;
                    String str23 = ":";
                    String str24 = TextUtils.isEmpty(null) ? "ad_config" : null;
                    if (tg.e.h(this)) {
                        try {
                            strB = tg.d.a().b(str24, "");
                            if (TextUtils.isEmpty(strB)) {
                                strB = null;
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    } else {
                        strB = null;
                    }
                    if (TextUtils.isEmpty(strB)) {
                        strB = tg.e.d(this);
                    }
                    if (strB.equals("")) {
                        str21 = "skip_init";
                        eVar = eVar4;
                        if (TextUtils.isEmpty(null)) {
                            JSONArray jSONArray8 = new JSONArray();
                            jSONArray8.put(ADRequestList.ADMOB_I_H);
                            jSONArray8.put(ADRequestList.FAN_I_H);
                            jSONArray8.put(ADRequestList.ADMOB_I_M);
                            jSONArray8.put(ADRequestList.ADMOB_I_R);
                            jSONArray8.put(ADRequestList.FAN_I_R);
                            string = jSONArray8.toString();
                        } else {
                            string = null;
                        }
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (str22 == null || str22.equals("") || !jSONObject.has(str22)) {
                                str22 = "AD_INTERSTITIAL";
                            }
                            if (jSONObject.has(str22)) {
                                JSONArray jSONArray9 = new JSONArray(jSONObject.getString(str22));
                                JSONArray jSONArray10 = new JSONArray();
                                eVar = eVar4;
                                int i15 = 0;
                                while (i15 < jSONArray9.length()) {
                                    try {
                                        try {
                                            try {
                                                String string3 = jSONArray9.getString(i15);
                                                if (string3.contains(str23)) {
                                                    String[] strArrSplit = TextUtils.split(string3, str23);
                                                    jSONArray = jSONArray9;
                                                    try {
                                                        str5 = str23;
                                                        try {
                                                            str21 = str21;
                                                            try {
                                                                if (new Random().nextInt(100) + 1 <= Integer.parseInt(strArrSplit[1].trim())) {
                                                                    string3 = strArrSplit[0].trim();
                                                                }
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                                e.printStackTrace();
                                                            }
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            str21 = str21;
                                                        }
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        str5 = str23;
                                                        e.printStackTrace();
                                                        i15++;
                                                        str23 = str5;
                                                        jSONArray9 = jSONArray;
                                                        str21 = str21;
                                                    }
                                                    i15++;
                                                    str23 = str5;
                                                    jSONArray9 = jSONArray;
                                                    str21 = str21;
                                                } else {
                                                    str21 = str21;
                                                    jSONArray = jSONArray9;
                                                    str5 = str23;
                                                }
                                                jSONArray10.put(string3);
                                            } catch (Exception e13) {
                                                e = e13;
                                                jSONArray = jSONArray9;
                                            }
                                            i15++;
                                            str23 = str5;
                                            jSONArray9 = jSONArray;
                                            str21 = str21;
                                        } catch (Exception e14) {
                                            e = e14;
                                            e.printStackTrace();
                                            if (TextUtils.isEmpty(null)) {
                                                string = null;
                                            } else {
                                                JSONArray jSONArray11 = new JSONArray();
                                                jSONArray11.put(ADRequestList.ADMOB_I_H);
                                                jSONArray11.put(ADRequestList.FAN_I_H);
                                                jSONArray11.put(ADRequestList.ADMOB_I_M);
                                                jSONArray11.put(ADRequestList.ADMOB_I_R);
                                                jSONArray11.put(ADRequestList.FAN_I_R);
                                                string = jSONArray11.toString();
                                            }
                                            serverOrder = string;
                                            f.f(serverOrder, "serverOrder");
                                            jSONArray6 = new JSONArray(serverOrder);
                                            length2 = jSONArray6.length();
                                            i13 = 0;
                                            while (i13 < length2) {
                                                order = jSONArray6.getString(i13);
                                                f.e(order, "order");
                                                if (kotlin.text.i.b0(order, "vk-n-")) {
                                                    strA9 = kotlin.text.i.a0(order, "vk-n-", "");
                                                    if (TextUtils.isEmpty(strA9)) {
                                                        jSONArray7 = jSONArray6;
                                                        i14 = length2;
                                                    } else {
                                                        jSONArray7 = jSONArray6;
                                                        i14 = length2;
                                                        arrayList.add(new og.c(zg.a.f19958b, order, new og.a(strA9)));
                                                    }
                                                } else {
                                                    jSONArray7 = jSONArray6;
                                                    i14 = length2;
                                                    if (kotlin.text.i.b0(order, "vk-nb-")) {
                                                        strA8 = kotlin.text.i.a0(order, "vk-nb-", "");
                                                        if (TextUtils.isEmpty(strA8)) {
                                                            arrayList.add(new og.c(zg.a.f19959c, order, new og.a(strA8)));
                                                        }
                                                    } else if (kotlin.text.i.b0(order, "vk-b-")) {
                                                        strA7 = kotlin.text.i.a0(order, "vk-b-", "");
                                                        if (TextUtils.isEmpty(strA7)) {
                                                            arrayList.add(new og.c(zg.a.f19957a, order, new og.a(strA7)));
                                                        }
                                                    } else if (kotlin.text.i.b0(order, "vk-i-")) {
                                                        strA6 = kotlin.text.i.a0(order, "vk-i-", "");
                                                        if (TextUtils.isEmpty(strA6)) {
                                                            arrayList.add(new og.c(zg.a.d, order, new og.a(strA6)));
                                                        }
                                                    } else {
                                                        str15 = str16;
                                                        if (kotlin.text.i.b0(order, str15)) {
                                                            strA5 = kotlin.text.i.a0(order, str15, "");
                                                            if (TextUtils.isEmpty(strA5)) {
                                                                str16 = str15;
                                                            } else {
                                                                str16 = str15;
                                                                arrayList.add(new og.c(zg.a.f19960e, order, new og.a(strA5)));
                                                            }
                                                        } else {
                                                            str16 = str15;
                                                        }
                                                    }
                                                }
                                                i13++;
                                                jSONArray6 = jSONArray7;
                                                length2 = i14;
                                            }
                                            str6 = "pub-5809232752104409";
                                            jSONArray4 = new JSONArray(serverOrder);
                                            length = jSONArray4.length();
                                            i11 = 0;
                                            while (i11 < length) {
                                                string2 = jSONArray4.getString(i11);
                                                f.e(string2, str19);
                                                if (kotlin.text.j.c0(string2, kotlin.text.i.a0(str6, "pub", ""))) {
                                                    str7 = str18;
                                                    if (kotlin.text.i.b0(string2, str7)) {
                                                        strA4 = kotlin.text.i.a0(string2, str7, "");
                                                        if (TextUtils.isEmpty(strA4)) {
                                                            str8 = str6;
                                                            jSONArray5 = jSONArray4;
                                                            str19 = str19;
                                                            str9 = str17;
                                                            str10 = str21;
                                                        } else {
                                                            str8 = str6;
                                                            og.a aVar21 = new og.a(strA4);
                                                            jSONArray5 = jSONArray4;
                                                            bundle10 = aVar21.f15087b;
                                                            bundle10.putString("adh_id", strA4);
                                                            bundle10.putString("ads_id", strA4);
                                                            aVar10 = aVar14.f19611a;
                                                            if (aVar10 != null) {
                                                                str10 = str21;
                                                                bundle10.putBoolean(str10, aVar10.f18812a);
                                                            } else {
                                                                str10 = str21;
                                                            }
                                                            bundle10.putInt("ad_choices_position", 1);
                                                            bundle10.putBoolean("ban_video", false);
                                                            arrayList.add(new og.c(mg.a.f14565c, string2, aVar21));
                                                            str9 = str17;
                                                        }
                                                    } else {
                                                        str8 = str6;
                                                        jSONArray5 = jSONArray4;
                                                        str19 = str19;
                                                        str9 = str17;
                                                        str10 = str21;
                                                        if (kotlin.text.i.b0(string2, str9)) {
                                                            strA3 = kotlin.text.i.a0(string2, str9, "");
                                                            if (TextUtils.isEmpty(strA3)) {
                                                                og.a aVar22 = new og.a(strA3);
                                                                bundle9 = aVar22.f15087b;
                                                                bundle9.putString("adh_id", strA3);
                                                                bundle9.putString("ads_id", strA3);
                                                                aVar9 = aVar14.f19611a;
                                                                if (aVar9 != null) {
                                                                    bundle9.putBoolean(str10, aVar9.f18812a);
                                                                }
                                                                bundle9.putInt("ad_choices_position", 1);
                                                                arrayList.add(new og.c(mg.a.f14564b, string2, aVar22));
                                                            }
                                                        } else {
                                                            str11 = str4;
                                                            if (kotlin.text.i.b0(string2, str11)) {
                                                                strA2 = kotlin.text.i.a0(string2, str11, "");
                                                                if (!TextUtils.isEmpty(strA2)) {
                                                                    og.a aVar23 = new og.a(strA2);
                                                                    bundle8 = aVar23.f15087b;
                                                                    bundle8.putString("adh_id", strA2);
                                                                    bundle8.putString("ads_id", strA2);
                                                                    aVar8 = aVar14.f19611a;
                                                                    if (aVar8 != null) {
                                                                        bundle8.putBoolean(str10, aVar8.f18812a);
                                                                    }
                                                                    cVar2 = new og.c(mg.a.f14563a, string2, aVar23);
                                                                    str17 = str9;
                                                                    i12 = length;
                                                                }
                                                            } else {
                                                                str17 = str9;
                                                                str12 = str3;
                                                                if (kotlin.text.i.b0(string2, str12)) {
                                                                    eVar3 = new w2.e(kotlin.text.i.a0(string2, str12, ""));
                                                                    str3 = str12;
                                                                    i12 = length;
                                                                } else {
                                                                    str3 = str12;
                                                                    str13 = str2;
                                                                    if (kotlin.text.i.b0(string2, str13)) {
                                                                        strA1 = kotlin.text.i.a0(string2, str13, "");
                                                                        if (TextUtils.isEmpty(strA1)) {
                                                                            str2 = str13;
                                                                            str14 = str20;
                                                                            str20 = str14;
                                                                            i12 = length;
                                                                            eVar2 = eVar;
                                                                        } else {
                                                                            og.a aVar24 = new og.a(strA1);
                                                                            bundle7 = aVar24.f15087b;
                                                                            bundle7.putString("adh_id", strA1);
                                                                            bundle7.putString("ads_id", strA1);
                                                                            aVar7 = aVar14.f19611a;
                                                                            if (aVar7 != null) {
                                                                                bundle7.putBoolean(str10, aVar7.f18812a);
                                                                            }
                                                                            cVar = new og.c(mg.a.f14566e, string2, aVar24);
                                                                            str2 = str13;
                                                                            i12 = length;
                                                                            eVar2 = eVar;
                                                                            arrayList.add(cVar);
                                                                        }
                                                                    } else {
                                                                        str2 = str13;
                                                                        str14 = str20;
                                                                        if (kotlin.text.i.b0(string2, str14)) {
                                                                            strA0 = kotlin.text.i.a0(string2, str14, "");
                                                                            if (TextUtils.isEmpty(strA0)) {
                                                                                og.a aVar25 = new og.a(strA0);
                                                                                bundle6 = aVar25.f15087b;
                                                                                bundle6.putString("adh_id", strA0);
                                                                                bundle6.putString("ads_id", strA0);
                                                                                aVar6 = aVar14.f19611a;
                                                                                if (aVar6 != null) {
                                                                                    bundle6.putBoolean(str10, aVar6.f18812a);
                                                                                }
                                                                                arrayList.add(new og.c(mg.a.f14567f, string2, aVar25));
                                                                            }
                                                                            str20 = str14;
                                                                            i12 = length;
                                                                            eVar2 = eVar;
                                                                        } else {
                                                                            if (kotlin.text.i.b0(string2, "am1-n-")) {
                                                                                strF5 = o.f(kotlin.text.i.a0(string2, "am1-n-", ""));
                                                                                if (TextUtils.isEmpty(strF5)) {
                                                                                    str20 = str14;
                                                                                    i12 = length;
                                                                                } else {
                                                                                    str20 = str14;
                                                                                    og.a aVar26 = new og.a(strF5);
                                                                                    i12 = length;
                                                                                    bundle5 = aVar26.f15087b;
                                                                                    bundle5.putString("adh_id", strF5);
                                                                                    bundle5.putString("ads_id", strF5);
                                                                                    aVar5 = aVar14.f19611a;
                                                                                    if (aVar5 != null) {
                                                                                        bundle5.putBoolean(str10, aVar5.f18812a);
                                                                                    }
                                                                                    bundle5.putInt("ad_choices_position", 1);
                                                                                    bundle5.putBoolean("ban_video", false);
                                                                                    arrayList.add(new og.c(mg.a.f14565c, string2, aVar26));
                                                                                }
                                                                            } else {
                                                                                str20 = str14;
                                                                                i12 = length;
                                                                                if (kotlin.text.i.b0(string2, "am1-nb-")) {
                                                                                    strF4 = o.f(kotlin.text.i.a0(string2, "am1-nb-", ""));
                                                                                    if (TextUtils.isEmpty(strF4)) {
                                                                                        og.a aVar27 = new og.a(strF4);
                                                                                        bundle4 = aVar27.f15087b;
                                                                                        bundle4.putString("adh_id", strF4);
                                                                                        bundle4.putString("ads_id", strF4);
                                                                                        aVar4 = aVar14.f19611a;
                                                                                        if (aVar4 != null) {
                                                                                            bundle4.putBoolean(str10, aVar4.f18812a);
                                                                                        }
                                                                                        bundle4.putInt("ad_choices_position", 1);
                                                                                        arrayList.add(new og.c(mg.a.f14564b, string2, aVar27));
                                                                                    }
                                                                                } else if (kotlin.text.i.b0(string2, "am1-b-")) {
                                                                                    strF3 = o.f(kotlin.text.i.a0(string2, "am1-b-", ""));
                                                                                    if (TextUtils.isEmpty(strF3)) {
                                                                                        og.a aVar28 = new og.a(strF3);
                                                                                        bundle3 = aVar28.f15087b;
                                                                                        bundle3.putString("adh_id", strF3);
                                                                                        bundle3.putString("ads_id", strF3);
                                                                                        aVar3 = aVar14.f19611a;
                                                                                        if (aVar3 != null) {
                                                                                            bundle3.putBoolean(str10, aVar3.f18812a);
                                                                                        }
                                                                                        cVar2 = new og.c(mg.a.f14563a, string2, aVar28);
                                                                                    }
                                                                                } else if (kotlin.text.i.b0(string2, "am1-i-")) {
                                                                                    eVar3 = new w2.e(o.f(kotlin.text.i.a0(string2, "am1-i-", "")));
                                                                                } else {
                                                                                    eVar2 = eVar;
                                                                                    if (kotlin.text.i.b0(string2, "am1-v-")) {
                                                                                        strF2 = o.f(kotlin.text.i.a0(string2, "am1-v-", ""));
                                                                                        if (TextUtils.isEmpty(strF2)) {
                                                                                            og.a aVar29 = new og.a(strF2);
                                                                                            bundle2 = aVar29.f15087b;
                                                                                            bundle2.putString("adh_id", strF2);
                                                                                            bundle2.putString("ads_id", strF2);
                                                                                            aVar2 = aVar14.f19611a;
                                                                                            if (aVar2 != null) {
                                                                                                bundle2.putBoolean(str10, aVar2.f18812a);
                                                                                            }
                                                                                            cVar = new og.c(mg.a.f14566e, string2, aVar29);
                                                                                            arrayList.add(cVar);
                                                                                        }
                                                                                    } else if (kotlin.text.i.b0(string2, "am1-o-")) {
                                                                                        strF = o.f(kotlin.text.i.a0(string2, "am1-o-", ""));
                                                                                        if (TextUtils.isEmpty(strF)) {
                                                                                            og.a aVar30 = new og.a(strF);
                                                                                            bundle = aVar30.f15087b;
                                                                                            bundle.putString("adh_id", strF);
                                                                                            bundle.putString("ads_id", strF);
                                                                                            aVar = aVar14.f19611a;
                                                                                            if (aVar != null) {
                                                                                                bundle.putBoolean(str10, aVar.f18812a);
                                                                                            }
                                                                                            arrayList.add(new og.c(mg.a.f14567f, string2, aVar30));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            eVar2 = eVar;
                                                                        }
                                                                    }
                                                                }
                                                                eVar2 = eVar;
                                                                rb.a.f(arrayList, eVar3, string2, eVar2, aVar14);
                                                            }
                                                            arrayList.add(cVar2);
                                                            eVar2 = eVar;
                                                        }
                                                        i11++;
                                                        eVar = eVar2;
                                                        str21 = str10;
                                                        length = i12;
                                                        str6 = str8;
                                                        jSONArray4 = jSONArray5;
                                                        str19 = str19;
                                                        str18 = str7;
                                                        str4 = str11;
                                                    }
                                                    str11 = str4;
                                                } else {
                                                    jSONArray5 = jSONArray4;
                                                    str19 = str19;
                                                    str9 = str17;
                                                    str11 = str4;
                                                    str7 = str18;
                                                    str10 = str21;
                                                    str8 = str6;
                                                }
                                                str17 = str9;
                                                i12 = length;
                                                eVar2 = eVar;
                                                i11++;
                                                eVar = eVar2;
                                                str21 = str10;
                                                length = i12;
                                                str6 = str8;
                                                jSONArray4 = jSONArray5;
                                                str19 = str19;
                                                str18 = str7;
                                                str4 = str11;
                                            }
                                            if (TextUtils.isEmpty("")) {
                                                try {
                                                    integer = ((long) getResources().getInteger(R.integer.build_time)) * 10000;
                                                } catch (Exception e15) {
                                                    e15.printStackTrace();
                                                    integer = j10;
                                                }
                                                if (integer > System.currentTimeMillis()) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z10) {
                                                    arrayList.clear();
                                                }
                                                a0.a.G(serverOrder, arrayList);
                                            } else {
                                                jSONArray2 = new JSONArray();
                                                try {
                                                    jSONArray3 = new JSONArray("");
                                                    for (i10 = 0; i10 < jSONArray3.length(); i10++) {
                                                        o.a(serverOrder, jSONArray3.getString(i10), jSONArray2);
                                                    }
                                                } catch (Exception e16) {
                                                    e16.printStackTrace();
                                                }
                                                a0.a.G(jSONArray2.length() > 0 ? jSONArray2.toString() : "", arrayList);
                                            }
                                            fd.b.t("A2U5UxRsLHNYRjhsOCgrYxJpIGk2eV8gtoD2ZQx1D0YRbCFTB3IoZV5BKUM7bixpASh/KQ==", "LL6BTPnh");
                                            aDRequestList.addAll(arrayList);
                                            a0.a.v(cVarA.b() + fd.b.t("RHM5YRZ0bWxfYSkhIA==", "VQ4KhU8E") + arrayList.size());
                                            cVarA.f16014e = true;
                                            pg.b bVar2 = new pg.b();
                                            splashActivity = this;
                                            bVar2.c(splashActivity, aDRequestList);
                                            cVarA.f16019g = bVar2;
                                            kotlinx.coroutines.scheduling.b bVar3 = a0.f13539a;
                                            fd.b.L(splashActivity, kotlinx.coroutines.internal.i.f13595a, new SplashActivity$loadSplashFullAd$3(splashActivity, null), 2);
                                        }
                                    } catch (Exception e17) {
                                        e = e17;
                                        str21 = str21;
                                    }
                                }
                                str21 = str21;
                                string = jSONArray10.toString();
                            } else {
                                str21 = "skip_init";
                                eVar = eVar4;
                                if (TextUtils.isEmpty(null)) {
                                    string = null;
                                } else {
                                    JSONArray jSONArray12 = new JSONArray();
                                    jSONArray12.put(ADRequestList.ADMOB_I_H);
                                    jSONArray12.put(ADRequestList.FAN_I_H);
                                    jSONArray12.put(ADRequestList.ADMOB_I_M);
                                    jSONArray12.put(ADRequestList.ADMOB_I_R);
                                    jSONArray12.put(ADRequestList.FAN_I_R);
                                    string = jSONArray12.toString();
                                }
                            }
                        } catch (Exception e18) {
                            e = e18;
                            str21 = "skip_init";
                            eVar = eVar4;
                        }
                    }
                    serverOrder = string;
                    f.f(serverOrder, "serverOrder");
                    try {
                        jSONArray6 = new JSONArray(serverOrder);
                        length2 = jSONArray6.length();
                        i13 = 0;
                        while (i13 < length2) {
                            order = jSONArray6.getString(i13);
                            f.e(order, "order");
                            if (kotlin.text.i.b0(order, "vk-n-")) {
                                strA9 = kotlin.text.i.a0(order, "vk-n-", "");
                                if (TextUtils.isEmpty(strA9)) {
                                    jSONArray7 = jSONArray6;
                                    i14 = length2;
                                } else {
                                    jSONArray7 = jSONArray6;
                                    i14 = length2;
                                    arrayList.add(new og.c(zg.a.f19958b, order, new og.a(strA9)));
                                }
                            } else {
                                jSONArray7 = jSONArray6;
                                i14 = length2;
                                if (kotlin.text.i.b0(order, "vk-nb-")) {
                                    strA8 = kotlin.text.i.a0(order, "vk-nb-", "");
                                    if (TextUtils.isEmpty(strA8)) {
                                        arrayList.add(new og.c(zg.a.f19959c, order, new og.a(strA8)));
                                    }
                                } else if (kotlin.text.i.b0(order, "vk-b-")) {
                                    strA7 = kotlin.text.i.a0(order, "vk-b-", "");
                                    if (TextUtils.isEmpty(strA7)) {
                                        arrayList.add(new og.c(zg.a.f19957a, order, new og.a(strA7)));
                                    }
                                } else if (kotlin.text.i.b0(order, "vk-i-")) {
                                    strA6 = kotlin.text.i.a0(order, "vk-i-", "");
                                    if (TextUtils.isEmpty(strA6)) {
                                        arrayList.add(new og.c(zg.a.d, order, new og.a(strA6)));
                                    }
                                } else {
                                    str15 = str16;
                                    if (kotlin.text.i.b0(order, str15)) {
                                        strA5 = kotlin.text.i.a0(order, str15, "");
                                        if (TextUtils.isEmpty(strA5)) {
                                            str16 = str15;
                                        } else {
                                            str16 = str15;
                                            arrayList.add(new og.c(zg.a.f19960e, order, new og.a(strA5)));
                                        }
                                    } else {
                                        str16 = str15;
                                    }
                                }
                            }
                            i13++;
                            jSONArray6 = jSONArray7;
                            length2 = i14;
                        }
                    } catch (JSONException e19) {
                        e19.printStackTrace();
                    }
                    str6 = "pub-5809232752104409";
                    try {
                        jSONArray4 = new JSONArray(serverOrder);
                        length = jSONArray4.length();
                        i11 = 0;
                        while (i11 < length) {
                            string2 = jSONArray4.getString(i11);
                            f.e(string2, str19);
                            if (kotlin.text.j.c0(string2, kotlin.text.i.a0(str6, "pub", ""))) {
                                jSONArray5 = jSONArray4;
                                str19 = str19;
                                str9 = str17;
                                str11 = str4;
                                str7 = str18;
                                str10 = str21;
                                str8 = str6;
                            } else {
                                str7 = str18;
                                if (kotlin.text.i.b0(string2, str7)) {
                                    strA4 = kotlin.text.i.a0(string2, str7, "");
                                    if (TextUtils.isEmpty(strA4)) {
                                        str8 = str6;
                                        jSONArray5 = jSONArray4;
                                        str19 = str19;
                                        str9 = str17;
                                        str10 = str21;
                                    } else {
                                        str8 = str6;
                                        og.a aVar210 = new og.a(strA4);
                                        jSONArray5 = jSONArray4;
                                        bundle10 = aVar210.f15087b;
                                        bundle10.putString("adh_id", strA4);
                                        bundle10.putString("ads_id", strA4);
                                        aVar10 = aVar14.f19611a;
                                        if (aVar10 != null) {
                                            str10 = str21;
                                            bundle10.putBoolean(str10, aVar10.f18812a);
                                        } else {
                                            str10 = str21;
                                        }
                                        bundle10.putInt("ad_choices_position", 1);
                                        bundle10.putBoolean("ban_video", false);
                                        arrayList.add(new og.c(mg.a.f14565c, string2, aVar210));
                                        str9 = str17;
                                    }
                                } else {
                                    str8 = str6;
                                    jSONArray5 = jSONArray4;
                                    str19 = str19;
                                    str9 = str17;
                                    str10 = str21;
                                    if (kotlin.text.i.b0(string2, str9)) {
                                        strA3 = kotlin.text.i.a0(string2, str9, "");
                                        if (TextUtils.isEmpty(strA3)) {
                                            og.a aVar211 = new og.a(strA3);
                                            bundle9 = aVar211.f15087b;
                                            bundle9.putString("adh_id", strA3);
                                            bundle9.putString("ads_id", strA3);
                                            aVar9 = aVar14.f19611a;
                                            if (aVar9 != null) {
                                                bundle9.putBoolean(str10, aVar9.f18812a);
                                            }
                                            bundle9.putInt("ad_choices_position", 1);
                                            arrayList.add(new og.c(mg.a.f14564b, string2, aVar211));
                                        }
                                    } else {
                                        str11 = str4;
                                        if (kotlin.text.i.b0(string2, str11)) {
                                            strA2 = kotlin.text.i.a0(string2, str11, "");
                                            if (!TextUtils.isEmpty(strA2)) {
                                                og.a aVar212 = new og.a(strA2);
                                                bundle8 = aVar212.f15087b;
                                                bundle8.putString("adh_id", strA2);
                                                bundle8.putString("ads_id", strA2);
                                                aVar8 = aVar14.f19611a;
                                                if (aVar8 != null) {
                                                    bundle8.putBoolean(str10, aVar8.f18812a);
                                                }
                                                cVar2 = new og.c(mg.a.f14563a, string2, aVar212);
                                                str17 = str9;
                                                i12 = length;
                                            }
                                        } else {
                                            str17 = str9;
                                            str12 = str3;
                                            if (kotlin.text.i.b0(string2, str12)) {
                                                eVar3 = new w2.e(kotlin.text.i.a0(string2, str12, ""));
                                                str3 = str12;
                                                i12 = length;
                                            } else {
                                                str3 = str12;
                                                str13 = str2;
                                                if (kotlin.text.i.b0(string2, str13)) {
                                                    strA1 = kotlin.text.i.a0(string2, str13, "");
                                                    if (TextUtils.isEmpty(strA1)) {
                                                        str2 = str13;
                                                        str14 = str20;
                                                        str20 = str14;
                                                        i12 = length;
                                                        eVar2 = eVar;
                                                    } else {
                                                        og.a aVar213 = new og.a(strA1);
                                                        bundle7 = aVar213.f15087b;
                                                        bundle7.putString("adh_id", strA1);
                                                        bundle7.putString("ads_id", strA1);
                                                        aVar7 = aVar14.f19611a;
                                                        if (aVar7 != null) {
                                                            bundle7.putBoolean(str10, aVar7.f18812a);
                                                        }
                                                        cVar = new og.c(mg.a.f14566e, string2, aVar213);
                                                        str2 = str13;
                                                        i12 = length;
                                                        eVar2 = eVar;
                                                        arrayList.add(cVar);
                                                    }
                                                } else {
                                                    str2 = str13;
                                                    str14 = str20;
                                                    if (kotlin.text.i.b0(string2, str14)) {
                                                        strA0 = kotlin.text.i.a0(string2, str14, "");
                                                        if (TextUtils.isEmpty(strA0)) {
                                                            og.a aVar214 = new og.a(strA0);
                                                            bundle6 = aVar214.f15087b;
                                                            bundle6.putString("adh_id", strA0);
                                                            bundle6.putString("ads_id", strA0);
                                                            aVar6 = aVar14.f19611a;
                                                            if (aVar6 != null) {
                                                                bundle6.putBoolean(str10, aVar6.f18812a);
                                                            }
                                                            arrayList.add(new og.c(mg.a.f14567f, string2, aVar214));
                                                        }
                                                        str20 = str14;
                                                        i12 = length;
                                                        eVar2 = eVar;
                                                    } else {
                                                        if (kotlin.text.i.b0(string2, "am1-n-")) {
                                                            strF5 = o.f(kotlin.text.i.a0(string2, "am1-n-", ""));
                                                            if (TextUtils.isEmpty(strF5)) {
                                                                str20 = str14;
                                                                i12 = length;
                                                            } else {
                                                                str20 = str14;
                                                                og.a aVar215 = new og.a(strF5);
                                                                i12 = length;
                                                                bundle5 = aVar215.f15087b;
                                                                bundle5.putString("adh_id", strF5);
                                                                bundle5.putString("ads_id", strF5);
                                                                aVar5 = aVar14.f19611a;
                                                                if (aVar5 != null) {
                                                                    bundle5.putBoolean(str10, aVar5.f18812a);
                                                                }
                                                                bundle5.putInt("ad_choices_position", 1);
                                                                bundle5.putBoolean("ban_video", false);
                                                                arrayList.add(new og.c(mg.a.f14565c, string2, aVar215));
                                                            }
                                                        } else {
                                                            str20 = str14;
                                                            i12 = length;
                                                            if (kotlin.text.i.b0(string2, "am1-nb-")) {
                                                                strF4 = o.f(kotlin.text.i.a0(string2, "am1-nb-", ""));
                                                                if (TextUtils.isEmpty(strF4)) {
                                                                    og.a aVar216 = new og.a(strF4);
                                                                    bundle4 = aVar216.f15087b;
                                                                    bundle4.putString("adh_id", strF4);
                                                                    bundle4.putString("ads_id", strF4);
                                                                    aVar4 = aVar14.f19611a;
                                                                    if (aVar4 != null) {
                                                                        bundle4.putBoolean(str10, aVar4.f18812a);
                                                                    }
                                                                    bundle4.putInt("ad_choices_position", 1);
                                                                    arrayList.add(new og.c(mg.a.f14564b, string2, aVar216));
                                                                }
                                                            } else if (kotlin.text.i.b0(string2, "am1-b-")) {
                                                                strF3 = o.f(kotlin.text.i.a0(string2, "am1-b-", ""));
                                                                if (TextUtils.isEmpty(strF3)) {
                                                                    og.a aVar217 = new og.a(strF3);
                                                                    bundle3 = aVar217.f15087b;
                                                                    bundle3.putString("adh_id", strF3);
                                                                    bundle3.putString("ads_id", strF3);
                                                                    aVar3 = aVar14.f19611a;
                                                                    if (aVar3 != null) {
                                                                        bundle3.putBoolean(str10, aVar3.f18812a);
                                                                    }
                                                                    cVar2 = new og.c(mg.a.f14563a, string2, aVar217);
                                                                }
                                                            } else if (kotlin.text.i.b0(string2, "am1-i-")) {
                                                                eVar3 = new w2.e(o.f(kotlin.text.i.a0(string2, "am1-i-", "")));
                                                            } else {
                                                                eVar2 = eVar;
                                                                if (kotlin.text.i.b0(string2, "am1-v-")) {
                                                                    strF2 = o.f(kotlin.text.i.a0(string2, "am1-v-", ""));
                                                                    if (TextUtils.isEmpty(strF2)) {
                                                                        og.a aVar218 = new og.a(strF2);
                                                                        bundle2 = aVar218.f15087b;
                                                                        bundle2.putString("adh_id", strF2);
                                                                        bundle2.putString("ads_id", strF2);
                                                                        aVar2 = aVar14.f19611a;
                                                                        if (aVar2 != null) {
                                                                            bundle2.putBoolean(str10, aVar2.f18812a);
                                                                        }
                                                                        cVar = new og.c(mg.a.f14566e, string2, aVar218);
                                                                        arrayList.add(cVar);
                                                                    }
                                                                } else if (kotlin.text.i.b0(string2, "am1-o-")) {
                                                                    strF = o.f(kotlin.text.i.a0(string2, "am1-o-", ""));
                                                                    if (TextUtils.isEmpty(strF)) {
                                                                        og.a aVar31 = new og.a(strF);
                                                                        bundle = aVar31.f15087b;
                                                                        bundle.putString("adh_id", strF);
                                                                        bundle.putString("ads_id", strF);
                                                                        aVar = aVar14.f19611a;
                                                                        if (aVar != null) {
                                                                            bundle.putBoolean(str10, aVar.f18812a);
                                                                        }
                                                                        arrayList.add(new og.c(mg.a.f14567f, string2, aVar31));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        eVar2 = eVar;
                                                    }
                                                }
                                            }
                                            eVar2 = eVar;
                                            rb.a.f(arrayList, eVar3, string2, eVar2, aVar14);
                                        }
                                        arrayList.add(cVar2);
                                        eVar2 = eVar;
                                    }
                                    i11++;
                                    eVar = eVar2;
                                    str21 = str10;
                                    length = i12;
                                    str6 = str8;
                                    jSONArray4 = jSONArray5;
                                    str19 = str19;
                                    str18 = str7;
                                    str4 = str11;
                                }
                                str11 = str4;
                            }
                            str17 = str9;
                            i12 = length;
                            eVar2 = eVar;
                            i11++;
                            eVar = eVar2;
                            str21 = str10;
                            length = i12;
                            str6 = str8;
                            jSONArray4 = jSONArray5;
                            str19 = str19;
                            str18 = str7;
                            str4 = str11;
                        }
                    } catch (JSONException e20) {
                        e20.printStackTrace();
                    }
                    if (TextUtils.isEmpty("")) {
                        integer = ((long) getResources().getInteger(R.integer.build_time)) * 10000;
                        if (integer > System.currentTimeMillis()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            arrayList.clear();
                        }
                        a0.a.G(serverOrder, arrayList);
                    } else {
                        jSONArray2 = new JSONArray();
                        jSONArray3 = new JSONArray("");
                        while (i10 < jSONArray3.length()) {
                            o.a(serverOrder, jSONArray3.getString(i10), jSONArray2);
                        }
                        a0.a.G(jSONArray2.length() > 0 ? jSONArray2.toString() : "", arrayList);
                    }
                    fd.b.t("A2U5UxRsLHNYRjhsOCgrYxJpIGk2eV8gtoD2ZQx1D0YRbCFTB3IoZV5BKUM7bixpASh/KQ==", "LL6BTPnh");
                    aDRequestList.addAll(arrayList);
                    a0.a.v(cVarA.b() + fd.b.t("RHM5YRZ0bWxfYSkhIA==", "VQ4KhU8E") + arrayList.size());
                    cVarA.f16014e = true;
                    pg.b bVar4 = new pg.b();
                    splashActivity = this;
                    bVar4.c(splashActivity, aDRequestList);
                    cVarA.f16019g = bVar4;
                }
                splashActivity = this;
            } else {
                splashActivity = this;
            }
            kotlinx.coroutines.scheduling.b bVar5 = a0.f13539a;
            fd.b.L(splashActivity, kotlinx.coroutines.internal.i.f13595a, new SplashActivity$loadSplashFullAd$3(splashActivity, null), 2);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E3UHbmM=", "eAgtiSEE"), th2);
            zIsAvailable = true;
        }
    }

    public final void W() {
        String str;
        String str2;
        if (this.C || this.f940o) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        if ((jCurrentTimeMillis - this.A) + this.f949z <= (this.f942q ? T() : S()) + ((long) 3000)) {
            return;
        }
        j.f998e.a(this);
        this.C = true;
        String strT = fd.b.t("BWRz", "6cNNxKET");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fd.b.t("AXACYRZoBWQ1bBl5Xw==", "9aYao9Hf"));
        if (this.f934i == null) {
            str = "Qg==";
            str2 = "JqWHKU3X";
        } else {
            str = "QQ==";
            str2 = "iTiPbDUd";
        }
        sb2.append(fd.b.t(str, str2));
        sb2.append('_');
        sb2.append(R());
        sb2.append('_');
        sb2.append(Build.BRAND);
        sb2.append('_');
        sb2.append(Build.MODEL);
        String string = sb2.toString();
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0017, B:15:0x0056, B:16:0x0058, B:18:0x0062, B:20:0x0066, B:23:0x006c, B:24:0x0079, B:36:0x00b9, B:26:0x007e, B:28:0x0084, B:30:0x0092, B:32:0x00a4, B:34:0x00a8, B:35:0x00ab, B:37:0x00bd, B:10:0x0024, B:12:0x002a, B:14:0x0038), top: B:41:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0017, B:15:0x0056, B:16:0x0058, B:18:0x0062, B:20:0x0066, B:23:0x006c, B:24:0x0079, B:36:0x00b9, B:26:0x007e, B:28:0x0084, B:30:0x0092, B:32:0x00a4, B:34:0x00a8, B:35:0x00ab, B:37:0x00bd, B:10:0x0024, B:12:0x002a, B:14:0x0038), top: B:41:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0017, B:15:0x0056, B:16:0x0058, B:18:0x0062, B:20:0x0066, B:23:0x006c, B:24:0x0079, B:36:0x00b9, B:26:0x007e, B:28:0x0084, B:30:0x0092, B:32:0x00a4, B:34:0x00a8, B:35:0x00ab, B:37:0x00bd, B:10:0x0024, B:12:0x002a, B:14:0x0038), top: B:41:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    public final void X(Intent intent) {
        String action;
        Uri data;
        String action2;
        z0 z0VarL;
        z0 z0Var;
        if (intent != null) {
            try {
                action = intent.getAction();
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("AWEdaQFz", "SSnYUMtZ"), th2);
                return;
            }
        } else {
            action = null;
        }
        if (!f.a(action, fd.b.t("Lm5WcitpMS5Zbj5lPXQfYTl0Hm8eLmBJA1c=", "iKO2DU7A"))) {
            if (f.a(intent != null ? intent.getAction() : null, fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiBFC0Q=", "GvtxEfyZ"))) {
                this.f934i = (Uri) intent.getParcelableExtra(fd.b.t("BW4pcgtpKS5ZbjllOnRkZR50JGFsUydSBEFN", "iUhmAs6Z"));
                data = (Uri) intent.getParcelableExtra(fd.b.t("BW4pcgtpKS5ZbjllOnRkZR50JGFsUydSIEFN", "eNdIebMc"));
            }
            j.f998e.a(this);
            if (this.f934i == null) {
                z0Var = this.f939n;
                if (z0Var != null) {
                    z0Var.N(null);
                }
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                z0VarL = fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new SplashActivity$parseIntent$1(this, intent, null), 2);
            } else {
                if (intent != null) {
                    action2 = intent.getAction();
                } else {
                    action2 = null;
                }
                if (f.a(action2, fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiBFO0Q=", "E8kBupl4")) || !f.a(intent.getType(), fd.b.t("BmUWdEpwNmE5bg==", "C6rnH06L"))) {
                    this.t = false;
                    return;
                }
                z0 z0Var2 = this.f939n;
                if (z0Var2 != null) {
                    z0Var2.N(null);
                }
                kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
                z0VarL = fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new SplashActivity$parseIntent$2(this, intent, null), 2);
            }
            this.f939n = z0VarL;
            this.t = true;
        }
        this.f934i = intent.getData();
        data = intent.getData();
        m.f25h = data;
        j.f998e.a(this);
        if (this.f934i == null) {
            if (intent != null) {
                action2 = intent.getAction();
            } else {
                action2 = null;
            }
            if (f.a(action2, fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiBFO0Q=", "E8kBupl4"))) {
            }
            this.t = false;
            return;
        }
        z0Var = this.f939n;
        if (z0Var != null) {
            z0Var.N(null);
        }
        kotlinx.coroutines.scheduling.b bVar3 = a0.f13539a;
        z0VarL = fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new SplashActivity$parseIntent$1(this, intent, null), 2);
        this.f939n = z0VarL;
        this.t = true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0019  */
    public final void Y(String str) {
        String strT;
        AppCompatTextView appCompatTextView;
        String string;
        String str2;
        String str3;
        if (str != null) {
            int iC = e0.d.a.c(str);
            if (iC == 1) {
                str2 = "NERG";
                str3 = "VftIkhmc";
            } else if (iC == 2) {
                str2 = "M28/ZA==";
                str3 = "uOdnv1rO";
            } else if (iC == 3) {
                str2 = "N3gNZWw=";
                str3 = "RaNB6Cv1";
            } else if (iC == 4) {
                str2 = "NFBU";
                str3 = "YVKXFTcm";
            } else if (iC == 5) {
                str2 = "MFhU";
                str3 = "sDte2KLE";
            } else if (iC != 7) {
                strT = "";
            } else {
                str2 = "NlRG";
                str3 = "h8VwPPzT";
            }
            strT = fd.b.t(str2, str3);
        } else {
            strT = "";
        }
        if (strT.length() > 0) {
            appCompatTextView = this.f930e;
            if (appCompatTextView == null) {
                return;
            } else {
                string = getString(R.string.all_reader1_splash2, strT);
            }
        } else {
            appCompatTextView = this.f930e;
            if (appCompatTextView == null) {
                return;
            } else {
                string = getString(R.string.all_reader1_splash3);
            }
        }
        appCompatTextView.setText(string);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(kotlin.coroutines.c<? super d> cVar) {
        SplashActivity$waitForJobFinish$1 splashActivity$waitForJobFinish$1;
        SplashActivity splashActivity;
        z0 z0Var;
        if (cVar instanceof SplashActivity$waitForJobFinish$1) {
            splashActivity$waitForJobFinish$1 = (SplashActivity$waitForJobFinish$1) cVar;
            int i10 = splashActivity$waitForJobFinish$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                splashActivity$waitForJobFinish$1.label = i10 - Integer.MIN_VALUE;
            } else {
                splashActivity$waitForJobFinish$1 = new SplashActivity$waitForJobFinish$1(this, cVar);
            }
        } else {
            splashActivity$waitForJobFinish$1 = new SplashActivity$waitForJobFinish$1(this, cVar);
        }
        Object obj = splashActivity$waitForJobFinish$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = splashActivity$waitForJobFinish$1.label;
        if (i11 == 0) {
            rb.a.n0(obj);
            z0 z0Var2 = this.f939n;
            if (z0Var2 != null && z0Var2.a()) {
                splashActivity$waitForJobFinish$1.L$0 = this;
                splashActivity$waitForJobFinish$1.label = 1;
                if (z0Var2.m(splashActivity$waitForJobFinish$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                splashActivity = this;
                z0Var = splashActivity.f939n;
                if (z0Var == null && z0Var.a()) {
                    splashActivity$waitForJobFinish$1.L$0 = splashActivity;
                    splashActivity$waitForJobFinish$1.label = 2;
                    if (rb.a.v(10L, splashActivity$waitForJobFinish$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    splashActivity$waitForJobFinish$1.L$0 = null;
                    splashActivity$waitForJobFinish$1.label = 3;
                    if (splashActivity.Z(splashActivity$waitForJobFinish$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
        } else if (i11 == 1) {
            splashActivity = (SplashActivity) splashActivity$waitForJobFinish$1.L$0;
            rb.a.n0(obj);
            z0Var = splashActivity.f939n;
            if (z0Var == null && z0Var.a()) {
                splashActivity$waitForJobFinish$1.L$0 = splashActivity;
                splashActivity$waitForJobFinish$1.label = 2;
                if (rb.a.v(10L, splashActivity$waitForJobFinish$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                splashActivity$waitForJobFinish$1.L$0 = null;
                splashActivity$waitForJobFinish$1.label = 3;
                if (splashActivity.Z(splashActivity$waitForJobFinish$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i11 == 2) {
            splashActivity = (SplashActivity) splashActivity$waitForJobFinish$1.L$0;
            rb.a.n0(obj);
            splashActivity$waitForJobFinish$1.L$0 = null;
            splashActivity$waitForJobFinish$1.label = 3;
            if (splashActivity.Z(splashActivity$waitForJobFinish$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2Ysciggc2kGdh1rBCdSdwd0DSA5byJvDXQ6bmU=", "ThraykWo"));
            }
            rb.a.n0(obj);
        }
        return d.f10775a;
    }

    public final void a0() {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new SplashActivity$whenLoadAdFinished$1(this, null), 2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        W();
    }

    /* JADX WARN: Code duplicated, block: B:157:0x047f  */
    @Override // q6.a, b.a, f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i10;
        boolean z10;
        String str;
        String str2;
        int i11;
        String str3;
        String str4;
        long longVersionCode;
        super.onCreate(bundle);
        boolean z11 = true;
        int i12 = 0;
        if (!isTaskRoot() && getIntent().hasCategory(fd.b.t("BW4pcgtpKS5ZbjllOnRkYwd0M2ctcgouFEEETihILlI=", "BxXYXQkk"))) {
            String action = getIntent().getAction();
            if (action != null && action.equals(fd.b.t("E24KcgppPi45bgxlPXRGYVB0W28tLgBBfE4=", "5YMinlbt"))) {
                finish();
                return;
            }
        }
        final String str5 = "https://play.google.com/store/apps/details?id=" + getPackageName();
        if (!Decoder.f12639a) {
            fd.b.T(getApplicationContext(), "select_content", new String[]{"content_type", "item_id"}, new String[]{"load zoe error", getPackageName()});
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(this, R.style.EntranceCrashHandleAlterDialog);
            AlertController.b bVar = aVar.f1652a;
            bVar.f1637f = bVar.f1633a.getText(R.string.reinstall_tip);
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.utils.u

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f1053c = false;

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i13) {
                    boolean z12;
                    String str6 = str5;
                    boolean zIsEmpty = TextUtils.isEmpty(str6);
                    Activity activity = this;
                    if (!zIsEmpty) {
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse(str6));
                            intent.setFlags(268435456);
                            try {
                                z12 = activity.getPackageManager().getPackageInfo("com.android.vending", 8192) != null;
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            if (z12) {
                                intent.setPackage("com.android.vending");
                            }
                            activity.startActivity(intent);
                        } catch (ActivityNotFoundException e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (this.f1053c) {
                        return;
                    }
                    activity.finish();
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                }
            };
            bVar.f1638g = bVar.f1633a.getText(R.string.action_ok);
            bVar.f1639h = onClickListener;
            DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.utils.v

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f1054a = false;

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i13) {
                    if (this.f1054a) {
                        return;
                    }
                    this.finish();
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                }
            };
            bVar.f1640i = bVar.f1633a.getText(R.string.action_cancel);
            bVar.f1641j = onClickListener2;
            bVar.f1642k = false;
            aVar.a().show();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = j10 + 1;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        this.f948y = jCurrentTimeMillis;
        fd.b.t("BGMgaTJpPHk=", "dfeTDHVy");
        g gVarA = g.a();
        r6.b bVar2 = new r6.b(this);
        gVarA.getClass();
        Context applicationContext = getApplicationContext();
        gVarA.f16093c = bVar2;
        try {
            fd.b.C().getClass();
            fd.b.O("ConsentManager init...");
            cd.d.a aVar2 = new cd.d.a();
            aVar2.f5103a = false;
            zzk zzkVarZzb = zzd.zza(applicationContext).zzb();
            gVarA.f16091a = zzkVarZzb;
            zzkVarZzb.requestConsentInfoUpdate(this, new cd.d(aVar2), new sg.b(gVarA, applicationContext, bVar2), new sg.c(applicationContext, bVar2));
        } catch (Throwable th2) {
            fd.b.C().getClass();
            fd.b.Q(th2);
            th2.getMessage();
            bVar2.c();
        }
        fd.b.t("E2MaaRNpLnk=", "nmxaeNdT");
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().addFlags(67108864);
                getWindow().setAttributes(attributes);
            } else {
                getWindow().addFlags(67109888);
            }
            getWindow().getDecorView().setSystemUiVisibility(4102);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        alldocumentreader.office.viewer.filereader.data.b.a aVar3 = alldocumentreader.office.viewer.filereader.data.b.x;
        long jB = aVar3.a(this).b();
        boolean z12 = 1 <= jB && jB < 9;
        com.drojian.pdfscanner.baselib.utils.d.a aVar4 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        if (z12) {
            k.a aVarA = k.a.d.a(this);
            aVarA.f13189c = Boolean.TRUE;
            com.drojian.pdfscanner.baselib.utils.d.e(aVar4.a(aVarA.f13187a), k.a.f13184g, true);
        }
        if (aVar3.a(this).b() == 0) {
            alldocumentreader.office.viewer.filereader.data.b bVarA = aVar3.a(this);
            try {
                PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
                longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
            } catch (Throwable th3) {
                th3.printStackTrace();
                longVersionCode = 0;
            }
            com.drojian.pdfscanner.baselib.utils.d.g(aVar4.a(bVarA.f380a), alldocumentreader.office.viewer.filereader.data.b.f378y, longVersionCode);
        }
        com.drojian.pdfscanner.baselib.utils.d dVarA = aVar4.a(aVar3.a(this).f380a);
        String str6 = alldocumentreader.office.viewer.filereader.data.b.f379z;
        if (dVarA.a(str6, false)) {
            this.f943r = false;
        } else {
            com.drojian.pdfscanner.baselib.utils.d.e(aVar4.a(aVar3.a(this).f380a), str6, true);
            this.f943r = true;
            alldocumentreader.office.viewer.filereader.data.a.f371c = true;
        }
        this.x = !alldocumentreader.office.viewer.filereader.utils.i.a();
        l.c.a aVar5 = l.c.f13678s;
        l.c cVarA = aVar5.a(this);
        Integer num = cVarA.f13693k;
        String str7 = l.c.E;
        Context context = cVarA.f13684a;
        if (num == null) {
            cVarA.f13693k = Integer.valueOf(aVar4.a(context).b(0, str7));
        }
        Integer num2 = cVarA.f13693k;
        int iIntValue = (num2 != null ? num2.intValue() : 0) + 1;
        aVar4.a(context).f(iIntValue, str7, false);
        cVarA.f13693k = Integer.valueOf(iIntValue);
        if (iIntValue >= 5 && (cVarA.k() & 1) == 0) {
            cVarA.t(cVarA.k() | 1);
            j.f998e.a(context);
        }
        l.c cVarA2 = aVar5.a(this);
        Long l10 = cVarA2.f13700r;
        Context context2 = cVarA2.f13684a;
        if (l10 == null) {
            cVarA2.f13700r = Long.valueOf(aVar4.a(context2).c(0L, l.c.t));
        }
        Long l11 = cVarA2.f13700r;
        long jLongValue = l11 != null ? l11.longValue() : -1L;
        if (jLongValue != -2) {
            if (jLongValue > 0) {
                cVarA2.f13685b = Long.valueOf(jLongValue);
                com.drojian.pdfscanner.baselib.utils.d.g(aVar4.a(context2), l.c.f13679u, jLongValue);
                cVarA2.f13686c = 1;
                aVar4.a(context2).f(1, l.c.f13680v, false);
                int iG = cVarA2.g() | 2;
                cVarA2.f13692j = Integer.valueOf(iG);
                aVar4.a(context2).f(iG, l.c.x, false);
            } else {
                if (cVarA2.h() > 0 && (cVarA2.f() & 2) == 0) {
                    cVarA2.s(cVarA2.f() | 2);
                }
                cVarA2.f13700r = -2L;
                com.drojian.pdfscanner.baselib.utils.d.g(aVar4.a(context2), l.c.t, -2L);
            }
            j.f998e.a(context2);
            cVarA2.f13700r = -2L;
            com.drojian.pdfscanner.baselib.utils.d.g(aVar4.a(context2), l.c.t, -2L);
        }
        alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
        if (!alldocumentreader.office.viewer.filereader.data.a.f372e) {
            int iD = aVar3.a(this).d();
            alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar3.a(this);
            if (bVarA2.f395q == null) {
                bVarA2.f395q = Integer.valueOf(aVar4.a(bVarA2.f380a).b(0, alldocumentreader.office.viewer.filereader.data.b.R));
            }
            Integer num3 = bVarA2.f395q;
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            if (iIntValue2 > 0 && iD >= 0) {
                String strT = fd.b.t("EW8cZQ==", "a5QBXSY6");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fd.b.t("BGkLdzpmM2w1Xw==", "ajUzgots"));
                if (iIntValue2 == 1) {
                    str3 = "CmV3";
                    str4 = "oro4K2w3";
                } else {
                    str3 = "C2xk";
                    str4 = "ElcYgQ1X";
                }
                sb2.append(fd.b.t(str3, str4));
                sb2.append('_');
                sb2.append(iD);
                String string = sb2.toString();
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                f.f(string, fd.b.t("G3QLbSxk", "LJW00fLs"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
            }
            alldocumentreader.office.viewer.filereader.data.b bVarA3 = aVar3.a(this);
            bVarA3.f394p = 0;
            aVar4.a(bVarA3.f380a).f(0, alldocumentreader.office.viewer.filereader.data.b.Q, false);
            alldocumentreader.office.viewer.filereader.data.a.f372e = true;
        }
        j.a.f12640j.a().c(this);
        if (aVar3.a(this).e() != -1) {
            alldocumentreader.office.viewer.filereader.data.b bVarA4 = aVar3.a(this);
            Integer num4 = bVarA4.f397s;
            bVarA4.f397s = Integer.valueOf((num4 != null ? num4.intValue() : 0) + 1);
            com.drojian.pdfscanner.baselib.utils.d dVarA2 = aVar4.a(bVarA4.f380a);
            Integer num5 = bVarA4.f397s;
            dVarA2.f(num5 != null ? num5.intValue() : 0, alldocumentreader.office.viewer.filereader.data.b.X, false);
        }
        X(getIntent());
        U();
        DBDataRepo.f1654l.a(this);
        LoadFileRepo.f404m.a(this).t();
        k.a.C0143a c0143a = k.a.d;
        Context applicationContext2 = getApplicationContext();
        f.e(applicationContext2, fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "0wEpvMPG"));
        k.a aVarA2 = c0143a.a(applicationContext2);
        fd.b.t("BWM5aRJpOXk=", "sjtnTyKI");
        Context context3 = aVarA2.f13187a;
        com.drojian.pdfscanner.baselib.utils.d dVarA3 = aVar4.a(context3);
        String key = k.a.f13183f;
        f.f(key, "key");
        if (dVarA3.f5682a.contains(key)) {
            int i13 = aVar4.a(context3).a(key, false) ? 2 : 1;
            aVar4.a(context3).f(i13, k.a.f13185h, false);
            if (i13 == 0) {
                i11 = -1;
            } else if (i13 != 1) {
                if (i13 == 2) {
                    i11 = 2;
                }
                aVar4.a(context3).f5682a.edit().remove(key).commit();
            } else {
                i11 = 1;
            }
            b0.i.z(i11);
            aVar4.a(context3).f5682a.edit().remove(key).commit();
        } else {
            int iA = aVarA2.a();
            if (iA == 0) {
                i10 = -1;
            } else if (iA == 1) {
                i10 = 1;
            } else if (iA == 2) {
                i10 = 2;
            }
            b0.i.z(i10);
        }
        k.a aVarA3 = c0143a.a(this);
        fd.b.t("JmMdaRppOXk=", "64GilMHg");
        int iA2 = aVarA3.a();
        if (iA2 != 1) {
            if (iA2 != 2) {
                fd.b.t("VmMiaRBpEXk=", "qR7VfeJK");
                Object systemService = getSystemService(fd.b.t("EWkgbwBl", "Z68doDmL"));
                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                z10 = uiModeManager != null && uiModeManager.getNightMode() == 2;
            }
        }
        if (z10) {
            m.z0(true, this);
        } else {
            m.z0(false, this);
        }
        this.f932g = (ViewGroup) findViewById(R.id.rootLayout);
        this.f929c = (AppCompatImageView) findViewById(R.id.iv_file_manage_icon);
        this.d = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f930e = (AppCompatTextView) findViewById(R.id.tv_content);
        this.f931f = (LottieAnimationView) findViewById(R.id.lav_progress_view);
        ViewGroup viewGroup = this.f932g;
        int i14 = 16;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new a.f(this, i14));
        }
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            String string2 = getString(R.string.home_one_read);
            f.e(string2, fd.b.t("M2UXUx5yG25XKBguIHRDaTRnWWgfbVNfKW4OXzRlGWQp", "j7TcjrJY"));
            m.u0(appCompatTextView, string2);
        }
        Uri uri = this.f934i;
        if (uri != null) {
            String strA = com.drojian.pdfscanner.baselib.utils.a.a(this, uri);
            if (strA == null) {
                strA = "";
            }
            Y(strA);
        }
        Uri uri2 = this.f934i;
        this.f937l = 500L;
        this.f938m = uri2 == null ? 1000L : 900L;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j11 = rb.a.f15849z;
        if (jCurrentTimeMillis2 <= j11) {
            jCurrentTimeMillis2 = 1 + j11;
        }
        rb.a.f15849z = jCurrentTimeMillis2;
        this.f936k = jCurrentTimeMillis2;
        j.f998e.a(this);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.d, fd.b.t("KWwTaGE=", "eAHcqfM3"), 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f930e, fd.b.t("E2weaGE=", "yLK6sNe0"), 0.0f, 1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AppCompatImageView appCompatImageView = this.f929c;
        if (appCompatImageView != null) {
            appCompatImageView.startAnimation(alphaAnimation);
        }
        alphaAnimation.setDuration(this.f937l);
        alphaAnimation.setAnimationListener(new alldocumentreader.office.viewer.filereader.splash.a(this, objectAnimatorOfFloat, objectAnimatorOfFloat2));
        try {
            int i15 = Build.VERSION.SDK_INT;
            Configuration configuration = getResources().getConfiguration();
            if (TextUtils.getLayoutDirectionFromLocale(i15 >= 24 ? configuration.getLocales().get(0) : configuration.locale) != 1) {
                z11 = false;
            }
            if (z11) {
                str = "F3AhYRdoEnBCbypyMXM5XxR0Oi4ocxxu";
                str2 = "2xViUrzt";
            } else {
                str = "AXACYRZoBXAibx9yNnMbLllzXW4=";
                str2 = "CFVIfCJa";
            }
            String strT2 = fd.b.t(str, str2);
            LottieAnimationView lottieAnimationView = this.f931f;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation(strT2);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.f();
                lottieAnimationView.setVisibility(0);
            }
        } catch (Throwable th4) {
            fd.b.P(fd.b.t("AWEdaXY=", "kBBakfoB"), th4);
        }
        j.f998e.a(this);
        V();
        cg.a.c(this);
        try {
            String strSubstring = xf.a.b(this).substring(1415, 1446);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "73bd2fa88c3f642260857dc51918fb3".getBytes(charset);
            f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                xf.a.a();
                throw null;
            }
            int iNextInt = xf.a.f18811a.nextInt(0, bytes.length / 2);
            while (true) {
                if (i12 > iNextInt) {
                    i14 = 134217728;
                    break;
                } else if (bytes[i12] != bytes2[i12]) {
                    break;
                } else {
                    i12++;
                }
            }
            if ((i14 ^ 134217728) == 0) {
                return;
            }
            xf.a.a();
            throw null;
        } catch (Exception e10) {
            e10.printStackTrace();
            xf.a.a();
            throw null;
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onDestroy() {
        super.onDestroy();
        AnimatorSet animatorSet = this.f935j;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        a aVar = this.f945u;
        if (aVar != null) {
            r6.c.f15755h.a().f(aVar);
        }
        this.f933h.removeCallbacks(this.f946v);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.f944s) {
            return;
        }
        X(intent);
        U();
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onPause() {
        super.onPause();
        W();
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f941p) {
            this.f941p = false;
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new AnonymousClass1(null), 2);
        }
        W();
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStart() {
        super.onStart();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        this.A = jCurrentTimeMillis;
        j.f998e.a(this);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStop() {
        super.onStop();
        long j10 = this.f949z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j11) {
            jCurrentTimeMillis = 1 + j11;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        this.f949z = (jCurrentTimeMillis - this.A) + j10;
        j.f998e.a(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (!alldocumentreader.office.viewer.filereader.utils.i.a()) {
            this.x = true;
            return;
        }
        this.x = false;
        Handler handler = this.f933h;
        b bVar = this.f946v;
        handler.removeCallbacks(bVar);
        if (z10) {
            handler.postDelayed(bVar, fd.b.t("BGkYbw==", "qPS0HvD9").equals(Build.MANUFACTURER.toLowerCase(Locale.ROOT)) ? 2500L : 1000L);
        }
    }
}
